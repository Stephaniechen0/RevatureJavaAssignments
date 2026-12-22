import {useState} from 'react';

// FUNCTION component state
function CounterState() {
    // useState is React Hook used to manage state inside functional components
    // creates state variable count and initializes with value 0
    // setCount is method to change count value
    const [count, setCount] = useState(0);

    const increment = () => {
        setCount(count + 1);
        console.log(count);
    }

    const decrement = () => {
        setCount(count - 1);
        console.log(count);
    }
    const reset = () => {
        setCount(0);
        console.log(count);
    }

    return (
        <div>
            <h2>Counter Using Functional Component</h2>
            <h3>Count: {count}</h3>
            <button onClick={increment}>Increment</button>
            <button onClick={decrement}>Decrement</button>
            <button onClick={reset}>Reset</button>
        </div>
    )
}

export default CounterState;