import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import "../styles/CategoryPage.css";

function CategoryPage(){
    const {id} = useParams();
    const [products, setProducts] = useState([]);
    const [categoryName, setCategoryName] = useState("");
    const navigate = useNavigate();
    
    useEffect(() => {
        fetch(`http://localhost:8080/api/products/category/${id}`)
        .then(res => res.json())
        .then(data => setProducts(data))

        fetch(`http://localhost:8080/api/categories/${id}`)
        .then(res => res.json())
        .then(data => setCategoryName(data.name));
    }, [id]);

    return (
        <div>
            <h1 className="title-category-page">{categoryName}</h1>

            <div className="grid">
                {products.map(product => (
                    <div key={product.id} className="grid-card" onClick={() => navigate(`/product/${product.id}`)}> 
                        <img src={product.imageUrl || "https://via.placeholder.com/200"}  alt={product.name}/>
                        <h3>{product.name}</h3>
                        <p>{product.description}</p>
                        <p>{product.price} €</p>
                    </div>
            ))}
            </div>
        </div>
    );
}

export default CategoryPage;