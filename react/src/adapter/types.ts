export type LeaveSummaryData = {
    userId: string;
    grantedDays: number;
    usedDays: number;
}

export type LegacyLeaveResponse = {
    userId: string;
    grantedDays: number;
    usedDays: number;
};

export type Leave = {
    total: number;
    consumed: number;
};

export type NewLeaveResponse = {
    userCode: string;
    leave: Leave;
};
