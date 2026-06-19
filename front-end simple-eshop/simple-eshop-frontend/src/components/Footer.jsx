import React from "react";
import "../styles/common.css";
import "../styles/footer.css";
function Footer(){
    return(
        <footer className="footer">
            <div className="footer-top">
                <div className="footer-left">
                    <p>Contact:</p>
                    <p> tel:+121432224</p>
                    <p>Email:</p>
                    <p>asd@email.com</p>
                </div>
                <div className="footer-right">
                    <p>Adress:</p>
                    <p>Street 12313</p> 
                    <p>1213 09</p>
                </div>
                
            </div>
            <div className="footer-bottom">
                <p>Simple Eshop  © 2026</p>
            </div>
        </footer>
    )
}

export default Footer;