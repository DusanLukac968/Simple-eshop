import React from "react";
import { Link } from "react-router-dom";
import { useCart } from "../context/CartContext";

function NavBar(){

    const { totalCount }  = useCart(); 
    return(
        <nav className="nav">
            <h2>Simple E-shop</h2>
            <div>
                <a href="/" style={{color:"white", marginRight:"15px"}}>Home</a>
                <a href="/products" style= {{color:"white", marginRight:"15px"}}>Products</a>
            </div>
            <div>
                <Link to="/cart">🛒 ({totalCount}) </Link>
            </div>
        </nav> 
    )
}

export default NavBar; 