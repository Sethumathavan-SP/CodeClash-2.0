import React from 'react';
import './DiagonalHoverGrid.css';

/**
 * DiagonalHoverGrid - A reusable component that adds a diagonal hover animation
 * overlay (3x3 grid) to its children.
 *
 * Usage:
 *   <DiagonalHoverGrid className="my-card">
 *     {/* Your content */}
 *   </DiagonalHoverGrid>
 *
 * The component expects its children to be a single element or a fragment.
 * It will render the children underneath the overlay.
 */
export default function DiagonalHoverGrid({ children, className = '' }) {
  return (
    <div className={`diagonal-hover-grid ${className}`}>
      {children}
      <div className="overlay">
        {/* Create 9 tiles */}
        {[1, 2, 3, 4, 5, 6, 7, 8, 9].map((_, idx) => (
          <div key={idx} className="tile" />
        ))}
      </div>
    </div>
  );
}