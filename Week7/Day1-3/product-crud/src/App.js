import './App.css';
import Home from './components/Home/Home';
import Product from './components/Product/Product';
import ProductAdd from './components/ProductAdd/ProductAdd';
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';
import App1 from './components/LiftingState/App1';

function App() {
  return (
    // <div>
    //   <Home></Home>
    //   <Product></Product>
    // </div>

    // <BrowserRouter>
    //   <nav>
    //     <Link to="/">Home</Link> 
    //     <span> | </span>
    //     <Link to="/products">Product List</Link>
    //     <span> | </span>
    //     <Link to="/productAdd">New Product</Link>
    //   </nav>
    //   <Routes>
    //     <Route path="/" element={<Home />}></Route>
    //     <Route path="/products" element={<Product />}></Route>
    //     <Route path="/productAdd" element={<ProductAdd />}></Route>
    //   </Routes>
    // </BrowserRouter>

    <App1 />
  );
}

// 1. install react-router-dom@6
// 2. add router imports
// 3. wrap in browser router
// 4. set up routes

export default App;
