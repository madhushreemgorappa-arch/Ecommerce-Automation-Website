# Ecommerce Automation Website

A test automation framework for an e-commerce web application, built using Java, Selenium WebDriver, and TestNG, with Maven for project and dependency management.

## Overview

This project automates testing of core e-commerce workflows including:
- User login and authentication
- Product browsing and listing
- Shopping cart functionality
- Contact page interactions

## Tech Stack

- Java – core programming language
- Selenium WebDriver – browser automation
- TestNG – test framework, execution, and reporting
- Maven – build and dependency management
- HTML / CSS / JavaScript – front-end of the e-commerce site under test

## Project Structure

EcommerceAutomationWebsite/
├── src/
│   ├── main/           # Website source files (HTML, CSS, JS)
│   └── test/           # Test scripts (e.g. LoginTest.java)
├── pom.xml             # Maven build configuration
├── .gitignore          # Ignored files (target/, test-output/)
└── README.md

## Prerequisites

Before running the tests, make sure you have:
- Java JDK (8 or above) installed
- Maven installed
- A supported browser (e.g. Chrome) with a matching WebDriver

## Getting Started

1. Clone the repository

git clone https://github.com/madhushreemgorappa-arch/Ecommerce-Automation-Website.git

2. Navigate into the project folder

cd Ecommerce-Automation-Website

3. Run the tests

mvn clean test

Test reports will be generated in the test-output folder (excluded from version control via .gitignore).

## Test Reports

TestNG generates HTML and XML reports automatically after each run, located in test-output/.

## Author

Madhushree M G

## License

This project is for learning and demonstration purposes.
