import type React from "react"

const UserMessage: React.FC<{ content: string }> = ({ content }) => {
    return (
        <div className="user-message">
            {content}
        </div>
    )
}

export default UserMessage