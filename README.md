# 🔐 Secure File Sharing System (Mini Cloud)

A secure Java-based file management system that allows users to upload, encrypt, store, and download files safely.  
This project simulates a simplified cloud storage system with a focus on **security principles and backend architecture**.

---

## 🚀 Project Overview

This application provides a secure environment where users can:

- Create an account and log in securely
- Upload files from their local system
- Store files in encrypted form
- Download and decrypt files
- Manage and list their stored files

The main goal of this project is to demonstrate **secure programming practices**, including encryption, hashing, and user authentication.

---

## 🔐 Key Features

### 👤 Authentication System
- User registration and login
- Password hashing using SHA-256
- Secure credential verification

### 📁 File Management
- Upload files to secure storage
- Download and restore original files
- List user-specific files

### 🔒 Security Layer
- AES encryption for file protection
- Secure decryption on access
- Protection against unauthorized access

---

## 🛠️ Technologies Used

- Java (Core)
- Object-Oriented Programming (OOP)
- File Handling (Java IO)
- Java Cryptography API
  - AES Encryption
  - SHA-256 Hashing

---

## 📂 Project Structure

```text
secure-file-system/
│
├── src/
│   ├── Main.java
│   ├── models/
│   │   └── User.java
│   ├── services/
│   │   ├── AuthService.java
│   │   └── FileService.java
│   ├── security/
│   │   ├── EncryptionUtil.java
│   │   └── HashUtil.java
│
├── storage/              # Encrypted file storage
├── README.md
