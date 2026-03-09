package edu.dto;

import edu.entity.Gender;
import edu.entity.Role;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;

@Value
@Builder
public class UserDto {
    Integer id;
    String name;
    LocalDate birthday;
    String image;
    Role role;
    Gender gender;
    String email;
}
