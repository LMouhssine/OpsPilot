import { expect, test } from "@playwright/test";

test("loads dashboard shell", async ({ page }) => {
  await page.route("**/api/**", async (route) => {
    const url = route.request().url();
    if (url.endsWith("/api/services")) {
      await route.fulfill({
        json: [
          {
            id: "20000000-0000-0000-0000-000000000001",
            name: "Checkout API",
            description: "Handles checkout.",
            environment: "PRODUCTION",
            owner: "payments-platform",
            healthcheckUrl: "https://checkout.example/health",
            status: "HEALTHY",
            createdAt: "2026-06-05T10:00:00Z",
            updatedAt: "2026-06-05T10:05:00Z"
          }
        ]
      });
      return;
    }
    if (url.endsWith("/api/incidents")) {
      await route.fulfill({ json: [] });
      return;
    }
    if (url.endsWith("/api/finops/summary")) {
      await route.fulfill({
        json: {
          period: "2026-06",
          totalCost: 920,
          currency: "EUR",
          services: [{ serviceName: "Checkout API", environment: "PRODUCTION", cost: 920, currency: "EUR" }],
          budgets: [{ environment: "PRODUCTION", monthlyLimit: 1200, actualCost: 920, exceeded: false, currency: "EUR" }]
        }
      });
      return;
    }
    await route.fulfill({ json: [] });
  });

  await page.goto("/");
  await expect(page.getByRole("heading", { name: "Operations dashboard" })).toBeVisible();
  await expect(page.getByRole("link", { name: "Checkout API" })).toBeVisible();
});
