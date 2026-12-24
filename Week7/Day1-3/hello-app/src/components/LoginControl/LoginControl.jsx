import { useState } from "react";

function  LoginControl() {
    // declare state variables
    const [Username, setUsername] = useState('');
    const [Password, setPassword] = useState('');
    
    const handleSubmit = (e) => {
        e.preventDefault();
        alert(`username: ${Username}, password: ${Password}`);
    }

    const handleUsernameChange = (e) => {
        setUsername(e.target.value);
    }

    const handlePasswordChange = (e) => {
        setPassword(e.target.value);
    }

    return (
        <div>
            <h2>Login - Controlled Form</h2>
            <form onSubmit={handleSubmit}>
                <div>
                    <label>Username:</label>
                    {/* populate input data with state variables */}
                    <input type="text"
                    placeholder="Enter Username"
                    onChange={handleUsernameChange}
                    />
                </div>
                <br />
                <div>
                    <label>Password:</label>
                    <input type="text" 
                    placeholder="Enter Password"
                    onChange={handlePasswordChange}
                    />
                </div>
                <br />
                <div>
                    <button type="submit">Submit</button>
                </div>
            </form>
        </div>
    );
}

export default LoginControl;