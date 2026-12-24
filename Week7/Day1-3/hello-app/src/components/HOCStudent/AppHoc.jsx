import Student from "./Student";
import WithMessage from "./WithMessage";

const EnhancedComponent = WithMessage(Student);
function AppHoc() {
    return (
        <div>
            <h2>Higher Order Component Demo</h2>
            <EnhancedComponent />
        </div>
    );
}

export default AppHoc;