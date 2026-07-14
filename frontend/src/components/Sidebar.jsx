import {
    FileText,
    Trash2,
    Search,
    Upload
} from "lucide-react";

import { useEffect, useRef, useState } from "react";

import {
    getDocuments,
    uploadDocument,
    deleteDocument
} from "../api/documentApi";

export default function Sidebar() {

    const fileInput = useRef(null);

    const [documents, setDocuments] = useState([]);
    const [searchTerm, setSearchTerm] = useState("");

    useEffect(() => {
        loadDocuments();
    }, []);

    const loadDocuments = async () => {
        try {
            const docs = await getDocuments();
            setDocuments(docs);
        } catch (error) {
            console.error(error);
        }
    };

    const handleUpload = async (event) => {

        const file = event.target.files[0];

        if (!file) return;

        try {

            await uploadDocument(file);

            await loadDocuments();

            alert("Document uploaded successfully.");

        } catch (error) {

            console.error(error);

            alert("Upload failed.");

        }

        event.target.value = "";

    };

    const handleDelete = async (id) => {

        if (!window.confirm("Delete this document?")) return;

        try {

            await deleteDocument(id);

            await loadDocuments();

        } catch (error) {

            console.error(error);

            alert("Delete failed.");

        }

    };

    const filteredDocuments = documents.filter(doc =>
        doc.filename.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (

        <aside className="flex w-80 flex-col border-r border-slate-800 bg-slate-900">

            {/* Header */}

            <div className="p-6">

                <h1 className="text-3xl font-bold text-white">
                    📚 RAG Assistant
                </h1>

                <button
                    onClick={() => fileInput.current.click()}
                    className="mt-6 flex w-full items-center justify-center gap-3 rounded-xl bg-blue-600 py-3 font-medium text-white transition hover:bg-blue-700"
                >
                    <Upload size={20} />
                    Upload PDF
                </button>

                <input
                    hidden
                    type="file"
                    accept=".pdf"
                    ref={fileInput}
                    onChange={handleUpload}
                />

            </div>

            {/* Search */}

            <div className="px-4 pb-4">

                <div className="relative">

                    <Search
                        size={18}
                        className="absolute left-3 top-3 text-slate-400"
                    />

                    <input
                        value={searchTerm}
                        onChange={(e) => setSearchTerm(e.target.value)}
                        placeholder="Search documents..."
                        className="w-full rounded-xl bg-slate-800 py-3 pl-10 pr-4 text-white outline-none placeholder:text-slate-400"
                    />

                </div>

            </div>

            {/* Document List */}

            <div className="flex-1 overflow-y-auto px-4 pb-4">

                <h2 className="mb-4 text-xs font-semibold uppercase tracking-wider text-slate-400">
                    Documents ({filteredDocuments.length})
                </h2>

                <div className="space-y-3">

                    {filteredDocuments.map((doc) => (

                        <div
                            key={doc.id}
                            className="group rounded-xl border border-slate-700 bg-slate-800 p-4 transition-all duration-200 hover:border-blue-500 hover:bg-slate-700"
                        >

                            <div className="flex items-start justify-between">

                                <div className="flex min-w-0 flex-1 gap-3">

                                    <FileText
                                        size={22}
                                        className="mt-1 shrink-0 text-blue-400"
                                    />

                                    <div className="min-w-0 flex-1">

                                        <p
                                            className="truncate font-medium text-white"
                                            title={doc.filename}
                                        >
                                            {doc.filename}
                                        </p>

                                        <p className="mt-1 text-xs text-slate-400">
                                            {(doc.fileSize / 1024).toFixed(1)} KB
                                        </p>

                                    </div>

                                </div>

                                <button
                                    onClick={() => handleDelete(doc.id)}
                                    className="rounded-lg p-2 text-red-400 opacity-0 transition-all group-hover:opacity-100 hover:bg-red-500/20 hover:text-red-300"
                                >
                                    <Trash2 size={18} />
                                </button>

                            </div>

                        </div>

                    ))}

                    {filteredDocuments.length === 0 && (

                        <div className="mt-16 text-center">

                            <FileText
                                size={60}
                                className="mx-auto text-slate-600"
                            />

                            <p className="mt-5 text-slate-400">
                                No documents found
                            </p>

                            <p className="mt-2 text-sm text-slate-500">
                                Upload your first PDF to get started.
                            </p>

                        </div>

                    )}

                </div>

            </div>

        </aside>

    );
}