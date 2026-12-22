import Button from "react-bootstrap/Button";
import './Login.css';

// function Login(props) {
//     return (
//         <div>
                // <h1> Login Component</h1>
                // Username <input type = "text" value ={props.username}/>
//             <br></br>
//             Password <input type = "text" value ={props.password}/>
//         </div>
//     );
// }

const Login = ({username, password}) => {
    return (
        <div>
            <h1> Login Component</h1>
            Username <input type = "text" value ={username}/>
            <br></br>
            Password <input type = "text" value ={password}/>
            <br></br>
            <Button variant="primary">Login</Button>
            <Button variant="success">Sign In</Button>
            <Button variant="warning">Register</Button>
            <br></br>
            <div className="red-text large-text">Thanks to Connect</div>
        </div>
    );
}
export default Login;