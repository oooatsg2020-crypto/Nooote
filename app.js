const services = [
  { id: 1, icon: '💧', title: 'Устранение протечки', description: 'Найдём причину и устраним течь без лишнего ремонта', price: 1490 },
  { id: 2, icon: '🌀', title: 'Устранение засора', description: 'Прочистим раковину, ванну или канализацию', price: 1890 },
  { id: 3, icon: '🚰', title: 'Установка смесителя', description: 'Демонтируем старый и аккуратно установим новый', price: 1690 },
  { id: 4, icon: '🚽', title: 'Ремонт унитаза', description: 'Исправим слив, течь и заменим арматуру бачка', price: 1590 },
  { id: 5, icon: '♨️', title: 'Установка радиатора', description: 'Подключим и проверим герметичность системы', price: 3490 },
  { id: 6, icon: '🔧', title: 'Вызов и диагностика', description: 'Если не уверены, что именно случилось', price: 990 }
];

let cart = JSON.parse(localStorage.getItem('teplyKranCart') || '[]');
const byId = (id) => document.getElementById(id);
const formatPrice = (value) => new Intl.NumberFormat('ru-RU').format(value) + ' ₽';

function renderServices() {
  byId('serviceGrid').innerHTML = services.map(service => `
    <article class="service-card">
      <div class="service-card__icon">${service.icon}</div>
      <h3>${service.title}</h3><p>${service.description}</p>
      <footer><b>от ${formatPrice(service.price)}</b><button class="add-button ${cart.includes(service.id) ? 'added' : ''}" data-add="${service.id}" aria-label="Добавить ${service.title}">${cart.includes(service.id) ? '✓' : '+'}</button></footer>
    </article>`).join('');
}

function renderCart() {
  const selected = cart.map(id => services.find(service => service.id === id)).filter(Boolean);
  byId('cartCount').textContent = selected.length;
  byId('cartItems').innerHTML = selected.map(service => `<div class="cart-item"><div class="cart-item__icon">${service.icon}</div><div><b>${service.title}</b><span>от ${formatPrice(service.price)}</span></div><button data-remove="${service.id}" aria-label="Удалить">×</button></div>`).join('');
  byId('cartTotal').textContent = formatPrice(selected.reduce((sum, service) => sum + service.price, 0));
  byId('emptyCart').hidden = selected.length > 0;
  byId('cartFooter').classList.toggle('visible', selected.length > 0);
  localStorage.setItem('teplyKranCart', JSON.stringify(cart));
  renderServices();
}

function openCart() { byId('cartDrawer').classList.add('open'); byId('overlay').classList.add('open'); byId('cartDrawer').setAttribute('aria-hidden', 'false'); }
function closeCart() { byId('cartDrawer').classList.remove('open'); byId('overlay').classList.remove('open'); byId('cartDrawer').setAttribute('aria-hidden', 'true'); }

document.addEventListener('click', (event) => {
  const add = event.target.closest('[data-add]');
  const remove = event.target.closest('[data-remove]');
  if (add) { const id = Number(add.dataset.add); cart = cart.includes(id) ? cart.filter(item => item !== id) : [...cart, id]; renderCart(); }
  if (remove) { cart = cart.filter(item => item !== Number(remove.dataset.remove)); renderCart(); }
});

byId('cartButton').addEventListener('click', openCart);
byId('overlay').addEventListener('click', closeCart);
document.querySelector('[data-close]').addEventListener('click', closeCart);
byId('checkoutButton').addEventListener('click', () => { closeCart(); byId('orderDialog').showModal(); });
byId('consultButton').addEventListener('click', () => byId('orderDialog').showModal());
document.querySelector('[data-dialog-close]').addEventListener('click', () => byId('orderDialog').close());
byId('orderForm').addEventListener('submit', (event) => {
  event.preventDefault(); byId('orderDialog').close(); cart = []; renderCart(); event.target.reset();
  byId('toast').classList.add('show'); setTimeout(() => byId('toast').classList.remove('show'), 3500);
});
byId('menuButton').addEventListener('click', () => document.querySelector('#services').scrollIntoView());
document.addEventListener('keydown', event => { if (event.key === 'Escape') closeCart(); });

renderCart();
