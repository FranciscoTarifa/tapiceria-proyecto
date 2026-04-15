# 🚀 TAPICERÍA - GUÍA RÁPIDA

## Tiempo estimado: 15 minutos

---

## 1. CREAR DB EN SUPABASE

1. Ir a https://supabase.com e iniciar sesión
2. Click en tu proyecto
3. Ir a **SQL Editor** (menú izquierdo)
4. Copiar todo el código de abajo y click **Run**

```sql
-- PRODUCTOS
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    image_url VARCHAR(500),
    category VARCHAR(100),
    active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- PORTFOLIO
CREATE TABLE portfolio_items (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    client_name VARCHAR(200),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE portfolio_images (
    id BIGSERIAL PRIMARY KEY,
    portfolio_id BIGINT REFERENCES portfolio_items(id) ON DELETE CASCADE,
    image_url VARCHAR(500) NOT NULL,
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- MENSAJES
CREATE TABLE contact_messages (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    email VARCHAR(200) NOT NULL,
    phone VARCHAR(50),
    message TEXT NOT NULL,
    read BOOLEAN DEFAULT false,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ÓRDENES
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT REFERENCES products(id),
    customer_name VARCHAR(200),
    customer_email VARCHAR(200),
    customer_phone VARCHAR(50),
    status VARCHAR(50) DEFAULT 'pending',
    mp_preference_id VARCHAR(200),
    mp_payment_id VARCHAR(200),
    amount DECIMAL(10,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ADMIN
CREATE TABLE admin_user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Crear bucket de imágenes
1. Ir a **Storage** (menú izquierdo)
2. Click "New bucket"
3. Nombre: `images`
4. Activar "Public bucket"
5. Save

---

## 2. OBTENER CREDENCIALES

### Supabase - Database
En proyecto Supabase:
- **Settings** → **Database**
- Copiar "Connection string" (primera opción)
- Ejemplo: `jdbc:postgresql://abc123.supabase.co:5432/postgres`
- El usuario es `postgres`
- La password está en "Database password" (si no la guardaste, reseteala)

### Supabase - API
- **Settings** → **API**
- Copiar "Project URL" → `https://abc123.supabase.co`
- Copiar "anon public" key

### MercadoPago
- Ir a https://www.mercadopago.com.ar/developers/panel
- Mis credenciales → Tu usuario
- Copiar "Access Token"

---

## 3. CONFIGURAR EN INTELLIJ

1. Abrir proyecto `tapiceria` en IntelliJ
2. Ir a **File → Project Structure → Modules**
3. Asegurarse que src/main/java esté marcado como Sources
4. Ir a **Run → Edit Configurations**
5. Seleccionar "Spring Boot" (si no existe, crear nueva)
6. En **Environment variables** pegar:

```
DB_URL=jdbc:postgresql://[TU-PROJECT].supabase.co:5432/postgres
DB_USER=postgres
DB_PASSWORD=[TU-DB-PASSWORD]
SUPABASE_URL=https://[TU-PROJECT].supabase.co
SUPABASE_KEY=[TU-ANON-KEY]
SUPABASE_BUCKET=images
MERCADOPAGO_ACCESS_TOKEN=[TU-MP-TOKEN]
APP_BASE_URL=http://localhost:8080
```

(Reemplazar todo lo que dice [TU-XXX] con tus datos reales)

---

## 4. EJECUTAR

1. Click en botón verde ▶ de IntelliJ
2. O en terminal:
```bash
cd tapiceria
mvn spring-boot:run
```

3. Abrir http://localhost:8080

---

## 5. PRIMEROS PASOS

### Agregar producto
```bash
curl -X POST http://localhost:8080/api/admin/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Silla tapizada","description":"Silla de comedor","price":25000,"imageUrl":"https://..."}'
```
(Ahora con credentials:include en Postman o usarUI del admin)

### Credenciales admin
- Usuario: `admin`
- Password: `tapiceria2024`

---

## SOLUCIÓN RÁPIDA DE ERRORES

| Error | Solución |
|-------|-----------|
| "Connection refused" | Revisar DB_USER y DB_PASSWORD |
| "Table does not exist" | Ejecutar SQL en Supabase |
| "Image upload failed" | Crear bucket "images" en Storage |
| "Pago no funciona" | Verificar MERCADOPAGO_ACCESS_TOKEN |

---

## DUDAS?
- No-compiles? Ejecutá `mvn clean install` primero
- Error de Java? Verificá tener Java 17
- Necesitás ayuda extra?Estoy aquí