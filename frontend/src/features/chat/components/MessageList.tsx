import { useEffect, useRef } from "react"
import type { Message } from "../types/message"
import AssistantMessage from "./assistantMessage/AssitantMessage"
import UserMessage from "./userMessage/UserMessage"

interface MessageListProps {
    messages: Message[],
    className?: string
}

const MessageList: React.FC<MessageListProps> = ({ messages, className }) => {
    const bottomRef = useRef<HTMLDivElement | null>(null)

    useEffect(() => {
        bottomRef.current?.scrollIntoView({ behavior: 'smooth' })
    }, [messages])

    return (
        <ul className={className}>
            {messages.map(m =>
                m.kind === "user"
                ? <UserMessage key={m.id} content={m.content} />
                : <AssistantMessage
                    key={m.id}
                    possibleCauses={m.possibleCauses}
                    recommendations={m.recommendations}
                    doctors={m.doctors}
                    urgency={m.urgency}
                />
            )}
            <div ref={bottomRef} />
        </ul>
    )
}

export default MessageList