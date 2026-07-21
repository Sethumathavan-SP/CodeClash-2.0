import { useState, useCallback, useMemo, useEffect } from 'react';
import CodeMirror from '@uiw/react-codemirror';
import { EditorView } from '@codemirror/view';
import { java } from '@codemirror/lang-java';
import { python } from '@codemirror/lang-python';
import { cpp } from '@codemirror/lang-cpp';
import { javascript } from '@codemirror/lang-javascript';
import { vscodeDark } from '@uiw/codemirror-theme-vscode';
import './CodeMirrorEditor.css';

/**
 * Language configurations with CodeMirror language extensions and starter templates
 */
export const LANGUAGES = [
  {
    label: 'Java',
    value: 'java',
    id: 'java',
    starter: `import java.util.*;\nimport java.io.*;\n\npublic class Solution {\n    public static void main(String[] args) {\n        // Write your solution here\n    }\n}`,
  },
  {
    label: 'Python',
    value: 'python',
    id: 'python',
    starter: `# Write your solution here\n\ndef solution():\n    pass\n\nif __name__ == "__main__":\n    solution()`,
  },
  {
    label: 'C++',
    value: 'cpp',
    id: 'cpp',
    starter: `#include <bits/stdc++.h>\nusing namespace std;\n\nint main() {\n    ios::sync_with_stdio(false);\n    cin.tie(nullptr);\n    \n    // Write your solution here\n    \n    return 0;\n}`,
  },
  {
    label: 'JavaScript',
    value: 'javascript',
    id: 'javascript',
    starter: `// Write your solution here\n\nfunction solution() {\n    \n}\n\nsolution();`,
  },
];

const LANG_EXTENSIONS = {
  java,
  python,
  cpp,
  javascript,
};

/**
 * CodeMirrorEditor - A reusable code editor component for competitive programming
 *
 * @param {Object} props
 * @param {string} props.value - Current code content
 * @param {Function} props.onChange - Callback when code changes
 * @param {string} props.language - Current language value (e.g., 'java', 'python')
 * @param {Function} props.onLanguageChange - Callback when language changes
 * @param {string} props.theme - Editor theme (currently always dark)
 * @param {string} props.height - Editor height (default: '100%')
 * @param {boolean} props.readOnly - Whether editor is read-only
 * @param {Object} props.options - Reserved for compatibility (ignored)
 * @param {boolean} props.showLanguageSelector - Whether to show language selector toolbar
 * @param {string} props.placeholder - Placeholder text when editor is empty
 */
export function CodeMirrorEditor({
  value = '',
  onChange,
  language = 'java',
  onLanguageChange,
  theme = 'vs-dark',
  height = '100%',
  readOnly = false,
  options = {},
  showLanguageSelector = true,
  placeholder = 'Start coding here...',
}) {
  const [selectedLang, setSelectedLang] = useState(() => {
    return LANGUAGES.find((l) => l.value === language) || LANGUAGES[0];
  });

  const [code, setCode] = useState(value);

  // Sync code with prop value
  const handleChange = useCallback((newValue) => {
    const val = newValue ?? '';
    setCode(val);
    onChange?.(val);
  }, [onChange]);

  // Sync internal state when parent's value changes (e.g., after language change)
  useEffect(() => {
    if (value !== code) {
      setCode(value);
    }
  }, [value, code]);

  // Handle language change
  const handleLangChange = useCallback((lang) => {
    setSelectedLang(lang);
    setCode(lang.starter);
    onLanguageChange?.(lang.value);
  }, []);

  // Sync selected language when prop changes
  const syncedLang = useMemo(() => {
    return LANGUAGES.find((l) => l.value === language) || LANGUAGES[0];
  }, [language]);

  useEffect(() => {
    if (selectedLang.value !== syncedLang.value) {
      setSelectedLang(syncedLang);
      if (code === selectedLang.starter || code.trim() === '') {
        setCode(syncedLang.starter);
      }
    }
  }, [syncedLang, selectedLang, code]);

  // Build the language extension + line wrapping
  const extensions = useMemo(() => {
    const langExt = LANG_EXTENSIONS[selectedLang.value] || LANG_EXTENSIONS.java;
    return [langExt(), EditorView.lineWrapping];
  }, [selectedLang]);

  const basicSetup = useMemo(
    () => ({
      lineNumbers: true,
      foldGutter: false,
      highlightActiveLine: true,
      highlightActiveLineGutter: true,
      autocompletion: true,
      bracketMatching: true,
      closeBrackets: true,
      indentOnInput: true,
      highlightSelectionMatches: true,
    }),
    []
  );

  return (
    <div className="cm-editor-container" style={{ height, display: 'flex', flexDirection: 'column' }}>
      {showLanguageSelector && (
        <div className="cm-editor-toolbar" role="toolbar" aria-label="Language selection">
          <div className="cm-lang-select">
            {LANGUAGES.map((lang) => (
              <button
                key={lang.value}
                id={`btn-lang-${lang.value}`}
                className={`cm-lang-btn ${selectedLang.value === lang.value ? 'active' : ''}`}
                onClick={() => handleLangChange(lang)}
                aria-pressed={selectedLang.value === lang.value}
                title={lang.label}
              >
                {lang.label}
              </button>
            ))}
          </div>
        </div>
      )}

      <div className="cm-editor-wrapper" style={{ flex: 1, minHeight: 0, position: 'relative' }}>
        <CodeMirror
          value={code}
          height="100%"
          theme={vscodeDark}
          extensions={extensions}
          onChange={handleChange}
          readOnly={readOnly}
          editable={!readOnly}
          basicSetup={basicSetup}
          placeholder={placeholder}
          style={{ height: '100%' }}
          onCreateEditor={(view) => view.focus()}
        />
      </div>
    </div>
  );
}

export default CodeMirrorEditor;
