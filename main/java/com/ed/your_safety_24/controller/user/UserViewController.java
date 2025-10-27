package com.ed.your_safety_24.controller.user;

import com.ed.your_safety_24.dto.user.UserProfileDto;
import com.ed.your_safety_24.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class UserViewController {
    private final UserService userService;

    @GetMapping("/user-profile")
    public String showUserProfile(Model model) {
        UserProfileDto profile = userService.getCurrentUserProfile();
        model.addAttribute("profile", profile);
        return "user-profile";
    }
}
