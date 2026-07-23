import { memo } from 'react';
import { Outlet, useLocation } from 'react-router-dom';
import { NavBar } from '../Components/nav-bar';
import { ErrorBoundary } from '../Components/ErrorBoundary';
import './AppShell.css';

/**
 * AppShell - Layout wrapper for hub pages (home, leaderboard, profile).
 * Contains the persistent NavBar and outlets for page content.
 * Memoized to prevent unnecessary re-renders when location changes don't affect layout.
 */
const AppShellComponent = () => {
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
};

export default memo(AppShellComponent);