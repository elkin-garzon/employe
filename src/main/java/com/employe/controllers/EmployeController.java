package com.employe.controllers;

import com.employe.models.UserModel;
import com.employe.services.PositionService;
import com.employe.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class EmployeController {

    private final UserService userService;
    private final PositionService positionService;

    public EmployeController(UserService userService, PositionService positionService) {
        this.userService = userService;
        this.positionService = positionService;
    }

    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllEmployees());
        model.addAttribute("positions", positionService.getAllPosition());
        return "home";
    }


    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employe", new UserModel());
        model.addAttribute("positions", positionService.getAllPosition());
        return "formEmploye";
    }

    @PostMapping("/newEmploye")
    public String saveUser(@ModelAttribute("user") UserModel user, @RequestParam Long positionId) {
        userService.createUser(user, positionId);
        return "redirect:/";
    }

    @PostMapping("/filter")
    public String filter(@RequestParam Long positionId) {
        return "redirect:/" + positionId;
    }

    @GetMapping("/{positionId}")
    public String usersByPosition(@PathVariable Long positionId, Model model) {
        model.addAttribute("users", userService.getUsersByPosition(positionId));
        model.addAttribute("positions", positionService.getAllPosition());
        return "home";
    }
}
