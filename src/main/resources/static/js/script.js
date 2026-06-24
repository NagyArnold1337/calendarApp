const contentArea = document.getElementById("content-area");
const buttons = document.querySelectorAll(".nav-btn");

const statusText = {
    PENDING: "Pending",
    APPROVED: "Approved",
    REJECTED: "Rejected"
};

const pages = {

    calendar: `
        <h2>📅 Calendar</h2>
        <p>
            Itt jelenhet meg a naptár nézet, események és időpontok kezelése.
        </p>
        <div class="calendar-header">
            <button id="generateRandomBtn" class="generate-btn">
                🎲 Generate Random
            </button>
        </div>
        <div class="calendar-container">
            <div id="calendar"></div>
        </div>
    `,

    team: `
        <h2>👥 Team Members</h2>
        <p>
            Csapattagok listája, szerepkörök és elérhetőségek kezelése.
        </p>

        <div id="teamList" class="team-list"></div>
    `,

    leaverequests: `
         <h2>👥 Leave Requests</h2>
         <p>
             Leave Requests will appear here
         </p>

         <div id="leaveRequestList" class="leave-request-list"></div>
    `,

    addteammember: `
        <h2>➕ Add Team Member</h2>

        <div class="form-container">

            <div class="form-group">
                <label>Name</label>

                <input
                    type="text"
                    id="teamMemberName"
                    placeholder="Enter team member name">
            </div>

            <div class="form-actions">
                <button
                    id="saveTeamMemberBtn"
                    class="save-btn">

                    Save

                </button>
            </div>

        </div>
    `,

    createleaverequest: `
        <h2>Leave Request</h2>

        <div class="form-container">
            <button id="addLeaveRequest" class="add-request-btn">+</button>
            <div class="form-grid">

                <div class="form-group">
                    <label>Csapattag</label>

                    <select id="teamMemberSelect">
                        <option value="">
                            Betöltés...
                        </option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Kezdés dátuma</label>

                    <input
                        type="text"
                        id="startDate">
                </div>

                <div class="form-group">
                    <label>Befejezés dátuma</label>

                    <input
                        type="text"
                        id="endDate">
                </div>

                <div class="form-group">
                    <label>Reason</label>

                    <input
                        type="text"
                        id="reason">
                </div>

            </div>

            <div class="form-actions">
                <button
                    id="saveBtn"
                    class="save-btn">

                    Mentés

                </button>
            </div>

        </div>
    `
};



function renderPage(page) {

    buttons.forEach(btn =>
        btn.classList.toggle("active", btn.dataset.page === page)
    );

    contentArea.innerHTML = pages[page];

    switch (page) {

        case "calendar":
            loadCalendar();
            initCalendarControls();
            break;

        case "team":
            loadTeamMembersView();
            break;

        case "leaverequests":
            initLeaveRequestsPage();
            break;

        case "createleaverequest":
            initCreateLeaveRequestPage();
            break;
    }
}

buttons.forEach(button => {

    button.addEventListener("click", () => {
        renderPage(button.dataset.page);
    });
});

document.addEventListener("DOMContentLoaded", () => {

    const activeBtn =
        document.querySelector(".nav-btn.active");

    const defaultPage =
        activeBtn?.dataset.page || "calendar";

    renderPage(defaultPage);
});

function initAddTeamMemberPage() {

    document
        .getElementById("saveTeamMemberBtn")
        .addEventListener("click", saveTeamMember);
}

function saveTeamMember() {

    const name =
        document
            .getElementById("teamMemberName")
            .value
            .trim();

    if (name.length === 0) {

        alert("Add a name!");
        return;
    }

    fetch("/teammember/create", {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            name: name
        })
    })
    .then(response => {

        if (!response.ok) {
            throw new Error();
        }

        return response.json();
    })
    .then(data => {

        console.log(data);

        alert("Team member saved!");

        document
            .getElementById("teamMemberName")
            .value = "";
    })
    .catch(error => {

        console.error(error);

        alert("Error while saving!");
    });
}

async function initLeaveRequestsPage() {

    const container = document.getElementById("leaveRequestList");

    container.innerHTML = "Betöltés...";

    try {
        const response =
            await fetch("/leaverequest/all");

        const leaveRequests =
            await response.json();

        container.innerHTML = "";

        if (!leaveRequests.length) {
            container.innerHTML = "<p>No Leave Requests.</p>";
            return;
        }

        leaveRequests.forEach(request => {

            const card = document.createElement("div");
            card.className = "leave-request-card";

            card.innerHTML = `
                <div class="leave-request-header">

                    <div class="leave-request-member">
                        ${request.teamMember.name}
                        (${request.teamMember.id})
                    </div>

                    <div class="leave-request-id">
                        #${request.id}
                    </div>

                </div>

                <div class="leave-request-dates">

                    <span>
                        ${request.startDate}
                    </span>

                    <span>
                        ${request.endDate}
                    </span>

                </div>

                <div class="leave-request-reason">
                    ${request.reason}
                </div>

                <div class="leave-request-status status-${request.status}">
                    ${
                        statusText[request.status]
                    }
                </div>
            `;

            container.appendChild(card);
        });

    } catch (err) {

        console.error(err);

        container.innerHTML =
            "<p>Hiba történt a betöltés során.</p>";
    }
}


async function initCreateLeaveRequestPage() {

    const select =
        document.getElementById("teamMemberSelect");

    await loadTeamMembers(select);

    let startPicker;
    let endPicker;

    startPicker = flatpickr("#startDate", {

        dateFormat: "Y-m-d",

        minDate: "today",

        onChange(selectedDates) {

            if (!selectedDates.length) {
                return;
            }

            const startDate = selectedDates[0];

            endPicker.set(
                "minDate",
                startDate
            );

            const currentEnd =
                endPicker.selectedDates[0];

            if (
                currentEnd &&
                currentEnd < startDate
            ) {
                endPicker.clear();
            }
        }
    });

    endPicker = flatpickr("#endDate", {

        dateFormat: "Y-m-d",

        minDate: "today",

        onChange(selectedDates) {

            if (!selectedDates.length) {
                return;
            }

            const endDate = selectedDates[0];

            const currentStart =
                startPicker.selectedDates[0];

            if (
                currentStart &&
                currentStart > endDate
            ) {
                startPicker.clear();
            }
        }
    });

    document
        .getElementById("saveBtn")
        .addEventListener("click", saveLeaveRequest);

    const addLeaveRequestButton =
            document.getElementById("addLeaveRequest");

        addLeaveRequestButton.addEventListener("click", () => {
            alert("plusz gomb klikk");
        });
}

async function loadTeamMembers(select) {

    try {

        const response =
            await fetch("/teammember/all");

        const members =
            await response.json();

        select.innerHTML =
            '<option value="">Válassz csapattagot</option>';

        members.forEach(member => {

            const option =
                document.createElement("option");

            option.value =
                member.id;

            option.textContent =
                member.name;

            select.appendChild(option);
        });

    } catch (error) {

        console.error(error);

        select.innerHTML =
            '<option value="">Hiba történt</option>';
    }
}

async function loadTeamMemberLeaveRequests() {

    try {

        const selectedTeamMemberId =
            document.getElementById("teamMemberSelect").value;

        const response =
            await fetch(
                `/leaverequest/allbyid/${selectedTeamMemberId}`
            );

        const result =
            await response.json();

        return {
        ok: response.ok,
        data: result
        };

    } catch (error) {

        console.error(error);

        alert("Unexpected error");

        return false;
    }
}

async function loadTeamMembersView() {

    const container = document.getElementById("teamList");

    container.innerHTML = "Betöltés...";

    try {
        const response =
            await fetch("/teammember/all");

        const members =
            await response.json();

        container.innerHTML = "";

        if (!members.length) {
            container.innerHTML = "<p>Nincs csapattag.</p>";
            return;
        }

        members.forEach(member => {

            const card = document.createElement("div");
            card.className = "team-card";

            card.innerHTML = `
                <div class="team-name">
                    ${member.name}
                </div>

                <div class="team-id">
                    ID: ${member.id}
                </div>
            `;

            container.appendChild(card);
        });

    } catch (err) {

        console.error(err);

        container.innerHTML =
            "<p>Hiba történt a betöltés során.</p>";
    }
}

async function saveLeaveRequest() {

    const selectedId =
        document.getElementById("teamMemberSelect").value;

    const startDateValue =
        document.getElementById("startDate").value;

    const endDateValue =
        document.getElementById("endDate").value;

       const reasonValue =
       document.getElementById("reason").value;

    if (!selectedId) {

        alert("Válassz csapattagot!");
        return;
    }

    if (!startDateValue || !endDateValue) {

        alert("Adj meg dátum intervallumot!");
        return;
    }

    if(reason.lenght == 0){
    alert("Adj meg indokot!");
    }

    const start =
        new Date(startDateValue);

    const end =
        new Date(endDateValue);

    if (end < start) {

        alert(
            "A befejezés nem lehet korábbi a kezdésnél!"
        );

        return;
    }

    const requestBody = {

        teamMemberId: Number(selectedId),

        startDate:
            `${startDateValue}T00:00:00`,

        endDate:
            `${endDateValue}T23:59:59`,

        reason:
            reasonValue
    };

    const response = await loadTeamMemberLeaveRequests();

    if(!response.ok)
    {
        alert(response.message)
        return;
    }

    const leaveRequestList = response.data;

    if(leaveRequestList.length > 0){
        const isConflict =
            hasOverlap(start, end, leaveRequestList);

        if (isConflict) {
            alert("Van már szabadság ebben az időszakban!");
            return;
        }
    }


    fetch("/leaverequest/create", {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(requestBody)

    })
    .then(response => response.json())
    .then(data => {
        console.log(data);
        alert("Sikeres mentés!");
    })
    .catch(error => {
        console.error(error);
        alert("Hiba történt!");
    });

}


function hasOverlap(startDate, endDate, requests) {

    let conflict = false;

    requests.forEach(req => {

        const start = new Date(req.startDate);
        const end = new Date(req.endDate);

        if (startDate <= end && endDate >= start) {
            conflict = true;
        }
        console.log(start+" "+end+" " + startDate + " " + endDate);
    });

    return conflict;
}

function isInRange(date, start, end) {
    return date >= start && date <= end;
}

async function loadCalendar() {

    const response = await fetch("/oncallrotation/all");
    const onCallData = await response.json();

    const leaveResponse =
        await fetch("/leaverequest/allapproved");

    const leaveData =
        await leaveResponse.json();

    const calendar = document.getElementById("calendar");

    const today = new Date();
    const start = new Date(today);
    start.setDate(start.getDate() - 14);

    const days = [];

    for (let i = 0; i < 30; i++) {
        const d = new Date(start);
        d.setDate(start.getDate() + i);
        days.push(d);
    }

    let html = `<div class="calendar-grid">`;

    days.forEach(day => {

        const dayStr = day.toISOString().split("T")[0];

        // On-call keresése
        const onCall = onCallData.find(o => {
            const s = new Date(o.startDate);
            const e = new Date(o.endDate);

            return isInRange(day, s, e);
        });

        // Leave keresése CSAK az aktuális on-call team memberre
        const leave = leaveData.find(l => {

            if (!onCall) {
                return false;
            }

            const s = new Date(l.startDate);
            const e = new Date(l.endDate);

            return (
                l.teamMember.id === onCall.teamMember.id &&
                isInRange(day, s, e)
            );
        });

        html += `
            <div class="day">

                <div class="day-date">
                    ${dayStr}
                </div>

                ${onCall ? `
                    <div class="oncall">
                        👤 ${onCall.teamMember.name}
                    </div>
                ` : ""}

                ${leave ? `
                    <div class="leave">
                        🚫 Approved Leave
                    </div>
                ` : ""}

            </div>
        `;
    });

    html += `</div>`;

    calendar.innerHTML = html;
}

function isInRange(date, start, end) {

    const current =
        new Date(date.getFullYear(), date.getMonth(), date.getDate());

    const from =
        new Date(start.getFullYear(), start.getMonth(), start.getDate());

    const to =
        new Date(end.getFullYear(), end.getMonth(), end.getDate());

    return current >= from && current <= to;
}

function initCalendarControls() {

    const btn = document.getElementById("generateRandomBtn");

    if (!btn) return;

    btn.addEventListener("click", async () => {

        btn.disabled = true;
        btn.textContent = "Generating...";

        try {

            const response = await fetch("/randomgenerate", {
                method: "POST"
            });

            if (!response.ok) {
                throw new Error("Generation failed");
            }

            // frissítsük a calendar adatokat
            await loadCalendar();

            alert("Random data generated!");

        } catch (err) {
            console.error(err);
            alert("Error during generation");
        } finally {
            btn.disabled = false;
            btn.textContent = "🎲 Generate Random";
        }
    });
}