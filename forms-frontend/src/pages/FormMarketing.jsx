import { useState } from "react";
import { useParams } from "react-router-dom";
import toast from "react-hot-toast";
import { sendMarketingEmails } from "../api/formApi"  ;
import "../styles/global.css"

export default function FormMarketing() {
  const { formName } = useParams();
  const [emails, setEmails] = useState([]);
  const [status, setStatus] = useState("");
  const [loading, setLoading] = useState(false);
  const [subject, setSubject] = useState("");
  const [body, setBody] = useState("");

  const handleSendEmails = async () => {
    setLoading(true);
    try {
      const payload = {
        formName,
        subject,
        body,
      };
      const res = await sendMarketingEmails(payload);
      setEmails(res.data.statusMsg || []);
      setStatus(res.data.statusCode || "Emails sent successfully");
      toast.success("Emails sent!");
    } catch (err) {
      toast.error("Failed to send emails!");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="p-8 max-w-2xl mx-auto">
      <h1 className="text-2xl font-bold mb-4">📧 Marketing – {formName}</h1>

      <div className="form-container">

      <div className="mb-4 form-group">
        <label className="block mb-1 font-medium">Subject</label>
        <input
          type="text"
          value={subject}
          onChange={(e) => setSubject(e.target.value)}
          className="input input-bordered w-full"
          placeholder="Enter email subject"
          />
      </div>

      <div className="mb-4 form-group">
        <label className="block mb-1 font-medium">Body</label>
        <textarea
          value={body}
          onChange={(e) => setBody(e.target.value)}
          className="textarea textarea-bordered w-full"
          rows={5}
          placeholder="Enter email body"
          />
      </div>
      </div>

      <button
        onClick={handleSendEmails}
        disabled={loading}
        className="btn btn-primary mb-4 form-container"
        style={{ display: 'flex', justifyContent: 'flex-end' }}
      >
        {loading ? "Sending..." : "Send Emails"}
      </button>

      {status && (
        <div className="alert alert-info mb-4">
          <span>{status}</span>
        </div>
      )}

      {emails.length > 0 && (
        <div className="card bg-base-200 p-4">
          <h2 className="font-semibold mb-2">✅ Emails sent to:</h2>
          <ul className="list-disc list-inside">
            {emails.map((email, idx) => (
              <li key={idx}>{email}</li>
            ))}
          </ul>
        </div>
      )}
    </div>
  );
}