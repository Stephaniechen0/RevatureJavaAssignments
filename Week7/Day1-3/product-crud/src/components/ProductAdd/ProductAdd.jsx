import { useState } from "react";
import { createProduct } from "../../services/ProductService";
    
function ProductAdd() {
    const [product, setProduct] = useState({
        id: '',
        pname: '',
        price: ''
    });

    const handleCreate = async() => {
    try {
        await createProduct(product);
        alert(`product added successfully.`);
        setProduct({
            id: '',
            pname: '',
            price: ''
        });
        } catch (error) {
            console.log(`Error in handleCreate: ${error}`);
        } 
    }

    return (
        <div>
            <h3>Create Product</h3>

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

            <button onClick={handleCreate}>
                Create Product
            </button>
        </div>
    );
}

export default ProductAdd;