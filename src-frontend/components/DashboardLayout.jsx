import React from 'react';
import { NavLink, Outlet } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function DashboardLayout({ navItems, roleLabel }) {
  const { user, logout } = useAuth();

  return (
    <div className="app-shell">
      <header className="topbar">
        <div className="brand">
          AmazeCare <small>Patient Management</small>
        </div>
        <div className="who">
          <span className="role-pill">{roleLabel}</span>
          <span>{user?.username}</span>
          <button className="logout-btn" onClick={logout}>Log out</button>
        </div>
      </header>
      <div className="dashboard-body">
        <nav className="sidebar">
          {navItems.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              end={item.end}
              className={({ isActive }) => (isActive ? 'active' : '')}
            >
              {item.label}
            </NavLink>
          ))}
        </nav>
        <main className="main-content">
          <Outlet />
        </main>
      </div>
    </div>
  );
}
