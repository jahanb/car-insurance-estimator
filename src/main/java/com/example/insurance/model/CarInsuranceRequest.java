package com.example.insurance.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "insurance_requests")
public class CarInsuranceRequest {
    @Id
    private String id;

    // Car Details
    private String make;
    private String model;
    private Integer year;
    private String engineSize;
    private String fuelType;
    private Double carValue;

    // Driver Details
    private Integer driverAge;
    private String gender;
    private Integer licenseYears;
    private String noClaimsBonus;
    private String primaryUse;
    private Integer annualMileage;
    private String registrationLocation;
    private String parkingType;

    // Insurance Preferences
    private String insuranceType;
    private Boolean newPriceCompensation;
    private Boolean glassCoverage;
    private Boolean roadsideAssistance;

    // System Fields
    private LocalDateTime createdAt;
    private String estimatedCost;
    private String geminiResponse;

    // Constructor
    public CarInsuranceRequest() {
        this.newPriceCompensation = false;
        this.glassCoverage = false;
        this.roadsideAssistance = false;
    }

    // ALL GETTERS AND SETTERS
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(String engineSize) {
        this.engineSize = engineSize;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public Double getCarValue() {
        return carValue;
    }

    public void setCarValue(Double carValue) {
        this.carValue = carValue;
    }

    public Integer getDriverAge() {
        return driverAge;
    }

    public void setDriverAge(Integer driverAge) {
        this.driverAge = driverAge;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getLicenseYears() {
        return licenseYears;
    }

    public void setLicenseYears(Integer licenseYears) {
        this.licenseYears = licenseYears;
    }

    public String getNoClaimsBonus() {
        return noClaimsBonus;
    }

    public void setNoClaimsBonus(String noClaimsBonus) {
        this.noClaimsBonus = noClaimsBonus;
    }

    public String getPrimaryUse() {
        return primaryUse;
    }

    public void setPrimaryUse(String primaryUse) {
        this.primaryUse = primaryUse;
    }

    public Integer getAnnualMileage() {
        return annualMileage;
    }

    public void setAnnualMileage(Integer annualMileage) {
        this.annualMileage = annualMileage;
    }

    public String getRegistrationLocation() {
        return registrationLocation;
    }

    public void setRegistrationLocation(String registrationLocation) {
        this.registrationLocation = registrationLocation;
    }

    public String getParkingType() {
        return parkingType;
    }

    public void setParkingType(String parkingType) {
        this.parkingType = parkingType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public Boolean getNewPriceCompensation() {
        return newPriceCompensation;
    }

    public void setNewPriceCompensation(Boolean newPriceCompensation) {
        this.newPriceCompensation = newPriceCompensation;
    }

    public Boolean getGlassCoverage() {
        return glassCoverage;
    }

    public void setGlassCoverage(Boolean glassCoverage) {
        this.glassCoverage = glassCoverage;
    }

    public Boolean getRoadsideAssistance() {
        return roadsideAssistance;
    }

    public void setRoadsideAssistance(Boolean roadsideAssistance) {
        this.roadsideAssistance = roadsideAssistance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(String estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public String getGeminiResponse() {
        return geminiResponse;
    }

    public void setGeminiResponse(String geminiResponse) {
        this.geminiResponse = geminiResponse;
    }
}