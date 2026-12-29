import { useDispatch, useSelector } from 'react-redux';
import { increment, decrement, reset } from '../../features/Counter/CounterSlice';

const Counter = () => {
    const count = useSelector((state) => state.counter.count);
    const dispatch = useDispatch();

    return (
        <div>
            <h2>Redux Counter</h2>
            <h3>Count: {count}</h3>
            <button onClick={() => dispatch(increment())}>INCREMENT</button>
            <button onClick={() => dispatch(decrement())}>DECREMENT</button>
            <button onClick={() => dispatch(reset())}>RESET</button>
        </div>
    );
}

export default Counter;