import type { LeaveSummaryData, LegacyLeaveResponse, NewLeaveResponse } from "./types";

export function leavePropsAdapter(
    args: LegacyLeaveResponse | NewLeaveResponse
): LeaveSummaryData {
    if ("leave" in args) {
        return {
            userId: args.userCode,
            grantedDays: args.leave.total,
            usedDays: args.leave.consumed
        }
    }

    return {
        userId: args.userId,
        grantedDays: args.grantedDays,
        usedDays: args.usedDays
    }
}