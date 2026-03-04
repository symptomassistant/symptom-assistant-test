import { useAuth } from "@/app/AuthContext"
import Loader from "@/ui/loader/Loader"
import type { JSX } from "react"
import { Navigate } from "react-router-dom"

const PrivateRoute = ({ children }: { children: JSX.Element }) => {
    const { user, loading } = useAuth()

    if (loading) return <Loader fullScreen size={100}/>
    if (!user) return <Navigate to="/auth" replace />

    return children
}

export default PrivateRoute