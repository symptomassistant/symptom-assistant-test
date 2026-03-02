import api from "@/lib/axios"
import type { LoginCredentialsDto, SignUpCredentialsDto } from "@/types/auth"
import type { User } from "@/types/user"

export const getUser = async (): Promise<User> => {
    const { data } = await api.get<User>('/user/me')
    return data
}

export const login = async (credentials: LoginCredentialsDto) => {
    await api.post<User>('/auth/login', credentials)
}

export const logout = async () => {
    await api.post('auth/logout')
}

export const signUp = async (credentials: SignUpCredentialsDto): Promise<User> => {
    const { data } = await api.post<User>('/auth/sign-up', credentials)
    return data
}