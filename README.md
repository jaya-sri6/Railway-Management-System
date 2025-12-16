# 🚆 Railway Management System

A full-stack Railway Management System built with **Java Backend** and **HTML/CSS/JavaScript Frontend**.

## 📋 Table of Contents

- [Features](#features)
- [Architecture](#architecture)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Screenshots](#screenshots)
- [Technologies Used](#technologies-used)

---

## ✨ Features

### Train Management
- Add, update, and delete trains
- View all available trains
- Track seat availability

### Passenger Management
- Register new passengers
- Update passenger information
- Delete passenger records

### Booking System
- Book tickets for available trains
- Cancel existing bookings
- View booking history and details
- Real-time fare calculation

### Search Functionality
- Search trains by source and destination
- Quick booking from search results

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────────────┐
│                           FRONTEND (Browser)                            │
│  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐               │
│  │  index.html   │  │  styles.css   │  │    app.js     │               │
│  │  (Structure)  │  │  (Styling)    │  │  (API Calls)  │               │
│  └───────────────┘  └───────────────┘  └───────────────┘               │
└─────────────────────────────────────────────────────────────────────────┘
                                    │
                                    │ HTTP Requests (REST API)
                                    │ Port: 8080
                                    ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                        BACKEND (Java HTTP Server)                       │
│  ┌─────────────────────────────────────────────────────────────────┐   │
│  │                      api/RailwayServer.java                      │   │
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌───────────┐  │   │
│  │  │TrainHandler │ │PassengerHdlr│ │BookingHdlr  │ │SearchHdlr │  │   │
│  │  └─────────────┘ └─────────────┘ └─────────────┘ └───────────┘  │   │
│  └─────────────────────────────────────────────────────────────────┘   │
│                                    │                                    │
│                                    ▼                                    │
│  ┌─────────────────────────────────────────────────────────────────┐   │
│  │                      SERVICES LAYER                              │   │
│  │  ┌─────────────────┐ ┌──────────────────┐ ┌──────────────────┐  │   │
│  │  │  TrainService   │ │ PassengerService │ │  BookingService  │  │   │
│  │  │  (Train CRUD)   │ │ (Passenger CRUD) │ │ (Booking Logic)  │  │   │
│  │  └─────────────────┘ └──────────────────┘ └──────────────────┘  │   │
│  └─────────────────────────────────────────────────────────────────┘   │
│                                    │                                    │
│                                    ▼                                    │
│  ┌─────────────────────────────────────────────────────────────────┐   │
│  │                        MODELS LAYER                              │   │
│  │  ┌─────────────────┐ ┌──────────────────┐ ┌──────────────────┐  │   │
│  │  │   Train.java    │ │  Passenger.java  │ │   Booking.java   │  │   │
│  │  │   (Entity)      │ │    (Entity)      │ │    (Entity)      │  │   │
│  │  └─────────────────┘ └──────────────────┘ └──────────────────┘  │   │
│  └─────────────────────────────────────────────────────────────────┘   │
│                                    │                                    │
│                                    ▼                                    │
│  ┌─────────────────────────────────────────────────────────────────┐   │
│  │                     DATA STORAGE (In-Memory)                     │   │
│  │                  HashMap<String, Object> Collections             │   │
│  └─────────────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────────────┘
```

### Data Flow Diagram

```
┌──────────┐      ┌──────────┐      ┌──────────┐      ┌──────────┐
│  User    │ ──── │ Frontend │ ──── │   API    │ ──── │ Services │
│ (Browser)│ HTTP │ (JS/HTML)│ REST │ (Server) │ Java │ (Logic)  │
└──────────┘      └──────────┘      └──────────┘      └──────────┘
                                                            │
                                                            ▼
                                                      ┌──────────┐
                                                      │  Models  │
                                                      │ (Data)   │
                                                      └──────────┘
```

---

## 📁 Project Structure

```
Railway Management System/
│
├── 📂 models/                    # Data Models (Entities)
│   ├── Train.java               # Train entity with properties
│   ├── Passenger.java           # Passenger entity with properties
│   └── Booking.java             # Booking entity with properties
│
├── 📂 services/                  # Business Logic Layer
│   ├── TrainService.java        # Train CRUD operations
│   ├── PassengerService.java    # Passenger CRUD operations
│   └── BookingService.java      # Booking operations & validation
│
├── 📂 api/                       # REST API Layer
│   └── RailwayServer.java       # HTTP Server & API Handlers
│
├── 📂 frontend/                  # Web Frontend
│   ├── index.html               # Main HTML (Single Page App)
│   ├── styles.css               # CSS Styling (Dark Theme)
│   └── app.js                   # JavaScript (API Integration)
│
├── 📂 gui/                       # Desktop GUI (Optional)
│   ├── RailwayGUI.java          # Main Swing Window
│   ├── TrainPanel.java          # Train Management Panel
│   ├── PassengerPanel.java      # Passenger Management Panel
│   ├── BookingPanel.java        # Booking Management Panel
│   └── SearchPanel.java         # Search Panel
│
├── 📂 out/                       # Compiled Classes (Generated)
│
├── RailwayManagementSystem.java # Console Application (Optional)
│
└── README.md                    # This File
```

---

## 📋 Prerequisites

Before running the application, ensure you have:

| Requirement | Version | Check Command |
|-------------|---------|---------------|
| Java JDK    | 11+     | `java -version` |
| Python      | 3.x     | `python --version` |
| Web Browser | Modern  | Chrome/Firefox/Edge |

---

## 🚀 Installation & Setup

### Step 1: Clone/Download the Project

```bash
cd "c:/Users/Lenovo/Downloads/Railway management System"
```

### Step 2: Compile the Backend

```bash
# Compile all Java files
javac -d out models/*.java services/*.java api/*.java
```

If successful, you'll see compiled `.class` files in the `out/` directory.

---

## ▶️ Running the Application

### 🔷 Step 1: Start the Backend Server

Open a terminal and run:

```bash
cd "c:/Users/Lenovo/Downloads/Railway management System"
java -cp out api.RailwayServer
```

You should see:
```
Railway Server started at http://localhost:8080
```

> ⚠️ **Keep this terminal open!** The server must be running for the frontend to work.

---

### 🔷 Step 2: Start the Frontend

Open a **new terminal** and run:

**Option A: Using Python (Recommended)**
```bash
cd "c:/Users/Lenovo/Downloads/Railway management System/frontend"
python -m http.server 3000 --bind 127.0.0.1
```

**Option B: Using Node.js**
```bash
npx serve "c:/Users/Lenovo/Downloads/Railway management System/frontend" -l 3000
```

**Option C: VS Code Live Server**
1. Install "Live Server" extension
2. Right-click `frontend/index.html` → "Open with Live Server"

---

### 🔷 Step 3: Open in Browser

Navigate to:
```
http://localhost:3000
```

Or if using VS Code Live Server:
```
http://127.0.0.1:5500
```

---

## 🖥️ Running the Desktop GUI (Alternative)

If you prefer a desktop application instead of web, use the Java Swing GUI:

### Step 1: Compile GUI Files

```bash
cd "c:/Users/Lenovo/Downloads/Railway management System"
javac -d out models/*.java services/*.java gui/*.java
```

### Step 2: Run the GUI Application

```bash
java -cp out gui.RailwayGUI
```

> **Note:** The GUI runs standalone - no backend server needed. Data is stored in memory.

### GUI Features
- Tabbed interface (Trains, Passengers, Bookings, Search)
- Forms for adding/editing records
- Tables with data display
- Colored action buttons

---

## 📡 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

#### Trains API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/trains` | Get all trains |
| GET | `/api/trains/{id}` | Get train by ID |
| POST | `/api/trains` | Add new train |
| PUT | `/api/trains/{id}` | Update train |
| DELETE | `/api/trains/{id}` | Delete train |

#### Passengers API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/passengers` | Get all passengers |
| GET | `/api/passengers/{id}` | Get passenger by ID |
| POST | `/api/passengers` | Register passenger |
| PUT | `/api/passengers/{id}` | Update passenger |
| DELETE | `/api/passengers/{id}` | Delete passenger |

#### Bookings API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/bookings` | Get all bookings |
| GET | `/api/bookings/{id}` | Get booking by ID |
| POST | `/api/bookings` | Create booking |
| DELETE | `/api/bookings/{id}` | Cancel booking |

#### Search API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/search?source={src}&destination={dest}` | Search trains |

### Sample API Requests

**Create a Train:**
```json
POST /api/trains
{
    "trainName": "Express 101",
    "source": "Delhi",
    "destination": "Mumbai",
    "departureTime": "08:00",
    "arrivalTime": "16:00",
    "totalSeats": 100,
    "farePerSeat": 1500.00
}
```

**Register a Passenger:**
```json
POST /api/passengers
{
    "name": "John Doe",
    "age": 30,
    "phone": "9876543210",
    "email": "john@example.com"
}
```

**Create a Booking:**
```json
POST /api/bookings
{
    "passengerId": "P001",
    "trainId": "T001",
    "numSeats": 2
}
```

---

## 🖼️ Screenshots

### Home Page
- Welcome banner with quick action buttons
- Feature cards for navigation

### Train Management
- Table view of all trains
- Add/Edit/Delete functionality

### Booking System
- Dropdown selection for passengers and trains
- Real-time fare calculation
- Booking confirmation

### Search
- Search by source and destination
- Quick book from results

---

## 🛠️ Technologies Used

### Backend
- **Java 11+** - Core programming language
- **Java HTTP Server** - Built-in HTTP server (`com.sun.net.httpserver`)
- **Collections Framework** - HashMap, ArrayList for data storage

### Frontend
- **HTML5** - Structure
- **CSS3** - Styling (Dark theme, Responsive design)
- **JavaScript (ES6+)** - API integration, DOM manipulation
- **Font Awesome** - Icons
- **Google Fonts (Poppins)** - Typography

### Design Patterns
- **MVC Pattern** - Models, Services, API separation
- **RESTful API** - Standard HTTP methods
- **Single Page Application** - Frontend navigation

---

## 📝 Usage Guide

### Adding a Train
1. Go to **Trains** tab
2. Click **Add Train** button
3. Fill in train details
4. Click **Save Train**

### Registering a Passenger
1. Go to **Passengers** tab
2. Click **Register Passenger**
3. Fill in passenger details
4. Click **Save**

### Booking a Ticket
1. Go to **Bookings** tab
2. Click **New Booking**
3. Select passenger and train
4. Enter number of seats
5. Click **Confirm Booking**

### Searching Trains
1. Go to **Search** tab
2. Enter source and destination
3. Click **Search**
4. Click **Book** on desired train

---

## ⚠️ Troubleshooting

### Backend won't start
```bash
# Check if port 8080 is in use
netstat -an | findstr 8080

# Use a different port if needed (modify RailwayServer.java)
```

### Frontend shows connection error
1. Ensure backend is running on port 8080
2. Check browser console for CORS errors
3. Verify API URL in `app.js` is correct

### Dropdown options not visible
- Refresh the page after CSS updates
- Clear browser cache (Ctrl + Shift + R)

---

## 📄 License

This project is for educational purposes.

---

## 👨‍💻 Author

Railway Management System - Full Stack Java Web Application

---

**Happy Coding! 🚀**
