package com.inventoryflow.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(@NotBlank String name, @NotBlank String category, @NotNull @PositiveOrZero Integer stock, @NotNull @DecimalMin("0.00") BigDecimal price) { }
