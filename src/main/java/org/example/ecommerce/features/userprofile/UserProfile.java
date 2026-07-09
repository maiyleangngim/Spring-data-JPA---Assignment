package org.example.ecommerce.features.userprofile;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "user_profile")
public class UserProfile {
    @Id
    private String userId; // from keycloak
    private String gender;
    private String biography;
    private String address;
    private String profilePicture;


}
