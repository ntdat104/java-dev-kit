package com.onemount.java_validation;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateReq {
    @NotNull
    private String a; // null => lỗi, "" hoặc " " => OK

    @NotEmpty
    private String b; // null hoặc "" => lỗi, " " => OK

    @NotBlank
    private String c; // null, "", hoặc " " => lỗi

    @NotBlank(message = "400001")
    private String username;

    @Email(message = "400002")
    private String email;

    @NotBlank(message = "400003")
    @Size(min = 8, message = "400004")
    private String password;

    @NotBlank(message = "400005")
    @Pattern(
            regexp = "^(\\+84|0)[1-9][0-9]{8}$",
            message = "400006"
    )
    private String phoneNumber;

    @NotBlank(message = "400007")
    @Pattern(
            regexp = "MALE|FEMALE",
            message = "400008"
    )
    private String gender;
}
