# AI-Powered Fitness Ecosystem

An **AI-driven microservices backend platform** that tracks user fitness activities and generates **personalized workout recommendations, performance insights, and safety tips using AI.**

Built backend architecture including Microservice, AI Integration, and Secure API Gateway.

# System Architecture
![Architecture](images/SystemArchitecture.png)

The platform consists of independent services:

**User Service**
Manages user accounts, authentication, and roles.

**Activity Service**
Tracks workouts such as running, walking, cycling, etc.

**AI Service**
Analyzes activities using **Google Gemini AI** and generates insights.

Supporting infrastructure:
- **API Gateway**
- **Eureka Service Discovery**
- **Config Server**
- **Kafka Event Streaming**
- **Keycloak Security**

# Secure Authentication

The system uses Keycloak for modern authentication.
Features:
- **OAuth2 / OpenID Connect**
- **JWT-based authentication**
- **Role-based access control**

# Application Preview

**Activity Dashboard:**
![Activity](images/ActivityServicePage.png)


**AI Insights:**
![AI Recommendations](images/AIRecommendations.png)


**Login Page:**
![Login](images/LoginPage.png)
