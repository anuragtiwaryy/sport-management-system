**Sports Venue Booking Service**

A RESTful backend service to manage sports venues, slots, and bookings with strict guarantees of no overlapping slots and no double booking, built using Spring Boot, MySQL, and Docker.

📌 Features

    Venue Management (Add, List, View, Delete)
    
    Slot Management per Venue (No overlapping slots)
    
    Availability API (by sport & time range)
    
    Safe Slot Booking (transactional, no double booking)
    
    Booking Cancellation (slot freed immediately)
    
    Sports list fetched only from public API

Fully Dockerized (App + MySQL)

🛠️ Tech Stack

* Java 17

* Spring Boot

* Spring Data JPA (Hibernate)

* MySQL 8

* Maven

Docker & Docker Compose

📋 Assumptions (As Required)

    One booking corresponds to exactly one slot
    
    Slot time is immutable once booked
    
    Cancelling a booking immediately frees the slot
    
    No overlapping slots allowed per venue
    
    Single MySQL instance (no sharding, no replicas)
    
    No external cache (Redis, Memcached, etc.)
    
    Sports data is not hardcoded
    
    Sports must come from:
    
    GET https://stapubox.com/sportslist/

🧩 Sports List Integration (Mandatory)

Sports are fetched from the public API:

https://stapubox.com/sportslist/


Only sport_id or sport_code is stored in the database

Sports are synced on application startup

🗄️ Database Schema (High Level)

Tables

    sports
    
    venues
    
    VenueSport

    slots
    
    bookings

Key Constraints

    No overlapping slots per venue
    
    Unique booking per slot
    
    Foreign key relationships enforced

    Indexed for availability search & booking safety

🚀 How to Run the Application (Docker)
✅ Prerequisites

Make sure you have installed:

Docker (v20+)

Docker Compose (v2+)

Check:

docker --version
docker compose version

▶️ Steps to Run

1. download the given project and extract it.
    cd sports-booking-service

2️.  Build & start containers
    docker-compose up --build


This will:

Start MySQL on port 3306

Start Spring Boot app on port 8080

Automatically connect the app to MySQL

3️⃣ Verify application is running
curl http://localhost:8080/actuator/health


Expected response:

{
"status": "UP"
}

🔌 API Endpoints

**+ Refresh Sports**
  
    curl --location 'http://localhost:8080/sports-booking-service/sports/sync'

**➕ Create Venue**

    curl --location 'http://localhost:8080/sports-booking-service/venues' \
    --header 'Content-Type: application/json' \
    --data '{
    "name": "Greenfield Sports Arena",
    "location": "Noida Sector 62",
    "sportCodes": ["7020111", "7031809", "7061509","7020104","7200514"]
    }'

📄 List Venues
GET /venues
    
    curl --location 'http://localhost:8080/sports-booking-service/venues' \
    --data ''

🔍 Get Available Venues
GET /venues/available
curl --location 'http://localhost:8080/sports-booking-service/venues/available' \
--data ''


➕ Add Slot to Venue
POST /venues/{venueId}/slots

    curl --location 'http://localhost:8080/sports-booking-service/venues/1/slots' \
    --header 'Content-Type: application/json' \
    --data '{
    "sportCode": "7200514",
    "start": "2026-01-10T06:00:00",
    "end": "2026-01-10T07:00:00"
    }'


✔ Overlapping slots are rejected
✔ start_time must be before end_time


Query Params

📌 Book Slot
POST /bookings

    curl --location 'http://localhost:8080/sports-booking-service/bookings' \
    --header 'Content-Type: application/json' \
    --data-raw '{
    "slotId":1,
    "userEmail": "anurag@gmail.com"
    }'


✔ Transactional
✔ Row-level DB lock
✔ Prevents double booking

❌ Cancel Booking
PUT /bookings/{bookingId}/cancel

    curl --location --request PUT 'http://localhost:8080/sports-booking-service/bookings/96d81fd0b8cf484797adca603b5f08ce/cancel' \
    --data ''

✔ Slot is freed immediately
✔ Safe to call multiple times

🔒 Concurrency & Safety Guarantees

Pessimistic locking used during slot creation and booking

All booking & cancellation logic wrapped in @Transactional

Database constraints enforce uniqueness and integrity

🧪 Tests

Tests are intentionally skipped for faster local & Docker builds.

Configured via Maven Surefire:

<skipTests>true</skipTests>


No need to pass -DskipTests manually.

🐳 Docker Services
Service	Port
Spring Boot App	8080
MySQL	3306
🛑 Stopping the Application
docker-compose down

docker-compose down -v

✅ Compliance Checklist

Venue management

Slot overlap prevention

Availability API

Safe booking & cancellation

Sports API integration

Dockerized setup

MySQL schema with constraints

No hardcoded sports

👤 Author

    Anurag Tiwari