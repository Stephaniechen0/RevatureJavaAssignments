import { useRef } from "react";

function LoginUncontrolled() {
    // initialize a reference to refer to DOM elements, initially NULL
    const usernameRef = useRef(null);
    const passwordRef = useRef(null);

    const handleSubmit = (e) => {
        e.preventDefault();
        // refer DOM element usernameRef which is pointing to username input DOM element
        // get current value
        const username = usernameRef.current.value;
        const password = passwordRef.current.value;
        alert(`logged in, username: ${username}, password: ${password}`);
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
                    ref={usernameRef}
                    />
                </div>
                <br />
                <div>
                    <label>Password:</label>
                    <input type="text" 
                    placeholder="Enter Password"
                    ref={passwordRef}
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

export default LoginUncontrolled;