# 🧪 QA Testing Portfolio — Aldiyan Muhammad Tanjung

> End-to-end QA portfolio covering manual testing, API testing, and Selenium test automation — built to demonstrate real-world quality assurance practices.

[![Selenium CI](https://github.com/aldiyantanjung/qa-ecommerce-testing-portfolio/actions/workflows/selenium.yml/badge.svg)](https://github.com/aldiyantanjung/qa-ecommerce-testing-portfolio/actions/workflows/selenium.yml)
![4 tests](https://img.shields.io/badge/tests-4%20passed-brightgreen)

---

## 👋 About Me

I'm a QA professional with 6+ years in IT: 3 years as a full-stack developer and 3+ years in quality assurance. My focus is **manual testing**, **API testing**, and **test automation** for web applications. I hold a Master's degree in Information Technology from Universitas Indonesia, with a thesis focused on ISO 27001:2022 ISMS maturity auditing.

I'm passionate about building reliable, maintainable test suites that actually catch bugs — not just pass pipelines.

📍 Based in Jakarta, Indonesia | Willing to relocate
📧 Open to opportunities in MY, NZ, AU, SG & beyond
🔗 [LinkedIn](https://www.linkedin.com/in/aldiyanmt)

---

## 📁 Repository Structure

```
qa-ecommerce-testing-portfolio/
├── manual-testing/           # Test plan, test cases, and bug reports
├── api-testing/              # Postman collection and API test documentation
└── qa-automation-selenium/   # Selenium + TestNG automation framework (Java)
```

---

## ✅ Test Coverage Summary

### 🖊️ Manual Testing
- E-commerce scenario-based test cases (positive & negative)
- Bug report documentation with severity & priority classification
- Covers: user registration, login, product browsing, cart, checkout

### 🔌 API Testing
- REST API validation using Postman against DummyJSON
- Scenarios: GET user, POST create user, login (positive & negative)
- Includes assertions on status codes, response body, and response time

### 🤖 Test Automation (Selenium)
- Automated UI testing using **Selenium WebDriver 4.21** + **TestNG**
- Implements **Page Object Model (POM)** design pattern
- Covers SauceDemo login, validation, sorting, cart, and checkout flows
- Current suite: **4 tests** (valid login, invalid login, sort A-Z, add to cart and checkout) — all passing
- Uses **Explicit Wait** for stable, flake-resistant tests
- CI: GitHub Actions workflow `.github/workflows/selenium.yml`
- Related Playwright suites: `saucedemo-ui-tests` (19 tests, 18 passed/1 xfail) and `saucedemo-ui-tests-v2` (clean suite, 18 passed/1 xfail); API: `api-test-automation-playwright` (14 passed)

---

## 🛠️ Tech Stack & Tools

| Category | Tools |
|---|---|
| Language | Java |
| Automation Framework | Selenium WebDriver 4.21, TestNG 7.10 |
| Design Pattern | Page Object Model (POM) |
| Build Tool | Maven |
| API Testing | Postman |
| IDE | IntelliJ IDEA |
| Version Control | Git, GitHub |
| Manual Testing | Excel / Google Sheets |
| Standards | ISO 27001:2022 |

---

## 🚀 How to Run the Automation Tests

### Prerequisites
- Java JDK 11+ installed
- Maven installed
- Google Chrome (latest)

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/aldiyantanjung/qa-ecommerce-testing-portfolio.git
cd qa-ecommerce-testing-portfolio/qa-automation-selenium
```

**2. Install dependencies**
```bash
mvn clean install -DskipTests
```

**3. Run all tests**
```bash
mvn test
```

**4. Run a specific test class**
```bash
mvn test -Dtest=LoginTest
```

### Expected Output
```
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
```

> ⚠️ Note: You may see a CDP version warning (`Unable to find CDP implementation matching 146`) — this is a known compatibility notice between Selenium 4.21 and newer Chrome builds. It does **not** affect test execution.

---

## 🗺️ Roadmap

- [x] Manual test plan, test cases, and bug reports
- [x] Postman API collection with positive/negative scenarios (DummyJSON)
- [x] Selenium + TestNG Page Object Model suite on SauceDemo (4 tests)
- [x] GitHub Actions CI for the Selenium suite
- [x] Separate Playwright UI suites (`saucedemo-ui-tests`, `saucedemo-ui-tests-v2`) and Playwright API suite (`api-test-automation-playwright`)
- [ ] Expand Selenium coverage (product detail, checkout validation edge cases)
- [ ] Add Newman CLI for Postman collection runs
- [ ] Add HTML/Extent reports for Selenium
- [ ] Add cross-browser testing (Firefox, Edge)

---

## 🔗 Related repositories

- [saucedemo-ui-tests](https://github.com/aldiyantanjung/saucedemo-ui-tests) — 19-test Playwright suite with demo video and CI
- [saucedemo-ui-tests-v2](https://github.com/aldiyantanjung/saucedemo-ui-tests-v2) — clean suite with components/utils, demo mode, and CI
- [api-test-automation-playwright](https://github.com/aldiyantanjung/api-test-automation-playwright) — 14-test Playwright API suite

---

## 📄 License

This project is open for reference and learning purposes.

---

*Built with ☕ and a genuine love for breaking things (responsibly).*
