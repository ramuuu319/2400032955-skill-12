import React, { useState } from 'react';
import axios from 'axios';

const API = "http://localhost:8080/students";

function AddStudent() {
  const [form, setForm] = useState({ name: '', email: '', course: '' });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    axios.post(API, form).then(() => {
      setForm({ name: '', email: '', course: '' });
      window.location.reload();
    });
  };

  return (
    <form onSubmit={handleSubmit}>
      <input name="name" placeholder="Name" value={form.name} onChange={handleChange} />
      <input name="email" placeholder="Email" value={form.email} onChange={handleChange} />
      <input name="course" placeholder="Course" value={form.course} onChange={handleChange} />
      <button type="submit">Add Student</button>
    </form>
  );
}

export default AddStudent;
