package org.example.ecommerce.features.userprofile;

import lombok.RequiredArgsConstructor;
import org.example.ecommerce.features.userprofile.dto.UserProfileResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/user-profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @GetMapping("/me")
    public UserProfileResponse me() {
        return userProfileService.me();
    }

}