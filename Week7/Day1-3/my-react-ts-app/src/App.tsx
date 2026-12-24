import React from 'react';
import logo from './logo.svg';
// import './App.css';
import Employee from './components/Employee/Employee';
import EmployeeState from './components/Employee/EmployeeState';
import Login from './components/Login/Login';

function App() {
  // props need to match the required types and amount of values
  return (
    <div className="App">
      <Employee
        id={100}
        name="Eric"
        department="IT"
        salary={12000}
      />  
      <Employee
        id={101}
        name="Ber"
        department="CS"
        salary={13000}
      />  
      <Employee
        id={102}
        name="Nam"
        department="HR"
        salary={10000}
      />  
      <EmployeeState
        id={100}
        name="Eric"
        department="IT"
        salary={12000}
      />  
      <EmployeeState
        id={101}
        name="Ber"
        department="CS"
        salary={13000}
      />  
      <EmployeeState
        id={102}
        name="Nam"
        department="HR"
        salary={10000}
      />  
      <Login username="demoUser" password="demoPassword" />;
    </div>
  );
}

export default App;
