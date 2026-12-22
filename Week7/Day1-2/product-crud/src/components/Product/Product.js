import { useState, useEffect } from "react";
import { deleteProductById, getAllProducts, getProductById, updateProduct } from "../../services/ProductService";
import './Product.css'

// const Product = () => {
//     return (
//         <h2>Product Component</h2>
//     );
// }

function Product() {
    // declaring array of items to store product objects
    // const items = [
    //     {id: 1, pName: 'Laptop', price: 800},
    //     {id: 2, pName: 'Phone', price: 700},
    //     {id: 3, pName: 'Headphones', price: 600},
    //     {id: 4, pName: 'Sandwich', price: 10}
    // ];
    // const [products, setProducts] = useState(items);

    const [products, setProducts] = useState([]);
    const [product, setProduct] = useState({
        id: '',
        pname: '',
        price: ''
    });

    const loadProducts = async() => {
        try {
            const res = await getAllProducts();
            setProducts(res || []);
        } catch (error) {
            console.log(`Error fetching product: ${error}`);
        }        
    }

    // useEffect is useful when you want to execute operation automatically after component renders
    useEffect(() => {
        loadProducts();
    }, []);
    // useEffect(() => {}), one arg: after every render
    // useEffect(() => {}, []), empty array: after initial render
    // useEffect(() => {}, [id]), one specific id: after initial render and whenever id changes

    const handleEdit = async(id) => {
        // alert(`edit product id: ${id}`);

        try {
            const data = await getProductById(id);
            setProduct(data);
        } catch (error) {
            console.log(`Error in handleEdit: ${error}`);
        } 
    }

    const handleUpdate = async() => {
        if (!product.id) {
            alert(`please select product to be updated`);
            return;
        }
        
        try {
            await updateProduct(product.id, product);
            alert(`product updated successfully.`);
            setProduct({
                id: '',
                pname: '',
                price: ''
            });
            loadProducts();
        } catch (error) {
            console.log(`Error in handleUpdate: ${error}`);
        } 
    }
    
    const handleDelete = async(id) => {
        // keep only items where id doesn't match provided id
        // const deleteProducts = products.filter((p) => p.id !== id);
        
        // reset the values of product to reflect changes automatically in react component
        // using state
        // setProducts(deleteProducts);
        // console.log(deleteProducts);

        console.log(`dleeting product id: ${id}`);
        await deleteProductById(id);
        alert('product deleted successfully');
        loadProducts();
    }

    return (
        <div>
            <h2>Product List</h2>
            <div>
                <h3>Edit Product</h3>

                <input
                    type="text"
                    placeholder="Product Name"
                    value={product.pname}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            pname: e.target.value
                        })
                    }
                />

                <input
                    type="number"
                    placeholder="Price"
                    value={product.price}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            price: e.target.value
                        })
                    }
                />

                <button onClick={handleUpdate}>
                    Update Product
                </button>
            </div>
            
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
                            <td>{p.pname}</td>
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