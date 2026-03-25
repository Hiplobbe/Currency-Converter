package ccapi.currencyconverter.controller;

import ccapi.currencyconverter.model.ConversionRequest;
import ccapi.currencyconverter.model.ConversionResult;
import ccapi.currencyconverter.model.SwopResponse;
import ccapi.currencyconverter.service.CurrencyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name = "Currency Conversion", description = "Convert currency using swop.cx")
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @Operation(
            summary = "Convert currency",
            description = "Convert a monetary value from one currency to another",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Conversion successful"),
                    @ApiResponse(responseCode = "400", description = "Invalid input"),
                    @ApiResponse(responseCode = "500", description = "Internal server error")
            }
    )
    @PostMapping("/convert")
    public ResponseEntity<ConversionResult> convert(
            @Valid @RequestBody ConversionRequest request) {
        ConversionResult result = currencyService.convert(
                request.sourceCurrency(),
                request.targetCurrency(),
                request.amount()
        );

        // TODO: Handle different responses.

        return ResponseEntity.ok(result);
    }
}
