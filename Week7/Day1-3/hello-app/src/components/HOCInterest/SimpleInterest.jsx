function SimpleInterest(props) {
    return (
        <div>
            <h1>Simple Interest</h1>
            <h3>Principal: {props.principal}</h3>
            <h3>Rate: {props.rate}</h3>
            <h3>Time: {props.time}</h3>
            <h3>Interest: {props.interest}</h3>
        </div>
    );
}

export default SimpleInterest;