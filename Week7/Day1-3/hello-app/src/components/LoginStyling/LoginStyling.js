import { LoginStylingWrapper } from './LoginStyling.styled';

const LoginStyling = () => (
   <LoginStylingWrapper data-testid="LoginStyling">
      LoginStyling Component
      <br></br>
      Username: <input type="text" value="admin"></input>
      <br></br>
      Password: <input type="password" value="adminpass"></input>
      <br></br>
      <button Variant="warning"></button>
   </LoginStylingWrapper>
);

export default LoginStyling;
