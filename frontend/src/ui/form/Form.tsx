import React from "react";
import styles from "./Form.module.scss";

interface FormProps {
    title?: string;
    children: React.ReactNode;
    onSubmit?: React.FormEventHandler<HTMLFormElement>;
    className?: string;
}

const Form: React.FC<FormProps> = ({
    title,
    children,
    onSubmit,
    className = ""
}) => {
    return (
        <div className={`${className}`}>
            <form className={styles.form} onSubmit={onSubmit}>
                {title && <h2 className={styles.title}>{title}</h2>}
                <div className={styles.content}>
                    {children}
                </div>
            </form>
        </div>
    );
};

export default Form;