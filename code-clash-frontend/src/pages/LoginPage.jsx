import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { loginUser, signupUser } from '../api/authApi';
import { useAuth } from '../context/AuthContext';
import { DuelCore } from '../Components/DuelCore';
import './LoginPage.css';

export function LoginPage() {
  const [tab, setTab] = useState('login'); // 'login' | 'signup'
  const [form, setForm] = useState({ email: '', username: '', password: '' });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  function handleChange(e) {
    setForm((prev) => ({ ...prev, [e.target.name]: e.target.value }));
    setError('');
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setLoading(true);
    setError('');
    try {
      let data;
      if (tab === 'login') {
        data = await loginUser(form.username, form.password);
      } else {
        if (!form.email) { setError('Email is required'); setLoading(false); return; }
        data = await signupUser(form.email, form.username, form.password);
      }
      login(
        { username: data.userName, email: data.email, userId: data.userId },
        data.token
      );
      navigate('/home');
    } catch (err) {
      const status = err?.response?.status;
      if (status === 401) setError('Invalid username or password.');
      else if (status === 400) setError('Username or email already exists.');
      else setError('Something went wrong. Please try again.');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="login-root">
      {/* Immersive brand stage */}
      <section className="login-stage">
        <div className="login-glow-orb login-glow-1" />
        <div className="login-glow-orb login-glow-2" />

        <div className="login-stage-tag">
          <p className="t-eyebrow">● LIVE 1v1 ARENA</p>
          <h2 className="t-title">Code.<br />Clash.<br />Conquer.</h2>
        </div>

        <DuelCore />
      </section>

      {/* Auth panel */}
      <div className="login-panel">
        <div className="login-card glass">
          <h2 className="login-card-title">
            {tab === 'login' ? 'Welcome back, challenger' : 'Claim your seat'}
          </h2>
          <p className="login-card-sub">
            {tab === 'login'
              ? 'Sign in to jump back into the arena.'
              : 'Create an account and start climbing the ladder.'}
          </p>

          {/* Tabs */}
          <div className="login-tabs">
            <button
              id="tab-login"
              className={`login-tab ${tab === 'login' ? 'active' : ''}`}
              onClick={() => { setTab('login'); setError(''); }}
            >
              Login
            </button>
            <button
              id="tab-signup"
              className={`login-tab ${tab === 'signup' ? 'active' : ''}`}
              onClick={() => { setTab('signup'); setError(''); }}
            >
              Sign Up
            </button>
          </div>

          {/* Form */}
          <form className="login-form" onSubmit={handleSubmit} autoComplete="off">
            {tab === 'signup' && (
              <div className="login-field">
                <label htmlFor="email">Email</label>
                <input
                  id="email"
                  name="email"
                  type="email"
                  placeholder="you@example.com"
                  value={form.email}
                  onChange={handleChange}
                  required
                />
              </div>
            )}
            <div className="login-field">
              <label htmlFor="username">Username</label>
              <input
                id="username"
                name="username"
                type="text"
                placeholder="YourUsername"
                value={form.username}
                onChange={handleChange}
                required
              />
            </div>
            <div className="login-field">
              <label htmlFor="password">Password</label>
              <input
                id="password"
                name="password"
                type="password"
                placeholder="••••••••"
                value={form.password}
                onChange={handleChange}
                required
              />
            </div>

            {error && <p className="login-error">{error}</p>}

            <button
              id="btn-submit-auth"
              type="submit"
              className="login-submit"
              disabled={loading}
            >
              {loading ? (
                <span className="login-spinner" />
              ) : tab === 'login' ? 'Enter the Arena' : 'Create Account'}
            </button>
          </form>

          <p className="login-switch">
            {tab === 'login' ? "New here? " : "Already have an account? "}
            <button
              className="login-switch-btn"
              onClick={() => { setTab(tab === 'login' ? 'signup' : 'login'); setError(''); }}
            >
              {tab === 'login' ? 'Sign Up' : 'Login'}
            </button>
          </p>
        </div>
      </div>
    </div>
  );
}
