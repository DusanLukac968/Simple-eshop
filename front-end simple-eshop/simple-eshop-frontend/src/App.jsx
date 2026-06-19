import NavBar from './components/Navbar';
import Footer from './components/Footer';
import './styles/common.css';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';

import './App.css'
import HomePage from './pages/HomePage';
import CategoryPage from './pages/CategoryPage';
import ProductDetailPage from './pages/ProductDetailPage';
import CartPage from "./pages/CartPage";
import CheckouPage from "./pages/CheckoutPage";
function App() {

  return(
    <div className='container'>
      <NavBar/>
      <main>
        <Routes>
          <Route path="/" element={<HomePage/>} />
          <Route path="/category/:id" element={<CategoryPage/>} />
          <Route path="/product/:id" element={<ProductDetailPage/>}/>
          <Route path="/cart" element={<CartPage/>} />
          <Route path='/checkout' element={<CheckouPage/>} />
        </Routes>
      </main>
      <Footer/>
    </div>
    
  )
}

export default App
