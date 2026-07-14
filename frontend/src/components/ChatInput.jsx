import { SendHorizontal } from "lucide-react";
import { useState } from "react"; 

export default function ChatInput({ onSend, loading }) {

    const [question, setQuestion] = useState("");

    return (

        <div className="border-t border-slate-800 bg-slate-900 p-5">

            <div className="flex gap-4">

                <input disabled = {loading}

                    onKeyDown={(e) => {

                        if (e.key === "Enter" && !e.shiftKey) {

                            e.preventDefault();

                            onSend(question);

                            setQuestion("");

                        }

                    }}
                    
                    value={question}
                    onChange={(e) => setQuestion(e.target.value)}
                    placeholder="Ask anything..."
                    className="flex-1 rounded-xl border border-slate-700 bg-slate-800 px-5 py-4 text-white outline-none focus:border-blue-500"
                />

                <button disabled={loading}
                    className="rounded-xl bg-blue-600 px-6 text-white hover:bg-blue-700"
                    onClick={() => {

                        if (!question.trim()) return;

                        onSend(question);

                        setQuestion("");

                    }}
                >
                    <SendHorizontal  size={20}/>
                </button>

            </div>

        </div>

    );
}