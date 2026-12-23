interface EmployeeProps {
    id: number;
    name: string;
    department: string;
    salary: number;
}

function Employee(props: EmployeeProps) {
    return (
        <div>
            <h2>Employee Detail</h2>
            <h3>ID: {props.id}</h3>
            <h3>NAME: {props.name}</h3>
            <h3>DEPARTMENT: {props.department}</h3>
            <h3>SALARY: {props.salary}</h3>
        </div>
    );
}

export default Employee;