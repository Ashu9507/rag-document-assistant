import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";

export default function ChatMessage({ user, text }) {

    return (
        <div
            className={`flex mb-6 ${
                user ? "justify-end" : "justify-start"
            }`}
        >
            <div
                className={`max-w-3xl rounded-2xl px-5 py-4 shadow ${
                    user
                        ? "bg-blue-600 text-white"
                        : "bg-slate-800 text-slate-100"
                }`}
            >
                <div className="mb-2 text-xs font-semibold opacity-70">
                    {user ? "You" : "AI Assistant"}
                </div>

                <ReactMarkdown remarkPlugins={[remarkGfm]}>
                    {text}
                </ReactMarkdown>
            </div>
        </div>
    );
}