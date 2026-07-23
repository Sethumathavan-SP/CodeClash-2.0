import { memo } from 'react';
import { NavLink, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

/**
 * NavBar - Centered persistent navigation bar across all pages.
 * Removed Queue and About links. Shows auth-conditional links.
 * Centered on all pages.
 */
export const NavBar = memo(() => {
    const { user } = useAuth();
    const location = useLocation();

    const isAuthPage = location.pathname === '/' || location.pathname === '/login' || location.pathname === '/signup';

    // Nav links configuration
    const publicLinks = [
        { to: '/home', label: 'Home' },
        { to: '/leaderboard', label: 'Leaderboard' },
    ];

    const authedLinks = [
        { to: '/home', label: 'Home' },
        { to: '/leaderboard', label: 'Leaderboard' },
        { to: '/profile', label: 'Profile' },
    ];

    const links = user ? authedLinks : publicLinks;

    return (
        <nav className="nav-bar" role="navigation" aria-label="Main navigation">
            <div className="nav-bar-left">
                <h1>Code Clash</h1>
            </div>

            <div className="nav-bar-center">
                <div className="nav-links">
                    {links.map((link) => (
                        <NavLink
                            key={link.to}
                            to={link.to}
                            className={({ isActive }) => isActive ? 'active' : ''}
                            aria-current={location.pathname === link.to ? 'page' : undefined}
                        >
                            {link.label}
                        </NavLink>
                    ))}
                </div>
            </div>

            <div className="nav-bar-right">
                {isAuthPage ? (
                    <>
                        <NavLink to="/login" id="nav-login" className="btn-ghost">Login</NavLink>
                        <NavLink to="/signup" id="nav-signup" className="btn-primary">Sign Up</NavLink>
                    </>
                ) : user ? (
                    <>
                        <span className="nav-user" id="nav-user">
                            <span className="nav-user-dot" aria-hidden="true">●</span>
                            {user.username}
                        </span>
                        <NavLink to="/logout" id="nav-logout" className="btn-ghost" onClick={() => window.location.href = '/logout'}>
                            Logout
                        </NavLink>
                    </>
                ) : (
                    <>
                        <NavLink to="/login" id="nav-login" className="btn-ghost">Login</NavLink>
                        <NavLink to="/signup" id="nav-signup" className="btn-primary">Sign Up</NavLink>
                    </>
                )}
            </div>
        </nav>
    );
});

NavBar.displayName = 'NavBar';