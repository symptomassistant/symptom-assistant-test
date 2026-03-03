import { useAuth } from "@/app/AuthContext"
import { getChats } from "@/features/chat/api/chatApi"
import Chat from "@/features/chat/components/chat/Chat"
import ChatList from "@/features/chat/components/chatList/ChatList"
import type { Chat as ChatType } from "@/features/chat/types/chat"
import Button from "@/ui/btn/Button"
import { useEffect, useState } from "react"
import styles from './HomePage.module.scss'
import MaximizeIcon from "@/ui/icons/maximizeIcon/MaximizeIcon"
import { useIsDesktop } from "@/hooks/useIsDesktop"

const HomePage = () => {
    const isDesktop = useIsDesktop()

    const [chats, setChats] = useState<ChatType[]>([])
    const [displayedChat, setDisplayedChat] = useState<number | null>(null)
    const [isChatListFolded, setIsChatListFolded] = useState(!isDesktop)

    const { logout } = useAuth()

    useEffect(() => {
        getChats()
            .then(setChats)
            .catch(err => {
                console.log(err)
                setChats([])
            })
    }, [])

    useEffect(() => {
        setIsChatListFolded(!isDesktop)
    }, [isDesktop])

    return (
        <div className={styles.layout}>
            <header className={styles.header}>
                <Button onClick={logout} type="submit" variant="secondary">Выйти</Button>
            </header>

            <div className={styles.content}>
                {!isChatListFolded ?
                    <ChatList
                        chats={chats}
                        setChats={setChats}
                        displayedChat={displayedChat}
                        setDisplayedChat={setDisplayedChat}
                        setIsFolded={setIsChatListFolded}
                        className={`${styles.chatList} ${!isChatListFolded ? styles.open : ""}`}
                    /> :
                    <button
                        type="button"
                        onClick={e => { e.stopPropagation(); setIsChatListFolded(false) }}
                        className={styles.unfoldBtn}
                    >
                        <MaximizeIcon />
                    </button>}

                <main className={styles.chatArea}>
                    {displayedChat && <Chat chatId={displayedChat} />}

                    {!isChatListFolded && !isDesktop && (
                        <div
                            className={styles.overlay}
                            onClick={() => setIsChatListFolded(true)}
                        />
                    )}
                </main>
            </div>
        </div>
    )
}

export default HomePage