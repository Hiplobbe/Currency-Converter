package ccapi.currencyconverter.client;

import ccapi.currencyconverter.config.SwopConfig;
import ccapi.currencyconverter.config.SwopTemplate;
import ccapi.currencyconverter.model.SwopResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SwopClient {

    private final SwopTemplate swopTemplate;
    private final SwopConfig swopConfig;

    public SwopClient(SwopTemplate swopTemplate, SwopConfig swopConfig) {
        this.swopTemplate = swopTemplate;
        this.swopConfig = swopConfig;
    }

    public BigDecimal getExchangeRate(String source, String target) {
        String url = String.format("%s/rates/%s/%s",
                swopConfig.getBaseurl(),
                source.toUpperCase(),
                target.toUpperCase()
        );

        // Get the response that matches the API structure
        SwopResponse response = swopTemplate.getForObject(url, SwopResponse.class);

        // Return just the quote (exchange rate)
        return response != null ? response.quote : null;
    }
}