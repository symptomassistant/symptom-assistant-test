import type { InputHTMLAttributes } from 'react';
import styles from './Input.module.scss'

interface InputProps extends InputHTMLAttributes<HTMLInputElement> {
    label?: string;
    error?: string | null;
}

const Input: React.FC<InputProps> = ({ label, error, className, ...props }) => {
    return (
        <div className={styles.wrapper}>
            {label && <label className={styles.label}>{label}</label>}
            <input className={`${styles.input} ${className}`} {...props} />

            {error && <span className={styles.errorMessage}>{error}</span>}
        </div>
    )
}

export default Input