import { describe, expect, it } from "vitest";
import { serviceSchema } from "@/lib/schemas";

describe("serviceSchema", () => {
  it("parses backend service responses", () => {
    const parsed = serviceSchema.parse({
      id: "20000000-0000-0000-0000-000000000001",
      name: "Checkout API",
      description: "Handles checkout.",
      environment: "PRODUCTION",
      owner: "payments-platform",
      healthcheckUrl: "https://checkout.example/health",
      status: "HEALTHY",
      createdAt: "2026-06-05T10:00:00Z",
      updatedAt: "2026-06-05T10:05:00Z"
    });

    expect(parsed.status).toBe("HEALTHY");
  });
});
