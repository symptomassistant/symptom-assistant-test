import type { User, UserRole } from "./user";

export interface AuthContextType {
    user: User | null,
    loading: boolean,
    login: (credentials: LoginCredentialsDto) => Promise<void>,
    logout: () => Promise<void>,
    signUp: (credentials: SignUpCredentialsDto) => Promise<void>
}

export interface LoginCredentialsDto {
    username: string,
    password: string
}

export interface SignUpCredentialsDto {
    username: string,
    password: string,
    role: UserRole
}