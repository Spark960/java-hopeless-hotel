# Hotel Management System - Development Guide

## Table of Contents
1. [System Architecture](#system-architecture)
2. [Java Programming Concepts by Week](#java-programming-concepts-by-week)
3. [Complete System Flow](#complete-system-flow)
4. [File Structure and Concepts](#file-structure-and-concepts)
5. [Key Features Implementation](#key-features-implementation)
6. [Data Flow Diagram](#data-flow-diagram)
7. [Testing Guide](#testing-guide)

---

## System Architecture

The Hotel Management System follows **MVC (Model-View-Controller)** pattern:

```
Model Layer (com.hotel.model)
    - Room, Customer, Booking, Person, RoomType
    
Controller Layer (com.hotel.controller)
    - HotelController (Central coordination)
    
Service Layer (com.hotel.service)
    - HotelDataService (Business logic & data management)
    
View Layer (com.hotel.view)
    - RoomManagementView, CustomerManagementView, BookingManagementView
    - BillingManagementView, ReportsView
    
Utility Layer (com.hotel.util)
    - BackgroundTaskManager, FileIOManager, Identifiable
```

---

## Java Programming Concepts by Week

### Week 1: Object-Oriented Programming
**Location**: `com.hotel.model` package

**Concepts Implemented**:
- **Classes and Objects**: `Room`, `Customer`, `Booking`, `Person`
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: `Person` (abstract) -> `Customer` relationship
- **Polymorphism**: Abstract method `getRole()` overridden in Customer
- **Constructors**: Parameterized constructors with `this` keyword
- **Abstraction**: Abstract `Person` class

**Code Examples**:
```java
// Inheritance and 'super' keyword
public Customer(String name, String contactNumber, String id, String email, String address) {
    super(name, contactNumber, id); // Call to superclass constructor
}

// Abstract method implementation
@Override
public String getRole() {
    return "Customer";
}
```

### Week 2: Wrapper Classes and Enumerations
**Location**: `com.hotel.model.RoomType`, All model classes

**Concepts Implemented**:
- **Wrapper Classes**: `Integer`, `Double`, `Boolean` usage throughout
- **Autoboxing/Unboxing**: Automatic primitive-wrapper conversions
- **Enumeration**: `RoomType` enum with custom methods and constructors
- **Enum Methods**: Custom behavior and utility methods

**Code Examples**:
```java
// Autoboxing: int to Integer
this.numberOfDays = calculateDays();

// Unboxing: Boolean to boolean
isAvailable = false;

// Enum with custom constructor
public enum RoomType {
    SINGLE(100.0, "Cozy single room"),
    DOUBLE(150.0, "Spacious double room"),
    DELUXE(250.0, "Luxury deluxe room"),
    SUITE(400.0, "Presidential suite");
    
    private final Double basePrice;
    private final String description;
}
```

### Week 3: Multithreading Basics
**Location**: `com.hotel.util.BackgroundTaskManager`, `com.hotel.controller.HotelController`

**Concepts Implemented**:
- **Thread Creation**: Both `Thread` class and `Runnable` interface
- **Thread Lifecycle**: `sleep()`, proper thread management
- **Background Tasks**: Asynchronous file operations
- **Thread Safety**: Synchronized data access

**Code Examples**:
```java
// Background task execution
taskManager.submitTask(() -> hotelDataService.saveData());

// Thread management
public void submitTask(Runnable task) {
    Thread thread = new Thread(task);
    thread.start();
}
```

### Week 4: Thread Synchronization
**Location**: `com.hotel.util.BackgroundTaskManager`, Data service methods

**Concepts Implemented**:
- **Synchronization**: `synchronized` blocks and methods
- **Lock Management**: Thread-safe operations
- **Inter-thread Communication**: Proper task coordination
- **Atomic Operations**: Thread-safe counters

**Code Examples**:
```java
// Synchronized method
public synchronized void shutdown() {
    executor.shutdown();
    try {
        if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
            executor.shutdownNow();
        }
    } catch (InterruptedException e) {
        executor.shutdownNow();
        Thread.currentThread().interrupt();
    }
}
```

### Week 5: File I/O Operations
**Location**: `com.hotel.util.FileIOManager`, Data persistence methods

**Concepts Implemented**:
- **Byte Streams**: `FileInputStream`, `FileOutputStream`
- **Character Streams**: `FileReader`, `FileWriter`, `BufferedReader`
- **Buffered Operations**: Efficient I/O with buffering
- **File Operations**: Copy, read, write operations

**Code Examples**:
```java
// Buffered file writing
try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
    writer.write(content);
}

// File copying
Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
```

### Week 6: Random Access File & Serialization
**Location**: `com.hotel.util.FileIOManager`, `com.hotel.service.HotelDataService`

**Concepts Implemented**:
- **Serialization**: Object persistence to files
- **Deserialization**: Object restoration from files
- **RandomAccessFile**: Direct file access operations
- **Permanent Storage**: Data persistence across sessions

**Code Examples**:
```java
// Serialization
public static void serializeObject(String filePath, Serializable obj) throws IOException {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
        oos.writeObject(obj);
    }
}

// Deserialization
public static <T extends Serializable> T deserializeObject(String filePath) throws IOException, ClassNotFoundException {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
        return (T) ois.readObject();
    }
}
```

### Week 7: Generics
**Location**: `com.hotel.util` package (if implemented), Collection usage

**Concepts Implemented**:
- **Generic Classes**: Type-safe data structures
- **Bounded Types**: Type parameters with bounds
- **Generic Methods**: Type-safe method implementations
- **Wildcards**: Flexible generic type handling

**Code Examples**:
```java
// Generic method in collections
public static <T extends Comparable<T>> GenericPair<T, T> minMax(T[] array) {
    // Generic implementation
}

// Bounded type parameter
public class GenericStorage<K, V extends Identifiable> {
    private final Map<K, V> storage = new HashMap<>();
}
```

### Week 8: Collection Framework
**Location**: `com.hotel.service.HotelDataService`

**Concepts Implemented**:
- **List Interface**: `ArrayList` implementation
- **Set Interface**: `HashSet` for unique values
- **Map Interface**: `HashMap` for key-value pairs
- **Iterator Usage**: Safe collection iteration
- **Collection Operations**: Bulk operations, filtering, sorting
- **Stream API**: Modern collection processing

**Code Examples**:
```java
// ArrayList usage
private final List<Room> rooms = new ArrayList<>();

// HashMap usage
private final Map<String, Customer> customerMap = new HashMap<>();

// Iterator usage
Iterator<Booking> iterator = bookings.iterator();
while (iterator.hasNext()) {
    Booking booking = iterator.next();
    if (booking.getBookingId().equals(bookingId)) {
        iterator.remove(); // Safe removal
    }
}

// Stream API
List<Room> availableRooms = rooms.stream()
    .filter(Room::getIsAvailable)
    .collect(Collectors.toList());

// Collections.sort()
rooms.sort(Comparator.comparing(Room::getRoomNumber));
```

---

## Complete System Flow

### 1. Application Startup
```
HotelManagementApplication.main()
    |
    v
HotelController initialization
    |
    v
HotelDataService initialization (loads data from files)
    |
    v
View creation (Room, Customer, Booking, Billing, Reports)
```

### 2. Room Management Flow
```
Add Room
    |
    v
HotelController.addRoom()
    |
    v
HotelDataService.addRoom()
    |
    v
- Validate room number uniqueness
- Add to rooms list
- Add to roomMap
- Save to file
    |
    v
Refresh room table
```

### 3. Customer Management Flow
```
Add Customer
    |
    v
HotelController.addCustomer()
    |
    v
HotelDataService.addCustomer()
    |
    v
- Generate customer ID
- Add to customers list
- Add to customerMap
- Save to file
    |
    v
Refresh customer table
```

### 4. Booking Management Flow
```
Create Booking
    |
    v
BookingManagementView.createBooking()
    |
    v
HotelController.createBooking()
    |
    v
- Find customer by ID
- Find room by number
- Check room availability
- Mark room as occupied
- Create booking object
- Add to bookings list
- Save to file
    |
    v
Refresh all tables
```

### 5. Checkout Flow
```
Checkout Booking
    |
    v
HotelController.checkoutBooking()
    |
    v
HotelDataService.checkoutBooking()
    |
    v
- Find booking by ID
- Make room available again
- Move booking to completedBookings
- Remove customer from system
- Save to file
    |
    v
Refresh all tables
```

### 6. Revenue Calculation Flow
```
Calculate Statistics
    |
    v
HotelDataService.getStatistics()
    |
    v
- Calculate active booking revenue
- Calculate completed booking revenue
- Sum total revenue
- Return statistics map
    |
    v
Display in BillingManagementView
```

---

## File Structure and Concepts

### Model Layer (`com.hotel.model`)

| File | Key Concepts | Purpose |
|------|--------------|---------|
| `Person.java` | Abstract class, inheritance, polymorphism | Base class for all people |
| `Customer.java` | Inheritance, method overriding, wrapper classes | Customer entity with loyalty points |
| `Room.java` | Encapsulation, wrapper classes, business logic | Room entity with availability |
| `Booking.java` | Composition, serialization, wrapper classes | Booking entity linking customer and room |
| `RoomType.java` | Enum, custom constructors, methods | Room type enumeration with pricing |

### Service Layer (`com.hotel.service`)

| File | Key Concepts | Purpose |
|------|--------------|---------|
| `HotelDataService.java` | Collections, streams, file I/O, serialization | Core business logic and data management |

### Controller Layer (`com.hotel.controller`)

| File | Key Concepts | Purpose |
|------|--------------|---------|
| `HotelController.java` | MVC pattern, coordination, multithreading | Central controller coordinating all operations |

### View Layer (`com.hotel.view`)

| File | Key Concepts | Purpose |
|------|--------------|---------|
| `RoomManagementView.java` | JavaFX, TableView, event handling | Room CRUD operations interface |
| `CustomerManagementView.java` | JavaFX, form validation, search | Customer management interface |
| `BookingManagementView.java` | JavaFX, ComboBox, date handling | Booking operations interface |
| `BillingManagementView.java` | JavaFX, statistics, reporting | Revenue and billing interface |
| `ReportsView.java` | JavaFX, charts, data visualization | Analytics and reporting interface |

### Utility Layer (`com.hotel.util`)

| File | Key Concepts | Purpose |
|------|--------------|---------|
| `BackgroundTaskManager.java` | Multithreading, synchronization, thread pools | Background task management |
| `FileIOManager.java` | File I/O, serialization, exception handling | File operations and data persistence |
| `Identifiable.java` | Interface, abstraction | Common interface for entities with IDs |

---

## Key Features Implementation

### 1. Room Availability Management
**Location**: `Room.java` + `HotelDataService.java`
```java
// Room booking
public boolean bookRoom() {
    if (isAvailable) {
        isAvailable = false;
        return true;
    }
    return false;
}

// Room checkout
public void checkoutRoom() {
    isAvailable = true;
}
```

### 2. Revenue Persistence
**Location**: `HotelDataService.java`
```java
// Separate tracking for completed bookings
private final List<Booking> completedBookings = new ArrayList<>();

// Revenue calculation includes both active and completed
double totalRevenue = activeRevenue + completedRevenue;
```

### 3. Customer Removal After Checkout
**Location**: `HotelDataService.checkoutBooking()`
```java
// Remove customer after checkout
customers.remove(customer);
customerMap.remove(customer.getId());
```

### 4. Collection Framework Usage
**Location**: `HotelDataService.java`
```java
// ArrayList for storage
private final List<Room> rooms = new ArrayList<>();

// HashMap for quick lookup
private final Map<String, Customer> customerMap = new HashMap<>();

// Iterator for safe removal
Iterator<Booking> iterator = bookings.iterator();
while (iterator.hasNext()) {
    // Safe iteration and removal
}

// Stream API for filtering
List<Room> availableRooms = rooms.stream()
    .filter(Room::getIsAvailable)
    .collect(Collectors.toList());

// Collections.sort()
rooms.sort(Comparator.comparing(Room::getRoomNumber));
```

---

## Data Flow Diagram

```
+----------------+     +------------------+     +------------------+
|   View Layer   | <-- | Controller Layer | <-- |  Service Layer   |
| (JavaFX UI)    |     | (HotelController)|     |(HotelDataService)|
+----------------+     +------------------+     +------------------+
         |                       |                       |
         v                       v                       v
+----------------+     +------------------+     +------------------+
| User Input     | --> | Business Logic  | --> | Data Persistence|
| (Forms, Buttons|     | & Validation     |     | (File Storage)   |
| Tables, etc.)  |     |                 |     |                  |
+----------------+     +------------------+     +------------------+
         ^                       ^                       ^
         |                       |                       |
         +-----------------------+-----------------------+
                    Data Refresh & UI Updates
```

---

## Testing Guide

### 1. Room Management Testing
1. **Add Room**: Test room number uniqueness validation
2. **Room Availability**: Verify status changes after booking/checkout
3. **Sorting**: Test sorting by room number and price
4. **Filtering**: Test available/occupied room filters

### 2. Customer Management Testing
1. **Add Customer**: Test ID generation and validation
2. **Search**: Test customer search functionality
3. **Customer Removal**: Verify customer disappears after checkout

### 3. Booking Management Testing
1. **Create Booking**: Test complete booking flow
2. **Validation**: Test date validation and room availability
3. **Checkout**: Test checkout removes booking and customer
4. **Revenue**: Verify revenue persists after checkout

### 4. Billing Management Testing
1. **Revenue Calculation**: Test active vs completed revenue
2. **Statistics**: Verify all statistics calculations
3. **Reports**: Test report generation and export

### 5. Data Persistence Testing
1. **Save/Load**: Test data survives application restart
2. **File Integrity**: Verify serialized data integrity
3. **Error Handling**: Test file I/O error scenarios

---

## System Requirements Compliance

### Core Functionality
- [x] Room Management (Number, Type, Price, Availability)
- [x] Customer Management (ID, Name, Contact, Room Allocation)
- [x] Booking Management (Booking, Checkout, Availability Updates)
- [x] Billing System (Revenue Tracking, Reports, Statistics)

### Collections Usage
- [x] ArrayList for rooms, customers, bookings storage
- [x] HashMap for room and customer mappings
- [x] Iterator for safe record traversal
- [x] Collections.sort() for sorting functionality

### Menu-Driven Interface
- [x] Complete JavaFX GUI with tab-based navigation
- [x] All required operations (Add, Display, Book, Checkout, etc.)

### Advanced Features
- [x] Data persistence with serialization
- [x] Multithreading for background tasks
- [x] Comprehensive validation and error handling
- [x] Professional UI with modern components

---

## Quick Reference

### Important Method Locations
- **Room Booking**: `HotelController.createBooking()` (line ~107)
- **Checkout**: `HotelDataService.checkoutBooking()` (line ~149)
- **Revenue Calculation**: `HotelDataService.getStatistics()` (line ~394)
- **Data Persistence**: `HotelDataService.saveData()` (line ~268)
- **Room Availability**: `Room.bookRoom()` (line ~79), `Room.checkoutRoom()` (line ~87)

### Key Debug Output
```
DEBUG: Room [number] availability before booking: [status]
DEBUG: Room booking successful: [result]
DEBUG: Checkout - Customer [name] removed from system
DEBUG: Statistics - Total Revenue: $[amount]
```

### File Locations for Quick Navigation
- **Models**: `src/main/java/com/hotel/model/`
- **Services**: `src/main/java/com/hotel/service/`
- **Controllers**: `src/main/java/com/hotel/controller/`
- **Views**: `src/main/java/com/hotel/view/`
- **Utilities**: `src/main/java/com/hotel/util/`
- **Data Storage**: `data/` directory (auto-created)

---

**This system demonstrates comprehensive Java programming concepts from Weeks 1-8, with proper OOP principles, collection framework usage, multithreading, file I/O, and modern JavaFX UI development.**
