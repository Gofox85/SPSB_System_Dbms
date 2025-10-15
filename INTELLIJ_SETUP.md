# How to Run in IntelliJ IDEA

## Prerequisites Setup

### 1. Install Required Software
- **Java 11 or higher** (JDK)
- **IntelliJ IDEA** (Community or Ultimate)
- **MySQL Server** (8.0 or higher)
- **JavaFX SDK** (17.0.2 or compatible)

### 2. Download JavaFX SDK
1. Go to [OpenJFX Downloads](https://openjfx.io/openjfx-docs/)
2. Download JavaFX 17.0.2 SDK for your operating system
3. Extract it to a folder (e.g., `C:\javafx-sdk-17.0.2` or `~/javafx-sdk-17.0.2`)

## IntelliJ IDEA Setup

### Step 1: Open Project in IntelliJ
1. Open IntelliJ IDEA
2. Click **File** → **Open**
3. Navigate to your project folder and select it
4. Choose **"Open as Maven Project"** when prompted

### Step 2: Configure Project SDK
1. Go to **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. Under **Project Settings** → **Project**
3. Set **Project SDK** to Java 11 or higher
4. Click **Apply** and **OK**

### Step 3: Configure JavaFX
1. Go to **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. Under **Project Settings** → **Libraries**
3. Click **+** → **Java**
4. Navigate to your JavaFX SDK folder and select the `lib` folder
5. Click **Apply** and **OK**

### Step 4: Set Up Database
1. **Start MySQL Server**
2. **Create Database:**
   ```sql
   mysql -u root -p
   source database_schema.sql
   ```
3. **Update Database Connection:**
   - Open `src/main/java/com/parking/database/DatabaseConnection.java`
   - Change `PASSWORD` to your MySQL root password

### Step 5: Configure Run Configuration
1. Go to **Run** → **Edit Configurations**
2. Click **+** → **Application**
3. Set the following:
   - **Name:** `ParkingBookingApp`
   - **Main class:** `com.parking.ui.ParkingBookingApp`
   - **Module:** `smart-parking-system`
   - **VM options:** `--module-path "path/to/javafx/lib" --add-modules javafx.controls,javafx.fxml`
   - **Program arguments:** (leave empty)

### Step 6: Run the Application
1. Click the **Run** button (green triangle) next to the configuration
2. Or press **Shift+F10**
3. The application should start with the login screen

## Alternative: Using Maven

### Option 1: Maven Run
1. Open **Maven** tool window (View → Tool Windows → Maven)
2. Expand **smart-parking-system** → **Plugins** → **javafx**
3. Double-click **javafx:run**

### Option 2: Command Line
```bash
# In the project root directory
mvn clean compile
mvn javafx:run
```

## Troubleshooting

### Common Issues:

1. **"JavaFX runtime components are missing"**
   - Solution: Add JavaFX to module path in run configuration

2. **"Class not found" errors**
   - Solution: Rebuild project (Build → Rebuild Project)

3. **Database connection failed**
   - Solution: Check MySQL is running and credentials are correct

4. **Maven dependencies not downloading**
   - Solution: Refresh Maven project (Maven tool window → Refresh)

### Quick Fix Commands:
```bash
# Clean and rebuild
mvn clean compile

# Download dependencies
mvn dependency:resolve

# Run with Maven
mvn javafx:run
```

## Project Structure in IntelliJ
```
smart-parking-system/
├── src/main/java/com/parking/
│   ├── model/           # Data models
│   ├── database/        # Database connection
│   ├── service/         # Business logic
│   └── ui/             # JavaFX GUI
├── database_schema.sql  # Database setup
├── pom.xml             # Maven configuration
└── README.md           # Documentation
```

## Features to Test:
1. **User Registration/Login**
2. **View Available Slots**
3. **Book a Parking Slot**
4. **View My Bookings**
5. **Cancel Active Bookings**

The application will open with a login screen where you can register a new user or login with existing credentials.
