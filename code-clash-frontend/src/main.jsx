import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import './anim/anim.css'
import './design.css'
import App from './App.jsx'

// Prevent browser from restoring scroll position on initial load / navigation
if (typeof window !== 'undefined' && 'scrollRestoration' in window.history) {
  window.history.scrollRestoration = 'manual';
}

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <App />
  </StrictMode>,
)