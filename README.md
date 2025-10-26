🚗 Car Insurance Estimator for Germany
A comprehensive web application built with Spring Boot, Jakarta Faces (JSF), PrimeFaces, MongoDB, and Google Gemini AI to estimate car insurance costs in Germany.

📋 Table of Contents
Features
Technologies Used
Prerequisites
Installation & Setup
Configuration
Running the Application
User Guide
API Documentation
Troubleshooting
Project Structure
✨ Features
Multi-Step Wizard Interface: Clean, intuitive 4-step wizard for data collection
AI-Powered Estimates: Uses Google Gemini AI to generate realistic insurance cost estimates
German Market Focus: Tailored for the German insurance market with SF-Klasse, Vollkasko, etc.
Data Persistence: All estimates saved to MongoDB for future reference
Markdown Rendering: Beautiful, formatted insurance estimate reports
Real-time Updates: AJAX-based updates without page refresh
Responsive Design: Works on desktop and mobile devices
Loading Indicators: Professional loading dialogs during API calls
🛠️ Technologies Used
Backend Framework: Spring Boot 3.2.0
View Technology: Jakarta Faces (JSF) with JoinFaces
UI Components: PrimeFaces 13.x (Saga theme)
Database: MongoDB
AI Integration: Google Gemini 2.0 Flash API
Markdown Parser: CommonMark
Build Tool: Maven
Java Version: 17+
📦 Prerequisites
Before you begin, ensure you have the following installed:

Java Development Kit (JDK) 17 or higher
bash
java -version
Maven 3.6+
bash
mvn -version
MongoDB 4.4+
Option 1: Local installation
Option 2: Docker
bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
Google Gemini API Key
Visit: https://makersuite.google.com/app/apikey
Create a new API key
Keep it secure
🚀 Installation & Setup
Step 1: Clone or Create the Project
Create the following directory structure:

car-insurance-estimator/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/insurance/
│       │       ├── Application.java
│       │       ├── controller/
│       │       │   └── InsuranceWizardBean.java
│       │       ├── model/
│       │       │   └── CarInsuranceRequest.java
│       │       ├── repository/
│       │       │   └── CarInsuranceRepository.java
│       │       └── service/
│       │           ├── GeminiService.java
│       │           └── InsuranceService.java
│       └── resources/
│           ├── application.properties
│           └── META-INF/
│               └── resources/
│                   └── index.xhtml
Step 2: Configure MongoDB
Ensure MongoDB is running:

bash
# Check if MongoDB is running
mongosh --eval "db.version()"

# If using Docker
docker ps | grep mongodb
Step 3: Configure Gemini API
Edit src/main/resources/application.properties:

properties
# MongoDB Configuration
spring.data.mongodb.uri=mongodb://localhost:27017/car_insurance_db

# JSF Configuration
joinfaces.primefaces.theme=saga
joinfaces.primefaces.font-awesome=true
server.port=8080

# Gemini API Configuration
gemini.api.key=YOUR_ACTUAL_API_KEY_HERE
gemini.api.url=https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash-exp:generateContent
⚠️ Important: Replace YOUR_ACTUAL_API_KEY_HERE with your real Gemini API key!

Step 4: Build the Project
bash
mvn clean install
▶️ Running the Application
Option 1: Using Maven
bash
mvn spring-boot:run
Option 2: Using JAR
bash
mvn clean package
java -jar target/car-insurance-estimator-1.0.0.jar
Access the Application
Open your browser and navigate to:

http://localhost:8080
📖 User Guide
Step-by-Step Instructions
Step 1: Car Details 🚗
Fill in your vehicle information:

Field	Example	Required
Make	Volkswagen	✅ Yes
Model	Golf	✅ Yes
Year	2020	✅ Yes
Engine Size/Power	1.5 TSI 110kW	⚪ Optional
Fuel Type	Petrol	⚪ Optional
Car Value (€)	25000	✅ Yes
Tips:

Use full manufacturer names (e.g., "Volkswagen" not "VW")
Enter realistic car values for accurate estimates
Car value should be the current market value
Step 2: Driver Details 👤
Provide your driver information:

Field	Example	Description
Age	35	Driver's current age
Gender	Male/Female/Other	For statistical purposes
License Years	15	Years since getting license
No-Claims Bonus	SF 10	German Schadenfreiheitsklasse
Primary Use	Private	How you mainly use the car
Annual Mileage	15000	Kilometers per year
No-Claims Bonus Guide:

SF 0: New driver / recent claim
SF 1-3: Few years claim-free
SF 5-10: Experienced driver
SF 15+: Long-term claim-free driver
Step 3: Location & Parking 📍
Enter your location details:

Field	Example	Note
Registration Location	Munich / 80331	City name or postal code
Parking Type	Garage/Street/Carport	Where car is usually parked
Why Location Matters:

Different regions have different Regionalklasse (regional class)
Urban areas typically have higher rates than rural areas
Garage parking usually results in lower premiums
Step 4: Insurance Preferences 🛡️
Select your insurance type and extras:

Insurance Types:

Liability Only (Haftpflicht)
Covers damage you cause to others
Legally required minimum
Cheapest option
Partial Comprehensive (Teilkasko)
Includes: theft, fire, glass damage, natural disasters
Good middle ground
Moderate cost
Full Comprehensive (Vollkasko)
Covers everything including your own car damage
Most expensive
Best protection
Optional Extras:

☑️ New Price Compensation (Neuwertentschädigung): Get new car value for first 12-24 months
☑️ Glass Coverage (Glasversicherung): Windshield and window repairs
☑️ Roadside Assistance (Schutzbriefservice): Breakdown service, towing
Step 5: Generate Estimate
Click "Generate Estimate" button
Wait 5-10 seconds while AI analyzes your data
View your detailed estimate with:
Cost range in EUR per year
Explanation of main cost factors
Recommendations to reduce costs
📊 Sample Test Data
Use these complete examples to test the application:

Example 1: Young Driver with New Car
Car Details:
- Make: Volkswagen
- Model: Golf
- Year: 2022
- Engine: 1.5 TSI 110kW
- Fuel Type: Petrol
- Car Value: €28,000

Driver Details:
- Age: 25
- Gender: Male
- License Years: 5
- No-Claims Bonus: SF 3
- Primary Use: Commute
- Annual Mileage: 20,000

Location:
- Location: Munich
- Parking: Street

Insurance:
- Type: Vollkasko
- New Price Compensation: Yes
- Glass Coverage: Yes
- Roadside Assistance: Yes

Expected Result: Higher premium (€800-1200/year)
Example 2: Experienced Driver, Older Car
Car Details:
- Make: BMW
- Model: 3er
- Year: 2015
- Engine: 2.0 Diesel 140kW
- Fuel Type: Diesel
- Car Value: €15,000

Driver Details:
- Age: 45
- Gender: Female
- License Years: 25
- No-Claims Bonus: SF 18
- Primary Use: Private
- Annual Mileage: 12,000

Location:
- Location: Hamburg
- Parking: Garage

Insurance:
- Type: Teilkasko
- New Price Compensation: No
- Glass Coverage: Yes
- Roadside Assistance: No

Expected Result: Lower premium (€400-600/year)
Example 3: Electric Vehicle
Car Details:
- Make: Tesla
- Model: Model 3
- Year: 2023
- Engine: Long Range 350kW
- Fuel Type: Electric
- Car Value: €50,000

Driver Details:
- Age: 38
- Gender: Other
- License Years: 18
- No-Claims Bonus: SF 12
- Primary Use: Business
- Annual Mileage: 30,000

Location:
- Location: Berlin
- Parking: Carport

Insurance:
- Type: Vollkasko
- New Price Compensation: Yes
- Glass Coverage: Yes
- Roadside Assistance: Yes

Expected Result: Moderate to high premium (€700-1000/year)
🔧 API Documentation
Gemini API Integration
The application uses Google's Gemini 2.0 Flash API to generate insurance estimates.

Endpoint Used:

POST https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash-exp:generateContent
Authentication:

Header: x-goog-api-key: YOUR_API_KEY
Request Format:

json
{
"contents": [{
"parts": [{
"text": "Insurance estimation prompt..."
}]
}]
}
Rate Limits:

Free tier: ~15 requests per minute
Check current limits at: https://ai.google.dev/pricing
🐛 Troubleshooting
Common Issues and Solutions
1. MongoDB Connection Error
   Error: MongoSocketOpenException: Exception opening socket
   Solution:

Verify MongoDB is running: mongosh
Check connection string in application.properties
If using Docker: docker start mongodb
2. Gemini API 404 Error
   404 Not Found from POST https://generativelanguage.googleapis.com/...
   Solution:

Verify API key is correct
Check API URL in application.properties
Ensure you're using: v1beta not v1
Model name: gemini-2.0-flash-exp
3. Values Disappearing in Form
   Input values reset after clicking Next
   Solution:

Ensure using p:inputNumber instead of regular input
Check AJAX update attributes
Clear browser cache
4. Results Not Showing
   Estimate generated but page is blank
   Solution:

Check browser console for JavaScript errors
Verify formattedResponse is not null
Check logs: Look for "INSURANCE ESTIMATE READY" message
5. Slow API Response
   Taking more than 15 seconds to get results
   Solution:

Normal behavior: 5-10 seconds is expected
Check internet connection
Verify Gemini API status: https://status.cloud.google.com/
6. Port Already in Use
   Port 8080 was already in use
   Solution:

bash
# Option 1: Kill process on port 8080
lsof -ti:8080 | xargs kill -9

# Option 2: Change port in application.properties
server.port=8081
📁 Project Structure
car-insurance-estimator/
│
├── pom.xml                          # Maven dependencies
│
├── src/main/
│   ├── java/com/insurance/
│   │   ├── Application.java         # Spring Boot main class
│   │   │
│   │   ├── controller/
│   │   │   └── InsuranceWizardBean.java  # JSF managed bean
│   │   │
│   │   ├── model/
│   │   │   └── CarInsuranceRequest.java  # Domain model
│   │   │
│   │   ├── repository/
│   │   │   └── CarInsuranceRepository.java  # MongoDB repository
│   │   │
│   │   └── service/
│   │       ├── GeminiService.java    # Gemini API client
│   │       └── InsuranceService.java # Business logic
│   │
│   └── resources/
│       ├── application.properties    # Configuration
│       └── META-INF/resources/
│           └── index.xhtml          # JSF view (UI)
│
└── target/                          # Build output (generated)
🔒 Security Best Practices
Never commit API keys to version control
Use environment variables in production
Add application.properties to .gitignore
Secure MongoDB
Enable authentication in production
Use strong passwords
Limit network access
Input Validation
Application validates all user inputs
MongoDB prevents injection attacks
PrimeFaces provides client-side validation
HTTPS in Production
Use SSL/TLS certificates
Configure Spring Boot for HTTPS
📊 Monitoring & Logging
Log Levels
The application uses SLF4J with these markers:

🚀 Starting process
✅ Success
⚠️ Warning
❌ Error
Important Log Messages
bash
# Successful estimate generation
✅ Markdown converted to HTML successfully
========== INSURANCE ESTIMATE READY ==========

# API call
🚀 Sending request to Gemini API...
✅ Received response from Gemini API

# Errors
❌ Error calling Gemini API
❌ Error generating insurance estimate
Viewing Logs
bash
# Real-time logs
tail -f logs/application.log

# Search for errors
grep "ERROR" logs/application.log

# Search for successful estimates
grep "INSURANCE ESTIMATE READY" logs/application.log
🔄 Database Schema
Collection: insurance_requests
javascript
{
"_id": ObjectId("..."),

// Car Details
"make": "Volkswagen",
"model": "Golf",
"year": 2020,
"engineSize": "1.5 TSI 110kW",
"fuelType": "Petrol",
"carValue": 25000.0,

// Driver Details
"driverAge": 35,
"gender": "Male",
"licenseYears": 15,
"noClaimsBonus": "SF 10",
"primaryUse": "Private",
"annualMileage": 15000,
"registrationLocation": "Munich",
"parkingType": "Garage",

// Insurance Preferences
"insuranceType": "Vollkasko",
"newPriceCompensation": true,
"glassCoverage": true,
"roadsideAssistance": true,

// System Fields
"createdAt": ISODate("2025-10-26T00:00:00Z"),
"geminiResponse": "Markdown text...",
"estimatedCost": null
}
Querying MongoDB
javascript
// Connect to MongoDB
mongosh

// Switch to database
use car_insurance_db

// View all estimates
db.insurance_requests.find().pretty()

// Count estimates
db.insurance_requests.countDocuments()

// Find by car make
db.insurance_requests.find({ "make": "Volkswagen" })

// Find recent estimates
db.insurance_requests.find().sort({ "createdAt": -1 }).limit(10)

// Delete old estimates (older than 30 days)
db.insurance_requests.deleteMany({
"createdAt": {
"$lt": new Date(Date.now() - 30*24*60*60*1000)
}
})
🚀 Production Deployment
Option 1: Traditional Server
Build production JAR
bash
mvn clean package -Pprod
Create systemd service (/etc/systemd/system/insurance-app.service):
ini
[Unit]
Description=Car Insurance Estimator
After=syslog.target network.target mongodb.service

[Service]
User=insurance
ExecStart=/usr/bin/java -jar /opt/insurance-app/app.jar
SuccessExitStatus=143
Environment="GEMINI_API_KEY=your_key_here"

[Install]
WantedBy=multi-user.target
Start service
bash
sudo systemctl enable insurance-app
sudo systemctl start insurance-app
Option 2: Docker
Dockerfile:

dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/car-insurance-estimator-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
docker-compose.yml:

yaml
version: '3.8'
services:
app:
build: .
ports:
- "8080:8080"
environment:
- SPRING_DATA_MONGODB_URI=mongodb://mongodb:27017/car_insurance_db
- GEMINI_API_KEY=${GEMINI_API_KEY}
depends_on:
- mongodb

mongodb:
image: mongo:latest
ports:
- "27017:27017"
volumes:
- mongodb_data:/data/db

volumes:
mongodb_data:
Run:

bash
docker-compose up -d
📝 Version History
Version 1.0.0 (Current)
✅ Multi-step wizard interface
✅ Gemini AI integration
✅ MongoDB persistence
✅ Markdown rendering
✅ German insurance market focus
✅ Real-time AJAX updates
✅ Loading indicators
✅ Comprehensive logging
Planned Features (Future)
📧 Email reports
📊 Comparison between insurers
💾 PDF export
🌐 Multi-language support
📱 Progressive Web App (PWA)
🔐 User authentication
📈 Historical price tracking
🤝 Contributing
Currently a private project. For questions or suggestions, contact the development team.

📄 License
Copyright © 2025. All rights reserved.

📞 Support
Getting Help
Check this README - Most common issues are covered
Check logs - Look for emoji markers (🚀, ✅, ❌, ⚠️)
Test with sample data - Use examples provided above
Verify configuration - Double-check application.properties
Quick Health Check
bash
# Check if application is running
curl http://localhost:8080

# Check MongoDB connection
mongosh --eval "db.version()"

# Check logs for errors
tail -n 50 logs/application.log | grep ERROR
🎓 Learning Resources
Technologies Used
Spring Boot: https://spring.io/projects/spring-boot
PrimeFaces: https://www.primefaces.org/
MongoDB: https://docs.mongodb.com/
Gemini AI: https://ai.google.dev/docs
German Insurance Terms
SF-Klasse: Schadenfreiheitsklasse (No-claims bonus class)
Haftpflicht: Liability insurance
Teilkasko: Partial comprehensive
Vollkasko: Full comprehensive
Regionalklasse: Regional class (affects premiums)
Typklasse: Vehicle type class
Built with ❤️ for the German insurance market

Last Updated: October 26, 2025

