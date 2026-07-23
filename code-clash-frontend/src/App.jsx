import { BrowserRouter, Routes, Route, Navigate, useLocation } from 'react-router-dom';
import { useEffect, useLayoutEffect } from 'react';
import { AuthProvider, useAuth } from './context/AuthContext';
import { MatchSocketProvider } from './context/MatchSocketContext';
import { LoginPage } from './pages/LoginPage';
import { QueuePage } from './pages/QueuePage';
import { ArenaPage } from './pages/ArenaPage';
import { LeaderboardPage } from './pages/LeaderboardPage';
import { ProfilePage } from './pages/ProfilePage';
import { HomePage } from './home-screen-page/home-page';
import AppShell from './components/AppShell';
import { ErrorBoundary } from './Components/ErrorBoundary';
import './App.css';

// Ensure scroll restoration is manual to prevent jumping
function ScrollToTop() {
  const { pathname } = useLocation();

  // Scroll to top on route change
  // Using useLayoutEffect to run before paint
  useLayoutEffect(() => {
    window.scrollTo(0, 0);
  }, [pathname]);

  // Prevent browser from restoring scroll position
  useEffect(() => {
    const history = window.history;
    if (history.scrollRestoration) {
      const saved = history.scrollRestoration;
      history.scrollRestoration = 'manual';
      return () => {
        history.scrollRestoration = saved;
      };
    }
  }, []);

  return null;
}

function AuthGuard({ children }) {
  const { user } = useAuth();
  const location = useLocation();
  if (!user) {
    return <Navigate to="/" state={{ from: location }} replace />;
  }
  return children;
}

function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<LoginPage />} />

      {/* Hub pages share the persistent nav + animated transitions */}
      <Route element={<AppShell />}>
        <Route path="/home" element={<HomePage />} />
        <Route path="/leaderboard" element={
          <AuthGuard>
            <LeaderboardPage />
          </AuthGuard>
        } />
        <Route path="/profile" element={
          <AuthGuard>
            <ProfilePage />
          </AuthGuard>
        } />
      </Route>

      {/* Immersive flows keep their own chrome (no global nav) */}
      <Route path="/queue" element={
        <AuthGuard><ErrorBoundary><QueuePage /></ErrorBoundary></AuthGuard>
      } />

      <Route path="/arena/:matchId" element={
        <AuthGuard><ErrorBoundary><ArenaPage /></ErrorBoundary></AuthGuard>
      } />

      {/* Catch-all */}
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}

function App() {
  return (
    <AuthProvider>
      <MatchSocketProvider>
        <BrowserRouter>
          <ErrorBoundary>
            <ScrollToTop />
            <AppRoutes />
          </ErrorBoundary>
        </BrowserRouter>
      </MatchSocketProvider>
    </AuthProvider>
  );
}

export default App;