// HOC function WithMessage is returning component
// accepts component as argument
function WithMessage(WrappedComponent) {
    return function EnhancedComponent() {
        return (
            <div>
                <h1>Welcome to React</h1>
                <WrappedComponent />
            </div>
        );
    }
}

export default WithMessage;