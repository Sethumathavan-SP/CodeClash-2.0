// Signature element: two facing code panels (you vs opponent) with a
// pulsing gold "VS" seam. Embodies the 1v1 duel. Purely presentational.

const YOU_CODE = (
  <>
    <span className="c">// your move</span>
    {'\n'}
    <span className="k">function</span> solve(arr) {'{'}
    {'\n  '}let s = 0;
    {'\n  '}<span className="k">for</span> (const x <span className="k">of</span> arr)
    {'\n    '}s += x;
    {'\n  '}<span className="k">return</span> s;
    {'\n}'}
  </>
);

const RIVAL_CODE = (
  <>
    <span className="c"># outpace them</span>
    {'\n'}
    <span className="k">def</span> solve(arr):
    {'\n  '}<span className="k">return</span> sum(arr)
  </>
);

export function DuelCore() {
  return (
    <div className="duel-core" aria-hidden="true">
      <div className="dc-panel dc-you">
        <div className="dc-bar">
          <span className="dc-dot" />
          <span className="dc-dot" />
          <span className="dc-dot" />
          <span className="dc-name">you.js</span>
        </div>
        <pre className="dc-code">{YOU_CODE}</pre>
      </div>

      <div className="dc-vs">VS</div>

      <div className="dc-panel dc-rival">
        <div className="dc-bar">
          <span className="dc-dot" />
          <span className="dc-dot" />
          <span className="dc-dot" />
          <span className="dc-name">rival.py</span>
        </div>
        <pre className="dc-code">{RIVAL_CODE}</pre>
      </div>
    </div>
  );
}
