export async function streamAnswer(sessionId, question, onChunk, onComplete) {

    const response = await fetch(
        "http://localhost:8081/api/chat/stream",
        {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                sessionId,
                question,
            }),
        }
    );

    const reader = response.body.getReader();

    const decoder = new TextDecoder();

    while (true) {

        const { done, value } = await reader.read();

        if (done) break;

        onChunk(decoder.decode(value));

    }
    
    onComplete();
}