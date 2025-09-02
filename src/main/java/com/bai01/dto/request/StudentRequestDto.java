package com.bai01.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.NotBlank;

import javax.validation.constraints.Min;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StudentRequestDto {
    private long id;

    @NotBlank(message = "Không được để trống")
    private String studentName;

    @NotBlank(message = "không được để trống")
    private String email;

    @Min(value = 1,message = "Phải lớn hơn 0")
    private float ageMark;

    private boolean isStudying;
}
