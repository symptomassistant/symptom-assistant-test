import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom"
import AuthProvider from "./AuthProvider"
import HomePage from "@/pages/home/HomePage"
import PrivateRoute from "./PrivateRoute"
import LoginPage from "@/pages/login/LoginPage"
import ProtectedAuthRoute from "./ProtectedAuthRoute"

const App = () => {
    return (
        <BrowserRouter>
            <AuthProvider>
                <Routes>
                    <Route path="/auth" element={
                        <ProtectedAuthRoute>
                            <LoginPage />
                        </ProtectedAuthRoute>
                    } />
                    <Route path="/home" element={<PrivateRoute><HomePage /></PrivateRoute>} />
                    <Route path="*" element={<Navigate to="/auth" replace />} />
                </Routes>
            </AuthProvider>
        </BrowserRouter>
    )
}

export default App