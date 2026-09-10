const tg = window.Telegram?.WebApp;
if (tg) { tg.ready(); tg.expand(); tg.setHeaderColor('#102d2b'); }
const items = [
  { id: 1, icon: '💧', title: 'Устранить протечку', price: 1490 },
  { id: 2, icon: '🌀', title: 'Прочистить засор', price: 1890 },
  { id: 3, icon: '🚰', title: 'Установить смеситель', price: 1690 },
  { id: 4, icon: '🔧', title: 'Диагностика мастера', price: 990 }
];
let selected = [];
const root = document.getElementById('miniServices');
function render() {
  root.innerHTML = items.map(item => `<button class="mini-service ${selected.includes(item.id) ? 'selected' : ''}" data-id="${item.id}"><span>${item.icon}</span><div><b>${item.title}</b><small>от ${item.price.toLocaleString('ru-RU')} ₽</small></div><i></i></button>`).join('');
  const total = items.filter(item => selected.includes(item.id)).reduce((sum, item) => sum + item.price, 0);
  document.getElementById('miniTotal').textContent = total ? `от ${total.toLocaleString('ru-RU')} ₽` : 'Ничего не выбрано';
  document.getElementById('sendOrder').disabled = !selected.length;
}
root.addEventListener('click', event => { const button = event.target.closest('[data-id]'); if (!button) return; const id = Number(button.dataset.id); selected = selected.includes(id) ? selected.filter(value => value !== id) : [...selected, id]; tg?.HapticFeedback.selectionChanged(); render(); });
document.getElementById('sendOrder').addEventListener('click', () => { const payload = JSON.stringify({ services: selected, date: 'today' }); if (tg) tg.sendData(payload); else alert('Заказ сформирован. Откройте приложение внутри Telegram для отправки.'); });
document.querySelectorAll('.dates button').forEach(button => button.addEventListener('click', () => { document.querySelector('.dates .selected').classList.remove('selected'); button.classList.add('selected'); }));
render();
