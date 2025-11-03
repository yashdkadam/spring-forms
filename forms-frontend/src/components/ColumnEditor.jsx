import { useState } from "react";

export default function ColumnEditor({ onAdd }) {
  const [columnName, setColumnName] = useState("");
  const [datatype, setDatatype] = useState("TEXT");

  const handleAdd = () => {
    if (columnName.trim() === "") return;
    onAdd(columnName, datatype);
    setColumnName("");
  };

  return (
    <div className="flex gap-2 mb-4">
      <input
        type="text"
        className="input input-bordered w-1/2"
        placeholder="Column Name"
        value={columnName}
        onChange={(e) => setColumnName(e.target.value)}
      />
      <select
        className="select select-bordered w-1/4"
        value={datatype}
        onChange={(e) => setDatatype(e.target.value)}
      >
        <option>TEXT</option>
        <option>BOOLEAN</option>
        <option>INT</option>
        <option>DOUBLE</option>
        <option>DATE</option>
      </select>
      <button className="btn btn-primary" onClick={handleAdd}>
        Add
      </button>
    </div>
  );
}