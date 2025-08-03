package ra.web.dto;

import lombok.*;
import ra.web.entity.Role;
import ra.web.validator.UniqueEmail;
import ra.web.validator.UniquePhone;
import ra.web.validator.UniqueUserName;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CustomerDTO {
    @NotBlank(message = "Tên không được để trống")
    @UniqueUserName
    private String username;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, message = "Mật khẩu phải ít nhất 6 ký tự")
    private String password;

    @NotBlank(message = "Email không được để trống")
    @Email
    @UniqueEmail
    private String email;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(03|05|07|08|09)\\d{8}$", message = "Số điện thoại không hợp lệ")
    @UniquePhone
    private String phone;

    private Boolean status = true;

    private Role role;
}
