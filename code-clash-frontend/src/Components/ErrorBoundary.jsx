import { Component } from 'react';

// Prevents a single render error from white-screening the whole app.
// Shows a recoverable message instead, so failures are visible, not blank.
export class ErrorBoundary extends Component {
  constructor(props) {
    super(props);
    this.state = { error: null };
  }

  static getDerivedStateFromError(error) {
    return { error };
  }

  componentDidCatch(error, info) {
    console.error('Page error:', error, info);
  }

  handleReset = () => {
    this.setState({ error: null });
    if (this.props.onReset) this.props.onReset();
  };

  render() {
    if (this.state.error) {
      return (
        <div className="error-boundary">
          <div className="error-boundary-card glass">
            <h2>Something broke on this page</h2>
            <p>{this.state.error.message || 'An unexpected error occurred.'}</p>
            <button className="btn btn-primary" onClick={this.handleReset}>
              Try Again
            </button>
          </div>
        </div>
      );
    }
    return this.props.children;
  }
}
