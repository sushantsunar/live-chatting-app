# 💬 Live Chatting Web App

A simple **real-time chatting web application** built with **Spring Boot (WebSocket, STOMP, REST)** and **Vanilla JavaScript**.  
Supports **multiple chat rooms**, **participants tracking**, **typing indicators**, and is **mobile responsive** with a **slide-out drawer for participants and rooms**.

---

## 🚀 Features
- 🔹 Create and join chat rooms
- 🔹 Real-time messaging using **WebSocket & STOMP**
- 🔹 Tracks participants in each room
- 🔹 Responsive design:
  - **Desktop**: Side panel shows rooms & participants  
  - **Mobile**: Toggle button opens a **slide-out drawer**
- 🔹 REST APIs to manage chat rooms
- 🔹 Works over the internet using **Ngrok**

---

## 🛠️ Tech Stack
- **Backend**: Spring Boot 3, Spring WebSocket, STOMP, REST API  
- **Frontend**: HTML, CSS, JavaScript (Vanilla)  
- **Build Tool**: Maven  
- **Deployment**: Ngrok (for public tunneling)  

---

## 📂 Project Structure
```
src/main/java/com/ss/livechatapp
 ├── controller/       # REST + WebSocket controllers
 ├── dto/              # DTO classes (ChatMessage, ChatRoom)
 ├── listener/         # WebSocket event listeners
 ├── LiveChatApp.java  # Main Spring Boot application
src/main/resources/static
 └── index.html        # Frontend (chat UI)
```

---

## ⚡ Getting Started

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/sushant-sunar/live-chatting-web-app.git
cd live-chatting-web-app
```

### 2️⃣ Build & Run the Application
```bash
./mvnw spring-boot:run
```

Server starts at 👉 `http://localhost:8080`

---

## 🌍 Make it Public with Ngrok
If you want to chat with friends outside your local network:

1. Install [Ngrok](https://ngrok.com/download)  
2. Connect your Ngrok account:
   ```bash
   ngrok config add-authtoken YOUR_AUTHTOKEN
   ```
3. Run Ngrok tunnel:
   ```bash
   ngrok http 8080
   ```
4. Share the **public URL** shown in the terminal with your friends  
   Example:  
   ```
   https://xxxx-xx-xx-xxx.ngrok-free.app
   ```

---

## 📡 API Endpoints

### Create Chat Room
```http
POST /api/chat/rooms
```

### Get All Rooms
```http
GET /api/chat/rooms
```

### Get Room by ID
```http
GET /api/chat/rooms/{roomId}
```

### Delete Room
```http
DELETE /api/chat/rooms/{roomId}
```

---

## 📱 Responsive Design
- **Desktop**: Participants + Rooms visible on side panel  
- **Mobile**:  
  - A **toggle button** opens a **slide-out drawer** showing participants and rooms  
  - Optimized layout for small screens  

---

## 🎯 Future Enhancements
- User authentication (login/register)  
- Private messaging (DMs)  
- Message persistence with database  
- File sharing support  

---

## 🤝 Contributing
Pull requests are welcome! For major changes, please open an issue first to discuss.

---

## 📜 License
This project is licensed under the MIT License.
