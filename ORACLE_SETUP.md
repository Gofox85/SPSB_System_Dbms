# Oracle Database Setup for Smart Parking System

## Prerequisites

### 1. Install Oracle Database
- **Oracle Database 11g/12c/18c/19c/21c** (any version)
- **Oracle Express Edition (XE)** - Free version recommended for development
- Download from [Oracle Downloads](https://www.oracle.com/database/technologies/xe-downloads.html)

### 2. Install Oracle JDBC Driver
The Maven configuration will automatically download the Oracle JDBC driver, but you can also:
- Download `ojdbc8.jar` or `ojdbc11.jar` from Oracle website
- Add it to your project's `lib` folder

## Database Setup Steps

### Step 1: Connect to Oracle as SYSDBA
```sql
sqlplus sys/password@localhost:1521/XE as sysdba
```

### Step 2: Run the Oracle Schema Script
```sql
-- Run the oracle_database_schema.sql file
@oracle_database_schema.sql
```

Or manually execute the commands from `oracle_database_schema.sql`

### Step 3: Verify Setup
```sql
-- Connect as the new user
CONNECT PARKING_USER/password123;

-- Check tables
SELECT table_name FROM user_tables;

-- Check sample data
SELECT * FROM parking_slots;
SELECT * FROM users;
```

## Configuration

### Update Database Connection
Edit `src/main/java/com/parking/database/DatabaseConnection.java`:

```java
// For Oracle XE (most common)
private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";

// For Oracle Standard Edition
private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";

// For Oracle XE PDB (Pluggable Database)
private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";

// Update credentials
private static final String USERNAME = "PARKING_USER";
private static final String PASSWORD = "password123";
```

## Common Oracle Connection URLs

| Database Type | URL Format |
|---------------|------------|
| Oracle XE | `jdbc:oracle:thin:@localhost:1521:XE` |
| Oracle Standard | `jdbc:oracle:thin:@localhost:1521:ORCL` |
| Oracle XE PDB | `jdbc:oracle:thin:@//localhost:1521/XEPDB1` |
| Oracle Cloud | `jdbc:oracle:thin:@//hostname:port/service_name` |

## Troubleshooting

### Common Issues:

1. **"ORA-12505: TNS:listener does not currently know of SID"**
   - Solution: Check if Oracle service is running
   - Use correct SID in connection URL

2. **"ORA-01017: invalid username/password"**
   - Solution: Verify username and password
   - Check if user exists and has proper privileges

3. **"ClassNotFoundException: oracle.jdbc.driver.OracleDriver"**
   - Solution: Add Oracle JDBC driver to classpath
   - Maven should handle this automatically

4. **"ORA-00942: table or view does not exist"**
   - Solution: Run the schema creation script
   - Check if you're connected to the correct user

### Oracle Service Management:

**Windows:**
```cmd
# Start Oracle service
net start OracleServiceXE

# Stop Oracle service
net stop OracleServiceXE
```

**Linux/Mac:**
```bash
# Start Oracle
sudo systemctl start oracle-xe

# Stop Oracle
sudo systemctl stop oracle-xe
```

## Testing Connection

### Test Database Connection:
```java
// Add this to your main method for testing
try {
    Connection conn = DatabaseConnection.getConnection();
    if (conn != null) {
        System.out.println("Oracle connection successful!");
        conn.close();
    }
} catch (Exception e) {
    System.err.println("Connection failed: " + e.getMessage());
}
```

## Oracle-Specific Features Used

1. **Sequences** - For auto-incrementing IDs
2. **Triggers** - To automatically populate IDs
3. **CHECK Constraints** - For data validation
4. **TIMESTAMP** - For date/time fields
5. **NUMBER** - For numeric fields with precision

## Running the Application

1. **Start Oracle Database**
2. **Update connection details** in `DatabaseConnection.java`
3. **Run the application** in IntelliJ or via Maven:
   ```bash
   mvn clean compile
   mvn javafx:run
   ```

The application will work exactly the same as with MySQL, but now using Oracle Database as the backend!
