import { useState, useEffect } from "react";
import { useParams } from "react-router-dom";
import "../styles/ProductDetailPage.css";
import { useCart } from "../context/CartContext"

function ProductDetailPage(){

    const { id } = useParams();
    const [product, setProduct] = useState(null);
    const { addToCart} = useCart();

    useEffect(() => {
        fetch(`http://localhost:8080/api/products/${id}`)
        .then(res => res.json())
        .then(data => setProduct(data));
    }, [id]);



    if(!product){
        return <h1>Loading...</h1>;
    }

    return(
        <div>
            <h1 className="product-name">{product.name}</h1>
            <div className="product-detail">
                <div className="product-detail-left">
                    <img className="img" src={product.imageUrl || "https://via.placeholder.com/300"} alt={product.name}></img>
                </div>
                <div className="product-detail-right">
                    <p className="description">{product.description}</p>
                    <h3 className="price">{product.price} €</h3>
                </div>
                <button onClick={() => addToCart(product)}>Add to cart</button>
            </div>
            
        </div>
    );
}

export default ProductDetailPage;