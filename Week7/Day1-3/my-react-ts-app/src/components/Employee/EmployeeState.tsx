import React from 'react';
import { useState } from 'react';

interface EmployeeProps {
    id: number;
    name: string;
    department: string;
    salary: number;
}

function EmployeeState(props: EmployeeProps) {
    const [Employee, setEmployee] = useState<EmployeeProps>(props);
    
    const updateName = () => {
        setEmployee(
            {
                ...Employee,
                name: 'Bob'
            }
        )
    }

    const updateDepartment = () => {
        setEmployee(
            {
                ...Employee,
                department: 'Engineering'
            }
        )
    }

    const updateSalary = () => {
        setEmployee(
            {
                ...Employee,
                salary: 1000
            }
        )
    }

    return (
        <div>
            <h2>Employee Detail</h2>
            <h3>ID: {Employee.id}</h3>
            <h3>NAME: {Employee.name}</h3>
            <h3>DEPARTMENT: {Employee.department}</h3>
            <h3>SALARY: {Employee.salary}</h3>

            <button onClick={updateName}>Update Name</button>
            <button onClick={updateDepartment}>Update Department</button>
            <button onClick={updateSalary}>Update Salary</button>
        </div>
    );
}

export default EmployeeState;