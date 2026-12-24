import SimpleInterest from "./SimpleInterest";
import WithInterestCalculator from "./WithInterestCalculator";

const EnhancedComponent = WithInterestCalculator(SimpleInterest);
function InterestAppHoc() {
    return (
        <div>
            <h1>Interest Component</h1>
            <EnhancedComponent
                principal={10000}
                rate={5}
                time={2}
            />
        </div>
    );
}

export default InterestAppHoc;