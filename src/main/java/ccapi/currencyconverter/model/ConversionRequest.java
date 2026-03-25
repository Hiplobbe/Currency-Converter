package ccapi.currencyconverter.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ConversionRequest(
        @NotBlank(message = "Source currency is required")
        String sourceCurrency,

        @NotBlank(message = "Target currency is required")
        String targetCurrency,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive")
        BigDecimal amount
) {}
