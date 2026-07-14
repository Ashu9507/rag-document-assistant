# 🤖 AI-Powered RAG Document Assistant

An enterprise-grade **Retrieval-Augmented Generation (RAG)** application that allows users to upload PDF documents and ask questions using AI. The application retrieves relevant document content through vector similarity search and generates context-aware answers with real-time streaming responses.

---

## 🚀 Features

- 📄 Upload and manage PDF documents
- 🔍 Semantic search using vector embeddings
- 🤖 AI-powered question answering
- ⚡ Real-time streaming responses
- 📚 Display document sources for every answer
- 💬 Session-based conversations
- 🗑️ Delete uploaded documents
- 🐳 Docker & Docker Compose support

---

## 🛠️ Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- LangChain4j
- PostgreSQL
- pgvector
- Flyway
- Maven

### Frontend
- React
- Tailwind CSS
- Axios
- React Markdown
- Lucide React

### AI
- Ollama qwen2.5:7b
- Ollama Embedding bnomic-embed-text:latest 
### DevOps
- Docker
- Docker Compose

---

# 🏗️ Architecture

                    React Frontend
                           │
         ┌─────────────────┴─────────────────┐
         │                                   │
 REST APIs (Axios)             Streaming API (Fetch)
         │                                   │
         └─────────────────┬─────────────────┘
                           │
                 Spring Boot Backend
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
   PDF Processing      Vector Search      Chat Service
   (PDFBox)            (pgvector)             |
        │                  │                  │
        └──────────────┬───┴──────────────────┘
                       │
              PostgreSQL + pgvector
                       │
               Retrieved Documents
                       │
             Ollama Embedding qwen2.5:7b
                       │
                  Ollama qwen2.5:7b`

---

## Data Flow

1. Upload PDF
      ↓
PDFBox extracts text
      ↓
OpenAI creates embeddings
      ↓
Vectors stored in PostgreSQL (pgvector)

--------------------------------------------

2. User asks a question
      ↓
React → Spring Boot
      ↓
Question embedding generated
      ↓
Similarity search in pgvector
      ↓
Relevant chunks retrieved
      ↓
Prompt built
      ↓
Groq LLM
      ↓
Streaming response (Fetch)
      ↓
React renders tokens live



## 📂 Project Structure

```text
rag-document-assistant/
│
├── backend/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   ├── Dockerfile
│   └── package.json
│
├── docker-compose.yml
└── README.md
```

---

## ⚙️ Running Locally

### Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/rag-document-assistant.git

cd rag-document-assistant
```

### Configure Environment Variables

Create a `.env` file in the project root.

---

## 🐳 Run with Docker

```bash
docker compose up --build
```

Frontend

```
http://localhost:5173
```

Backend

```
http://localhost:8081
```

Swagger

```
http://localhost:8081/swagger-ui/index.html
```

---

## 📡 REST API

### Documents

| Method | Endpoint |
|---------|----------|
| POST | `/api/documents/upload` |
| GET | `/api/documents` |
| DELETE | `/api/documents/{id}` |

### Chat

| Method | Endpoint |
|---------|----------|
| POST | `/api/chat/ask` |
| GET | `/api/chat/stream` |

---

## 📸 Screenshots

### Home Page

![alt text](image.png)

---

### Upload Documents

![alt text](image-1.png)

---

### AI Streaming Response

![alt text](image-2.png)

---

## 🔮 Future Improvements

- Authentication
- Chat History
- Production Deployment

---

## 👨‍💻 Author

**Ashutosh Kumar**

- LinkedIn: https://linkedin.com/in/ashu78
- GitHub: https://github.com/Ashu9507

---