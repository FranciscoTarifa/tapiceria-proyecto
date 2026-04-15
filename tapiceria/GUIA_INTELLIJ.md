# Guía Visual: Cómo ejecutar en IntelliJ

## Paso 1: Abrir el proyecto
1. Abrir IntelliJ
2. File → Open
3. Ir a: `C:\Users\Fran\Desktop\Tapiceria\tapiceria`
4. Click "OK" y luego "Open as Project"

---

## Paso 2: Configurar Run
1. Buscar arriba donde dice **"Run"** (en el menú)
2. Click en **"Run"**
3. Click en **"Edit Configurations..."**

---

## Paso 3: Agregar variables
1. En la ventana que se abre, buscar **"Spring Boot: TapiceriaApplication"**
2. Click en la pestaña **"Environment"**
3. En **"Environment variables"**, escribir:
```
DB_URL=jdbc:postgresql://db.szhspujfbvvrjfvnbtru.supabase.co:5432/postgres?sslmode=require;DB_USER=postgres;DB_PASSWORD=pruebatapiceria;SUPABASE_URL=https://szhspujfbvvrjfvnbtru.supabase.co;SUPABASE_KEY=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InN6aHNwdWpmYnZ2cmpmdm5idHJ1Iiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzYyMDk0NTYsImV4cCI6MjA5MTc4NTQ1Nn0.Lyks84cXVSeMtVScWvSCfqrEqmCuOTpyh2Yx7R8vAm8;SUPABASE_BUCKET=images
```

(Wrapped en una sola línea con punto y coma)

4. Click en **"Apply"**
5. Click en **"OK"**

---

## Paso 4: Ejecutar
1. Buscar el botón **verde ▶** arriba a la derecha
2. Click en él

---

## Cuando funcione:
- Sitio web: http://localhost:8080
- Login admin: admin / tapiceria2024