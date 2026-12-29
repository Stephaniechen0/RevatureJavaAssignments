// redux store is central maintainer of application
import { createStore } from 'redux';

// first step: initialize initialstate
const initialState = { count : 0 };

// create reducer function, determines how application state changes based on dispatch action
const counterReducer = (state=initialState, action) => {
    switch(action.type) {
        case 'INCREMENT':
            return { count: state.count + 1 }
        case 'DECREMENT':
            return { count: state.count - 1 }
        case 'RESET':
            return { count: 0 }
        default:
            return state;
    } 
}

// third step: create store
const store = createStore(counterReducer);

export default store;