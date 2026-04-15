package ricciliao.fsp.common;

import java.time.format.DateTimeFormatter;

public class FspConstants {

    private FspConstants() {
        throw new IllegalStateException("Utility class");
    }

    public static final DateTimeFormatter YYYY_MM = DateTimeFormatter.ofPattern("yyyy-MM");

}
