import './App.css'
import LeaveSummary from '../src/adapter/LeaveSummary'
import { leavePropsAdapter } from './adapter/adapter'
import type {
    LegacyLeaveResponse,
    NewLeaveResponse
} from './adapter/types'

function App() {

    const legacyData: LegacyLeaveResponse = {
        userId: "USR1",
        grantedDays: 20,
        usedDays: 8
    }
    const newData: NewLeaveResponse = {
        userCode: "USR1",
        leave: {
            total: 20,
            consumed: 8
        }
    }

    const legacyResult = leavePropsAdapter(legacyData);
    const newResult = leavePropsAdapter(newData);

  return (
    <>
        <LeaveSummary userId="USR1" grantedDays={20} usedDays={8} />
        <LeaveSummary userId="USR2" grantedDays={10} usedDays={5} />
        <LeaveSummary {...legacyResult} />
        <LeaveSummary {...newResult} />
    </>
  )
}

export default App
