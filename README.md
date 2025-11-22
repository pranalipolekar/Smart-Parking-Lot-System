Smart Parking Lot System (LLD)
===============================
A Java-based parking management system demonstrating low-level design with object-oriented principles. Supports multi-floor parking, different vehicle sizes, real-time spot allocation, ticket generation, and fee calculation.
Table of Contents
-------------------------------------------------------------------------
📋 Table of Contents
Features
Components
Project Structure
Technology
Setup
How It Works (Simplified)
Overview UML Diagram

-------------------------------------------------------------------------
✨ Features

Automatic parking spot allocation based on vehicle size (Small, Medium, Large)

Vehicle check-in and check-out with timestamp tracking

Parking fee calculation based on duration and vehicle type

Real-time availability updates for all parking spots

Ticket generation with unique IDs

Cash payment processing with validation

Multi-floor parking lot support

-------------------------------------------------------------------------

🏗 Components

Models:
ParkingLot, ParkingFloor, ParkingSpot, Vehicle, ParkingTicket

Panels / Controllers:
EntryPanel – Handles vehicle entry and spot allocation
ExitPanel – Handles vehicle exit, fee calculation, and payment

Services:
ParkingTicketGenerator – Generates and prints tickets
FeeCalculator / HourlyFeeCalculator – Calculates parking fees
PaymentProcessor / CashPaymentProcessor – Processes payments

Strategies:
FirstFitAllocationStrategy – Chooses first available spot matching vehicle type

-------------------------------------------------------------------------

📁 Project Structure
src/
├── com/parkinglot/
│   ├── Main.java
│   ├── models/                 # ParkingLot, ParkingFloor, ParkingSpot, Vehicle, ParkingTicket
│   ├── enums/                  # SpotType, VehicleType
│   ├── fee/                    # Fee calculation logic
│   ├── payment/                # Payment processors
│   ├── strategy/               # Spot allocation strategy
│   ├── panel/                  # EntryPanel, ExitPanel
│   └── parkingticket/          # Ticket generator

-------------------------------------------------------------------------

🛠 Technology

Language: Java 17

Build Tool: Maven

Data Storage: In-memory (no database yet)

🚀 Setup

Clone the repository:

1. git clone https://github.com/pranalipolekar/Smart-Parking-Lot-System.git
2. Open the project in IntelliJ or any Java IDE.
3. Run Main.java to test the system.

------------------------------------------------------------------------
🔄 How It Works (Simplified)

**Vehicle Entry Flow:**

Vehicle arrives at EntryPanel

FirstFitAllocationStrategy finds an available spot

Spot status updated to OCCUPIED

ParkingTicket generated with entry time

Ticket printed

**Vehicle Exit Flow:**

Vehicle presents ticket to ExitPanel

Parking duration calculated (exitTime - entryTime)

Fee calculated based on vehicle type

Payment processed via CashPaymentProcessor

Spot status updated to AVAILABLE

Ticket updated with exit time

📐 Overview UML Diagram
![SmartParkingLotSystem](SmartParkingLotSystem.png)
- **Aggregation:** Panels use services (EntryPanel → ParkingTicketGenerator, ExitPanel → FeeCalculator, PaymentProcessor)
  - **Association:** ParkingLot contains ParkingFloors; ParkingFloors contain ParkingSpots; ParkingTickets reference Vehicles and ParkingSpots
  - **Dependency:** Panels depend on models and strategies; FeeCalculator depends on ParkingTicket