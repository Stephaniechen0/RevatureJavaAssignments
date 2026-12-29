import {configureStore} from '@reduxjs/toolkit';
import counterReducer from '../features/Counter/CounterSlice';

// redux store to maintain application global state
const store = configureStore({
    reducer: {
        // register counterReducer specified with key "counter"
        counter: counterReducer
    }
});

export default store;