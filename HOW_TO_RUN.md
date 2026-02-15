# How to Run the Flight Booking System

## Method 1: Using Command Line (Windows/Mac/Linux)

### Step 1: Prerequisites
- Ensure Java JDK 8 or higher is installed
- Verify installation by running:
  ```bash
  java -version
  javac -version
  ```

### Step 2: Navigate to Source Directory
```bash
cd FlightBookingSystem/src
```

### Step 3: Compile All Java Files
```bash
# Windows
javac Main.java models\*.java services\*.java

# Mac/Linux
javac Main.java models/*.java services/*.java
```

### Step 4: Run the Application
```bash
java Main
```

---

## Method 2: Using Eclipse IDE

### Step 1: Import Project
1. Open Eclipse IDE
2. Go to `File` → `New` → `Java Project`
3. Project name: `FlightBookingSystem`
4. Click `Finish`

### Step 2: Add Source Files
1. Right-click on `src` folder
2. Select `Import` → `File System`
3. Browse to the FlightBookingSystem/src directory
4. Select all files and folders
5. Click `Finish`

### Step 3: Run the Application
1. Open `Main.java`
2. Right-click in the editor
3. Select `Run As` → `Java Application`

---

## Method 3: Using IntelliJ IDEA

### Step 1: Create New Project
1. Open IntelliJ IDEA
2. Click `File` → `New` → `Project from Existing Sources`
3. Select the `FlightBookingSystem` folder
4. Choose `Create project from existing sources`
5. Click `Next` until finished

### Step 2: Run the Application
1. Open `Main.java`
2. Click the green play button (▶️) in the gutter
3. Or press `Shift + F10`

---

## Method 4: Using VS Code

### Step 1: Install Extensions
1. Install "Extension Pack for Java" from Microsoft
2. Install "Java Code Generators"

### Step 2: Open Project
1. Open VS Code
2. Go to `File` → `Open Folder`
3. Select the `FlightBookingSystem` folder

### Step 3: Run the Application
1. Open `Main.java`
2. Click `Run` button above the main method
3. Or press `F5`

---

## Method 5: Creating JAR File

### Step 1: Compile All Files
```bash
cd FlightBookingSystem/src
javac Main.java models/*.java services/*.java
```

### Step 2: Create Manifest File
Create a file named `manifest.txt` with content:
```
Main-Class: Main
```

### Step 3: Create JAR
```bash
jar cfm FlightBookingSystem.jar manifest.txt *.class models/*.class services/*.class
```

### Step 4: Run JAR
```bash
java -jar FlightBookingSystem.jar
```

---

## Troubleshooting

### Issue 1: "javac is not recognized"
**Solution**: Add Java bin directory to PATH environment variable

**Windows**:
```
Control Panel → System → Advanced System Settings → Environment Variables
Add to PATH: C:\Program Files\Java\jdk-xx\bin
```

**Mac/Linux**:
```bash
export PATH=$PATH:/usr/lib/jvm/java-xx/bin
```

### Issue 2: "Cannot find symbol" errors
**Solution**: Ensure all files are in correct directories:
- models/*.java in models folder
- services/*.java in services folder
- Main.java in src folder

### Issue 3: Scanner input issues
**Solution**: Run in a proper terminal/console, not in IDE's embedded console

---

## System Requirements

- **Minimum**: Java JDK 8
- **Recommended**: Java JDK 11 or higher
- **Memory**: 512 MB RAM
- **Storage**: 50 MB free space

---

## Running Tests

### Test Case 1: View Flights
1. Run the application
2. Select option 1
3. Verify all 6 flights are displayed

### Test Case 2: Complete Booking
1. Select option 3
2. Choose flight "AI101"
3. Select seat "1A"
4. Enter passenger details
5. Choose payment method "credit"
6. Enter card details (16 digits)
7. Verify booking confirmation

### Test Case 3: Search Flights
1. Select option 2
2. Enter origin: "Delhi"
3. Enter destination: "Mumbai"
4. Verify flight AI101 is found

---

