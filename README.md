# Hallyu Wave — Industria del K-pop (Proyecto académico)

Sitio web informativo sobre la industria del K-pop, hecho con:

- **HTML5 + CSS3** (páginas en `src/main/resources/static/`)
- **JavaScript** (fetch al backend)
- **Java Web** (Spring Boot con Tomcat embebido, controlador REST)
- **Sin base de datos**: los usuarios registrados se guardan en una lista en memoria (`ArrayList`) dentro de `RegistroController.java`. Se pierden si el servidor se reinicia — es solo para fines académicos.

## Estructura

```
kpop-industry-web/
├── pom.xml
├── src/main/java/com/kpop/web/
│   ├── KpopWebApplication.java   (arranca el servidor)
│   ├── RegistroController.java   (API REST: /api/registro y /api/usuarios)
│   └── Usuario.java              (modelo simple, sin JPA/BD)
└── src/main/resources/
    ├── application.properties
    └── static/
        ├── index.html
        ├── historia.html
        ├── agencias.html
        ├── generaciones.html
        ├── registro.html
        ├── css/styles.css
        └── js/script.js
```

## Cómo correrlo en tu computadora

Requisitos: **Java 17+** y **Maven** instalados.

```bash
mvn spring-boot:run
```

Luego abre en el navegador: `http://localhost:8080`

---

# 1. Subir el proyecto a GitHub desde cero

### Paso 1 — Crea una cuenta y el repositorio en GitHub
1. Entra a https://github.com y crea una cuenta si no tienes.
2. Clic en **New repository** (botón verde, arriba a la derecha).
3. Ponle un nombre, por ejemplo `kpop-industry-web`.
4. Déjalo en **Public** (o Private si prefieres).
5. **No marques** "Add a README" (ya tenemos uno) y clic en **Create repository**.
6. GitHub te mostrará una URL como: `https://github.com/tu-usuario/kpop-industry-web.git` — cópiala.

### Paso 2 — Instala Git (si no lo tienes)
- Windows: descarga desde https://git-scm.com/downloads
- Mac: `brew install git` (o ya viene instalado)
- Linux: `sudo apt install git`

Configura tu identidad una sola vez:
```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu-correo@ejemplo.com"
```

### Paso 3 — Sube el proyecto
Abre una terminal **dentro de la carpeta del proyecto** (`kpop-industry-web`) y ejecuta:

```bash
git init
git add .
git commit -m "Primer commit: proyecto Hallyu Wave"
git branch -M main
git remote add origin https://github.com/tu-usuario/kpop-industry-web.git
git push -u origin main
```

Te pedirá iniciar sesión (usuario y un **token de acceso personal**, no tu contraseña normal). Si no tienes un token:
1. GitHub → tu foto de perfil → **Settings** → **Developer settings** → **Personal access tokens** → **Tokens (classic)** → **Generate new token**.
2. Marca el permiso `repo` y genera el token.
3. Úsalo como contraseña cuando Git te lo pida.

### Paso 4 — Cambios futuros
Cada vez que edites algo:
```bash
git add .
git commit -m "Describe lo que cambiaste"
git push
```

---

# 2. Desplegar en Render (recomendado para este proyecto)

Como el proyecto tiene un **backend en Java**, Render es la opción correcta (Netlify solo sirve archivos estáticos — ver sección 3).

### Paso 1 — Crea cuenta en Render
Entra a https://render.com y regístrate (puedes usar tu cuenta de GitHub directamente).

### Paso 2 — Conecta tu repositorio
1. En el panel de Render, clic en **New +** → **Web Service**.
2. Elige **Build and deploy from a Git repository** y conecta tu cuenta de GitHub.
3. Selecciona el repositorio `kpop-industry-web`.

### Paso 3 — Configura el servicio
Render suele detectar que es un proyecto Java/Maven, pero verifica estos campos:

| Campo             | Valor                                             |
|--------------------|---------------------------------------------------|
| **Environment**    | Java                                               |
| **Build Command**  | `mvn clean package -DskipTests`                    |
| **Start Command**  | `java -jar target/kpop-industry-web.jar`           |
| **Instance Type**  | Free                                               |

> El proyecto ya está preparado para esto: en `application.properties` el puerto se toma de la variable de entorno `PORT` que Render asigna automáticamente (`server.port=${PORT:8080}`), así que no necesitas tocar nada más.

### Paso 4 — Deploy
Clic en **Create Web Service**. Render va a:
1. Clonar tu repo.
2. Ejecutar `mvn clean package`.
3. Iniciar la app con `java -jar ...`.

Cuando termine, te da una URL pública como `https://kpop-industry-web.onrender.com` — esa es tu página funcionando en internet, con formulario de registro y backend Java incluidos.

Cada vez que hagas `git push` a la rama `main`, Render vuelve a desplegar automáticamente.

---

# 3. Sobre Netlify (importante)

**Netlify solo aloja sitios estáticos** (HTML, CSS, JavaScript que corre en el navegador). No puede ejecutar un servidor Java como Spring Boot, así que **no puede correr el backend** de este proyecto (el formulario de registro y las rutas `/api/...` no funcionarían ahí).

Tienes dos opciones si de verdad quieres usar Netlify:

**Opción A (recomendada): usa Render para todo el proyecto**, como en la sección 2. Es la forma correcta de desplegar esta app tal como está.

**Opción B: versión solo-estática para Netlify**
Si igual quieres practicar con Netlify, tendrías que:
1. Copiar solo la carpeta `src/main/resources/static/` (los `.html`, `css/`, `js/`) a un repositorio aparte.
2. Quitar o deshabilitar el formulario de registro (ya que no habría backend que reciba esos datos), o dejarlo solo visualmente sin conexión al servidor.
3. En Netlify: **Add new site** → **Import an existing project** → conecta GitHub → selecciona el repo → como no hay build, dejas el **Publish directory** apuntando a la carpeta donde están los HTML → **Deploy site**.

Para este proyecto académico (con backend Java), **Render es la opción que realmente lo hace funcionar completo**.
