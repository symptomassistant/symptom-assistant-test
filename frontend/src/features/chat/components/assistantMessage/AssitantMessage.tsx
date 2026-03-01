import type React from "react"
import type { UrgencyStatus } from "../../types/message"

interface AssistantMessageProps {
    possibleCauses: string[],
    recommendations: string[],
    doctors: string[],
    urgency: UrgencyStatus
}

const AssistantMessage: React.FC<AssistantMessageProps>
    = ({ possibleCauses, recommendations, doctors, urgency }) => {
        return (
            <div className="assistant-message">
                {possibleCauses}
            </div>
        )
    }

export default AssistantMessage