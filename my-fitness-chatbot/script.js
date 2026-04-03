const chatForm = document.getElementById('chat-form');
const userInput = document.getElementById('user-input');
const chatBox = document.getElementById('chat-box');
const typingIndicator = document.getElementById('typing-indicator');

// Get current time formatted
function getTime() {
    const now = new Date();
    return now.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
}

// Function to append messages to UI
function appendMessage(sender, text) {
    const msgDiv = document.createElement('div');
    msgDiv.classList.add('message', sender === 'user' ? 'user-message' : 'bot-message', 'slide-in');
    
    // Create avatar
    const avatar = document.createElement('div');
    avatar.classList.add('avatar');
    if(sender === 'user') {
        avatar.textContent = 'NK';
    } else {
        avatar.innerHTML = '<i class="fas fa-robot"></i>';
    }
    
    // Create bubble
    const bubble = document.createElement('div');
    bubble.classList.add('bubble');
    bubble.innerHTML = text; // allow basic HTML like <br>
    
    const time = document.createElement('div');
    time.classList.add('timestamp');
    time.textContent = getTime();
    bubble.appendChild(time);
    
    msgDiv.appendChild(avatar);
    msgDiv.appendChild(bubble);
    
    chatBox.appendChild(msgDiv);
    chatBox.scrollTop = chatBox.scrollHeight;
}

// Function to handle chatbot communication
async function processMessage(message) {
    // Append the user's message
    appendMessage('user', message);
    
    // Show typing indicator
    chatBox.appendChild(typingIndicator);
    typingIndicator.style.display = 'flex';
    chatBox.scrollTop = chatBox.scrollHeight;
    
    try {
        // Attempt to call localhost:3000 backend
        const response = await fetch('http://localhost:3000/chat', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ message }),
        });
        
        const data = await response.json();
        const botReply = data.reply;
        
        // Hide typing indicator and show response
        typingIndicator.style.display = 'none';
        appendMessage('bot', botReply);
        
    } catch (error) {
        // Fallback for demo mode (since backend likely isn't running)
        setTimeout(() => {
            typingIndicator.style.display = 'none';
            appendMessage('bot', "I'm currently in Offline Mode! I can analyze your metrics locally. Based on your 8,453 steps, you've burned a solid amount of calories. Let's do a 15-min core workout next!");
        }, 1500);
        console.error('API Error:', error);
    }
}

// Event listener
chatForm.addEventListener('submit', (e) => {
    e.preventDefault();
    const message = userInput.value.trim();
    
    if (message) {
        userInput.value = ''; // clear input immediately 
        processMessage(message);
    }
});