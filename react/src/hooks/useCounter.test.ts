// @vitest-environment jsdom
import { describe, it, expect } from "vitest";
import { renderHook, act } from "@testing-library/react";
import { useCounter } from "./useCounter";
// npx vitest run

describe("useCounter", () => {

    it("manages counter state", () => {
        const { result } = renderHook(
            () => useCounter(5)
        );

        expect(result.current.count).toBe(5);

        act(() => {
            result.current.increment();
        });

        expect(result.current.count).toBe(6);

        act(() => {
            result.current.decrement();
        });

        expect(result.current.count).toBe(5);

        act(() => {
            result.current.increment();
            result.current.increment();
        });

        expect(result.current.count).toBe(7);

        act(() => {
            result.current.reset();
        });

        expect(result.current.count).toBe(5);
    });
});