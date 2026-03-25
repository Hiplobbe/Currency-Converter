package ccapi.currencyconverter.service;

import ccapi.currencyconverter.client.SwopClient;
import ccapi.currencyconverter.model.ConversionResult;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class CurrencyService {

    private final SwopClient swopClient;

    public CurrencyService(SwopClient swopClient) {
        this.swopClient = swopClient;
    }

    public ConversionResult convert(String source, String target, BigDecimal amount) {
        BigDecimal rate = swopClient.getExchangeRate(source, target);

        return new ConversionResult(source, target, amount, rate, amount.multiply(rate), LocalDateTime.now());
    }
}

