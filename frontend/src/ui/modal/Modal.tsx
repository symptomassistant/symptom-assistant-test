import { useEffect, type ReactNode } from 'react'
import styles from './Modal.module.scss'
import ExitIcon from '@/ui/exitIcon/ExitIcon'

interface ModalProps {
    isOpen: boolean,
    onClose: () => void,
    children: ReactNode
}

const Modal: React.FC<ModalProps> = ({ isOpen, onClose, children }) => {
    useEffect(() => {
        const originalOverflow = document.body.style.overflow
        if (isOpen) document.body.style.overflow = 'hidden'
        return () => {
            document.body.style.overflow = originalOverflow
        };
    }, [isOpen])

    if (!isOpen) return null

    return (
        <div className={styles.overlay} onClick={onClose}>
            <div
                className={styles.body}
                onClick={e => e.stopPropagation()}
            >
                <button className={styles.exitButton} onClick={onClose}>
                    <ExitIcon />
                </button>
                {children}
            </div>
        </div>
    );
}

export default Modal;