/**
 * useThrottle - Custom hook to throttle a callback function
 * @param {Function} fn - Function to throttle
 * @param {number} delay - Delay in ms
 * @returns {Function} - Throttled function
 */
export function useThrottle(fn, delay) {
  // Use refs for latest values to avoid stale closure issues
  const lastRun = React.useRef(Date.now());
  const timeout = React.useRef(null);

  // Cleanup timeout on unmount
  React.useEffect(() => {
    return () => {
      if (timeout.current) {
        cancelAnimationFrame(timeout.current);
      }
    };
  }, []);

  // Return memoized throttled function
  return React.useCallback(
    (...args) => {
      const elapsed = Date.now() - lastRun.current;

      // Clear existing timeout
      if (timeout.current) {
        cancelAnimationFrame(timeout.current);
      }

      if (elapsed >= delay) {
        // Execute immediately if enough time has passed
        lastRun.current = Date.now();
        fn(...args);
      } else {
        // Schedule for later
        timeout.current = requestAnimationFrame(() => {
          lastRef.current = Date.now();
          fn(...args);
          timeout.current = null;
        });
      }
    },
    [fn, delay]
  );
}

/**
 * useRafThrottle - Throttle using requestAnimationFrame (better for UI events)
 * @param {Function} fn - Function to throttle
 * @returns {Function} - Throttled function that runs at most once per frame
 */
export function useRafThrottle(fn) {
  const requestRef = React.useRef(null);
  const lastArgsRef = React.useRef(null);
  const calledRef = React.useRef(false);

  // Cancel on unmount
  React.useEffect(() => {
    return () => {
      if (requestRef.current) {
        cancelAnimationFrame(requestRef.current);
      }
    };
  }, []);

  return React.useCallback(
    (...args) => {
      lastArgsRef.current = args;

      if (!calledRef.current) {
        calledRef.current = true;
        requestRef.current = requestAnimationFrame(() => {
          fn(...lastArgsRef.current);
          calledRef.current = false;
          requestRef.current = null;
        });
      }
    },
    [fn]
  );
}