type leaveProps = {
    userId: string;
    grantedDays: number;
    usedDays: number;
};

function LeaveSummary({userId, grantedDays, usedDays}: leaveProps) {
    return (
        <div>
            <h2>年次有給休暇の使用状況</h2>
            <p>ユーザ名：{userId}</p>
            <p>付与日数：{grantedDays}日</p>
            <p>使用日数：{usedDays}日</p>
            <p>残日数：{grantedDays-usedDays}日</p>
        </div>
    );
}

export default LeaveSummary;