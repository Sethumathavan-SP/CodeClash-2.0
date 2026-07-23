import { motion, useAnimate } from 'framer-motion';
import { useEffect } from 'react';

/**
 * Reveal - Framer Motion version of entrance animation.
 * Plays on mount (not gated behind scrolling) so content is reachable immediately.
 * `delay` (ms) staggers siblings.
 * Respects prefers-reduced-motion via Framer Motion config.
 */
const Reveal = React.memo(({ as: Tag = 'div', delay = 0, className = '', children, ...rest }) => {
  const [scope] = useAnimate();

  // Sync initial state with CSS for SSR/hydration
  useEffect(() => {
    const animate = scope.animate;
    animate(
      [
        { opacity: 0, y: 16 },
        { opacity: 1, y: 0 },
      ],
      {
        delay: delay / 1000,
        duration: 0.3,
        easing: [0.16, 1, 0.3, 1],
      }
    );
  }, [scope, delay]);

  return (
    <motion.div
      as={Tag}
      className={`reveal ${className}`.trim()}
      // Initial state is set by CSS to avoid flash
      initial={false}
      animate={scope}
      {...rest}
    >
      {children}
    </motion.div>
  );
});

Reveal.displayName = 'Reveal';

export { Reveal };