package com.study.spring_practice.di.leaveconsumption.Repository;

import com.study.spring_practice.di.leaveconsumption.LeaveConsumption;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Repository
public class InMemoryConsumptionRepository implements LeaveConsumptionRepository {
    private final HashMap<UUID, LeaveConsumption> storedData = new HashMap<>();
    private final Lock lock = new ReentrantLock();

    @Override
    public void consume(LeaveConsumption leaveConsumption) {
        lock.lock();
        try {
            LeaveConsumption existingConsumption = storedData.putIfAbsent(
                    UUID.randomUUID(),
                    leaveConsumption
            );
            System.out.println(
                    "[DEBUG] LeaveConsumptionRepository.consume(): " + existingConsumption
            );
            if(existingConsumption != null) {
                throw new RuntimeException();
            }
        } finally {
            lock.unlock();
        }
    }

    public List<LeaveConsumption> findByUserIdAndYear(String userId, int consumedYear) {
        lock.lock();
        try {
            return storedData.values().stream().filter(
                    consumption -> consumption.getConsumedDate().getYear() == consumedYear
                            && consumption.getUserId().equals(userId)
            ).toList();
        } finally {
            lock.unlock();
        }
    }
}
