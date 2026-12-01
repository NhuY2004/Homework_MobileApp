package com.example.timecalc;

public final class TimeCalculator {

    public enum Error {
        NONE, EMPTY, NOT_A_NUMBER, HOUR_RANGE, MINUTE_RANGE, END_BEFORE_START
    }

    // Chỉ số của 4 ô nhập
    public static final int START_HOUR = 0;
    public static final int START_MINUTE = 1;
    public static final int END_HOUR = 2;
    public static final int END_MINUTE = 3;

    public static final class Result {
        public final Error error;
        public final int field;   // ô bị lỗi, -1 nếu không lỗi
        public final int minutes; // chỉ có nghĩa khi error == NONE

        private Result(Error error, int field, int minutes) {
            this.error = error;
            this.field = field;
            this.minutes = minutes;
        }

        public boolean isOk() { return error == Error.NONE; }

        static Result ok(int minutes) { return new Result(Error.NONE, -1, minutes); }

        static Result fail(Error error, int field) { return new Result(error, field, 0); }
    }

    private TimeCalculator() { }

    public static Result calculate(String startHour, String startMinute,
                                   String endHour, String endMinute) {
        String[] raw = {startHour, startMinute, endHour, endMinute};
        int[] value = new int[4];

        for (int i = 0; i < 4; i++) {
            String s = raw[i] == null ? "" : raw[i].trim();

            if (s.isEmpty()) {
                return Result.fail(Error.EMPTY, i);
            }
            if (!s.matches("\\d+")) {
                return Result.fail(Error.NOT_A_NUMBER, i);
            }

            boolean isHour = (i == START_HOUR || i == END_HOUR);
            if (s.length() > 4) { // tránh tràn số khi parseInt
                return Result.fail(isHour ? Error.HOUR_RANGE : Error.MINUTE_RANGE, i);
            }

            value[i] = Integer.parseInt(s);
            if (isHour && value[i] > 23) {
                return Result.fail(Error.HOUR_RANGE, i);
            }
            if (!isHour && value[i] > 59) {
                return Result.fail(Error.MINUTE_RANGE, i);
            }
        }

        int start = value[START_HOUR] * 60 + value[START_MINUTE];
        int end = value[END_HOUR] * 60 + value[END_MINUTE];

        if (end < start) {
            return Result.fail(Error.END_BEFORE_START, END_HOUR);
        }
        return Result.ok(end - start);
    }
}