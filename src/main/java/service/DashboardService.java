package service;

import model.dto.RecentRepairDto;

import java.util.List;

public interface DashboardService {
    Long getTotalRepairCount();

    Long getPendingCount();

    Long getInProgressCount();

    Long getCompletedCount();

    Long getCustomerCount();

    int[] getMonthlyRepairCounts(int year);

    List<RecentRepairDto> getRecentRepairs();
}
