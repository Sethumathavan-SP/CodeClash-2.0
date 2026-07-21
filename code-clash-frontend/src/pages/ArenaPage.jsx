import { useState, useRef, useEffect, useCallback } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useMatchSocket } from '../context/MatchSocketContext';
import { submitCode, getMatchResult } from '../api/matchApi';
import { Timer } from '../duel-arena-screen/contest-timer';
import { CodeMirrorEditor, LANGUAGES } from '../Components/CodeMirrorEditor';
import './ArenaPage.css';

const DIFFICULTY_COLOR = {
  EASY: '#4ade80',
  MEDIUM: '#f59e0b',
  HARD: '#f87171',
};

export function ArenaPage() {
  const { matchId } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();
  const { matchFound, matchResult, setMatchResult, clearMatch, forfeit } = useMatchSocket();

  // The backend has no GET /match endpoint; the question comes from the pair event.
  // Restore from sessionStorage so a refresh doesn't lose the problem.
  const [match, setMatch] = useState(() => {
    if (matchFound && String(matchFound.matchId) === String(matchId)) return matchFound;
    try {
      const raw = sessionStorage.getItem(`cc_match_${matchId}`);
      if (raw) return JSON.parse(raw);
    } catch { /* ignore */ }
    return null;
  });

  const opponent = match?.opponentUsername || 'Opponent';

  // Mark when the duel started so we can send elapsed ms as SubmissionTime
  // (the backend's Integer field can't hold a Date.now() epoch value).
  const matchStartRef = useRef(null);
  useEffect(() => {
    if (match && matchStartRef.current == null) matchStartRef.current = Date.now();
  }, [match]);

  const [selectedLanguage, setSelectedLanguage] = useState('java');
  const [code, setCode] = useState(() => {
    const def = LANGUAGES.find((l) => l.value === 'java') || LANGUAGES[0];
    return def?.starter || '';
  });

  const [submitting, setSubmitting] = useState(false);
  const [submitResult, setSubmitResult] = useState(null); // { status, message, failedTests }
  const [activePanel, setActivePanel] = useState('question'); // mobile: question | editor
  const [confirmQuit, setConfirmQuit] = useState(false); // guard against accidental forfeit

  function handleLanguageChange(language) {
    setSelectedLanguage(language);
    const langConfig = LANGUAGES.find((l) => l.value === language) || LANGUAGES[0];
    setCode(langConfig?.starter || '');
    setSubmitResult(null);
  }

  const handleSubmit = useCallback(async () => {
    if (!code.trim() || !match) return;
    setSubmitting(true);
    setSubmitResult(null);
    try {
      const submissionTime = matchStartRef.current != null ? Date.now() - matchStartRef.current : 0;
      const result = await submitCode(code, selectedLanguage, String(match.matchId), user?.userId, submissionTime);
      setSubmitResult(result);
    } catch (err) {
      setSubmitResult({ status: 'ERROR', message: 'Submission failed. Please try again.' });
    } finally {
      setSubmitting(false);
    }
  }, [code, selectedLanguage, match, user?.userId]);

  function leaveArena() {
    clearMatch();
    navigate('/home');
  }

  function handleQuit() {
    setConfirmQuit(true); // confirm before forfeiting
  }

  function confirmQuitMatch() {
    setConfirmQuit(false);
    forfeit(); // tell the backend we forfeit (active match = opponent wins)
    leaveArena();
  }

  // Timer ran out: the backend scores the winner by points, so fetch the final result.
  const handleTimerExpire = useCallback(async () => {
    if (matchResult) return;
    try {
      const result = await getMatchResult(String(matchId));
      setMatchResult(result);
    } catch {
      setMatchResult({
        matchId: String(matchId),
        winnerUsername: null,
        status: 'ACTIVE',
        message: "Time's up — could not determine the winner.",
      });
    }
  }, [matchId, matchResult, setMatchResult]);

  // When the backend reports the match is over, freeze the editor and show the result.
  const matchOver = matchResult && String(matchResult.matchId) === String(matchId);

  const difficultyLabel = match?.questionDifficulty || null;

  return (
    <div className="arena-root">
      <nav className="arena-nav">
        <div className="arena-nav-brand">
          <span className="arena-brand-dot">●</span>
          <span className="arena-brand-text">CODE CLASH</span>
        </div>

        <div className="arena-nav-center">
          <div className="arena-vs-badge">
            <span className="arena-player arena-you">{user?.username || 'You'}</span>
            <span className="arena-vs">VS</span>
            <span className="arena-player arena-opp">{opponent}</span>
          </div>
        </div>

        <div className="arena-nav-right">
          <div className="arena-timer-wrap">
            <span className="arena-timer-icon">⏱</span>
            <span className="arena-timer-display">
              <Timer
                hh={0}
                mm={15}
                ss={0}
                startEpoch={match?.matchStartTime}
                durationSeconds={900}
                onExpire={handleTimerExpire}
              />
            </span>
          </div>
          <div className="arena-nav-actions">
            <button
              id="btn-arena-submit"
              className="arena-btn-submit"
              onClick={handleSubmit}
              disabled={submitting || matchOver}
            >
              {submitting ? <span className="arena-spinner" /> : 'Submit'}
            </button>
            <button id="btn-arena-quit" className="arena-btn-quit" onClick={handleQuit}>
              Quit
            </button>
          </div>
        </div>
      </nav>

      <div className="arena-panel-toggle">
        <button
          className={activePanel === 'question' ? 'active' : ''}
          onClick={() => setActivePanel('question')}
        >
          Problem
        </button>
        <button
          className={activePanel === 'editor' ? 'active' : ''}
          onClick={() => setActivePanel('editor')}
        >
          Editor
        </button>
      </div>

      <div className="arena-body">
        <div className={`arena-question-panel ${activePanel !== 'question' ? 'arena-panel-hidden' : ''}`}>
          {!match && (
            <div className="arena-error-state">
              <p>Match data not found. Returning to home…</p>
            </div>
          )}

          {match && (
            <div className="arena-question-content">
              {difficultyLabel && (
                <span
                  className="arena-difficulty-badge"
                  style={{ color: DIFFICULTY_COLOR[difficultyLabel] || '#f4f4f4', borderColor: DIFFICULTY_COLOR[difficultyLabel] }}
                >
                  {difficultyLabel}
                </span>
              )}
              <h2 className="arena-question-title">
                {match.questionTitle || 'Problem Statement'}
              </h2>
              <div className="arena-question-desc">
                {match.questionDescription
                  ? match.questionDescription.split('\n').map((line, i) => (
                    <p key={i}>{line}</p>
                  ))
                  : <p>No description available.</p>}
              </div>

              {match.sampleTestCases?.length > 0 && (
                <div className="arena-samples">
                  <h3 className="arena-samples-title">Examples</h3>
                  {match.sampleTestCases.map((s, i) => (
                    <div key={i} className="arena-sample">
                      <div className="arena-sample-label">Example {i + 1}</div>
                      <div><span>Input:</span> <pre><code>{s.input}</code></pre></div>
                      <div><span>Output:</span> <pre><code>{s.expectedOutput}</code></pre></div>
                    </div>
                  ))}
                </div>
              )}
            </div>
          )}
        </div>

        <div className={`arena-editor-panel ${activePanel !== 'editor' ? 'arena-panel-hidden' : ''}`}>
          <CodeMirrorEditor
            value={code}
            onChange={setCode}
            language={selectedLanguage}
            onLanguageChange={handleLanguageChange}
            theme="vs-dark"
          />

          {submitResult && (
            <div className={`arena-result arena-result-${submitResult.status?.toLowerCase() || 'error'}`}>
              <div className="arena-result-header">
                <span className="arena-result-icon">
                  {submitResult.status === 'ACCEPTED' ? '✓' : '✗'}
                </span>
                <span className="arena-result-status">{submitResult.status}</span>
              </div>
              <p className="arena-result-msg">{submitResult.message}</p>
              {submitResult.failedTests?.length > 0 && (
                <div className="arena-failed-tests">
                  <p className="arena-failed-label">Failed Tests:</p>
                  {submitResult.failedTests.map((ft, i) => (
                    <div key={i} className="arena-failed-test">
                      <div><span>Input:</span> <code>{ft.input}</code></div>
                      <div><span>Expected:</span> <code>{ft.expectedOutput}</code></div>
                      <div><span>Got:</span> <code>{ft.actualOutput}</code></div>
                    </div>
                  ))}
                </div>
              )}
            </div>
          )}
        </div>
      </div>

      {matchOver && (
        <div className="arena-overlay">
          <div className="arena-result-card">
            <h2 className="arena-result-title">
              {!matchResult.winnerUsername
                ? "Time's Up"
                : matchResult.winnerUsername === user?.username ? 'Victory!' : 'Defeat'}
            </h2>
            <p className="arena-result-message">{matchResult.message}</p>
            {matchResult.winnerUsername && (
              <p className="arena-result-winner">Winner: {matchResult.winnerUsername}</p>
            )}
            <button id="btn-arena-leave" className="arena-btn-submit" onClick={leaveArena}>
              Back to Home
            </button>
          </div>
        </div>
      )}

      {confirmQuit && (
        <div className="arena-overlay">
          <div className="arena-confirm-card">
            <h2 className="arena-confirm-title">Quit match?</h2>
            <p className="arena-confirm-message">
              Leaving now counts as a forfeit — your opponent wins the match.
            </p>
            <div className="arena-confirm-actions">
              <button className="arena-btn-quit" onClick={() => setConfirmQuit(false)}>
                Keep Playing
              </button>
              <button id="btn-arena-confirm-quit" className="arena-btn-submit" onClick={confirmQuitMatch}>
                Quit & Forfeit
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
