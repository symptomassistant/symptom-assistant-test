import { useEffect, useState } from "react"
import type { Message } from "../../types/message"
import { getMessages, sendMessage } from "../../api/chatApi"
import MessageList from "../MessageList"
import MessageInput from "../messageInput/MessageInput"
import { v4 as uuidv4 } from 'uuid'
import styles from './Chat.module.scss'

interface ChatProps {
    chatId: number
}

const Chat: React.FC<ChatProps> = ({ chatId }) => {
    const [messages, setMessages] = useState<Message[]>([])
    const [loading, setLoading] = useState(false)
    const [inputValue, setInputValue] = useState('')
    const controller = new AbortController()

    const loadMessages = async () => {
        try {
            setLoading(true)
            const messages = await getMessages(controller.signal, chatId)
            setMessages(messages)
        } catch (e) {
            console.log(e)
        }
        setLoading(false)
    }

    const handleSend = async () => {
        if (!inputValue.trim()) return

        const tempId = uuidv4()
        const tempUserMessage: Message = {
            kind: "user",
            id: tempId,
            content: inputValue,
            createdAt: new Date()
        }
        setMessages(prevMessages => [...prevMessages, tempUserMessage])
        setInputValue('')

        try {
            const { userMessage, assistantMessage } = await sendMessage(inputValue, chatId)
            setMessages(prev =>
                prev.flatMap(m =>
                    m.id === tempId
                        ? [userMessage, assistantMessage]
                        : [m]
                )
            )
        } catch (e) {
            console.log(e)
        }
    }

    useEffect(() => {
        loadMessages()
        return () => {
            controller.abort()
        }
    }, [chatId])

    return (
        <div className={styles.chat}>
            <MessageList messages={messages} className={styles.messageList}/>
            <MessageInput
                value={inputValue}
                onChange={setInputValue}
                onSend={handleSend}
                className={styles.messageInput}
            />
        </div>
    )
}

export default Chat