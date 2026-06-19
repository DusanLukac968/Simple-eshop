import { createContext, useContext, useState, useEffect } from "react";

const CartContext  = createContext();

export const CartProvider = ({ children }) => {

    const [cart, setCart] =useState(() => {
        return JSON.parse(localStorage.getItem("cart") || []);
    });

    useEffect(() => {localStorage.setItem("cart", JSON.stringify(cart));
    }, [cart]); 

    //loading from localStorage
    useEffect(() => {
        const saved = JSON.parse(localStorage.getItem("cart")) || [];
        setCart(saved);
    }, []);

    useEffect(() => {
        localStorage.setItem("cart", JSON.stringify(cart));
    }, [cart]);
    //add
    const addToCart = (product) => {
        setCart(prev => {
            const existing = prev.find(p => p.id === product.id);

            if (existing) {
                return prev.map(p => p.id === product.id ? {...p, quantity: p.quantity + 1} : p );
            }

            return [...prev, { ...product, quantity: 1}];
        });
    };

    //decrease
    const decrease = (id) => {
        setCart(prev => prev.map(p => p.id === id ? { ...p, quantity: Math.max(1, p.quantity -1)} :p));
    };

    //increase
    const increase = (id) => {
        setCart(prev => prev.map(p => p.id === id ? { ...p, quantity: p.quantity + 1} :p) );
    };

    //remove
    const remove = (id) => {
        setCart(prev => prev.filter(p => p.id !== id));
    };

    //total price
    const totalPrice = cart.reduce((sum, item) => sum + item.price * item.quantity, 0);

    //total count 
    const totalCount = cart.reduce((sum, item) => sum + item.quantity, 0);

    

    return (
        <CartContext.Provider value={{
            cart,
            addToCart,
            remove,
            increase,
            decrease,
            totalCount,
            totalPrice
        }}> {children}
        </CartContext.Provider>
    );
}

export const useCart = () => useContext(CartContext);