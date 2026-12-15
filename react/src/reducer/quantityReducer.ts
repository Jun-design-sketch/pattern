export type QuantityState = {
    quantity: number;
    stock: number;
};

export type QuantityAction =
    | { type: "INCREMENT" }
    | { type: "DECREMENT" }
    | { type: "RESET" };

export function quantityReducer(
    state: QuantityState,
    action: QuantityAction
): QuantityState {
    // const returnState:QuantityState = {quantity:0, stock:0}
    // returnState.quantity = state.quantity;
    // returnState.stock = state.stock;
    const returnState: QuantityState = { ...state };
    
    if(action.type == "INCREMENT") {
        if(returnState.quantity < returnState.stock) {
            returnState.quantity += 1;
        } else {
            // 状態を変更しない場合、オブジェクトも入れ替えない方が良い
            return state;
        }
    }else if(action.type == "DECREMENT") {
        if(returnState.quantity > 0) {
            returnState.quantity -= 1;
        } else {
            // ReactはObject.is()を用いて、更新前後のStateを比較する
            // プリミティブ型の場合は値の同一性
            // オブジェクト型の場合は参照の同一性を判定
            // そのため、Stateのオブジェクトを直接変更せず
            // 変更時には新しいオブジェクトを生成する必要がある
            return state;
        }
    }else {
        returnState.quantity = 0;
    }
    return returnState;
}