import axios from 'axios';

const API_URL = 'http://localhost:3001';

export const getAllProducts = async () => {
    let response = await axios.get(`${API_URL}/products`);
    return response.data; 
}

export const getProductById = async(id) => {
    // http://localhost:3001/products/1
    let response = await axios.get(`${API_URL}/products/${id}`);
    return response.data; 
}

export const deleteProductById = async(id) => {
    console.log('delete called');
    return await axios.delete(`${API_URL}/products/${id}`); 
}

export const updateProduct = async(id, updatedProduct) => {
    console.log(`updating product id ${id}, product: ${JSON.stringify(updatedProduct)}`);
    return await axios.put(`${API_URL}/products/${id}`, updatedProduct); 
}

export const createProduct = async (product) => {
    console.log("Creating Product: " + JSON.stringify(product));
    return await axios.post(`${API_URL}/products`, product);
};