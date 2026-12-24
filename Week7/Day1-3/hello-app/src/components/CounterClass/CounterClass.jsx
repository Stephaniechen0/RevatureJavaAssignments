import React, { Component } from "react";

// const { Component } = require("react");
// CLASS component state using this.state and this.setState
class CounterClass extends Component {
    constructor(props) {
        super(props);

        // put variable inside state to be reflected in react
        this.state = {
            count : 0
        }
    }

    increment = () => {
        // cannot be incremented directly, use this.state.variable
        this.setState({
            count : this.state.count + 1
        });
    }

    decrement = () => {
        // cannot be incremented directly, use this.state.variable
        this.setState({
            count : this.state.count - 1
        });
    }

    reset = () => {
        // cannot be incremented directly, use this.state.variable
        this.setState({
            count : 0
        });
    }

    render() {
        return (
            <div>
                <h2>Class Component Counter</h2>
                <h3>{this.state.count}</h3>

                <button onClick={(this.increment)}>Increment</button>
                <button onClick={(this.decrement)}>Decrement</button>
                <button onClick={(this.reset)}>Reset</button>
            </div>
        )
    }
}

export default CounterClass;