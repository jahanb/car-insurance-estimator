package com.example.insurance.repository;
import com.example.insurance.model.CarInsuranceRequest;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarInsuranceRepository extends MongoRepository<CarInsuranceRequest, String> {
}