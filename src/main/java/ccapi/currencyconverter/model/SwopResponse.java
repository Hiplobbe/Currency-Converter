package ccapi.currencyconverter.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class SwopResponse {

    @JsonProperty("base_currency")
    public String baseCurrency;

    @JsonProperty("quote_currency")
    public String quoteCurrency;

    @JsonProperty("quote")
    public BigDecimal quote;

    @JsonProperty("date")
    public String date;

    // Constructors
    public SwopResponse() {
    }
}

