package com.study.spring_practice.di.leavegrant.Repository;

import com.study.spring_practice.di.leaveconsumption.LeaveConsumption;
import com.study.spring_practice.di.leavegrant.LeaveGrant;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Repository
public class InMemoryGrantRepository implements LeaveGrantRepository {
    private final HashMap<GrantKey, LeaveGrant> storedData = new HashMap<GrantKey, LeaveGrant>(); // non-atomic
    private final Lock lock = new ReentrantLock();

    private record GrantKey(String userId, int grantYear){};

    @Override
    public void grant(LeaveGrant leaveGrant) {
        lock.lock();
        try {
            LeaveGrant existingGrant = storedData.putIfAbsent(
                    new GrantKey(leaveGrant.getUserId(), leaveGrant.getValidFrom().getYear()),
                    leaveGrant
            );
            System.out.println("[DEBUG] LeaveGrantRepository.save(): " + existingGrant);
            if(existingGrant != null) {
                throw new RuntimeException();
            }
        } finally {
            lock.unlock();
        }

    }

    @Override
    public void consume(LeaveConsumption leaveConsumption) {
        LeaveGrant oldestGrant = storedData.values().stream()
                .filter(
                        eachGrant -> eachGrant.getLeftDays() > 0 &&
                        eachGrant.getUserId().equals(leaveConsumption.getUserId())
                )
                .min(Comparator.comparing(LeaveGrant::getValidFrom))
                .orElseThrow(NoSuchElementException::new);

        System.out.println("[DEBUG] LeaveGrantRepository.consume(): " + oldestGrant);
        oldestGrant.setLeftDays(oldestGrant.getLeftDays() - leaveConsumption.getDaysUsed());
    }

    public LeaveGrant findByUserIdAndYear(String userId, int grantYear) {
        lock.lock();
        try {
            return storedData.get(new GrantKey(userId, grantYear));
        } finally {
            lock.unlock();
        }
    }

}
