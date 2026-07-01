import { useState } from "react";
import api from "../api/axios";
import { Link, useNavigate } from "react-router-dom";

function Register() {

    const navigate = useNavigate();

    const [student, setStudent] = useState({

        name: "",
        email: "",
        pwd: "",
        phone: ""

    });

    const handleChange = (e) => {

        setStudent({
            ...student,
            [e.target.name]: e.target.value
        });

    };

    const register = async () => {

        try {

            await api.post("/register", student);

            alert("Registration Successful");

            navigate("/");

        } catch (err) {

            alert("Registration Failed");

        }

    };

    return (

        <div className="container">

            <h2>Register</h2>

            <input
                name="name"
                placeholder="Name"
                onChange={handleChange}
            />

            <input
                name="email"
                placeholder="Email"
                onChange={handleChange}
            />

            <input
                name="pwd"
                type="password"
                placeholder="Password"
                onChange={handleChange}
            />

            <input
                name="phone"
                placeholder="Phone"
                onChange={handleChange}
            />

            <button onClick={register}>
                Register
            </button>

            <br />

            <Link to="/">Already have account?</Link>

        </div>

    );

}

export default Register;