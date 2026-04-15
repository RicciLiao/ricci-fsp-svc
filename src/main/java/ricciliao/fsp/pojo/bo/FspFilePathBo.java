package ricciliao.fsp.pojo.bo;

import jakarta.annotation.Nonnull;
import ricciliao.fsp.common.FspConstants;

import java.io.Serial;
import java.io.Serializable;
import java.time.YearMonth;
import java.util.Objects;

public class FspFilePathBo implements Serializable {
    @Serial
    private static final long serialVersionUID = 4861312629136278871L;

    private final String consumer;
    private final YearMonth date;

    public FspFilePathBo(@Nonnull String consumer) {
        this.consumer = consumer;
        this.date = YearMonth.now();
    }

    public FspFilePathBo(@Nonnull String consumer, @Nonnull YearMonth date) {
        this.consumer = consumer;
        this.date = date;
    }

    public String format() {

        return String.format("/%s/%s", consumer, date.format(FspConstants.YYYY_MM));
    }

    public String getConsumer() {
        return consumer;
    }

    public YearMonth getDate() {
        return date;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FspFilePathBo that)) return false;
        return Objects.equals(consumer, that.consumer) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(consumer, date);
    }
}
