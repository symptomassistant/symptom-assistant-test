import type React from "react"
import type { UrgencyStatus } from "../../types/message"
import styles from './AssistantMessage.module.scss'

interface AssistantMessageProps {
    possibleCauses: string[],
    recommendations: string[],
    doctors: string[],
    urgency: UrgencyStatus
}

const AssistantMessage: React.FC<AssistantMessageProps>
    = ({ possibleCauses, recommendations, doctors, urgency }) => {
        return (
            <li className={styles.assistantMessage}>
                {possibleCauses}
            </li>
        )
    }

export default AssistantMessage