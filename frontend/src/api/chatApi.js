import api from "./api";

export const askQuestion = async (question, sessionId) => {

    const response = await api.post("/chat", {
        question, sessionId
    });

    return response.data;
}