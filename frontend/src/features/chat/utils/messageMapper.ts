import type { Message, MessageDto } from "@/features/chat/types/message"

export function mapMessage(dto: MessageDto): Message {
    if (dto.type === 'USER') {
        return {
            kind: 'user',
            id: String(dto.id),
            createdAt: new Date(dto.createdAt),
            content: dto.userPayload!.content,
        }
    }

    return {
        kind: 'assistant',
        id: String(dto.id),
        createdAt: new Date(dto.createdAt),
        possibleCauses: dto.assistantPayload!.possibleCauses,
        recommendations: dto.assistantPayload!.recommendations,
        urgency: dto.assistantPayload!.urgency,
        doctors: dto.assistantPayload!.doctors,
    }
}