import type { ReactNode } from "react"
import type React from "react"
import { useAuth } from "./AuthContext"
import { Navigate } from "react-router-dom"

const ProtectedAuthRoute: React.FC<{ children: ReactNode }> = ({ children }) => {
    const { user } = useAuth()

    if (user) {
        return <Navigate to="/chats" replace />
    }

    return children;
}

export default ProtectedAuthRoute