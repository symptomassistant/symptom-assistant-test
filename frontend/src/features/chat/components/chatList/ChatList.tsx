import TrashIcon from "@/ui/icons/trashIcon/TrashIcon"
import type { Chat } from "../../types/chat"
import styles from "./ChatList.module.scss"
import { deleteChat } from "../../api/chatApi"
import type { SetStateAction } from "react"
import CreateChatForm from "../CreateChatForm"
import MinimizeIcon from "@/ui/icons/minimizeIcon/MinimizeIcon"

interface ChatListProps {
    chats: Chat[],
    setChats: React.Dispatch<SetStateAction<Chat[]>>,
    displayedChat: number | null,
    setDisplayedChat: React.Dispatch<SetStateAction<number | null>>,
    setIsFolded: React.Dispatch<SetStateAction<boolean>>,
    className?: string
}

const ChatList: React.FC<ChatListProps> = ({
    chats,
    setChats,
    displayedChat,
    setDisplayedChat,
    setIsFolded,
    className
}) => {
    const handleClick = async (chatId: number) => {
        await deleteChat(chatId)
        if (chatId === displayedChat) {
            setDisplayedChat(null)
        }
        setChats(prev => prev.filter(c => c.id !== chatId))
    }

    return (
        <aside className={`${styles.wrapper} ${className}`}>
            <div className={styles.header}>
                <CreateChatForm setChats={setChats} setDisplayedChat={setDisplayedChat} />
                <button
                    type="button"
                    onClick={e => { e.stopPropagation(); setIsFolded(true)}}
                >
                    <MinimizeIcon />
                </button>
            </div>

            <ul className={styles.list}>
                {chats.map(chat => (
                    <li
                        key={chat.id}
                        className={styles.item}
                        onClick={e => { e.stopPropagation(); setDisplayedChat(chat.id) }}
                    >
                        <span className={styles.title}>
                            {chat.title}
                        </span>

                        <button
                            type="button"
                            className={styles.delete}
                            onClick={(e) => {
                                e.stopPropagation()
                                handleClick(chat.id)
                            }}
                        >
                            <TrashIcon />
                        </button>
                    </li>
                ))}
            </ul>
        </aside>
    )
}

export default ChatList