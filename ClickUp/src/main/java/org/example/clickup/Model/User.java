package org.example.clickup.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    @Column(nullable = false,unique = true)
    private String email;
    private String password;
    private String collor;
    private String initialLetter;
    private Long avatarId;
    private LocalDateTime createDate = LocalDateTime.now();
}
