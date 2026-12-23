import { useRef, useEffect } from "react";

function useRefDemo() {
    const iElement = useRef(null);

    // useEffect(() => {
    //     iElement.current.focus();
    // })

    return (
        <div>
            <p>Username</p>
            <input type="text" ref={iElement}/>
            <button onClick={() => iElement.current.focus()}>Focus Input</button>
        </div>
    )
}

export default useRefDemo;