# String Calculator Fullstack Kata

This project implements the classic String Calculator kata (Incubyte version) as a full-stack application.

## Architecture

- **Backend:** Java 17 + Spring Boot 3 REST API
- **Frontend:** React 18 + Vite with Axios integration
- **Integration:** CORS-enabled API calls with proper error handling

## Backend (Java 17 + Spring Boot 3)

- **Service:** `StringCalculatorService` with `int add(String numbers)`
- **REST Endpoint:** `POST /api/calculator/add` (accepts raw text, returns sum as JSON)
- **Error Handling:** Returns error for negative numbers
- **CORS:** Enabled for frontend integration
- **Tests:** JUnit 5 in `src/test/java/com/incubyte/`

### Run Backend

```bash
mvn spring-boot:run
```

Backend runs on [http://localhost:8080](http://localhost:8080)

### Test Backend

```bash
mvn test
```

## Frontend (React + Vite)

- **Component:** `StringCalculator.jsx` with textarea, buttons, and result display
- **API Integration:** Axios calls to backend with `Content-Type: text/plain`
- **Styling:** Responsive CSS with modern design
- **Error Handling:** Displays backend errors and loading states

### Run Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on [http://localhost:5173](http://localhost:5173)

## String Calculator Rules (Incubyte Kata)

The kata follows TDD practices implementing these features:

1. **Empty String:** `""` → `0`
2. **Single Number:** `"5"` → `5`
3. **Two Numbers:** `"1,2"` → `3`
4. **Multiple Numbers:** `"1,2,3"` → `6`
5. **Newlines:** `"1\n2,3"` → `6`
6. **Custom Delimiter:** `"//;\n1;2"` → `3`
7. **Negative Numbers:** `"-1,2"` → `Error: negatives not allowed: -1`

## Example API Usage

```bash
# Test the backend API directly
curl -X POST http://localhost:8080/api/calculator/add \
  -H "Content-Type: text/plain" \
  -d "1,2,3"

# Response: {"result": 6}
```

## Full Development Setup

1. **Start Backend:**
   ```bash
   mvn spring-boot:run
   ```

2. **Start Frontend (new terminal):**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

3. **Open Browser:** [http://localhost:5173](http://localhost:5173)

## Technologies Used

### Backend
- Java 17
- Spring Boot 3.2.5
- Maven
- JUnit 5
- Spring Web (REST API)

### Frontend
- React 18
- Vite
- Axios
- Modern CSS
- Functional Components & Hooks

## TDD Test Cases

Backend includes comprehensive test coverage:
- Empty string handling
- Single and multiple number parsing
- Newline delimiter support
- Custom delimiter parsing
- Negative number validation with detailed error messages
