import type { Message } from "../types/message"
import AssistantMessage from "./assistantMessage/AssitantMessage"
import UserMessage from "./userMessage/UserMessage"

const MessageList: React.FC<{ messages: Message[] }> = ({ messages }) => {
    return (
        <div>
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
        </div>
    )
}

export default MessageList