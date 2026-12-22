package com.portafolio.shorturl.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record CreateLinkRequest(@NotBlank @Pattern(regexp="https?://.+", message="Debe ser una URL válida") String originalUrl) {}
