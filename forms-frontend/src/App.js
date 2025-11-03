import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import { useEffect, useState } from "react";
import axios from "axios";
import FormCreate from "./pages/FormCreate";
import FormSubmit from "./pages/FormSubmit";
import FormMarketing from "./pages/FormMarketing";

function App() {
  const [forms, setForms] = useState([]);
  const [selectedForm, setSelectedForm] = useState("");

  // Fetch all forms on mount
  useEffect(() => {
    const fetchForms = async () => {
      try {
        const res = await axios.get("http://localhost:8080/api/forms/all");
        if (res.data.statusMsg && Array.isArray(res.data.statusMsg)) {
          setForms(res.data.statusMsg);
          setSelectedForm(res.data.statusMsg[0] || "");
        }
      } catch (err) {
        console.error("Error fetching forms:", err);
      }
    };
    fetchForms();
  }, []);

  return (
    <Router>
      <div className="min-h-screen bg-base-200 text-base-content flex flex-col">
        {/* Navbar */}
        <div className="navbar bg-base-100 shadow-md px-6">
          <div className="flex-1">
            <Link to="/" className="text-xl font-bold">
              🧩 Form Builder
            </Link>
          </div>

          <div className="flex-none flex items-center gap-2">
            {/* Form selector */}
            <select
              className="select select-bordered select-sm"
              value={selectedForm}
              onChange={(e) => setSelectedForm(e.target.value)}
            >
              <option disabled value="">
                Select Form
              </option>
              {forms.map((f, i) => (
                <option key={i} value={f}>
                  {f}
                </option>
              ))}
            </select>

            {/* Dynamic links */}
            <ul className="menu menu-horizontal px-1">
              <li>
                <Link to="/form/create" className="btn btn-ghost btn-sm">
                  Create
                </Link>
              </li>
              <li>
                <Link
                  to={`/form/submit/${selectedForm || "TestForm"}`}
                  className="btn btn-ghost btn-sm"
                >
                  Submit
                </Link>
              </li>
              <li>
                <Link
                  to={`/form/marketing/${selectedForm || "TestForm"}`}
                  className="btn btn-ghost btn-sm"
                >
                  Marketing
                </Link>
              </li>
            </ul>
          </div>
        </div>

        {/* Main Section - half page layout */}
        <div className="flex-1 grid grid-cols-2 gap-6 p-6">
          {/* Left: Form list */}
          <div className="bg-base-100 p-6 rounded-2xl shadow-md">
            <h2 className="text-xl font-semibold mb-4">📄 Available Forms</h2>
            {forms.length === 0 ? (
              <p className="text-gray-500">No forms found.</p>
            ) : (
              <ul className="menu bg-base-200 rounded-box">
                {forms.map((form, idx) => (
                  <li key={idx}>
                    <button
                      onClick={() => setSelectedForm(form)}
                      className={`${
                        selectedForm === form ? "active font-bold" : ""
                      }`}
                    >
                      {form}
                    </button>
                  </li>
                ))}
              </ul>
            )}
          </div>

          {/* Right: Routes */}
          <div className="bg-base-100 p-6 rounded-2xl shadow-md overflow-auto">
            <Routes>
              <Route path="/" element={<Home />} />
              <Route path="/form/create" element={<FormCreate />} />
              <Route
                path="/form/submit/:formName"
                element={<FormSubmit />}
              />
              <Route
                path="/form/marketing/:formName"
                element={<FormMarketing />}
              />
            </Routes>
          </div>
        </div>
      </div>
    </Router>
  );
}

// 🏠 Simple Home Page
function Home() {
  return (
    <div className="flex flex-col items-center justify-center text-center h-full">
      <h1 className="text-3xl font-bold mb-2">Welcome to Form Builder</h1>
      <p className="text-gray-600">
        Select or create a form to get started.
      </p>
    </div>
  );
}

export default App;
