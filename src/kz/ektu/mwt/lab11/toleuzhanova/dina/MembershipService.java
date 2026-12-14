package kz.ektu.mwt.lab11.toleuzhanova.dina;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MembershipService {

    // подписки, активные на заданную дату, по дате окончания
    public List<Membership> filterActive(List<Membership> memberships, LocalDate date) {
        return memberships.stream()
                .filter(m -> m.isActiveOn(date))
                .sorted(Comparator.comparing(Membership::getEndDate))
                .collect(Collectors.toList());
    }

    // true - активные подписки, false - неактивные
    public Map<Boolean, List<Membership>> groupByActivity(List<Membership> memberships, LocalDate date) {
        return memberships.stream()
                .collect(Collectors.partitioningBy(m -> m.isActiveOn(date)));
    }
}
