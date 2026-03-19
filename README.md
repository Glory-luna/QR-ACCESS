

# Smart Office Entry System Using QR Code in Java

## Description

This project is a **Smart Office Entry System** developed in **Java** that automates office access using **QR code authentication**. The system demonstrates how a secure office entry can work through software simulation, combining **QR code generation**, **real-time scanning**, and **3D virtual office animations**.

> **Note:** The current implementation is entirely **software-based**. The 3D office animation simulates glass doors opening. In a real-world setup, hardware such as **Arduino-controlled doors** or other IoT devices could be integrated, but this project focuses on the **software concept and simulation**.

---

## Features

* **Employee Management:** Tracks employees and authorized personnel. Currently supports 4 employees (scalable).
* **QR Code Generation & Storage:** Generates and saves unique QR codes for employees.
* **Real-Time QR Code Scanning:** Uses the laptop camera to scan QR codes from mobile devices.
* **Secure Entry Validation:**

  * Matching QR → Displays **“Entry Allowed”** and plays 3D animation with a welcome message.
  * Non-matching QR → Displays **“Entry Not Allowed – Contact Manager”**.
* **Virtual Office Experience:** 3D animation simulates office glass doors opening for enhanced user interaction.

---

## Technologies Used

* **Java** (Core Java, JavaFX for GUI & 3D animations)
* **ZXing Library** for QR code generation and scanning
* **Camera Integration** for real-time QR scanning
* **File/Database Storage** for storing employee QR codes

---

## Learning Outcomes

* Built real-time QR code scanning and validation systems.
* Integrated software-based 3D animations with functional Java applications.
* Understood secure access management and event-driven programming concepts.
* Demonstrated a **software prototype** that could be extended to hardware in real-world setups.

