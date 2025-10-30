# String Calculator Frontend

React frontend for the String Calculator kata built with Vite.

## Features

- **StringCalculator Component:** Interactive UI with textarea input and Calculate button
- **Axios Integration:** Calls backend API with `Content-Type: text/plain`
- **Error Handling:** Displays backend errors (e.g., negative numbers)
- **Responsive Design:** Clean, modern styling with CSS
- **Example Inputs:** Shows sample inputs and expected outputs

## Setup and Run

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on [http://localhost:5173](http://localhost:5173)

## Usage

1. Enter numbers in the textarea (supports various formats)
2. Click "Calculate" to get the sum
3. See results or error messages displayed below

## Example Inputs

- Empty string → 0
- Single number: `5` → 5  
- Multiple numbers: `1,2,3` → 6
- Newlines: `1\n2,3` → 6
- Custom delimiter: `//;\n1;2` → 3
- Negative numbers: `-1,2` → Error message

## Technologies

- React 18 with functional components and hooks
- Vite for fast development
- Axios for HTTP requests
- Modern CSS with responsive design
