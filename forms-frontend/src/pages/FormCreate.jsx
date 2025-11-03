import { useState } from "react";
import toast from "react-hot-toast";
import {
  createForm,
  addColumn,
  deleteColumn,
  deleteForm,
} from "../api/formApi";
import ColumnEditor from "../components/ColumnEditor";

export default function FormCreate() {
  const [formName, setFormName] = useState("");
  const [columns, setColumns] = useState([]);

  const handleCreateForm = async () => {
    if (!formName.trim()) return toast.error("Enter form name!");
    await createForm(formName);
    toast.success("Form created!");
  };

  const handleAddColumn = async (colName, datatype) => {
    await addColumn(formName, colName, datatype);
    setColumns([...columns, { colName, datatype }]);
    toast.success("Column added!");
  };

  const handleDeleteColumn = async (colName, datatype) => {
    await deleteColumn(formName, colName, datatype);
    setColumns(columns.filter((c) => c.colName !== colName));
    toast.success("Column deleted!");
  };

  const handleDeleteForm = async () => {
    await deleteForm(formName);
    setFormName("");
    setColumns([]);
    toast.success("Form deleted!");
  };

  return (
    <div className="p-8 max-w-3xl mx-auto form-container">
      <h1 className="text-3xl font-bold mb-4">🧾 Create Form</h1>

      <div className="flex gap-2 mb-4 form-group">
        <input
          type="text"
          className="input input-bordered w-full"
          placeholder="Enter form name"
          value={formName}
          onChange={(e) => setFormName(e.target.value)}
        />
        <button className="btn btn-success" onClick={handleCreateForm}>
          Create
        </button>
        <button className="btn btn-error" onClick={handleDeleteForm}>
          Delete Form
        </button>
      </div>

      <ColumnEditor onAdd={handleAddColumn} />

      <div className="mt-4">
        <h2 className="font-semibold mb-2">Form Columns</h2>
        <ul className="list-disc pl-5">
          {columns.map((col, idx) => (
            <li key={idx} className="flex justify-between items-center mb-1">
              {col.colName} ({col.datatype})
              <button
                className="btn btn-xs btn-error"
                onClick={() => handleDeleteColumn(col.colName, col.datatype)}
              >
                Delete
              </button>
            </li>
          ))}
        </ul>
      </div>
    </div>
  );
}