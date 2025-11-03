import axios from "axios";

const FORM_BASE = "http://localhost:8080/api";
const MARKETING_BASE = "http://localhost:8081/api";

// ===== FORM CREATION =====
export const createForm = (formName) =>
  axios.post(`${FORM_BASE}/form/create`, { formName });

export const deleteForm = (formName) =>
  axios.delete(`${FORM_BASE}/form/delete`, { data: { formName } });

// ===== COLUMN MANAGEMENT =====
export const addColumn = (formName, columnName, datatype) =>
  axios.post(`${FORM_BASE}/column/create`, { formName, columnName, datatype });

export const deleteColumn = (formName, columnName, datatype) =>
  axios.delete(`${FORM_BASE}/column/delete`, {
    data: { formName, columnName, datatype },
  });

// ===== FORM SUBMISSION =====
export const submitFormData = (formName, data) =>
  axios.post(`${FORM_BASE}/form/addData/${formName}?formName=${formName}`, data);

export const fetchEmails = (formName) =>
  axios.get(`${FORM_BASE}/form/emails/${formName}?formName=${formName}`);

// ===== MARKETING =====
export const sendMarketingEmails = (payload) =>
  axios.post(`${MARKETING_BASE}/form/send-emails/`, payload);
