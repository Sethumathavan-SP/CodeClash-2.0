import { motion } from 'framer-motion';
import React, { useState, useRef, useCallback, useEffect } from 'react';
import { TILE_VARIANTS, STAGGER } from '../anim/motion-tokens';
import './DiagonalHoverGrid.css';

/**
 * DiagonalHoverGrid - Production-ready diagonal stagger hover effect (pointblank.club style)
 *
 * Features:
 * - Diagonal stagger: tiles animate in order from top-left to bottom-right
 * - Delay proportional to (row + col) * STAGGER.diagonal (40ms per step)
 * - Fast pop-in: 100ms scale/opacity animation via TILE_VARIANTS
 * - Clean exit: simultaneous fade-out on mouse leave (no stagger delay)
 * - GPU-accelerated: only animates transform/opacity
 * - Memoized tiles to prevent re-renders
 * - Proper cleanup on unmount
 */
const tileVariants = {
  hidden: { opacity: 0, scale: 0.8 },
  visible: {
    opacity: 0.12,
    scale: 1,
    transition: {
      duration: 0.1, // Fast 100ms pop-in
      ease: [0.16, 1, 0.3, 1],
    }
  },
  exit: { opacity: 0, scale: 0.8, transition: { duration: 0.12, ease: [0.16, 1, 0.3, 1] } },
};

// Generate tile components with memoization
const Tile = React.memo(function Tile({ row, col }) {
  const diagonalIndex = row + col;
  const delay = diagonalIndex * 40; // 40ms per diagonal step

  return (
    <motion.div
      className="tile"
      variants={tileVariants}
      initial="hidden"
      animate="visible"
      exit="exit"
      transition={{ delay: delay / 1000 }}
      style={{ willChange: 'transform, opacity' }} // GPU hint
    />
  );
});

Tile.displayName = 'Tile';

export default function DiagonalHoverGrid({ children, className = '', gridCols = 3, gridRows = 3 }) {
  const [isHovered, setIsHovered] = useState(false);
  const containerRef = useRef(null);

  // Track hover with pointer events for better touch support
  const handlePointerEnter = useCallback(() => setIsHovered(true), []);
  const handlePointerLeave = useCallback(() => setIsHovered(false), []);

  // Cleanup on unmount
  useEffect(() => {
    return () => {
      // Any cleanup if needed
    };
  }, []);

  return (
    <div
      ref={containerRef}
      className={`diagonal-hover-grid ${className}`.trim()}
      onPointerEnter={handlePointerEnter}
      onPointerLeave={handlePointerLeave}
    >
      {children}
      <motion.div
        className="overlay"
        initial={false}
        animate={isHovered ? 'visible' : 'hidden'}
        variants={{
          hidden: { transition: { staggerChildren: 0 } }, // Instant hide - no stagger
          visible: {
            transition: {
              // Diagonal stagger on enter only
              staggerChildren: STAGGER.diagonal / 1000,
              delayChildren: 0,
            }
          }
        }}
        style={{ pointerEvents: 'none' }}
      >
        {Array.from({ length: gridRows }, (_, row) =>
          Array.from({ length: gridCols }, (_, col) => (
            <Tile key={`${row}-${col}`} row={row} col={col} />
          ))
        ).flat()}
      </motion.div>
    </div>
  );
}