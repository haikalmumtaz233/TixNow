(function () {
  // ===== Base =====
  const root = document.documentElement;
  const btn = document.getElementById('themeToggle');
  const LS_KEY = 'tixnow_theme';

  // ===== Helpers =====
  const setBtnStyle = (mode) => {
    if (!btn) return;
    btn.classList.remove('btn-outline-dark', 'btn-outline-light');
    if (mode === 'dark') {
      btn.classList.add('btn-outline-light');
      btn.innerHTML = '<i class="bi bi-sun me-1"></i><span class="d-none d-sm-inline">Light</span>';
    } else {
      btn.classList.add('btn-outline-dark');
      btn.innerHTML = '<i class="bi bi-moon-stars me-1"></i><span class="d-none d-sm-inline">Dark</span>';
    }
  };

  // ===== Apply Mode =====
  const apply = (mode) => {
    if (mode === 'dark') root.classList.add('theme-dark');
    else root.classList.remove('theme-dark');
    setBtnStyle(mode);
  };

  // ===== Init =====
  const saved = localStorage.getItem(LS_KEY) || 'light';
  apply(saved);

  // ===== Toggle =====
  if (btn) {
    btn.addEventListener('click', () => {
      const next = root.classList.contains('theme-dark') ? 'light' : 'dark';
      localStorage.setItem(LS_KEY, next);
      apply(next);
    });
  }
})();
