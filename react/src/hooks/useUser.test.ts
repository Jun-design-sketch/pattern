// @vitest-environment jsdom

import { renderHook, act } from "@testing-library/react";
import { describe, it, expect } from "vitest";
import { useUser } from "./useUser";
// npx vitest run

describe("useUser", () => {
    it("loads user data", async () => {
        const fetcher = async (id: number) => ({
            id,
            name: "Alice"
        });

        const { result } = renderHook(() => useUser(fetcher));

        expect(result.current.user).toBeNull();

        await act(async () => {
            await result.current.load(1);
        });

        expect(result.current.user).toEqual({
            id: 1,
            name: "Alice"
        });

        expect(result.current.loading).toBe(false);
    });

    it("resets loading after failure", async () => {
        const fetcher = async (id: number) => {
            throw new Error("Network error");
        };

        const { result } = renderHook(() => useUser(fetcher));

        await act(async () => {
            await expect(result.current.load(1))
                .rejects.toThrow("Network error");
        });

        expect(result.current.loading).toBe(false);
        expect(result.current.user).toBeNull();
    });
});