import Child from './Child';
import { UserContext } from "./UserContext";

function AppContext() {
    const username = "helen";
    return (
        <div>
            <h2>AppContext Component</h2>
            {/* Provide data to UserContext */}
            <UserContext.Provider value={username}>
                <Child/>
            </UserContext.Provider>
        </div>
    );
}

export default AppContext;