let applicationStatus = "ACTIVE";
console.log(typeof applicationStatus);
applicationStatus = "DENIED";

console.log(applicationStatus);

const env = "prod";
console.log(env);
console.log(typeof env);

const config = {
    env: "prod",
    retry: 5
}

console.log(typeof config);
console.log(config);

// error: can't assign to read only property
// as const makes type of config readonly, property becomes literal type
// config.env = "dev";

console.log(typeof config.env);