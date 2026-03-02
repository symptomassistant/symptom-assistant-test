import { useAuth } from "@/app/AuthContext"
import type { JSX } from "react"
import { Navigate } from "react-router-dom"

const PrivateRoute = ({ children }: { children: JSX.Element }) => {
    const { user, loading } = useAuth()

    if (loading) return <div>Загрузка...</div>
    if (!user) return <Navigate to="/login" replace />

    return children
}

export default PrivateRoute