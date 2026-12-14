package kz.ektu.mwt.lab11.toleuzhanova.dina;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class Membership {
    public static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private String memberName;
    private LocalDate startDate;
    private Period period;
    private String type;

    public Membership(String memberName, LocalDate startDate, Period period, String type) {
        this.memberName = memberName;
        this.startDate = startDate;
        this.period = period;
        this.type = type;
    }

    public String getMemberName() {
        return memberName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public Period getPeriod() {
        return period;
    }

    public String getType() {
        return type;
    }

    // последний день действия подписки
    public LocalDate getEndDate() {
        return startDate.plus(period).minusDays(1);
    }

    // подписка активна, если дата попадает в период с начала по последний день включительно
    public boolean isActiveOn(LocalDate date) {
        return !date.isBefore(startDate) && !date.isAfter(getEndDate());
    }

    // комментарий о просрочке есть только у закончившейся подписки
    public Optional<String> getOverdueComment(LocalDate date) {
        if (!date.isAfter(getEndDate())) {
            return Optional.empty();
        }
        long days = ChronoUnit.DAYS.between(getEndDate(), date);
        return Optional.of("Просрочена на " + days + " дн.");
    }

    @Override
    public String toString() {
        return memberName + ", " + type + ", " + startDate.format(FORMAT) + ", " + getEndDate().format(FORMAT);
    }
}