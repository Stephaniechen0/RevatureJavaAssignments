import logo from './logo.svg';
import './App.css';
import Welcome from "./components/Welcome/Welcome"
import LoginStyling from './components/LoginStyling/LoginStyling'
import Login from './components/Login/Login';
import Product from './components/Product/Product';
import CounterIssue from './components/CounterIssue/CounterIssue';
import CounterClass from './components/CounterClass/CounterClass'
import CounterState from './components/CounterState/CounterState'
import UseRefDemo from './components/Ref/UseRefDemo';
import AppHoc from './components/HOCStudent/AppHoc';
import InterestAppHoc from './components/HOCInterest/InterestAppHoc';
import AppContext from './components/ContextDemo/AppContext';
import LoginControl from './components/LoginControl/LoginControl';
import LoginUncontrolled from './components/LoginUncontrolled/LoginUncontrolled';

function App() {
  return (
    <div className="App">
      {/* <h1>Home Page</h1>
      <Welcome></Welcome>
      <LoginStyling></LoginStyling>
      <Login username="admin" password="whatever"></Login>
      <Product></Product>
      <CounterIssue></CounterIssue>
      <CounterClass></CounterClass>
      <CounterState></CounterState> */}
      {/* <UseRefDemo />\ */}
      {/* <InterestAppHoc></InterestAppHoc> */}
      {/* <AppContext></AppContext> */}
      {/* <LoginControl></LoginControl> */}
      <LoginUncontrolled></LoginUncontrolled>
    </div>
  );
}

export default App;
