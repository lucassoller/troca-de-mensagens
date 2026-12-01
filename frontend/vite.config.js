import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
    plugins: [
        react({
            jsxRuntime: 'classic',
            include: /\.(jsx|js|tsx|ts)$/,
        }),
    ],
    define: {
        'process.env': {},
    },
    server: {
        port: 3000,
        open: true,
    },
});