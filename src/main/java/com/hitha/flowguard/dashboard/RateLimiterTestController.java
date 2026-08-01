package com.hitha.flowguard.dashboard;

import com.hitha.flowguard.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class RateLimiterTestController {

    private final UserRepository userRepository;

    @GetMapping("/dashboard/test")
    public String testPage(Model model) {

        model.addAttribute("users", userRepository.findAll());

        return "test-rate-limiter";
    }

}