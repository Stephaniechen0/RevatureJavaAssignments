import { useState } from "react";

// const Product = () => {
//     return (
//         <h2>Product Component</h2>
//     );
// }

function Product() {
    // declaring array of items to store product objects
    const items = [
        {id: 1, pName: 'Laptop', price: 800},
        {id: 2, pName: 'Phone', price: 700},
        {id: 3, pName: 'Headphones', price: 600},
        {id: 4, pName: 'Sandwich', price: 10}
    ];
    
    const [products, setProduct] = useState(items);

    const handleEdit = (id) => {
        alert('edit product id: ${id}');
    }
    
    const handleDelete = (id) => {
        // keep only items where id doesn't match provided id
        const deleteProducts = products.filter((p) => p.id !== id);

        // reset the values of product to reflect changes automatically in react component
        // using state
        setProduct(deleteProducts);
        console.log(deleteProducts);
    }

    return (
        <div>
            <h2>Product List</h2>
            <table border="1" cellPadding="10">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map((p) => (
                        <tr key={p.id}>
                            <td>{p.id}</td>
                            <td>{p.pName}</td>
                            <td>{p.price}</td>
                            <td>
                                <button onClick={() => handleEdit(p.id)}>
                                    Edit
                                </button> 
                                <button onClick={() => handleDelete(p.id)}>
                                    Delete
                                </button> 
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

export default Product;