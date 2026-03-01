import type { ButtonHTMLAttributes, ReactNode } from 'react';
import './SubmitButton.scss'

interface SubmitButtonProps extends ButtonHTMLAttributes<HTMLButtonElement> {
    children: ReactNode;
    className?: string
}

const SubmitButton = ({ children, className, ...props }: SubmitButtonProps) => {
    return (
        <button {...props} className={`submit-button ${className || ''}`}>
            {children}
        </button>
    )
}

export default SubmitButton;