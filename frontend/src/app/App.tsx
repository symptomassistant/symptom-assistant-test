import { BrowserRouter, Navigate, Route, Routes } from "react-router-dom"
import AuthProvider from "./AuthProvider"
import HomePage from "@/pages/home/HomePage"
import PrivateRoute from "./PrivateRoute"
import LoginPage from "@/pages/login/LoginPage"
import ProtectedAuthRoute from "./ProtectedAuthRoute"
import NotFoundPage from "@/pages/notFound/NotFoundPage"

const App = () => {
    return (
        <BrowserRouter>
            <AuthProvider>
                <Routes>
                    <Route path="/" element={<Navigate to="/chats" />} />
                    <Route path="/auth" element={
                        <ProtectedAuthRoute>
                            <LoginPage />
                        </ProtectedAuthRoute>
                    } />
                    <Route path="/chats/:chatId?" element={<PrivateRoute><HomePage /></PrivateRoute>} />
                    <Route path="*" element={<NotFoundPage />} />
                </Routes>
            </AuthProvider>
        </BrowserRouter>
    )
}

export default App