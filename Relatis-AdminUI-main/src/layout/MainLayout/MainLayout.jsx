// layouts/MainLayout.jsx
import { Outlet } from "react-router-dom";
import Header from "../../shared/Header/Header";
import Sidebar from "../../shared/Sidebar/Sidebar";
import "./MainLayout.css";

export default function MainLayout() {
  return (
    <div className="main-layout">
      <Header />
      <div className="main-content">
        <Sidebar  />
        <div className="page-content">
          <Outlet /> {/* renders Dashboard / Home */}
        </div>
      </div>
    </div>
  );
}
