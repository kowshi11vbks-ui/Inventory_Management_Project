# InventoryFlow

React + Vite frontend with a Spring Boot 3 backend and MySQL persistence.

## Run

Create the database using `database/inventory_db.sql`, then update the MySQL credentials through `DB_USERNAME` and `DB_PASSWORD` if needed. Start the backend first:

```powershell
cd backend
mvn spring-boot:run
```

In a second terminal, start the frontend:

```powershell
npm install
npm run dev
```

The frontend runs at `http://localhost:5173` and the API at `http://localhost:8080`.

The five frontend pages are Home, Sign Up, Login, Inventory Dashboard, and Thank You. Registration and login use the database; passwords are stored with BCrypt. Products are managed through the REST API at `/api/products`.
# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some Oxlint rules.

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Oxc](https://oxc.rs)
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/)

## React Compiler

The React Compiler is not enabled on this template because of its impact on dev & build performances. To add it, see [this documentation](https://react.dev/learn/react-compiler/installation).

## Expanding the Oxlint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and Oxlint's TypeScript related rules in your project.
