import { useEffect, useRef, useState } from "react";
import ChatInput from "./ChatInput";
import ChatMessage from "./ChatMessage";
import { streamAnswer } from "../api/streamChat";
import { getSessionId } from "../utils/session";

export default function ChatWindow() {

    const streamedText = useRef("");

    const sessionId = getSessionId();

    const [messages, setMessages] = useState([]);
    const [loading, setLoading] = useState(false);

    const bottomRef = useRef(null);

    useEffect(() => {

        bottomRef.current?.scrollIntoView({
            behavior: "smooth"
        });

    }, [messages]);

    const sendMessage = (question) => {

        setLoading(true);

        setMessages(prev => [
            ...prev,
            {
                sender: "user",
                text: question
            },
            {
                sender: "assistant",
                text: ""
            }
        ]);

        streamedText.current = "";

        streamAnswer(sessionId, question, (chunk) => {

            streamedText.current += chunk;

            setMessages(prev => {

                const updated = [...prev];

                updated[updated.length - 1] = {

                    ...updated[updated.length - 1],

                    text: streamedText.current

                };

                return updated;

            });

        },

        ()=> {
            setLoading(false);
        }
            );

    };

    return (

        <main className="flex flex-1 flex-col">

            <div className="flex-1 overflow-auto p-8 space-y-6">

                {messages.map((message, index) => (

                    <ChatMessage
                        key={index}
                        user={message.sender === "user"}
                        text={message.text}
                    />

                ))}

                <div ref={bottomRef} />

            </div>

            <ChatInput 
                onSend={sendMessage}
                loading={loading} 
            />

        </main>

    );

}