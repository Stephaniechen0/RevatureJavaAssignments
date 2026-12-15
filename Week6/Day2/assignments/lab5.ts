export {};

interface Vehicle {
    id? : number;
    brand? : string;
    model? : string;
}

type ReqVehicle = Required<Vehicle>;
// const v : Readonly<ReqVehicle> = {id: 1, brand: "Toyota"};
const v : Readonly<ReqVehicle> = {id: 1, brand: "Toyota", model: "Corolla"};

console.log(v);

// v.brand = "Honda";

// object.freeze(): JavaScript method that prevents object from being modified