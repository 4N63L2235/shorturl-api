package com.portafolio.shorturl.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record LinkResponse(Long id, String originalUrl, String code, long visits, String shortUrl) {}
