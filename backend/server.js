import "dotenv/config";
import express from "express";
import cors from "cors";
import { GoogleGenAI } from "@google/genai";

const app = express();

app.use(cors());
app.use(express.json({ limit: "1mb" }));

app.get("/health", (req, res) => {
  res.json({ status: "online", assistant: "Nova Fury" });
});

app.post("/api/chat", async (req, res) => {
  try {
    const apiKey = process.env.GEMINI_API_KEY;
    if (!apiKey) {
      return res.status(500).json({ error: "AI API key is not configured." });
    }

    const { message, systemPrompt, history = [] } = req.body;

    if (!message || typeof message !== "string") {
      return res.status(400).json({ error: "A valid message is required." });
    }

    const ai = new GoogleGenAI({ apiKey });

    const contents = [
      ...history.map(item => ({
        role: item.role === "assistant" ? "model" : "user",
        parts: [{ text: String(item.content || "") }]
      })),
      { role: "user", parts: [{ text: message }] }
    ];

    const response = await ai.models.generateContent({
      model: "gemini-3.5-flash-lite",
      contents,
      config: {
        systemInstruction: systemPrompt || "You are Nova Fury, a helpful personal AI assistant. Reply naturally in the user's language."
      }
    });

    res.json({ success: true, reply: response.text || "" });
  } catch (error) {
    console.error("GEMINI ERROR:", error.status || error.code || "", error.message);
    res.status(500).json({ success: false, error: error.message || "Unknown Gemini error" });
  }
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Nova Fury backend running on port ${PORT}`));
