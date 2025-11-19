# Transactions API

A simple Spring Boot application for managing accounts and transactions.

## Features

- Create and retrieve accounts
- Create transactions for accounts

## Endpoints

### Create Account

**POST** `/accounts`

#### Request Body
```json
{
  "document_number": "string"
}
```

#### Response (201 Created)
```json
{
  "account_id": "integer",
  "document_number": "string"
}
```

### Get Account

**GET** `/accounts?accountId={id}`

#### Response (200 OK)
```json
{
  "account_id": "integer",
  "document_number": "string"
}
```

#### Response (404 Not Found)
```json
{
  "message": "Account with account Id: {id} not found"
}
```

### Create Transaction

**POST** `/transactions`

#### Request Body
```json
{
  "account_id": "string",
  "operation_type": "integer",
  "amount": "double"
}
```

#### Response (201 Created)
```json
{
  "transaction_id": "integer",
  "account_id": "string",
  "operation_type": "integer",
  "amount": "double"
}
```

#### Response (404 Not Found)
```json
{
  "message": "Account with account Id: {id} not found"
}
```

## Potential Improvements

Due to time limitations, the following features are not implemented in this version:

- Add creation requests idempotent
- Use Project Lombok to auto-generate getters and setters
- Use a logging library
- Use spring-boot-starter-jdbc and add a persistence layer
- Add a UUID for the entity fields
- Get total number of transactions for a given account
- Get a total for the transactions for a given account based on the operation type

