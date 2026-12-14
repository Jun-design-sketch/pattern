import { describe, it, expect } from "vitest";
import { taskReducer } from "./taskreducer.ts";
// npx vitest run

describe("taskReducer", () => {
  it("starts an idle task", () => {
    expect(
      taskReducer("IDLE", { type: "START" })
    ).toBe("RUNNING");
  });

  it("completes a running task", () => {
    expect(
      taskReducer("RUNNING", { type: "SUCCEED" })
    ).toBe("SUCCESS");
  });

  it("fails a running task", () => {
    expect(
      taskReducer("RUNNING", { type: "FAIL" })
    ).toBe("FAILED");
  });

  it("rejects invalid transitions", () => {
    expect(
      taskReducer("IDLE", { type: "SUCCEED" })
    ).toBe("IDLE");

    expect(
      taskReducer("SUCCESS", { type: "START" })
    ).toBe("SUCCESS");

    expect(
      taskReducer("FAILED", { type: "SUCCEED" })
    ).toBe("FAILED");
  });
});