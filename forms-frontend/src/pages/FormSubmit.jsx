import { useParams } from "react-router-dom";
import { useEffect, useState } from "react";
import axios from "axios";
import "../styles/global.css"

export default function FormSubmit() {
  const { formName } = useParams();
  const [columns, setColumns] = useState([]);
  const [formData, setFormData] = useState({});
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [message, setMessage] = useState("");

  // Fetch column definitions dynamically
  useEffect(() => {
    const fetchColumns = async () => {
      try {
        const res = await axios.get(`http://localhost:8080/api/columns/${formName}`);
        if (res.data.statusMsg && Array.isArray(res.data.statusMsg)) {
          setColumns(
            res.data.statusMsg.filter((c) => c.columnName.toUpperCase() !== "ID")
          );
        }
      } catch (err) {
        console.error("Error fetching columns:", err);
      }
    };
    fetchColumns();
  }, [formName]);

  const handleChange = (e, name) => {
    setFormData({ ...formData, [name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setMessage("");

    try {
      const res = await axios.post(
        `http://localhost:8080/api/form/addData/${formName}?formName=${formName}`,
        formData
      );
      setMessage(res.data.statusMsg || "✅ Form submitted successfully!");
      setFormData({});
    } catch (err) {
      console.error(err);
      setMessage("❌ Error submitting form.");
    } finally {
      setIsSubmitting(false);
    }
  };

  const renderField = (col) => {
    const type = col.datatype.toUpperCase();
    const name = col.columnName;
    const value = formData[name] || "";

    if (type.includes("DATE")) {
      return (
        <input
          type="date"
          className="input input-bordered width-half"
          value={value}
          onChange={(e) => handleChange(e, name)}
        />
      );
    } else if (type.includes("INT")) {
      return (
        <input
          type="number"
          step="1"
          inputMode="numeric"
          onKeyDown={(e) => {
            if (e.key === '.' || e.key === 'e') e.preventDefault();
          }}
          className="input input-bordered width-half"
          placeholder={`Enter ${name}`}
          value={value}
          onChange={(e) => handleChange(e, name)}
        />
      );
    } else if (type.includes("DOUBLE") || type.includes("DECIMAL")) {
      return (
        <input
          type="number"
          step="any"
          className="input input-bordered width-half"
          placeholder={`Enter ${name}`}
          value={value}
          onChange={(e) => handleChange(e, name)}
        />
      );
    } else if (type.includes("BOOL")) {
      return (
        <select
          className="select select-bordered w-full"
          value={value}
          onChange={(e) => handleChange(e, name)}
        >
          <option value="">Select</option>
          <option value="true">Yes</option>
          <option value="false">No</option>
        </select>
      );
    } else {
      return (
        <input
          type="text"
          className="input input-bordered w-full"
          placeholder={`Enter ${name}`}
          value={value}
          onChange={(e) => handleChange(e, name)}
        />
      );
    }
  };

  return (
    <div className="bg-base-200 min-h-screen flex justify-center items-center px-4">
      <div className="w-full max-w-2xl my-10 bg-white rounded-2xl shadow-lg overflow-hidden">
        {/* Header */}
        <div className="bg-violet-600 text-white py-8 px-6">
          <h1 className="text-3xl font-semibold">{formName}</h1>
          <p className="opacity-80 mt-1 text-sm">Please fill out the details below</p>
        </div>

        {/* Form body */}
        <form onSubmit={handleSubmit} className="p-6 space-y-8 form-group">
          {columns.length === 0 ? (
            <p className="text-center text-gray-500">Loading form fields...</p>
          ) : (
            <div className="grid grid-cols-1 gap-6">
              {columns.map((col, idx) => (
                <div
                  key={idx}
                  className="p-4 rounded-lg border border-gray-200 hover:shadow-md transition form-group"
                >
                  <label className="block text-sm font-medium text-gray-700 mb-2">
                    {col.columnName}{" "}
                    <span className="text-gray-500 text-xs">
                      ({col.datatype.toLowerCase()})
                    </span>
                  </label>
                  {renderField(col)}
                </div>
              ))}
            </div>
          )}

          {/* Submit button */}
          <div className="flex justify-center mt-8">
            <button
              type="submit"
              className={`form-container btn btn-accent px-10 py-2 rounded-full transition duration-300 ${
                isSubmitting ? "loading" : ""
              }`}
            >
              {isSubmitting ? "Submitting..." : "Submit"}
            </button>
          </div>

          {/* Message feedback */}
          {message && (
            <p
              className={`mt-6 text-center font-medium ${
                message.startsWith("✅") ? "text-green-600" : "text-red-500"
              }`}
            >
              {message}
            </p>
          )}
        </form>
      </div>
    </div>
  );
}