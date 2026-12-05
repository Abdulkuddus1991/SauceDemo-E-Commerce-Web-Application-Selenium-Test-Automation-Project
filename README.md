# SauceDemo E-Commerce Web Application Selenium Test Automation Project

## 📋 Project Overview

This end-to-end regression automation project validates the core business flows of the SauceDemo e-commerce demo website. The suite includes 20 automated test cases covering user login, product sorting, product search, add-to-cart, checkout and order completion, with CI/CD configured through GitHub Actions.

## 🔗 Test Environment
- **Base URL:** [https://www.saucedemo.com](https://www.saucedemo.com)
- **Test Credentials:**
  - Usernames: `standard_user` | `locked_out_user` | `problem_user` | `performance_glitch_user` | `error_user` | `visual_user`
  - Password (all users): `secret_sauce`

## 🛠️ Technologies Used
- **Language:** Java
- **Automation:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build Tool:** Gradle
- **CI/CD:** [GitHub Actions](https://github.com/features/actions)
- **Reporting:** Extent Report
- **Features:** Automatic failure screenshot capture

## ✅ Test Scope
1. User Login
2. Product Sorting
3. Product Search
4. Add Product to Cart
5. Checkout Process
6. Order Completion

## 🔄 Test Workflow
1. Launch browser
2. Navigate to SauceDemo website
3. Execute the complete regression suite of **20 test cases**
4. Automatically capture screenshots for failed test cases
5. Generate Extent HTML test report
6. GitHub Actions automatically runs the test suite on every new code push

## Test Report image
<img width="847" height="333" alt="Screenshot 2026-12-05 111336" src="https://github.com/user-attachments/assets/34ce9f2c-33e7-421f-a925-7fe963d2bb80" />
<img width="847" height="333" alt="Screenshot 2026-12-05 111522" src="https://github.com/user-attachments/assets/d0f94e6d-0be6-4e3b-86b1-f8f58f4779c6" />

## GitHub Action Test Report image
<img width="847" height="333" alt="Screenshot 2026-12-05 130337" src="https://github.com/user-attachments/assets/8f5b2a78-8686-4dd2-95cb-7bb0048cce5e" />

## 🎬 Test Video Link
[Google Drive — Test Video Folder](https://drive.google.com/drive/folders/1KV_Ay2mobip1dETmZ2VoP-05galETDX5?usp=drive_link)

## 💻 Local Execution Steps

### 1. Clone the repository
```bash
git clone (https://github.com/Abdulkuddus1991/SauceDemo-E-Commerce-Web-Application-Selenium-Test-Automation-Project).git
cd SauceDemo-E-Commerce-Selenium-Automation

