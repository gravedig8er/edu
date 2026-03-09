package edu.dto;

import edu.entity.Gender;
import edu.entity.Role;
import jakarta.servlet.http.Part;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class CreateUserDto {
    String id;
    String name;
    String birthday;
    Part image;
    String email;
    String password;
    String role;
    String gender;
}
