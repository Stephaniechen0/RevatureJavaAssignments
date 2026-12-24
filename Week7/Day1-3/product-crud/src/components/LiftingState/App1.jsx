import { useState } from "react";
// {} are used for importing non-default

import LoginLiftingState from "./LiftingState";
import Welcome from "./Welcome";

function App1() {
    const [username, setUsername] = useState("Steph");
    return (
        <div>
            <h2>App1 Component</h2>
            <LoginLiftingState username={username} setUsername={setUsername}></LoginLiftingState>
            <Welcome username={username}/>
        </div>
    );
}

export default App1;