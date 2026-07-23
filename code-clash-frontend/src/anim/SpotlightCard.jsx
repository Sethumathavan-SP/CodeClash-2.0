import { motion } from 'framer-motion';
import { useRef, useCallback } from 'react';
import { useRafThrottle } from '../hooks/useThrottle';
import { SPOTLIGHT_VARIANTS, TRANSITION } from './motion-tokens';

/**
 * SpotlightCard - Cursor-following glow with RAF-throttled mousemove
 * Uses Framer Motion for lift animation, custom RAF for smooth spotlight tracking
 */
export function SpotlightCard({
  as: Tag = 'div',
  className = '',
  children,
  lift = true,
  ...rest
}) {
  const ref = useRef(null);

  // Throttle mousemove to RAF for smooth performance
  const onMove = useRafThrottle((e) => {
    const el = ref.current;
    if (!el) return;
    const r = el.getBoundingClientRect();
    el.style.setProperty('--mx', `${e.clientX - r.left}px`);
    el.style.setProperty('--my', `${e.clientY - r.top}px`);
  });

  return (
    <motion.div
      ref={ref}
      as={Tag}
      className={`spotlight ${className}`.trim()}
      onMouseMove={onMove}
      whileHover={lift ? SPOTLIGHT_VARIANTS.hover : {}}
      transition={TRANSITION.normal}
      {...rest}
    >
      {children}
    </motion.div>
  );
}