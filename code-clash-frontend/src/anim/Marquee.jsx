// Infinite horizontal ticker. Duplicates the item set so a -50% translate loops seamlessly.
export function Marquee({ items, separator = '•' }) {
  const doubled = [...items, ...items];
  return (
    <div className="marquee" role="presentation">
      <div className="marquee-track">
        {doubled.map((it, i) => (
          <span className="marquee-item" key={i} aria-hidden={i >= items.length}>
            {it}
            <b>{separator}</b>
          </span>
        ))}
      </div>
    </div>
  );
}
