const themeToggle = document.getElementById('themeToggle');


const savedTheme = localStorage.getItem('theme');
const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches;
const currentTheme = savedTheme || (prefersDark ? 'dark' : 'light');


document.documentElement.setAttribute('data-theme', currentTheme);
updateToggleIcon(currentTheme);


themeToggle.addEventListener('click', () => {
  const theme = document.documentElement.getAttribute('data-theme');
  const newTheme = theme === 'light' ? 'dark' : 'light';

  document.documentElement.setAttribute('data-theme', newTheme);
  localStorage.setItem('theme', newTheme);
  updateToggleIcon(newTheme);
});

function updateToggleIcon(theme) {
  if (theme === 'dark') {
    themeToggle.textContent = '☀️';
    themeToggle.title = 'Zu Light Mode wechseln';
  } else {
    themeToggle.textContent = '🌙';
    themeToggle.title = 'Zu Dark Mode wechseln';
  }
}
