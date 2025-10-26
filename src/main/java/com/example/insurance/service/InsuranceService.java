package com.example.insurance.service;
import com.example.insurance.model.CarInsuranceRequest;
import com.example.insurance.repository.CarInsuranceRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class InsuranceService {

    private final CarInsuranceRepository repository;
    private final GeminiService geminiService;

    public InsuranceService(CarInsuranceRepository repository, GeminiService geminiService) {
        this.repository = repository;
        this.geminiService = geminiService;
    }

    public CarInsuranceRequest saveAndEstimate(CarInsuranceRequest request) {
        request.setCreatedAt(LocalDateTime.now());

        // Get estimate from Gemini
        String estimate = geminiService.getInsuranceEstimate(request);
        request.setGeminiResponse(estimate);

        // Save to MongoDB
        return repository.save(request);
    }
}
