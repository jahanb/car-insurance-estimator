package com.example.insurance.service;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.example.insurance.model.CarInsuranceRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class GeminiService {

    private static final Logger log = LoggerFactory.getLogger(GeminiService.class);

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    private final WebClient webClient;

    public GeminiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    public String getInsuranceEstimate(CarInsuranceRequest request) {
        String prompt = buildPrompt(request);

        try {
            log.info("🚀 Sending request to Gemini API...");
            String response = callGeminiApi(prompt);
            log.info("✅ Received response from Gemini API");
            return extractEstimate(response);
        } catch (Exception e) {
            log.error("❌ Error calling Gemini API", e);
            return "Unable to generate estimate. Please try again later. Error: " + e.getMessage();
        }
    }

    private String buildPrompt(CarInsuranceRequest req) {
        // Safely get values with null checks
        String make = req.getMake() != null ? req.getMake() : "Unknown";
        String model = req.getModel() != null ? req.getModel() : "Unknown";
        Integer year = req.getYear() != null ? req.getYear() : 2020;
        String engineSize = req.getEngineSize() != null ? req.getEngineSize() : "Unknown";
        String fuelType = req.getFuelType() != null ? req.getFuelType() : "Unknown";
        Double carValue = req.getCarValue() != null ? req.getCarValue() : 0.0;
        Integer driverAge = req.getDriverAge() != null ? req.getDriverAge() : 30;
        String gender = req.getGender() != null ? req.getGender() : "Unknown";
        Integer licenseYears = req.getLicenseYears() != null ? req.getLicenseYears() : 5;
        String noClaimsBonus = req.getNoClaimsBonus() != null ? req.getNoClaimsBonus() : "Unknown";
        String primaryUse = req.getPrimaryUse() != null ? req.getPrimaryUse() : "Private";
        Integer annualMileage = req.getAnnualMileage() != null ? req.getAnnualMileage() : 15000;
        String registrationLocation = req.getRegistrationLocation() != null ? req.getRegistrationLocation() : "Unknown";
        String parkingType = req.getParkingType() != null ? req.getParkingType() : "Unknown";
        String insuranceType = req.getInsuranceType() != null ? req.getInsuranceType() : "Unknown";

        return String.format("""
            You are a German car insurance expert. Based on the following information, 
            provide a realistic estimated annual cost range for car insurance in Germany (in EUR).
            
            CAR DETAILS:
            - Make/Model: %s %s
            - Year: %d
            - Engine: %s
            - Fuel Type: %s
            - Car Value: €%.2f
            
            DRIVER DETAILS:
            - Age: %d
            - Gender: %s
            - License Years: %d
            - No-Claims Bonus: %s
            - Primary Use: %s
            - Annual Mileage: %d km
            - Location: %s
            - Parking: %s
            
            INSURANCE PREFERENCES:
            - Type: %s
            - New Price Compensation: %s
            - Glass Coverage: %s
            - Roadside Assistance: %s
            
            Please provide:
            1. Estimated annual cost range (e.g., €450-€650)
            2. Brief explanation of main cost factors
            3. Any recommendations to reduce costs
            
            Format your response clearly and concisely in German.
            """,
                make, model, year, engineSize,
                fuelType, carValue, driverAge, gender,
                licenseYears, noClaimsBonus, primaryUse,
                annualMileage, registrationLocation, parkingType,
                insuranceType,
                req.getNewPriceCompensation() != null && req.getNewPriceCompensation() ? "Yes" : "No",
                req.getGlassCoverage() != null && req.getGlassCoverage() ? "Yes" : "No",
                req.getRoadsideAssistance() != null && req.getRoadsideAssistance() ? "Yes" : "No"
        );
    }

    private String callGeminiApi(String prompt) {
        // Escape the prompt properly for JSON
        String escapedPrompt = prompt
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");

        String requestBody = "{\"contents\":[{\"parts\":[{\"text\":\"" + escapedPrompt + "\"}]}]}";

        log.info("Calling Gemini API at: {}", apiUrl);

        Mono<String> responseMono = webClient.post()
                .uri(apiUrl)
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", apiKey)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class);

        return responseMono.block();
    }

    private String extractEstimate(String jsonResponse) {
        try {
            log.debug("Parsing Gemini JSON response...");
            JsonObject root = JsonParser.parseString(jsonResponse).getAsJsonObject();
            String text = root.getAsJsonArray("candidates")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("content")
                    .getAsJsonArray("parts")
                    .get(0).getAsJsonObject()
                    .get("text").getAsString();

            log.info("✅ Successfully extracted estimate text ({} characters)", text.length());
            return text;
        } catch (Exception e) {
            log.error("❌ Error parsing Gemini response", e);
            log.error("Raw response: {}", jsonResponse);
            return "Unable to parse estimate. Raw response logged.";
        }
    }
}