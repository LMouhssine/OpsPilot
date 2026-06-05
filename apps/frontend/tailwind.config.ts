import type { Config } from "tailwindcss";

const config: Config = {
  content: ["./app/**/*.{ts,tsx}", "./components/**/*.{ts,tsx}", "./lib/**/*.{ts,tsx}"],
  theme: {
    extend: {
      colors: {
        ink: "#17202a",
        slatepanel: "#f6f8fb",
        line: "#d8e0ea",
        ocean: "#2563eb",
        mint: "#0f9f6e",
        amber: "#b7791f",
        rose: "#c2415b"
      },
      boxShadow: {
        subtle: "0 10px 30px rgba(15, 23, 42, 0.08)"
      }
    }
  },
  plugins: []
};

export default config;
