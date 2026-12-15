import { describe, it, expect } from "vitest";
import { quantityReducer } from "./quantityReducer";
// npx vitest run

describe("quantityReducer", () => {

    it("increments quantity", () => {
        const state = { quantity: 1, stock: 5 };

        expect(
            quantityReducer(state, { type: "INCREMENT" })
        ).toEqual({ quantity: 2, stock: 5 });
    });

    it("does not exceed stock", () => {
        const state = { quantity: 5, stock: 5 };

        expect(
            quantityReducer(state, { type: "INCREMENT" })
        ).toEqual(state);
    });

    it("does not go below zero", () => {
        const state = { quantity: 0, stock: 5 };

        expect(
            quantityReducer(state, { type: "DECREMENT" })
        ).toEqual(state);
    });

    it("decrements quantity", () => {
        expect(
            quantityReducer(
                { quantity: 3, stock: 5 },
                { type: "DECREMENT" }
            )
        ).toEqual({ quantity: 2, stock: 5 });
    });

    it("resets quantity", () => {
        expect(
            quantityReducer(
                { quantity: 3, stock: 5 },
                { type: "RESET" }
            )
        ).toEqual({ quantity: 0, stock: 5 });
    });

    it("does not mutate the original state", () => {
        const state = { quantity: 1, stock: 5 };

        quantityReducer(state, { type: "INCREMENT" });

        expect(state).toEqual({ quantity: 1, stock: 5 });
    });

    it("preserves reference when stock limit is reached", () => {
    const state = { quantity: 5, stock: 5 };

    const next = quantityReducer(
        state,
        { type: "INCREMENT" }
    );

    expect(next).toBe(state);
});
});