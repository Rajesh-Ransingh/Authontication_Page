import { useState } from "react";
import api from "../api/axios";
import { Link, useNavigate } from "react-router-dom";

function Login() {

    const navigate = useNavigate();

    const [login, setLogin] = useState({

        email: "",
        pwd: ""

    });

    const handleChange = (e) => {

        setLogin({
            ...login,
            [e.target.name]: e.target.value
        });

    };

    const loginUser = async () => {

        try {

            const response = await api.post("/login", login);

            localStorage.setItem("token", response.data);

            navigate("/dashboard");

        } catch (err) {

            alert("Invalid Credentials");

        }

    };

    return (

        <div className="container">

            <h2>Login</h2>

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

            <button onClick={loginUser}>
                Login
            </button>

            <br />

            <Link to="/register">Create Account</Link>

        </div>

    );

}

export default Login;