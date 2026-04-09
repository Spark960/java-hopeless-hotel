# Hotel Management System

A comprehensive JavaFX-based hotel management application that demonstrates advanced Java programming concepts including OOP, generics, multithreading, file I/O, serialization, and collection frameworks.

## Features

### Core Functionality
- **Room Management**: Add, view, delete rooms with different types (Single, Double, Deluxe, Suite)
- **Customer Management**: Register and manage customer information with loyalty points
- **Booking Management**: Create, view, and cancel room bookings
- **Billing System**: Track revenue, generate reports, and calculate statistics
- **Reports & Analytics**: Visual charts and comprehensive reporting

### Technical Features
- **Menu-driven Interface**: Tab-based navigation with menu bar
- **Data Persistence**: File-based storage using serialization
- **Multithreading**: Background task management with synchronized operations
- **Rich GUI**: Modern JavaFX interface with custom styling
- **Search & Filter**: Advanced search capabilities for customers and rooms

## Architecture

### Project Structure
```
src/main/java/com/hotel/
|-- model/                 # Domain models (Room, Customer, Booking, etc.)
|-- controller/            # Application controllers
|-- service/              # Business logic and data services
|-- util/                 # Utility classes and helpers
|-- view/                 # JavaFX view components
HotelManagementApplication.java  # Main application class
```

### Key Components

#### Model Classes
- **Person**: Abstract base class demonstrating inheritance and polymorphism
- **Customer**: Extends Person with loyalty points system
- **Room**: Serializable room entity with type and pricing
- **Booking**: Booking entity with customer and room relationships
- **RoomType**: Enum with custom methods and properties

#### Service Layer
- **HotelDataService**: Core business logic with collection operations
- **BackgroundTaskManager**: Multithreading and synchronization utilities
- **FileIOManager**: File operations, serialization, and I/O handling

#### View Components
- **RoomManagementView**: Room CRUD operations interface
- **CustomerManagementView**: Customer management interface
- **BookingManagementView**: Booking operations interface
- **BillingManagementView**: Revenue and billing interface
- **ReportsView**: Analytics and reporting interface

## Technologies Used

### Core Java Concepts Demonstrated

#### Week 1: Object-Oriented Programming
- **Classes and Objects**: Complete OOP implementation
- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Person -> Customer relationship
- **Polymorphism**: Abstract methods and method overriding
- **Constructors**: Parameterized constructors with `this` keyword
- **Abstraction**: Abstract base classes and interfaces

#### Week 2: Wrapper Classes and Enumerations
- **Wrapper Classes**: Integer, Double, Boolean usage throughout
- **Autoboxing/Unboxing**: Automatic primitive-wrapper conversions
- **Enumeration**: RoomType enum with custom methods and constructors
- **Enum Methods**: Custom behavior and utility methods

#### Week 3: Multithreading Basics
- **Thread Creation**: Both Thread class and Runnable interface
- **Thread Lifecycle**: sleep(), join(), yield() methods
- **Background Tasks**: Asynchronous operations management
- **Thread Safety**: Synchronized operations

#### Week 4: Thread Synchronization
- **Synchronization**: synchronized blocks and methods
- **Lock Management**: ReentrantLock usage
- **Inter-thread Communication**: wait/notify patterns
- **Atomic Operations**: AtomicInteger for thread-safe counters
- **Thread Interruption**: Proper interruption handling

#### Week 5: File I/O Operations
- **Byte Streams**: FileInputStream, FileOutputStream
- **Character Streams**: FileReader, FileWriter, BufferedReader
- **Buffered Operations**: Efficient I/O with buffering
- **File Operations**: Copy, read, write operations

#### Week 6: Random Access File & Serialization
- **RandomAccessFile**: Direct file access operations
- **Serialization**: Object persistence to files
- **Deserialization**: Object restoration from files
- **Permanent Storage**: Data persistence across sessions

#### Week 7: Generics
- **Generic Classes**: GenericStorage and GenericPair classes
- **Bounded Types**: Type parameters with bounds
- **Generic Methods**: Type-safe method implementations
- **Wildcards**: Flexible generic type handling

#### Week 8: Collection Framework
- **List Interface**: ArrayList implementation
- **Set Interface**: HashSet for unique values
- **Map Interface**: HashMap for key-value pairs
- **Iterator Usage**: Safe collection iteration
- **Collection Operations**: Bulk operations, filtering, sorting
- **Stream API**: Modern collection processing

### JavaFX Components
- **Scene Builder Components**: TableView, ComboBox, DatePicker, etc.
- **Layout Management**: BorderPane, GridPane, VBox, HBox
- **Event Handling**: Button clicks, form submissions
- **Data Binding**: ObservableList for table data
- **Charts**: PieChart and BarChart for analytics
- **Custom Styling**: CSS-based theming

### Build System
- **Maven**: Dependency management and build automation
- **JavaFX 17**: Modern JavaFX framework
- **Java 17**: Latest Java LTS version

## Installation and Setup

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- IDE with JavaFX support (IntelliJ IDEA, Eclipse, or VS Code)

### Build Instructions
```bash
# Clone or download the project
cd java-hopeless-hotel

# Build the project
mvn clean compile

# Run the application
mvn javafx:run
```

### IDE Setup
1. Import the project as a Maven project
2. Ensure Java 17 is configured
3. Add JavaFX dependencies if not automatically resolved
4. Run the main class: `com.hotel.HotelManagementApplication`

## Usage Guide

### Getting Started
1. Launch the application
2. The system will automatically load sample data on first run
3. Navigate through tabs to access different features

### Room Management
- **Add Room**: Fill in room number, type, price, and description
- **View Rooms**: Browse all rooms with availability status
- **Filter Rooms**: Show available or occupied rooms only
- **Delete Room**: Remove unused rooms (only if available)

### Customer Management
- **Add Customer**: Register new customers with contact details
- **Search Customers**: Find customers by name
- **View Details**: See customer information and loyalty points

### Booking Management
- **Create Booking**: Select customer, room, and dates
- **View Bookings**: Browse all active bookings
- **Cancel Booking**: Release rooms and update availability
- **Filter Bookings**: Show active or cancelled bookings

### Billing Management
- **View Revenue**: Track total revenue and statistics
- **Generate Reports**: Export billing information
- **Room Analysis**: Revenue breakdown by room type

### Reports & Analytics
- **Occupancy Reports**: Room utilization statistics
- **Revenue Reports**: Financial performance analysis
- **Customer Reports**: Customer demographics and loyalty
- **Visual Charts**: Pie charts and bar charts for data visualization

## Code Walkthrough

### Main Application Flow
1. **HotelManagementApplication**: Entry point with JavaFX setup
2. **HotelController**: Central controller coordinating views and services
3. **HotelDataService**: Core business logic and data management
4. **View Components**: Individual UI components for each feature

### Key Design Patterns
- **MVC Pattern**: Model-View-Controller separation
- **Singleton Pattern**: BackgroundTaskManager
- **Observer Pattern**: JavaFX property binding
- **Factory Pattern**: Room and Customer creation

### Data Flow
1. **User Input** captured in View components
2. **Controller** processes input and validates
3. **Service Layer** performs business logic
4. **Data Persistence** via FileIOManager
5. **UI Updates** through observable collections

### Thread Management
- **Background Tasks**: File operations and data processing
- **UI Thread**: JavaFX application thread
- **Synchronization**: Thread-safe data access
- **Task Completion**: Proper cleanup and resource management

## Advanced Features

### Multithreading Implementation
```java
// Background task execution
taskManager.submitTask(() -> {
    hotelDataService.saveData();
    return null;
});

// Thread synchronization
synchronized (this) {
    // Critical section
}
```

### Generic Data Management
```java
// Generic storage with bounded types
public class GenericStorage<K, V extends Identifiable> {
    // Type-safe operations
}

// Generic methods
public static <T extends Comparable<T>> GenericPair<T, T> minMax(T[] array) {
    // Generic implementation
}
```

### Collection Operations
```java
// Stream API usage
List<Room> availableRooms = rooms.stream()
    .filter(Room::getIsAvailable)
    .collect(Collectors.toList());

// Iterator usage
Iterator<Room> iterator = rooms.iterator();
while (iterator.hasNext()) {
    Room room = iterator.next();
    // Process room
}
```

## Testing and Validation

### Sample Data
The application includes sample data generation for testing:
- 8 rooms of different types
- 3 sample customers
- Sample bookings demonstrating functionality

### Error Handling
- Input validation with user-friendly messages
- Exception handling for file operations
- Thread interruption handling
- Graceful degradation for serialization failures

## Performance Considerations

### Memory Management
- Efficient collection usage with appropriate sizing
- Proper resource cleanup in file operations
- Thread-safe data structures

### File I/O Optimization
- Buffered streams for efficient file operations
- Atomic operations for data consistency
- Fallback mechanisms for serialization failures

## Future Enhancements

### Potential Improvements
- Database integration (JDBC)
- Network capabilities (client-server)
- Advanced reporting features
- Payment processing integration
- Room service management
- Staff management system

### Scalability
- Modular architecture supports easy extension
- Service layer abstraction for data source changes
- Generic components for reusability

## Troubleshooting

### Common Issues
1. **JavaFX Dependencies**: Ensure JavaFX is properly configured
2. **File Permissions**: Check write permissions for data directory
3. **Java Version**: Requires Java 17 or higher
4. **Memory Settings**: Increase heap size for large datasets

### Debug Mode
Enable debug logging by setting system properties:
```bash
-Djava.util.logging.level=FINE
```

## Contributing

### Code Standards
- Follow Java naming conventions
- Use meaningful variable names
- Add JavaDoc comments for public methods
- Implement proper error handling

### Testing
- Test all CRUD operations
- Verify thread safety
- Validate file operations
- Test edge cases and error conditions

## License

This project is for educational purposes demonstrating Java programming concepts.

## Academic Integration

This project fulfills the following academic requirements:
- **Lab 9 Requirements**: Complete hotel management system with GUI
- **Week 1-8 Concepts**: All specified Java programming concepts
- **5 Additional Features**: 
  1. Permanent file-based data storage
  2. Professional screen design with multiple layouts
  3. Maven build system integration
  4. Comprehensive billing management
  5. Scene Builder components and advanced JavaFX usage

### Evaluation Criteria
- **Basic System (5 Marks)**: All Lab 9 features implemented
- **Advanced Features (5 Marks)**: Additional requirements met
- **Code Quality**: Clean, well-structured, and documented code
- **Concept Integration**: All weekly concepts properly demonstrated
