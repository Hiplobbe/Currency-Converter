package ccapi.currencyconverter.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ConversionResult(
        String sourceCurrency,
        String targetCurrency,
        BigDecimal sourceAmount,
        BigDecimal exchangeRate,
        BigDecimal targetAmount,
        LocalDateTime timestamp
) {}