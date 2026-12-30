import { useRef, useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useMatchSocket } from '../context/MatchSocketContext';
import DiagonalHoverGrid from "../Components/DiagonalHoverGrid";
import './home-page.css';

function MouseGrid() {
  const gridRef = useRef(null);
  const [mousePos, setMousePos] = useState({ x: 0.5, y: 0.5 });
  const [intensity, setIntensity] = useState(0);
  const [gridSize] = useState({ cols: 12, rows: 8 });
  const animationRef = useRef(null);

  useEffect(() => {
    if (!gridRef.current) return;

    const element = gridRef.current;
    const handleMouseMove = (e) => {
      const rect = element.getBoundingClientRect();
      const x = (e.clientX - rect.left) / rect.width;
      const y = (e.clientY - rect.top) / rect.height;
      setMousePos({ x: Math.max(0, Math.min(1, x)), y: Math.max(0, Math.min(1, y)) });
      setIntensity(1);
    };

    const handleMouseLeave = () => {
      setIntensity(0);
    };

    element.addEventListener('mousemove', handleMouseMove);
    element.addEventListener('mouseleave', handleMouseLeave);

    return () => {
      element.removeEventListener('mousemove', handleMouseMove);
      element.removeEventListener('mouseleave', handleMouseLeave);
      if (animationRef.current) cancelAnimationFrame(animationRef.current);
    };
  }, []);

  useEffect(() => {
    if (intensity <= 0) return;

    let currentIntensity = intensity;
    const decay = () => {
      currentIntensity *= 0.98;
      if (currentIntensity > 0.01) {
        setIntensity(currentIntensity);
        animationRef.current = requestAnimationFrame(decay);
      } else {
        setIntensity(0);
      }
    };
    animationRef.current = requestAnimationFrame(decay);
    return () => cancelAnimationFrame(animationRef.current);
  }, [intensity]);

  const { cols, rows } = gridSize;
  const cellWidth = 100 / cols;
  const cellHeight = 100 / rows;

  const cells = [];
  for (let row = 0; row < rows; row++) {
    for (let col = 0; col < cols; col++) {
      const centerX = (col + 0.5) / cols;
      const centerY = (row + 0.5) / rows;
      const dx = mousePos.x - centerX;
      const dy = mousePos.y - centerY;
      const distance = Math.sqrt(dx * dx + dy * dy);
      const maxDist = Math.sqrt(0.5 * 0.5 + 0.5 * 0.5);
      const normalizedDist = Math.min(distance / maxDist, 1);

      const scale = 1 + intensity * (1 - normalizedDist) * 1.5;
      const opacity = 0.04 + intensity * (1 - normalizedDist) * 0.15;
      const rotate = intensity * (1 - normalizedDist) * 8 * (Math.random() - 0.5);
      const translateX = intensity * dx * 30 * (1 - normalizedDist);
      const translateY = intensity * dy * 30 * (1 - normalizedDist);
      const delay = (row * cols + col) * 0.005;

      cells.push(
        <div
          key={`${row}-${col}`}
          className="grid-cell"
          style={{
            left: `${col * cellWidth}%`,
            top: `${row * cellHeight}%`,
            width: `${cellWidth}%`,
            height: `${cellHeight}%`,
            transform: `translate(${translateX}px, ${translateY}px) scale(${scale}) rotate(${rotate}deg)`,
            opacity: opacity,
            transitionDelay: `${delay}s`,
            background: `linear-gradient(135deg,
              rgba(210, 179, 0, ${opacity * 2}) 0%,
              rgba(210, 179, 0, ${opacity}) 50%,
              transparent 100%)`
          }}
        />
      );
    }
  }

  return (
    <div
      ref={gridRef}
      className="mouse-grid"
      aria-hidden="true"
    >
      <div className="grid-lines">
        {[...Array(cols + 1)].map((_, i) => (
          <div key={i} className="grid-line vertical" style={{ left: `${(i / cols) * 100}%` }} />
        ))}
        {[...Array(rows + 1)].map((_, i) => (
          <div key={i} className="grid-line horizontal" style={{ top: `${(i / rows) * 100}%` }} />
        ))}
      </div>
      <div className="grid-cells" style={{ transition: 'opacity 0.3s ease-out' }}>
        {cells}
      </div>
    </div>
  );
}

function HeroSection({ onStartArena }) {
  return (
    <section className="hero-section" aria-labelledby="hero-title">
      <div className="hero-content">
        <p className="hero-badge">
          <span className="badge-dot" aria-hidden="true">●</span>
          LIVE GLOBAL ARENA
        </p>
        <h1 id="hero-title" className="hero-title">
          CODE <span className="hero-title-gold">CLASH</span>
        </h1>
        <p className="hero-subtitle">
          Real-time competitive coding duels. 15 minutes. One problem. Winner takes all.
        </p>
        <div className="hero-stats">
          <div className="hero-stat">
            <span className="hero-stat-value">15min</span>
            <span className="hero-stat-label">Per Match</span>
          </div>
          <div className="hero-stat">
            <span className="hero-stat-value">1v1</span>
            <span className="hero-stat-label">Format</span>
          </div>
          <div className="hero-stat">
            <span className="hero-stat-value">6+</span>
            <span className="hero-stat-label">Languages</span>
          </div>
        </div>
        <button
          className="hero-cta"
          onClick={onStartArena}
          aria-label="Start a new arena match"
        >
          <span className="cta-text">Start Arena</span>
          <span className="cta-estimate">ESTIMATED QUEUE: ~12s</span>
        </button>
      </div>
    </section>
  );
}

function FeaturesSection() {
  const features = [
    {
      icon: '⚡',
      title: 'REAL-TIME DUELS',
      desc: 'Matchmake instantly and code head-to-head in live 1v1 battles'
    },
    {
      icon: '🏆',
      title: 'RANKED LEADERBOARDS',
      desc: 'Climb the global rankings and prove your algorithmic supremacy'
    },
    {
      icon: '🎯',
      title: 'CURATED PROBLEMS',
      desc: 'Hand-picked challenges across all difficulty levels and topics'
    },
    {
      icon: '⚔️',
      title: 'MULTI-LANGUAGE',
      desc: 'Code in Java, Python, C++, JavaScript, Go, Rust, and more'
    },
  ];

  return (
    <section className="features-section" aria-labelledby="features-title">
      <h2 id="features-title" className="features-title">WHY CODE CLASH</h2>
      <div className="features-grid">
        {features.map((feature, i) => (
          <div key={i} className="feature-card">
            <span className="feature-icon" aria-hidden="true">{feature.icon}</span>
            <h3 className="feature-title">{feature.title}</h3>
            <p className="feature-desc">{feature.desc}</p>
          </div>
        ))}
      </div>
    </section>
  );
}

function InteractiveDuelPreview({ onStartArena }) {
  return (
    <section className="duel-preview" aria-labelledby="duel-preview-title">
      <h2 id="duel-preview-title" className="duel-preview-title">LIVE ARENA PREVIEW</h2>
      <DiagonalHoverGrid className="duel-hover-grid" gridCols={3} gridRows={3}>
        <div className="duel-preview-card">
          <div className="duel-preview-header">
            <span className="duel-dot you" aria-hidden="true">●</span>
            <span className="duel-player you">You</span>
            <span className="duel-vs">VS</span>
            <span className="duel-player opponent">Opponent</span>
            <span className="duel-dot opponent" aria-hidden="true">●</span>
          </div>
          <div className="duel-preview-code">
            <pre className="code-you"><code dangerouslySetInnerHTML={{ __html: `function twoSum(nums, target) {
  const map = new Map();
  for (let i = 0; i < nums.length; i++) {
    const complement = target - nums[i];
    if (map.has(complement)) {
      return [map.get(complement), i];
    }
    map.set(nums[i], i);
  }
}` }} /></pre>
            <pre className="code-opponent"><code dangerouslySetInnerHTML={{ __html: `def two_sum(nums, target):
    seen = {}
    for i, num in enumerate(nums):
        complement = target - num
        if complement in seen:
            return [seen[complement], i]
        seen[num] = i` }} /></pre>
          </div>
          <button className="duel-preview-btn" onClick={onStartArena}>
            Enter the Arena
          </button>
        </div>
      </DiagonalHoverGrid>
    </section>
  );
}

export function HomePage() {
  const navigate = useNavigate();
  const { startMatch } = useMatchSocket();
  const handleStartArena = () => {
    startMatch();
    navigate('/queue');
  };

  return (
    <>
      <MouseGrid />
      <main className="home-main">
        <HeroSection onStartArena={handleStartArena} />
        <FeaturesSection />
        <InteractiveDuelPreview onStartArena={handleStartArena} />
      </main>
    </>
  );
}