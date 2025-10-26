package com.example.insurance.controller;
import com.example.insurance.model.CarInsuranceRequest;
import com.example.insurance.service.InsuranceService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.primefaces.event.FlowEvent;
import org.primefaces.PrimeFaces;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class InsuranceWizardBean {

    private static final Logger log = LoggerFactory.getLogger(InsuranceWizardBean.class);

    private final InsuranceService insuranceService;

    private CarInsuranceRequest request;
    private boolean completed = false;
    private String formattedResponse;

    public InsuranceWizardBean(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    @PostConstruct
    public void init() {
        request = new CarInsuranceRequest();
    }

    public String onFlowProcess(FlowEvent event) {
        return event.getNewStep();
    }

    public void save() {
        try {
            log.info("Starting insurance estimate generation...");

            CarInsuranceRequest saved = insuranceService.saveAndEstimate(request);
            request = saved;

            log.info("Insurance estimate received from Gemini API");
            log.info("Raw response length: {} characters",
                    request.getGeminiResponse() != null ? request.getGeminiResponse().length() : 0);

            // Convert markdown to HTML
            if (request.getGeminiResponse() != null && !request.getGeminiResponse().isEmpty()) {
                Parser parser = Parser.builder().build();
                HtmlRenderer renderer = HtmlRenderer.builder().build();
                formattedResponse = renderer.render(parser.parse(request.getGeminiResponse()));

                log.info("✅ Markdown converted to HTML successfully");
                log.info("HTML response length: {} characters", formattedResponse.length());
                log.info("========== INSURANCE ESTIMATE READY ==========");
            } else {
                log.warn("⚠️ Gemini response was empty or null");
                formattedResponse = "<p style='color: red;'>No response received from Gemini API</p>";
            }

            completed = true;

            // Add success message
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,
                            "Success!", "Insurance estimate generated successfully!"));

            // Force update of the result panel
            PrimeFaces.current().ajax().update("mainForm:resultPanel");

        } catch (Exception e) {
            log.error("❌ Error generating insurance estimate", e);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "Error", "Failed to generate estimate: " + e.getMessage()));
        }
    }

    public void startNew() {
        log.info("Starting new insurance estimate request");
        request = new CarInsuranceRequest();
        completed = false;
        formattedResponse = null;
    }

    // Getters and Setters
    public CarInsuranceRequest getRequest() {
        return request;
    }

    public void setRequest(CarInsuranceRequest request) {
        this.request = request;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getFormattedResponse() {
        return formattedResponse;
    }

    public void setFormattedResponse(String formattedResponse) {
        this.formattedResponse = formattedResponse;
    }
}
