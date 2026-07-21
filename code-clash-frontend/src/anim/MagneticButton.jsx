import { useRef } from 'react';

// Button that leans toward the cursor (magnetic pull), springs back on leave.
export function MagneticButton({ children, strength = 0.3, className = '', ...rest }) {
  const ref = useRef(null);
  const requestRef = useRef(null);
  const lastEventRef = useRef(null);

  function updatePosition(e) {
    const el = ref.current;
    if (!el) return;
    const r = el.getBoundingClientRect();
    const x = e.clientX - (r.left + r.width / 2);
    const y = e.clientY - (r.top + r.height / 2);
    el.style.transform = `translate(${x * strength}px, ${y * strength}px)`;
  }

  function onMove(e) {
    lastEventRef.current = e;

    if (!requestRef.current) {
      requestRef.current = requestAnimationFrame(() => {
        updatePosition(lastEventRef.current);
        requestRef.current = null;
      });
    }
  }

  function reset() {
    const el = ref.current;
    if (el) el.style.transform = '';
  }

  return (
    <button
      ref={ref}
      className={`magnetic ${className}`.trim()}
      onMouseMove={onMove}
      onMouseLeave={reset}
      {...rest}
    >
      {children}
    </button>
  );
}
