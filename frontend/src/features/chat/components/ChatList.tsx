import type { Chat } from "../types/chat"

const ChatList: React.FC<{ chats: Chat[] }> = ({ chats }) => {
    return (
        <ul>
            {chats.map(chat => 
                <li key={chat.id}>chat</li>
            )}
        </ul>
    )
}

export default ChatList