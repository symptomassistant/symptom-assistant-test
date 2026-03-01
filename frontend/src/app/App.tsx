import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom"
import AuthProvider from "./AuthProvider"
import MainPage from "@/pages/MainPage"
import LoginForm from "@/features/auth/components/loginForm/LoginForm"
import PrivateRoute from "./PrivateRoute"

const App = () => {
    return (
        <BrowserRouter>
            <AuthProvider>
                <Routes>
                    <Route path="/login" element={<LoginForm />} />
                    <Route path="/home" element={<PrivateRoute><MainPage /></PrivateRoute>} />
                    <Route path="*" element={<Navigate to="/login" replace />} />
                </Routes>
            </AuthProvider>
        </BrowserRouter>
    )
}

export default App