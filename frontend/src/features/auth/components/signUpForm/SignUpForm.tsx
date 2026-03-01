import { zodResolver } from '@hookform/resolvers/zod';
import { useForm, type SubmitHandler } from 'react-hook-form';
import * as z from 'zod';
import { signUp } from '../api';
import SubmitButton from '@/ui/btn/SubmitButton';

const signUpSchema = z.object({
    name: z.string().nonempty(),
    email: z.string().email(),
    password: z.string().min(8, { message: 'Password too short' })
})

type SignUpFormValues = z.infer<typeof signUpSchema>

const SignUpForm = () => {
    const { register, handleSubmit, formState: { errors } } = useForm<SignUpFormValues>({
        resolver: zodResolver(signUpSchema)
    })

    const onSubmit: SubmitHandler<SignUpFormValues> = async (data) => {
        const user = await signUp({ ...data, role: 'USER' })
    }

    return (
        <form onSubmit={handleSubmit(onSubmit)}>
            <input {...register('name')} />
            <input {...register('email')} />
            <input {...register('password')} type="password" />
            <SubmitButton type="submit">Зарегистрироваться</SubmitButton>
        </form>
    )
}

export default SignUpForm