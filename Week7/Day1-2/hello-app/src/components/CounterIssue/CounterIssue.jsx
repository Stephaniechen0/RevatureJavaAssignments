// no react rendering is being done here
function CounterIssue() {
    let count = 0;
    function Increment() {
        count++;
        console.log(count);
    }

    return (
        <div>
            <h2>{count}</h2>
            <button onClick={Increment}>Increment</button>
        </div>
    );
}

export default CounterIssue;