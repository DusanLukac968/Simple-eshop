import React, {useEffect, useState} from "react";
import "../styles/common.css";
import { useNavigate } from "react-router-dom";

function HomePage(){
    const [categories, setCategories] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        fetch("http://localhost:8080/api/categories")
        .then(res => res.json())
        .then(data => setCategories(data))
        .catch(err => console.error(err));
    }, []);
    return (
        <div>
            <h1  className="title">Categories</h1>

            <div className="categories-grid">
                {categories.map(category => (
                    <div key={category.id}
                    className="category-card"
                    onClick={() => navigate(`/category/${category.id}`)}>
                        <h3>{category.name}</h3>
                    </div>
                ))}
            </div>
            
        </div>
    );
}

export default HomePage;