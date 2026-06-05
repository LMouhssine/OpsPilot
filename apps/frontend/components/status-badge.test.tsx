import { render, screen } from "@testing-library/react";
import { describe, expect, it } from "vitest";
import { StatusBadge } from "@/components/status-badge";

describe("StatusBadge", () => {
  it("renders the service status", () => {
    render(<StatusBadge status="DEGRADED" />);
    expect(screen.getByText("DEGRADED")).toBeInTheDocument();
  });
});
