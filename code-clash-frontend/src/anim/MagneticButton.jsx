import { motion } from 'framer-motion';
import { useRef } from 'react';
import { MAGNETIC_VARIANTS, TRANSITION } from './motion-tokens';

/**
 * MagneticButton - Button with magnetic pull + Framer Motion variants.
 * Uses Framer Motion for spring animations, keeping custom RAF for smooth positioning.
 */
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
    <motion.button
      ref={ref}
      className={`magnetic ${className}`.trim()}
      initial="rest"
      whileHover="hover"
      whileTap="tap"
      variants={MAGNETIC_VARIANTS}
      transition={TRANSITION.spring}
      onMouseMove={onMove}
      onMouseLeave={reset}
      {...rest}
    >
      {children}
    </motion.button>
  );
}