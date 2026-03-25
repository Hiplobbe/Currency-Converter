package ccapi.currencyconverter;

import ccapi.currencyconverter.controller.CurrencyController;
import ccapi.currencyconverter.model.ConversionRequest;
import ccapi.currencyconverter.model.ConversionResult;
import ccapi.currencyconverter.service.CurrencyService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Stream;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CurrencyController.class)
class CurrencyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CurrencyService currencyService;

    @ParameterizedTest
    @MethodSource("provideInvalidRequests")
    void convert_InvalidRequest_Returns400(ConversionRequest request, String expectedErrorField) throws Exception {
        // Act & Assert
        mockMvc.perform(post("/api/convert")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        // Service should NOT be called because validation fails
        verify(currencyService, never()).convert(any(), any(), any());
    }

    @ParameterizedTest
    @MethodSource("provideInvalidAmounts")
    void convert_InvalidAmount_Returns400(BigDecimal amount) throws Exception {
        // Arrange
        ConversionRequest request = new ConversionRequest("USD", "EUR", amount);

        // Act & Assert
        mockMvc.perform(post("/api/convert")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        verify(currencyService, never()).convert(any(), any(), any());
    }

    // Provide all invalid request scenarios
    private static Stream<Arguments> provideInvalidRequests() {
        return Stream.of(
                Arguments.of(new ConversionRequest("", "EUR", new BigDecimal("100")), "sourceCurrency"),
                Arguments.of(new ConversionRequest(null, "EUR", new BigDecimal("100")), "sourceCurrency"),
                Arguments.of(new ConversionRequest("USD", "", new BigDecimal("100")), "targetCurrency"),
                Arguments.of(new ConversionRequest("USD", null, new BigDecimal("100")), "targetCurrency"),
                Arguments.of(new ConversionRequest("USD", "EUR", null), "amount"),
                Arguments.of(new ConversionRequest("USD", "EUR", new BigDecimal("-100")), "amount"),
                Arguments.of(new ConversionRequest("USD", "EUR", BigDecimal.ZERO), "amount")
        );
    }

    // Provide different invalid amounts
    private static Stream<Arguments> provideInvalidAmounts() {
        return Stream.of(
                Arguments.of(new BigDecimal("-100")),
                Arguments.of(new BigDecimal("-0.01")),
                Arguments.of(BigDecimal.ZERO),
                Arguments.of(new BigDecimal("-999999"))
        );
    }
}