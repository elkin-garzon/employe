package com.employe.controllers;

import com.employe.models.PositionModel;
import com.employe.services.PositionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/position")
public class PositionController {
    private final PositionService positionService;

    public PositionController( PositionService positionService) {
        this.positionService = positionService;
    }

    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("positions", positionService.getAllPosition());
        return "position";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("position", new PositionModel());
        return "formPosition";
    }

    @PostMapping
    public String saveUser(
            @ModelAttribute("position") PositionModel position
    ) {
        positionService.createPosition(position);
        return "redirect:/position";
    }
}
