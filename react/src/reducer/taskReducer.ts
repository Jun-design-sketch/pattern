export type TaskState =
  | "IDLE"
  | "RUNNING"
  | "SUCCESS"
  | "FAILED";

export type TaskAction =
  | { type: "START" }
  | { type: "SUCCEED" }
  | { type: "FAIL" };

export function taskReducer(
  state: TaskState,
  action: TaskAction
): TaskState {
    if (state === "IDLE" && action.type === "START") {
        return "RUNNING"
    } else if (state === "RUNNING" && action.type === "SUCCEED") {
        return "SUCCESS"
    } else if (state === "RUNNING" && action.type === "FAIL") {
        return "FAILED"
    } else {
        return state;
    }
}