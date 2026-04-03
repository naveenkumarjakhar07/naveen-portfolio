const express = require('express');
const cors = require('cors');
const { OpenAI } = require('openai');
require('dotenv').config();

// Initialize express app
const app = express();
app.use(cors());
app.use(express.json());

// Initialize OpenAI with your API key
const openai = new OpenAI({
  apiKey: process.env.OPENAI_API_KEY,  // Make sure your OpenAI API key is in your .env file
});

// Define a route to interact with the OpenAI API
app.post('/chat', async (req, res) => {
  try {
    const userMessage = req.body.message;

    // Use OpenAI to generate a response
    const response = await openai.chat.completions.create({
      model: 'gpt-3.5-turbo',  // You can change this to another model, e.g., 'gpt-4'
      messages: [
        {
          role: 'user',
          content: userMessage,
        },
      ],
    });

    res.json({ reply: response.choices[0].message.content });
  } catch (error) {
    console.error('Error communicating with OpenAI:', error);
    res.status(500).json({ error: 'Something went wrong!' });
  }
});

// Start the server
const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log(`Server running on http://localhost:${PORT}`);
});

