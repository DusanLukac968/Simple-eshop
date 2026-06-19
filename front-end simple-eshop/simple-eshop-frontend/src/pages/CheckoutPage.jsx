import { useState } from "react";
import { useCart } from "../context/CartContext";

import "../styles/CartStyles.css";



function CheckoutPage() {

    const {cart, totalPrice} = useCart();

    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const [paymentMethod, setPaymentMethod] = useState("COD");
    const [firstName, setFirstName] = useState("");
    const [lastName, setLastName] = useState("");
    const [street, setStreet] = useState("");
    const [city, setCity] = useState("");
    const [zipCode, setZipCode] = useState("");
    const isValidPhoneNumber = (phone) => {
        return /^[0-9+]+$/.test(phone);
    };

    const isValidStreet = (street) => {
        return /\d/.test(street);
    };

    const isValidEmail = (email) => {
        return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
    };

    const handleOrder = async ()=> {

        //Validation
        if(!email.trim() || !phone.trim() || !firstName.trim() || !lastName.trim() || !street.trim() || !zipCode.trim() || !city.trim()) {
            alert("Please, fill up all informations below.");
            return;
        }

        if(!isValidEmail(email)){
            alert("Incorrect email format!");
            return;
        }

        if(!isValidPhoneNumber(phone)){
            alert("Incorrect format of phone number!");
            return;
        }

        if(!isValidStreet(street)){
            alert("Incorrect street format(must include house numbwer)!");
            return;
        }

        if(cart.length === 0) {
            alert("Cart is empty!")
            return;
        }
        try{
            const response = await fetch("http://localhost:8080/api/orders", {
                method :"POST",
                headers: {
                    "Content-Type" : "application/json"
                },
                body: JSON.stringify({
                    email,
                    phone,
                    paymentMethod,
                    firstName,
                    lastName,
                    zipCode,
                    street,
                    city,
                    items: cart.map(item => ({
                        productId : item.id,
                        quantity : item.quantity
                    }))
                })
            });

            if(!response.ok){
                throw new Error("Order failed");
            }

            alert("Order Successful");
        } catch (err) {
            console.error(err);
            alert("Faulty order!")
        }
    };



    return(
        <div className="cart-container">
            <div className="container-left-side">
                
                <h1>Delivery details</h1>

                <h3>Total: {totalPrice}</h3>
                <h2>Personal informations</h2>
                <h3>Name:</h3>
                <input 
                    type="name"
                    placeholder="Name"
                    value = {firstName}
                    onChange={(e) => setFirstName(e.target.value)} />
                <div>
                    <h3>Surname:</h3>
                    <input 
                        type="surname"
                        placeholder="Surname"
                        value={lastName}
                        onChange={(e) => setLastName(e.target.value)} />
                </div>
                <div>
                    <h3>Email:</h3>
                    <input
                        type="email"
                        placeholder="Email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}/>
                </div>    
                <div>
                    <h3>Phone Number:</h3>
                    <input
                        type="text"
                        placeholder="Phone number"
                        value={phone}
                        onChange={(e)=>setPhone(e.target.value)} />
                </div>
                <h2>Adress</h2>
                <div>
                    <h3>Street name and house number:</h3>
                    <input 
                        type="text"
                        placeholder="Street"
                        value={street}
                        onChange={(e)=>setStreet(e.target.value)} />
                </div> 
                <div>
                    <h3>City:</h3>
                    <input
                        type="text"
                        placeholder="city"
                        value={city}
                        onChange={(e)=>setCity(e.target.value)} />
                </div>

                <div>
                    <h3>Zip code:</h3>
                    <input
                        type="text"
                        placeholder="zipCode"
                        value={zipCode}
                        onChange={(e)=>setZipCode(e.target.value)}/>
                </div>
                

                <select
                    value={paymentMethod}
                    onChange={(e) => setPaymentMethod(e.target.value)} >
                    <option value="COD">Pay at delivery</option>
                    <option value="CARD">Pay by card</option>
                </select>

                <button onClick={handleOrder}>Finish order</button>
        </div>
    
        
        <div className="container-right-side">
            <h3>Cart 🛒</h3>

            {cart.length === 0 ? (<p>Cart is empty :/</p>) : (
                <>
                    <div className="clart-items">
                        {cart.map(item => (
                            <div key={item.id} className="cart-item">
                                <div>
                                    <h3>{item.name}</h3>
                                    <span>{item.quantity} pcs</span>
                                    <p>{item.price} €</p>
                                </div>
                            </div>
                        ))}
                    </div>
                    <h2 className="total">Total: {totalPrice} €</h2>                    
                </>
            )}
        </div>
    </div>
    );
}

export default CheckoutPage;