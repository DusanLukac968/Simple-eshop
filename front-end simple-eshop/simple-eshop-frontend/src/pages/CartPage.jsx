import { useState } from "react";
import { useCart } from "../context/CartContext";
import { useNavigate } from "react-router-dom";
import "../styles/CartStyles.css";

function CartPage(){
    const { totalPrice, cart, increase, decrease, remove, } = useCart();
    const navigate = useNavigate();

    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const [paymentMethod, setPaymentMethod] = useState("COD");
    const [firstName, setFirstName] = useState("");
    const [lastName, setLastName] = useState("");
    const [street, setStreet] = useState("");
    const [city, setCity] = useState("");
    const [zipCode, setZipCode] = useState("");

    return (
        <div className="cart-container">
            <h1>Cart 🛒</h1>

            {cart.length === 0 ? (<p>Cart is empty :/</p>) : (
                <>
                    <div className="clart-items">
                        {cart.map(item => (
                            <div key={item.id} className="cart-item">
                                <div>
                                    <h3>{item.name}</h3>
                                    <p>{item.price} €</p>
                                </div>

                                <div className="cart-controls">
                                    <button onClick={() => decrease(item.id)}>-</button>
                                    <span>{item.quantity}</span>
                                    <button onClick={() => increase(item.id)}>+</button>
                                </div>

                                <button className="remove-button" onClick={() => remove(item.id)}>x</button>
                            </div>
                        ))}
                    </div>
                    <h2 className="total">Total: ({totalPrice}) €</h2>

                    <button onClick={()=> navigate("/checkout")}>Continue your order</button>

                    
                </>
            )}
        </div>
    );

}

export default CartPage;