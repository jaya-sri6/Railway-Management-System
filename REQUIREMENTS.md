# 📋 Requirements - Railway Management System

## System Requirements

| Component | Minimum | Recommended |
|-----------|---------|-------------|
| OS | Windows 10 / Linux / macOS | Windows 11 / Latest LTS |
| RAM | 2 GB | 4 GB+ |
| Disk Space | 100 MB | 500 MB |
| Display | 1280x720 | 1920x1080 |

---

## Software Requirements

### ☕ Java (Backend) - REQUIRED

| Package | Version | Purpose |
|---------|---------|---------|
| Java JDK | 11 or higher | Backend server & compilation |

**Installation:**

**Windows:**
1. Download from: https://www.oracle.com/java/technologies/downloads/
2. Or use OpenJDK: https://adoptium.net/
3. Run installer and follow instructions
4. Add to PATH if not done automatically

**Verify Installation:**
```bash
java -version
javac -version
```

Expected output:
```
java version "11.0.x" or higher
javac 11.0.x or higher
```

---

### 🐍 Python (Frontend Server) - RECOMMENDED

| Package | Version | Purpose |
|---------|---------|---------|
| Python | 3.6 or higher | Serving frontend files |

**Installation:**

**Windows:**
1. Download from: https://www.python.org/downloads/
2. ✅ Check "Add Python to PATH" during installation
3. Run installer

**Verify Installation:**
```bash
python --version
```

Expected output:
```
Python 3.x.x
```

---

### 🌐 Web Browser - REQUIRED

| Browser | Minimum Version |
|---------|-----------------|
| Google Chrome | 90+ |
| Mozilla Firefox | 88+ |
| Microsoft Edge | 90+ |
| Safari | 14+ |

---

## Alternative Frontend Servers

If Python is not available, use one of these alternatives:

### Option 1: Node.js

| Package | Version |
|---------|---------|
| Node.js | 14+ |
| npx (included) | - |

**Installation:** https://nodejs.org/

**Run:**
```bash
npx serve frontend -l 3000
```

---

### Option 2: VS Code Live Server Extension

| Extension | Publisher |
|-----------|-----------|
| Live Server | Ritwick Dey |

**Installation:**
1. Open VS Code
2. Go to Extensions (Ctrl+Shift+X)
3. Search "Live Server"
4. Click Install

**Run:**
- Right-click `index.html` → "Open with Live Server"

---

## Java Libraries Used (Built-in - No External Dependencies)

| Library | Package | Purpose |
|---------|---------|---------|
| HTTP Server | `com.sun.net.httpserver` | REST API server |
| Collections | `java.util` | HashMap, ArrayList |
| Date/Time | `java.time` | Booking timestamps |
| I/O | `java.io` | Request/Response handling |
| NIO | `java.nio.charset` | UTF-8 encoding |

> ✅ **No external JAR files or Maven/Gradle required!**

---

## Frontend Libraries Used (CDN - No Installation)

| Library | Version | CDN |
|---------|---------|-----|
| Font Awesome | 6.4.0 | `cdnjs.cloudflare.com` |
| Google Fonts (Poppins) | - | `fonts.googleapis.com` |

> ✅ **Loaded automatically via CDN - Internet connection required**

---

## Network Requirements

| Port | Service | Protocol |
|------|---------|----------|
| 8080 | Backend API Server | HTTP |
| 3000 | Frontend Web Server | HTTP |
| 80/443 | CDN Resources | HTTPS |

**Firewall Configuration:**
- Allow inbound connections on ports 8080 and 3000
- Allow outbound HTTPS for CDN resources

---

## Directory Permissions

| Directory | Permission | Purpose |
|-----------|------------|---------|
| Project Root | Read/Write | Compilation output |
| `out/` | Write | Compiled .class files |
| `frontend/` | Read | Static file serving |

---

## Quick Verification Checklist

Run these commands to verify your setup:

```bash
# Check Java
java -version
# Expected: java version "11.0.x" or higher

# Check Java Compiler
javac -version
# Expected: javac 11.0.x or higher

# Check Python (optional)
python --version
# Expected: Python 3.x.x

# Check if ports are available
netstat -an | findstr "8080"
netstat -an | findstr "3000"
# Expected: No output (ports are free)
```

---

## Troubleshooting Requirements

### Java not found
```bash
# Windows - Add to PATH
setx PATH "%PATH%;C:\Program Files\Java\jdk-11\bin"

# Or reinstall with "Add to PATH" option
```

### Python not found
```bash
# Windows - Add to PATH
setx PATH "%PATH%;C:\Users\<username>\AppData\Local\Programs\Python\Python3x"

# Or reinstall with "Add Python to PATH" checked
```

### Port already in use
```bash
# Find process using port 8080
netstat -ano | findstr :8080

# Kill process (replace PID with actual number)
taskkill /PID <PID> /F
```

---

## Development Tools (Optional)

| Tool | Purpose | Download |
|------|---------|----------|
| VS Code | Code Editor | https://code.visualstudio.com/ |
| IntelliJ IDEA | Java IDE | https://www.jetbrains.com/idea/ |
| Postman | API Testing | https://www.postman.com/ |
| Git | Version Control | https://git-scm.com/ |

---

## Summary

### Minimum Requirements
- ✅ Java JDK 11+
- ✅ Web Browser (Chrome/Firefox/Edge)
- ✅ Internet Connection (for CDN)

### Recommended Setup
- ✅ Java JDK 17+ (LTS)
- ✅ Python 3.10+
- ✅ VS Code with Live Server
- ✅ Modern Web Browser

---

**Once all requirements are met, follow the [README.md](README.md) for setup instructions.**
