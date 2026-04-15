// Cart State
let cart = JSON.parse(localStorage.getItem('cart')) || [];

document.addEventListener('DOMContentLoaded', () => {
    updateCartUI();
    
    // Contact form AJAX
    const form = document.getElementById('contact-form');
    if (form) {
        form.addEventListener('submit', async (e) => {
            e.preventDefault();
            const formData = new FormData(form);
            const data = Object.fromEntries(formData);
            
            try {
                const response = await fetch(form.action, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });
                
                if (response.ok) {
                    document.getElementById('contact-message').textContent = "¡Mensaje enviado con éxito! Nos comunicaremos pronto.";
                    form.reset();
                } else {
                    throw new Error('Error en el envío');
                }
            } catch (err) {
                document.getElementById('contact-message').textContent = "Ocurrió un error. Por favor intentá nuevamente.";
                document.getElementById('contact-message').style.color = "var(--danger)";
            }
        });
    }

    // Smooth scroll para anclas nav
    document.querySelectorAll('.nav-links a').forEach(anchor => {
        anchor.addEventListener('click', function(e) {
            e.preventDefault();
            const targetId = this.getAttribute('href').substring(1);
            const targetEl = document.getElementById(targetId);
            if(targetEl) {
                window.scrollTo({
                    top: targetEl.offsetTop - 80,
                    behavior: 'smooth'
                });
            }
        });
    });
});

// Funciones de Carrito
function toggleCart() {
    const sidebar = document.getElementById('cart-sidebar');
    const overlay = document.getElementById('cart-overlay');
    sidebar.classList.toggle('active');
    overlay.classList.toggle('active');
}

function addToCart(id, name, price, image) {
    // Si la url de imagen está vacía usa el placeholder Unsplash del backend
    if (!image || image === 'null') {
        image = 'https://images.unsplash.com/photo-1598300042247-d088f8ab3a91?q=80&w=800&auto=format&fit=crop';
    }

    const existingItem = cart.find(item => item.id === id);
    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({ id, name, price, quantity: 1, image });
    }
    
    saveCart();
    updateCartUI();
    
    // Feedback visual abriendo Sidebar
    const sidebar = document.getElementById('cart-sidebar');
    if(!sidebar.classList.contains('active')) {
        toggleCart();
    }
}

function removeFromCart(id) {
    cart = cart.filter(item => item.id !== id);
    saveCart();
    updateCartUI();
}

function saveCart() {
    localStorage.setItem('cart', JSON.stringify(cart));
}

function updateCartUI() {
    const countEl = document.getElementById('cart-count');
    const itemsEl = document.getElementById('cart-items');
    const totalEl = document.getElementById('cart-total-price');
    
    if(!countEl || !itemsEl || !totalEl) return;

    const totalCount = cart.reduce((sum, item) => sum + item.quantity, 0);
    countEl.textContent = totalCount;
    
    if (cart.length === 0) {
        itemsEl.innerHTML = '<p style="color:var(--text-secondary);text-align:center;margin-top:2rem;">El carrito está vacío</p>';
        totalEl.textContent = '$0.00';
        return;
    }

    let html = '';
    let total = 0;
    
    cart.forEach(item => {
        const itemTotal = parseFloat(item.price) * item.quantity;
        total += itemTotal;
        html += `
            <div class="cart-item">
                <img src="${item.image}" alt="${item.name}" onerror="this.src='https://images.unsplash.com/photo-1598300042247-d088f8ab3a91?q=80&w=800&auto=format&fit=crop'">
                <div class="cart-item-info">
                    <h4>${item.name}</h4>
                    <p>1 x $${parseFloat(item.price).toFixed(2)}</p>
                    <button class="cart-item-remove" onclick="removeFromCart(${item.id})">Quitar</button>
                </div>
            </div>
        `;
    });
    
    itemsEl.innerHTML = html;
    totalEl.textContent = '$' + total.toFixed(2);
}

async function processCheckout() {
    if (cart.length === 0) {
        alert("Agregá productos al carrito primero.");
        return;
    }
    
    try {
        const primaryItem = cart[0]; 
        // Mock payload. El controlador espera data.productId, data.productName, data.price, data.quantity
        const payload = {
            productId: primaryItem.id,
            productName: cart.length > 1 ? primaryItem.name + ' y otros' : primaryItem.name,
            price: cart.reduce((sum, item) => sum + (parseFloat(item.price) * item.quantity), 0),
            quantity: 1
        };

        const response = await fetch('/api/payment/create-preference', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });

        const data = await response.json();
        
        if (data.url) {
            // Vaciar el carro una vez que inicia checkout localmente
            cart = [];
            saveCart();
            updateCartUI();
            
            // Redirect a mp
            window.location.href = data.url;
        } else {
            alert('Error generando link de pago.');
        }

    } catch (error) {
        alert("El servicio de pagos no está disponible.");
    }
}