import api from '@/lib/axios'
import type { Message, MessageDto } from '../types/message'
import { mapMessage } from '../utils/messageMapper'
import type { Chat } from '../types/chat'

export const getMessages = async (signal: AbortSignal, chatId: number): Promise<Message[]> => {
    const { data } = await api.get<MessageDto[]>(`/chat/${chatId}`, { signal })
    return data.map(m => mapMessage(m))
}

interface SendMessageResponseDto {
    userMessage: MessageDto,
    assistantMessage: MessageDto
}

export const sendMessage = async (content: string, chatId: number):
    Promise<
        {
            userMessage: Message,
            assistantMessage: Message
        }
    > => {
    const { data } = await api.post<SendMessageResponseDto>(`/chat/${chatId}`, { content })
    return {
        userMessage: mapMessage(data.userMessage),
        assistantMessage: mapMessage(data.assistantMessage)
    }
}

export const getChats = async (): Promise<Chat[]> => {
    const { data } = await api.get<Chat[]>('/chat')
    return data
}