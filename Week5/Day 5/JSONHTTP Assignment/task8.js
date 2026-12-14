const newPost = {
    "userId": 1,
    "title": "Yahooooo Banana.",
    "body": "banana? minion. banana..." 
};

fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(newPost)
})
.then(response => {
    console.log("Status:", response.status);        // status code 201 means sucessful post
    return response.json();
})
.then(data => {
    console.log("Post:", data);
    console.log(`ID: ${data.id}`)
})
.catch(error => console.log(error.message));