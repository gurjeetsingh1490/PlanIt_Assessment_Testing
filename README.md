# PlanIt Automation Framework

This project is a **Java Selenium TestNG automation framework** designed using **Object-Oriented Design Principles**.  
The application under test: [Jupiter Toys](http://jupiter.cloud.planittesting.com).

---

## 📂 Project Structure
```
PlanItAutomation/
├── pom.xml # Maven dependencies
├── src/main/java/pages # Page Object classes (HomePage, ContactPage, CartPage)
├── src/test/java/tests # Test classes (ContactTest, CartTest, BaseTest)
├── testng.xml # TestNG suite configuration
└── README.md # Project documentation
```
**Test Case 1: Successful display mandatory fields**
1. Navigate from Home → Contact page  
2. Click **Submit** button without entering details  
3. Verify error messages are displayed  
4. Populate mandatory fields (Name, Email, Message)  
5. Verify that error messages disappear  

**Test Case 2: Successful Contact Submission**
1. Navigate from Home → Contact page  
2. Populate mandatory fields (Name, Email, Message)  
3. Click **Submit** button  
4. Verify successful submission message  
5. Run this test **5 times** to ensure 100% pass rate  

**Test Case 3: Cart Price Verification**
1. Add **2 Stuffed Frog**, **5 Fluffy Bunny**, **3 Valentine Bear** to cart  
2. Go to Cart page  
3. Verify subtotal for each product is correct  
4. Verify unit price for each product  
5. Verify **Total = sum of all subtotals**  


## 🏃 Running Tests Locally

### Prerequisites
- Install **Java 17+**
- Install **Maven 3.9+**
- Install **Google Chrome**
- Install **Git**

### Commands
- Run **all tests**:
  ```bash
  mvn clean test
