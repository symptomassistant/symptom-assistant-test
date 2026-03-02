interface MessageInputProps {
    value: string,
    onChange: (newValue: string) => void,
    onSend: () => void
}

const MessageInput: React.FC<MessageInputProps> = ({ value, onChange, onSend }) => {
    return (
        <form onSubmit={e => { e.preventDefault(); onSend(); }}>
            <input
                type="text"
                value={value}
                onChange={e => onChange(e.target.value)}
                placeholder="Опишите свои симптомы"
            />
            <button type="submit">Отправить</button>
        </form>
    )
}

export default MessageInput