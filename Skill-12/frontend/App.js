import React from 'react';
import StudentList from './StudentList';
import AddStudent from './AddStudent';

function App() {
  return (
    <div>
      <h2>Student Management System</h2>
      <AddStudent />
      <StudentList />
    </div>
  );
}

export default App;
