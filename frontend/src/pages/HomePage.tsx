import { useAuth } from "@/app/AuthContext"
import { getChats } from "@/features/chat/api/chatApi"
import ChatList from "@/features/chat/components/ChatList"
import type { Chat } from "@/features/chat/types/chat"
import Button from "@/ui/btn/Button"
import Modal from "@/ui/modal/Modal"
import { useEffect, useState } from "react"

const HomePage = () => {
    const [chats, setChats] = useState<Chat[]>([])
    const [isCreateChatOpen, setCreateChatOpen] = useState(false)

    const { logout } = useAuth()

    useEffect(() => {
        getChats()
            .then(c => setChats(c))
            .catch(err => {
                console.log(err)
                setChats([])
            })
    }, [])

    return (
        <div>
            <Button onClick={logout}>Выйти</Button>

            <ChatList chats={chats} />

            <Modal
                isOpen={isCreateChatOpen}
                onClose={() => setCreateChatOpen(false)}
            >
                Название
            </Modal>
            
            <Button type="button" variant="submit" onClick={() => setCreateChatOpen(true)}>
                Начать новый чат
            </Button>
        </div>
    )
}

export default HomePage