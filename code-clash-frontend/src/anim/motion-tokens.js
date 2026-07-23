// Animation tokens - Single source of truth for motion values
// Matches existing CSS tokens from index.css: --ease, --t, --t-fast

// Easing functions (matches CSS cubic-bezier(0.16, 1, 0.3, 1))
export const ease = [0.16, 1, 0.3, 1];

// Duration constants (matching CSS)
export const duration = {
  fast: 0.15,   // --t-fast: 0.15s
  normal: 0.2,  // --t: 0.2s
  slow: 0.3,    // Slightly slower for some transitions
};

// Transition configurations
export const TRANSITION = {
  // Spring for magnetic/button interactions
  spring: {
    type: 'spring',
    stiffness: 400,
    damping: 24,
  },
  // Normal for layout/entrance animations
  normal: {
    duration: duration.normal,
    ease,
  },
  // Fast for hover effects
  fast: {
    duration: duration.fast,
    ease,
  },
  // Slow for background/ambient animations
  slow: {
    duration: duration.slow,
    ease,
  },
};

// Stagger configurations for DiagonalHoverGrid
export const STAGGER = {
  // Delay per diagonal step (row + col) in milliseconds
  diagonal: 40, // 40ms per step (0,40,80,120,160ms for 3x3 grid)
};

// Variants for different components
export const MAGNETIC_VARIANTS = {
  rest: { scale: 1 },
  hover: { scale: 1.03 },
  tap: { scale: 0.97 },
};

export const SPOTLIGHT_VARIANTS = {
  hover: { scale: 1.02, transition: TRANSITION.fast },
};

// Tile variants for DiagonalHoverGrid
export const TILE_VARIANTS = {
  hidden: { opacity: 0, scale: 0.8 },
  visible: {
    opacity: 0.12,
    scale: 1,
    transition: {
      duration: 0.1, // Fast 100ms pop-in
      ease,
    }
  },
  exit: { opacity: 0, scale: 0.8 },
};

// Reveal variants (for existing Reveal component migration)
export const REVEAL_VARIANTS = {
  hidden: { opacity: 0, y: 16 },
  visible: {
    opacity: 1,
    y: 0,
    transition: {
      duration: 0.3,
      ease,
    }
  },
};