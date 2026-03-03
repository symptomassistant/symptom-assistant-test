import Button from "@/ui/btn/Button";
import Input from "@/ui/input/Input";
import styles from './MessageInput.module.scss'

interface MessageInputProps {
    value: string,
    onChange: (newValue: string) => void,
    onSend: () => void,
    className?: string
}

const MessageInput: React.FC<MessageInputProps> = ({ value, onChange, onSend, className }) => {
    return (
        <form onSubmit={e => { e.preventDefault(); onSend(); }} className={className}>
            <Input
                type="text"
                value={value}
                onChange={e => onChange(e.target.value)}
                placeholder="Опишите свои симптомы"
                className={styles.input}
            />
            <Button type="submit" variant="standard">Отправить</Button>
        </form>
    )
}

export default MessageInput