import { Outlet, useLocation } from 'react-router-dom';
import { NavBar } from '../Components/nav-bar';
import { ErrorBoundary } from '../Components/ErrorBoundary';
import './AppShell.css';

export function AppShell() {
  const location = useLocation();
  return (
    <div className="shell">
      <NavBar />
      <main className="shell-main">
        {/* key on pathname so each route animates in fresh */}
        <div className="shell-page" key={location.pathname}>
          <ErrorBoundary key={location.pathname}>
            <Outlet />
          </ErrorBoundary>
        </div>
      </main>
    </div>
  );
}
