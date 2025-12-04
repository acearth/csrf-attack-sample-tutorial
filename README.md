# csrf-attack-sample-tutorial
### CSRF Attack Example (For Educational Purposes Only)


This project demonstrates how a Cross-Site Request Forgery (CSRF) attack can occur in a realistic web environment.  
A fake banking backend is paired with a React-based attacker page that silently triggers a money transfer using an iframe exploit.

⚠️ **This is for local educational use only. Do NOT use this technique against real systems.**

---

## Prerequisites

Ensure the following are installed:

- **Java 17**
- **Maven**
- **Node.js**
- **npm**

---

## How to Run the Demo

### 1. Launch the Backend (Fake Bank)

```bash
cd backend
mvn clean install spring-boot:run
cd ..
```

The backend starts on:  
**http://localhost:8080**

Visit the login page:

**http://localhost:8080/login**

This simulates logging in and grants your browser a session cookie.  
You may click **Transfer** to perform a legitimate money transfer, or simply take note of the current balance.

---

### 2. Launch the Frontend (Attacker Page)

From the project root:

```bash
cd frontend-react
npm start
```

This launches the attacker page on:

**http://localhost:3000**

---

## Browser Flow (How the Attack Works)

1. Open **http://localhost:8080/login**  
   — This creates a logged-in session in the browser.

2. Open **http://localhost:3000**  
   — The attacker page auto-submits a hidden form targeting:  
     **http://localhost:8080/transfer**

   Because the browser already holds a valid banking session, it automatically attaches the session cookie.  
   The bank interprets this as a legitimate user-initiated request.

3. Return to **http://localhost:8080/balance**  
   — You should see the balance reduced, proving the CSRF attack succeeded without user interaction.

---

## What This Demonstrates

- Browsers automatically attach cookies to matching domains—even when requests originate from another site.
- Hidden forms or iframes can silently trigger authenticated actions.
- Without CSRF defenses (tokens, SameSite cookies, etc.), servers cannot distinguish legitimate requests from forged ones.

---

