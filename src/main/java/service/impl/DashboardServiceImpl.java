package service.impl;

import model.dto.RecentRepairDto;
import model.entity.RepairEntity;
import repository.DashboardRepository;
import service.DashboardService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DashboardServiceImpl implements DashboardService {

    DashboardRepository repository = new DashboardRepository();

    @Override
    public Long getTotalRepairCount() {
        return repository.getTotalRepairCount();
    }

    @Override
    public Long getPendingCount() {
        return repository.getRepairCountByStatus(List.of("Received"));
    }

    @Override
    public Long getInProgressCount() {
        return repository.getRepairCountByStatus(List.of("In progress"));
    }

    @Override
    public Long getCompletedCount() {
        return repository.getRepairCountByStatus(List.of("Completed", "Delivered"));
    }

    @Override
    public Long getCustomerCount() {
        return repository.getCustomerCount();
    }

    // index 0 = January ... index 11 = December
    @Override
    public int[] getMonthlyRepairCounts(int year) {
        int[] monthlyCounts = new int[12];

        for (String receivedDate : repository.getAllReceivedDates()) {
            try {
                LocalDate date = LocalDate.parse(receivedDate);

                if (date.getYear() == year) {
                    monthlyCounts[date.getMonthValue() - 1]++;
                }
            } catch (Exception e) {
                // repairs without a valid received date are skipped
            }
        }
        return monthlyCounts;
    }

    @Override
    public List<RecentRepairDto> getRecentRepairs() {
        List<RecentRepairDto> recentList = new ArrayList<>();

        for (RepairEntity repair : repository.getRecentRepairs(8)) {
            RecentRepairDto recentDto = new RecentRepairDto();

            recentDto.setRepairId(repair.getId());
            recentDto.setCustomer(repair.getCustomer());
            recentDto.setDevice(repair.getBrand() + " " + repair.getDeviceModel());
            recentDto.setIssue(repair.getFault());
            recentDto.setStatus(repair.getRepairStatus());
            recentDto.setDate(repair.getReceivedDate());

            recentList.add(recentDto);
        }
        return recentList;
    }
}
