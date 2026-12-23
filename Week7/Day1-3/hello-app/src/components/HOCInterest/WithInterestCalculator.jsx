function WithInterestCalculator(WrappedComponent) {
    return function calculateInterest(props) {
        const interest = props.principal * props.rate * props.time / 100;
        return (
            <div>
                <h3>Inside With Interest</h3>
                <WrappedComponent {...props} interest={interest} />
            </div>
        );
    } 
}

export default WithInterestCalculator;