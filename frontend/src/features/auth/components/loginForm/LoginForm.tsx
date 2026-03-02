import { useForm, type SubmitHandler } from "react-hook-form";
import * as z from 'zod';
import { zodResolver } from "@hookform/resolvers/zod";
import SubmitButton from "@/ui/btn/Button";
import { useAuth } from "@/app/AuthContext";
import { useNavigate } from "react-router-dom";
import Form from "@/ui/form/Form";
import GhostButton from '@/ui/btn/Button'
import Input from "@/ui/input/Input";

const loginSchema = z.object({
    username: z.string().nonempty(),
    password: z.string().nonempty()
})

type LoginFormValues = z.infer<typeof loginSchema>

const LoginForm: React.FC<{ onSwitch: () => void }> = ({ onSwitch }) => {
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
        <Form onSubmit={handleSubmit(onSubmit)} title="Войти">
            <Input
                {...register('username')}
                label="Username"
                error={errors.username ? 'Обязательное поле' : null}
            />
            <Input
                {...register('password')}
                label="Пароль"
                type="password"
                error={errors.password ? 'Обязательное поле' : null}
            />

            <SubmitButton type="submit" variant='submit'>Войти</SubmitButton>

            <GhostButton type="button" variant='ghost' onClick={onSwitch}>
                Впервые здесь? Регистрация
            </GhostButton>
        </Form>
    )
}

export default LoginForm