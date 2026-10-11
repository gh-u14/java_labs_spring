package ru.narseev.MySecondTestSpringBoot.util;

import java.text.SimpleDateFormat;
// import java.time.LocalDateTime;

public class DateTimeUtil {

    public static SimpleDateFormat getCustomDateFormat() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
    }
}
