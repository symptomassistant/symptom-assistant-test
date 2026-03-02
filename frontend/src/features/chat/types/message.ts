export type UrgencyStatus = 'SAFE' | 'CONCERNING' | 'CRITICAL'

export interface MessageDto {
    id: number,
    type: 'USER' | 'ASSISTANT',
    createdAt: string,
    userPayload?: {
        content: string
    },
    assistantPayload?: {
        possibleCauses: string[],
        recommendations: string[],
        urgency: UrgencyStatus
        doctors: string[]
    }
}

export type Message =
    | {
        kind: 'user'
        id: string
        createdAt: Date
        content: string
    }
    | {
        kind: 'assistant'
        id: string
        createdAt: Date
        possibleCauses: string[]
        recommendations: string[]
        urgency: UrgencyStatus
        doctors: string[]
    }