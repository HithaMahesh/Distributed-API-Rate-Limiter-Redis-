package com.hitha.flowguard.dashboard;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.api.repository.ApiKeyRepository;
import com.hitha.flowguard.dashboard.dto.CreateUserRequest;
import com.hitha.flowguard.user.entity.Plan;
import com.hitha.flowguard.user.entity.Role;
import com.hitha.flowguard.user.entity.User;
import com.hitha.flowguard.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;
    private final UserRepository userRepository;
    private final ApiKeyRepository apiKeyRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("stats", dashboardService.getStats());
        model.addAttribute("users", userRepository.findAll());

        Map<Long, ApiKey> apiKeysByUser = new HashMap<>();

        for (ApiKey apiKey : apiKeyRepository.findAll()) {

            apiKeysByUser.put(
                    apiKey.getUser().getId(),
                    apiKey
            );
        }

        model.addAttribute("apiKeysByUser", apiKeysByUser);

        return "dashboard";
    }

    @GetMapping("/dashboard/create-user")
    public String createUserPage(Model model) {

        model.addAttribute(
                "createUser",
                new CreateUserRequest()
        );

        return "create-user";
    }

    @PostMapping("/dashboard/create-user")
    public String createUser(
            @ModelAttribute CreateUserRequest request,
            RedirectAttributes redirectAttributes
    ) {

        if (userRepository.existsByEmail(request.getEmail())) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Email already exists."
            );

            return "redirect:/dashboard/create-user";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setPlan(request.getPlan());

        user = userRepository.save(user);

        ApiKey apiKey = new ApiKey();

        apiKey.setApiKey(generateKey());
        apiKey.setActive(true);
        apiKey.setUser(user);
        apiKey.setRequestLimit(getLimit(user.getPlan()));
        apiKey.setWindowSeconds(60);
        apiKey.setBucketCapacity(getLimit(user.getPlan()));
        apiKey.setRefillRate(1.0);
        apiKey.setLeakRate(1.0);

        apiKeyRepository.save(apiKey);

        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/delete-user/{id}")
    public String deleteUser(
            @PathVariable Long id
    ) {

        User user = userRepository.findById(id).orElse(null);

        if (user != null) {

            apiKeyRepository.findAll()
                    .stream()
                    .filter(key -> key.getUser().getId().equals(id))
                    .findFirst()
                    .ifPresent(apiKeyRepository::delete);

            userRepository.delete(user);
        }

        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/change-plan")
    public String changePlan(
            @RequestParam Long userId,
            @RequestParam Plan plan
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow();

        user.setPlan(plan);
        userRepository.save(user);

        ApiKey apiKey = apiKeyRepository.findByUser(user)
                .orElseThrow();

        int limit = getLimit(plan);

        apiKey.setRequestLimit(limit);
        apiKey.setBucketCapacity(limit);

        apiKeyRepository.save(apiKey);

        return "redirect:/dashboard";
    }

    private int getLimit(Plan plan) {

        return switch (plan) {

            case FREE -> 5;
            case BASIC -> 15;
            case PREMIUM -> 50;
            case ENTERPRISE -> 100;

        };
    }

    private String generateKey() {

        byte[] bytes = new byte[32];

        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }
}