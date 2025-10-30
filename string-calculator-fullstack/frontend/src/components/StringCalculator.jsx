import { useState } from 'react';
import { calculatorAPI } from '../api/calculatorAPI';
import './StringCalculator.css';

const StringCalculator = () => {
  const [input, setInput] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleCalculate = async () => {
    if (loading) return;
    
    setLoading(true);
    setError('');
    setResult(null);

    try {
      const response = await calculatorAPI.add(input);
      setResult(response.result);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  const handleClear = () => {
    setInput('');
    setResult(null);
    setError('');
  };

  return (
    <div className="string-calculator">
      <h1>String Calculator</h1>
      <div className="calculator-container">
        <div className="input-section">
          <label htmlFor="numbers-input">Enter numbers:</label>
          <textarea
            id="numbers-input"
            value={input}
            onChange={(e) => setInput(e.target.value)}
            placeholder="e.g., 1,2,3 or 1\n2,3 or //;\n1;2"
            rows={5}
            disabled={loading}
          />
        </div>
        
        <div className="button-section">
          <button 
            onClick={handleCalculate} 
            disabled={loading}
            className="calculate-btn"
          >
            {loading ? 'Calculating...' : 'Calculate'}
          </button>
          <button 
            onClick={handleClear} 
            disabled={loading}
            className="clear-btn"
          >
            Clear
          </button>
        </div>

        {result !== null && (
          <div className="result-section success">
            <h3>Result: {result}</h3>
          </div>
        )}

        {error && (
          <div className="result-section error">
            <h3>Error: {error}</h3>
          </div>
        )}
      </div>
      
      <div className="examples">
        <h3>Examples:</h3>
        <ul>
          <li><code>""</code> → 0</li>
          <li><code>"5"</code> → 5</li>
          <li><code>"1,2"</code> → 3</li>
          <li><code>"1\n2,3"</code> → 6</li>
          <li><code>"//;\n1;2"</code> → 3</li>
          <li><code>"-1,2"</code> → Error: negatives not allowed</li>
        </ul>
      </div>
    </div>
  );
};

export default StringCalculator;