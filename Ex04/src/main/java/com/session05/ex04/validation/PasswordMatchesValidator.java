package com.session05.ex04.validation;
import com.session05.ex04.model.RegisterDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchesValidator
        implements ConstraintValidator<PasswordMatches, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {

        if (dto == null) return true;

        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();

        // ✅ tránh NullPointerException
        if (password == null || confirm == null) {
            return true; // để @NotBlank xử lý
        }

        return password.equals(confirm);
    }
}