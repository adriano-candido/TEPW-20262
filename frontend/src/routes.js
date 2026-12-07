import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';

import User from './pages/User';

export default function RoutesApp() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/user" />} />
        <Route path="/user" element={<User />} />
      </Routes>
    </BrowserRouter>
  );
}
