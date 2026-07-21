import { useRef } from 'react';

// Card with a gold glow that tracks the cursor. Pass through className/tag.
export function SpotlightCard({ as: Tag = 'div', className = '', children, ...rest }) {
  const ref = useRef(null);

  function onMove(e) {
    const el = ref.current;
    if (!el) return;
    const r = el.getBoundingClientRect();
    el.style.setProperty('--mx', `${e.clientX - r.left}px`);
    el.style.setProperty('--my', `${e.clientY - r.top}px`);
  }

  return (
    <Tag ref={ref} className={`spotlight ${className}`.trim()} onMouseMove={onMove} {...rest}>
      {children}
    </Tag>
  );
}
