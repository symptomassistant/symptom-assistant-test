import { useForm, type SubmitHandler } from "react-hook-form";
import * as z from 'zod';
import { zodResolver } from "@hookform/resolvers/zod";
import SubmitButton from "@/ui/btn/SubmitButton";
import { useAuth } from "@/app/AuthContext";
import { useNavigate } from "react-router-dom";
import './LoginForm.scss'

const loginSchema = z.object({
    username: z.string().nonempty(),
    password: z.string().nonempty()
})

type LoginFormValues = z.infer<typeof loginSchema>

const LoginForm = () => {
    const { register, handleSubmit, formState: { errors } } = useForm<LoginFormValues>({
        resolver: zodResolver(loginSchema)
    })

    const { login } = useAuth()
    const navigate = useNavigate()

    const onSubmit: SubmitHandler<LoginFormValues> = async (credentials) => {
        await login(credentials)
        navigate('/home')
    }

    return (
        <form onSubmit={handleSubmit(onSubmit)} className="login-form">
            <input {...register('username')}/>
            {errors.username && <span>{errors.username.message}</span>}

            <input {...register('password')} type="password" />
            {errors.password && <span>{errors.password.message}</span>}

            <SubmitButton type="submit">Войти</SubmitButton>
        </form>
    )
}

export default LoginForm