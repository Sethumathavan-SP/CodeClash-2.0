import React, { useEffect, useState } from 'react';

// Entrance animation that plays on mount (not gated behind scrolling), so
// content is always reachable immediately. `delay` (ms) staggers siblings.
// Respects prefers-reduced-motion via CSS.
const Reveal = React.memo(({ as: Tag = 'div', delay = 0, className = '', children, ...rest }) => {
  const [visible, setVisible] = useState(false);

  useEffect(() => {
    // Next frame so the initial hidden state paints, then animate in.
    const id = requestAnimationFrame(() => setVisible(true));
    return () => cancelAnimationFrame(id);
  }, []);

  return (
    <Tag
      className={`reveal ${visible ? 'is-visible' : ''} ${className}`.trim()}
      style={delay ? { transitionDelay: `${delay}ms` } : undefined}
      {...rest}
    >
      {children}
    </Tag>
  );
});

export { Reveal };
