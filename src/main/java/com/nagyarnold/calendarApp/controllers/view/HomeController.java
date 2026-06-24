package com.nagyarnold.calendarApp.controllers.view;

import com.nagyarnold.calendarApp.domain.entity.TeamMember;
import com.nagyarnold.calendarApp.services.TeamMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {
    @Autowired
    private TeamMemberService teamMemberService;

    @GetMapping(path="/home")
    public  String home(Model model){
        model.addAttribute("teamMembers", teamMemberService.listTeamMembers());
        return "home";
    }
}
