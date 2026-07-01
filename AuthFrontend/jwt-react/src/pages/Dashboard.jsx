import { useEffect, useState } from "react";
import api from "../api/axios";
import { useNavigate } from "react-router-dom";

function Dashboard() {

    const navigate = useNavigate();

    const [message, setMessage] = useState("");

    useEffect(() => {

        loadDashboard();

    }, []);

    const loadDashboard = async () => {

        try {

            const response = await api.get("/dashboard");

            setMessage(response.data);

        } catch {

            localStorage.removeItem("token");

            navigate("/");

        }

    };

    const logout = () => {

        localStorage.removeItem("token");

        navigate("/");

    };

    return (

        <div className="container">

            <h2>Dashboard</h2>

            <h3>{message}</h3>

            <button onClick={logout}>
                Logout
            </button>

        </div>

    );

}

export default Dashboard;