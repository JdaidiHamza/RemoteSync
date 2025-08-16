# RemoteSync 💻

RemoteSync is a comprehensive **employee presence management platform** that enables organizations to easily track who is working **remotely** and who is **on-site** in real time.  
With a **modern UI**, **secure authentication**, and **role-based access control**, RemoteSync ensures a seamless experience for both administrators and employees.

---

## Features ✨

- **Real-time Presence Tracking** — Instantly see the current working status of employees (remote or on-site) using **WebSockets** for live updates.  
- **Employee Management** — Admins can add, edit, or remove employee profiles and update their presence status.  
- **Secure Authentication** — Implements **JWT (JSON Web Tokens)** for secure, stateless user authentication.  
- **Role-Based Access Control** — Differentiate permissions between admins and regular users to maintain system security and integrity.  
- **Responsive UI** — Built with **Angular**, **PrimeNG**, and **Tailwind CSS** for a smooth experience on any device.  
- **Performance Optimization** — Uses **lazy loading** in the frontend to improve performance and reduce initial load time.  

---

## Tech Stack 🛠️

### Backend
- **Spring Boot** — RESTful API development with Java.  
- **Domain-Driven Design (DDD)** — Backend organized into four layers:  
  - **Adapter** — Presentation/UI for REST controllers and request handling.  
  - **Application** — Orchestrates use cases.  
  - **Domain** — Core business entities and repository interfaces.  
  - **Infrastructure** — Persistence and external integrations.  
- **MySQL** — Relational database for structured data storage.  
- **JWT** — Secure, stateless authentication.  
- **WebSockets** — Real-time communication.  
- **Docker** — Containerization for consistent environment setup.  

### Frontend
- **Angular** — SPA framework for dynamic UI.  
- **PrimeNG** — Rich UI components.  
- **Tailwind CSS** — Utility-first styling.  
- **Lazy Loading** — Loads modules on demand for better performance.  

---

## Architecture Overview 🏗️

RemoteSync follows a **client-server architecture**:

- **Frontend (Angular SPA)** communicates with the backend via **REST API** and **WebSockets**.  
- **Backend (Spring Boot, DDD)** handles business logic, authentication, and database interactions.  
- **MySQL** stores employee profiles, authentication credentials, and presence history.  
- **Docker Compose** orchestrates all services in isolated containers.  

---

### 1. System Architecture Overview
![System Architecture Diagram](conception/architecture.png)

---

### 2. Class Diagram
![Class Diagram](conception/class_diagram.PNG)

---

## Getting Started 🚀

### Prerequisites
- **Docker**  
- **Docker Compose**  

---

### Installation

1.  **Clone the repository:**
```bash
git clone https://github.com/JdaidiHamza/RemoteSync.git
cd RemoteSync
```
2. **Configure the backend:**
```bash
cd api
docker-compose up -d
```
3. **Configure the frontend:**
```bash
cd app
npm install
ng serve
```

=> **Backend API:** http://localhost:8080

=> **Frontend UI:** http://localhost:4200

## Example Login Credentials 🔑

For testing and demo purposes, you can use the following credentials:

### Manager UI

  -Username: manager

  -Password: manager123

### Employee UI

  -Username: employee

  -Password: employee123

## Contributing 🤝

1.  **Fork this repository**

2.  **Create a feature branch**

3.  **Commit changes**

4.  **Push to your branch**

5.  **Open a Pull Request**
