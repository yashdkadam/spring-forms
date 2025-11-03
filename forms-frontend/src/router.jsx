import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import FormCreate from "./pages/FormCreate.jsx";
import FormSubmit from "./pages/FormSubmit";
import FormMarketing from "./pages/FormMarketing";

export default function AppRouter() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/form/create" />} />
        <Route path="/form/create" element={<FormCreate />} />
        <Route path="/form/submit/:formName" element={<FormSubmit />} />
        <Route path="/form/marketing/:formName" element={<FormMarketing />} />
      </Routes>
    </BrowserRouter>
  );
}