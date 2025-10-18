# **API Documentation**


## **Endpoints**


### 1.유저 토큰 발급 API 

- **EndPoint:** `/auth/login`
- **Method:** `POST`
- **Request:** : 
  - `username` : String
  - `password` : String
- **Request Example:**

```json
{
    "username": "유수현",
    "password": "0000"
}
```
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `accessToken`: String 
        - `refreshToken`: String 
- **Response Success Example:**

```json
{
    "success": true,
    "message": "login success",
    "data" : {
      "accessToken" : "eyedADLD....",
      "refreshToken" : "ackedAEDF...."
    }
}
```




### 2. 예약 가능 날짜 조회 API 

- **EndPoint:** `/concerts/{concertId}/dates`
- **Method:** `GET`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:** : None
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
      - `title` : String
      - `availableDates`: List
        - `concertScheduleId` : UUID
        - `date`: DateTimeField
        - `location` : String
        - `totalSeats` : Integer
        - `availableSeats` : Integer
- **Response Success Example:**

```json
{
    "success": true,
    "message": "콘서트 날짜 조회 성공",
    "data" : {
      "title" : "콘서트1",
      "availableDates" : [
        {
          "concertScheduleId" : "UUID",
          "date" : "2025-01-01",
          "location" : "서울",
          "totalSeats" : 50,
          "availableSeats" : 15
        },
        {
          "concertScheduleId" : "UUID",
          "date" : "2025-01-02",
          "location" : "서울",
          "totalSeats" : 50,
          "availableSeats" : 20
        },
        ...
      ]
    }
}
```





### 3. 예약 가능 좌석 조회 API 

- **EndPoint:** `/concert-schedules/{concertScheduleId}/seats`
- **Method:** `GET`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:** : None
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `concertScheduleId` : UUID
        - `title` : String
        - `date`: DateTimeField
        - `location` : String
        - `seats` : Object
          - `seatNumber` : Integer
          - `price` : Integer
          - `status` : String
- **Response Success Example:**

```json
{
    "success": true,
    "message": "콘서트 날짜 조회 성공",
    "data" : {
      "concertScheduleId" : "UUID",
      "title" : "콘서트1",
      "date" : "2025-01-01",
      "location" : "서울",
      "seats" : [
        {
          "seatNumber" : 2,
          "price" : 100000,
          "status" : "AVAILABLE"
        },
        {
          "seatNumber" : 3,
          "price" : 150000,
          "status" : "AVAILABLE"
        },
        {
          "seatNumber" : 3,
          "price" : 150000,
          "status" : "RESERVED"
        }
        ...
      ]
    }
}
```




### 4. 좌석 예약 요청 API

- **EndPoint:** `/reservations`
- **Method:** `POST`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:** :
    - `concertScheduleId` : UUID
    - `seatNumber` : Integer
- **Request Example:**

```json
{
  "concertScheduleId": "UUID",
  "seatNumber": 15
}
```
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `reservationId`: UUID
        - `concertScheduleId`: UUID
        - `seatNumber` : Integer

- **Response Success Example:**

```json
{
    "success": true,
    "message": "좌석 예약 요청 성공",
    "data" : {
      "reservationId" : "UUID",
      "concertScheduleId" : "UUID",
      "seatNumber": 15,
      "status": "PENDING"
    }
}
```




### 5. 잔액 조회 API

- **EndPoint:** `/users/balance`
- **Method:** `GET`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:** : None 
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `accounts` : Object
          - `accountId` : UUID
          - `balance` : Integer
          - `updatedAt` : DateTimeField

- **Response Success Example:**

```json
{
    "success": true,
    "message": "잔액 조회 성공",
    "data" : {
      "accounts" : [
        {
          "accountId" : "UUID",
          "balance" : 150000,
          "updatedAt" : "2025-01-01"
        },
        {
          "accountId" : "UUID",
          "balance" : 100000,
          "updatedAt" : "2025-01-02"
        },
        {
          "accountId" : "UUID",
          "balance" : 300000,
          "updatedAt" : "2025-01-03"
        }
      ]
    }
}
```




### 6. 잔액 충전 API

- **EndPoint:** `/users/charge`
- **Method:** `POST`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:** : 
    - `accountId`: UUID
    - `amount` : Integer
- **Request Example:**

```json
{
  "accountId": "UUID",
  "amount": 100000
}
```
- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `accountId` : UUID
        - `chargedAmount` : Integer
        - `currentBalance` : Integer
- **Response Success Example:**

```json
{
    "success": true,
    "message": "잔액 충전 성공",
    "data" : {
      "accountId" : "UUID",
      "chargedAmount": 100000,
      "currentBalance": 250000
    }
}
```


## 7. 결제 API

- **EndPoint:** `/payments`
- **Method:** `POST`
- **Headers:**
    - `Authorization`: Bearer {token}
- **Request:**
    - `reservationId`: UUID,
    - `accountId` : UUID
- **Request Example:**
```json
{
    "reservationId": "UUID",
    "accountId" : "UUID"
}
```

- **Response:**
    - `success`: Boolean
    - `message`: String
    - `data`: Object
        - `reservationId` : UUID,
        - `accountId` : UUID
        - `amount` : Integer
        - `remainingBalance` : Integer
        - `status` : String
- **Response Success Example:**

```json
{
    "success": true,
    "message": "결제 성공",
    "data" : {
      "reservationId" : "UUID",
      "accountId": "UUID",
      "amount": 100000,
      "remainingBalance": 150000,
      "status": "CONFIRMED"
    }
}
```