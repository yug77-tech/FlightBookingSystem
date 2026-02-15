# Flight Booking System - Detailed Features

## 🎯 Core Features

### 1. Flight Information Management

#### Flight Display
- **Comprehensive Flight List**: View all available flights in a formatted table
- **Flight Details Include**:
  - Flight Number (e.g., AI101, BA202)
  - Airline Name
  - Origin and Destination Cities
  - Departure and Arrival Times (with date)
  - Base Price
  - Available Seats Count

#### Flight Search
- **Search by Route**: Find flights between specific cities
- **Case-Insensitive Search**: Works regardless of letter casing
- **Multiple Results**: Returns all matching flights
- **No Results Handling**: Clear message when no flights found

#### Pre-loaded Sample Flights
1. **AI101** - Air India: Delhi → Mumbai (₹5,000)
2. **BA202** - British Airways: London → New York (₹45,000)
3. **EK303** - Emirates: Dubai → Singapore (₹35,000)
4. **SG404** - SpiceJet: Bangalore → Goa (₹3,500)
5. **QR505** - Qatar Airways: Doha → Paris (₹40,000)
6. **LH606** - Lufthansa: Frankfurt → Tokyo (₹55,000)

---

### 2. Seat Selection System

#### Seat Configuration
- **Business Class** (Rows 1-3):
  - 4 seats per row (A, B, C, D)
  - Total: 12 business class seats
  - Premium pricing (2x base price)
  
- **Economy Class** (Rows 4-10):
  - 6 seats per row (A, B, C, D, E, F)
  - Total: 42 economy class seats
  - Standard pricing (base price)

#### Visual Seat Map
```
BUSINESS CLASS
    A   B       C   D
1  [✓] [✓]     [✓] [✓]
2  [✓] [✓]     [✓] [✓]
3  [✓] [✓]     [✓] [✓]

ECONOMY CLASS
    A   B   C       D   E   F
4  [✓] [✓] [✓]     [✓] [✓] [✓]
5  [✓] [✗] [✓]     [✓] [✓] [✓]
...
```

#### Seat Features
- **Real-time Availability**: Shows ✓ (available) or ✗ (booked)
- **Seat Details Display**: Lists all available seats with class and price
- **Booking Validation**: Prevents double-booking
- **Aisle Separation**: Visual gap between seat groups

---

### 3. Passenger Information Management

#### Required Information
- **First Name**: Passenger's first name
- **Last Name**: Passenger's last name
- **Email Address**: Contact email
- **Phone Number**: Contact phone
- **Passport Number**: Travel document number

#### Features
- **Data Validation**: Ensures all fields are filled
- **Full Name Generation**: Combines first and last name
- **Information Display**: Shows passenger details in confirmation

---

### 4. Booking System

#### Booking Creation
- **Unique Booking ID**: Auto-generated (format: BK{timestamp}{random})
- **Timestamp Recording**: Captures exact booking date and time
- **Booking Status**: Tracks payment status (Pending/Confirmed)

#### Booking Details Include
- Booking ID and Date
- Passenger Information
- Flight Details
- Seat Information
- Payment Status
- Total Amount

#### Booking Management
- **View All Bookings**: List all bookings in the system
- **Search by Booking ID**: Find specific booking
- **Search by Email**: Find all bookings for a passenger
- **Formatted Display**: Professional booking confirmation receipt

---

### 5. Payment Processing System

#### Supported Payment Methods

##### 1. Credit/Debit Card
- **Required Information**:
  - 16-digit card number
  - Cardholder name
  - Expiry date (MM/YY)
  - 3-digit CVV
- **Validation**: Card number and CVV format validation
- **Transaction ID**: TXN{timestamp}

##### 2. UPI Payment
- **Required Information**:
  - UPI ID (format: user@bank)
- **Validation**: Checks for @ symbol
- **Transaction ID**: UPI{timestamp}

##### 3. Net Banking
- **Supported Banks**:
  - State Bank of India
  - HDFC Bank
  - ICICI Bank
  - Axis Bank
- **Required Information**:
  - Customer ID
  - Password
- **Transaction ID**: BANK{timestamp}

#### Payment Features
- **Amount Display**: Clear total amount before payment
- **Secure Processing**: Simulated secure transaction
- **Processing Animation**: Visual feedback during payment
- **Success Confirmation**: Transaction ID on successful payment
- **Error Handling**: Clear messages for failed payments

---

### 6. User Interface

#### Menu System
- **Main Menu**: 6 clear options
- **Numbered Selection**: Easy navigation
- **Visual Formatting**: Box-drawn borders for clarity
- **Exit Option**: Graceful application exit

#### Visual Elements
- **Banner Display**: Welcome banner on startup
- **Box Drawing**: Professional table formatting
- **Status Indicators**: ✓, ✗, ✅, ❌ symbols
- **Clear Sections**: Separated information blocks

#### User Experience
- **Interactive Console**: Step-by-step process
- **Clear Instructions**: Prompts at each step
- **Error Messages**: Helpful error feedback
- **Success Messages**: Confirmation messages
- **Progress Indicators**: Processing feedback

---

### 7. Data Management

#### Collections Used
- **ArrayList**: For storing flights, bookings, seats
- **Stream API**: For filtering and searching
- **LocalDateTime**: For date/time handling

#### Data Operations
- **CRUD Operations**: Create, Read, Update (booking status)
- **Search & Filter**: Multiple search criteria
- **Data Validation**: Input validation throughout
- **State Management**: Seat booking state tracking

---

### 8. Technical Features

#### Object-Oriented Design
- **Encapsulation**: Private fields with public getters
- **Separation of Concerns**: Models, Services, and Main
- **Single Responsibility**: Each class has one purpose
- **Code Reusability**: Service layer for common operations

#### Error Handling
- **Null Checks**: Validates objects before use
- **Input Validation**: Validates user input
- **Seat Availability**: Prevents double booking
- **Payment Validation**: Validates payment information

#### Code Quality
- **Comments**: Clear JavaDoc comments
- **Naming Conventions**: Descriptive variable names
- **Formatting**: Consistent code formatting
- **Modularity**: Well-organized package structure

---

## 📊 Statistics & Metrics

- **Total Classes**: 8 (4 models, 3 services, 1 main)
- **Total Methods**: 50+ methods across all classes
- **Lines of Code**: ~800 lines
- **Sample Data**: 6 flights, 54 seats per flight
- **Payment Methods**: 3 different payment options

---

## 🎓 Learning Outcomes

1. **Object-Oriented Programming**: Real-world OOP application
2. **Java Collections**: Practical use of ArrayList and Streams
3. **Date/Time API**: Working with LocalDateTime
4. **User Input Handling**: Scanner and validation
5. **Business Logic**: Implementing booking workflow
6. **Payment Processing**: Simulating payment systems
7. **Code Organization**: Package structure and separation
8. **Console UI**: Creating user-friendly console interface

---

## 🚀 Extensibility

The system is designed to be easily extended with:
- Additional payment methods
- Database integration
- More flight routes
- User authentication
- Email notifications
- Refund processing
- Multi-language support
- Admin panel

---

**This comprehensive system demonstrates professional-level Java development skills! 💯**
