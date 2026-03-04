import Button from "@/ui/btn/Button"
import Input from "@/ui/input/Input"
import styles from './MessageInput.module.scss'

interface MessageInputProps {
    value: string,
    onChange: (newValue: string) => void,
    onSend: () => void
}

const MessageInput: React.FC<MessageInputProps> = ({ value, onChange, onSend }) => {
    return (
        <form onSubmit={e => { e.preventDefault(); onSend(); }} className={styles.wrapper}>
            <Input
                type="text"
                value={value}
                onChange={e => onChange(e.target.value)}
                placeholder="Опишите свои симптомы"
                height={70}
                borderRadius={20}
                className={styles.input}
            />
            <Button type="submit" variant="standard" className={styles.button}>
                Отправить
            </Button>
        </form>
    )
}

export default MessageInput