import React from 'react';
import './style.css';

export default function Header(props) {
  return (
    <header className="app-header">
      <h1>{props.title}</h1>
    </header>
  );
}
