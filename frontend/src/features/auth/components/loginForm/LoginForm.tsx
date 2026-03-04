import { useForm, type SubmitHandler } from "react-hook-form";
import * as z from 'zod';
import { zodResolver } from "@hookform/resolvers/zod";
import SubmitButton from "@/ui/btn/Button";
import { useAuth } from "@/app/AuthContext";
import { useNavigate } from "react-router-dom";
import Form from "@/ui/form/Form";
import GhostButton from '@/ui/btn/Button'
import Input from "@/ui/input/Input";
import Loader from "@/ui/loader/Loader";
import { useState } from "react";

const loginSchema = z.object({
    username: z.string().min(1, 'Обязательное поле'),
    password: z.string().min(1, 'Обязательное поле'),
})

type LoginFormValues = z.infer<typeof loginSchema>

const LoginForm: React.FC<{ onSwitch: () => void }> = ({ onSwitch }) => {
    const { register, handleSubmit, formState: { errors } } = useForm<LoginFormValues>({
        resolver: zodResolver(loginSchema)
    })

    const { loading, login } = useAuth()
    const navigate = useNavigate()

    const [formError, setFormError] = useState<string | null>(null)

    const onSubmit: SubmitHandler<LoginFormValues> = async (credentials) => {
        try {
            await login(credentials)
            navigate('/chats')
        } catch (e: any) {
            setFormError(e.message)
        }
    }

    return (
        <Form onSubmit={handleSubmit(onSubmit)} title="Войти">
            <Input
                {...register('username')}
                label="Username"
                error={errors.username ? errors.username.message : formError}
                onFocus={() => setFormError(null)}
            />
            <Input
                {...register('password')}
                label="Пароль"
                type="password"
                error={errors.password?.message}
            />

            <SubmitButton type="submit" variant='submit'>
                {loading ? <Loader /> : "Войти"}
            </SubmitButton>

            <GhostButton type="button" variant='ghost' onClick={onSwitch}>
                Впервые здесь? Регистрация
            </GhostButton>
        </Form>
    )
}

export default LoginForm