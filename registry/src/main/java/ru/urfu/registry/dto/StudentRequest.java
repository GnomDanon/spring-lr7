package ru.urfu.registry.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentRequest(
		@NotBlank @Size(max = 60) String name,
		@NotBlank @Size(max = 60) String surname,
		@NotBlank @Size(max = 40) String faculty,
		@NotNull @Min(16) @Max(100) Integer age) {
}
