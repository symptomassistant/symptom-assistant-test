import { getUser } from "@/api/auth"
import type { User } from "@/types/user"
import { useEffect, useState, type ReactNode } from "react"
import { login as loginApi, logout as logoutApi, signUp as signUpApi } from "@/api/auth"
import { AuthContext } from "@/app/AuthContext"
import type { LoginCredentialsDto, SignUpCredentialsDto } from "@/types/auth"
import axios from "axios"

const AuthProvider = ({ children }: { children: ReactNode }) => {
    const [user, setUser] = useState<User | null>(null)
    const [loading, setLoading] = useState(true)

    useEffect(() => {
        getUser()
            .then(u => setUser(u))
            .catch(() => setUser(null))
            .finally(() => setLoading(false))
    }, [])

    const login = async (credentials: LoginCredentialsDto) => {
        await loginApi(credentials)
        const u = await getUser()
        setUser(u)
        setLoading(false)
    }

    const logout = async () => {
        await logoutApi()
        setUser(null)
        setLoading(false)
    }

    const signUp = async (credentials: SignUpCredentialsDto) => {
        try {
            const u = await signUpApi(credentials)
            setUser(u)
        } catch (err) {
            if (axios.isAxiosError(err)) {
                if (err.response?.status === 409) {
                    throw new Error('Такой пользователь уже существует')
                }
                throw new Error(err.response?.data?.detail || 'Ошибка регистрации')
            }
            throw err
        } finally {
            setLoading(false)
        }
    }

    return (
        <AuthContext.Provider value={{ user, loading, login, logout, signUp }}>
            {children}
        </AuthContext.Provider>
    )
}

export default AuthProvider