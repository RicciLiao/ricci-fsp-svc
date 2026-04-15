package ricciliao.fsp.pojo.bo;

import jakarta.annotation.Nonnull;
import ricciliao.fsp.common.FspConstants;
import ricciliao.fsp.common.FspSecondaryCodeEnum;
import ricciliao.x.component.exception.AbstractException;
import ricciliao.x.component.exception.ParameterException;
import ricciliao.x.component.security.crypto.CryptoStrategy;

import java.io.Serial;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.time.YearMonth;
import java.util.Base64;
import java.util.Objects;

public class FspFileTokenBo implements Serializable {
    @Serial
    private static final long serialVersionUID = 4861312629136278871L;

    private final String name;
    private final YearMonth date;

    public FspFileTokenBo(@Nonnull String name, @Nonnull YearMonth date) {
        this.name = name;
        this.date = date;
    }

    public static FspFileTokenBo parse(String token) throws AbstractException {
        String[] parts =
                new String(CryptoStrategy.AES.decrypt(Base64.getDecoder().decode(token)).getData(), StandardCharsets.UTF_8).split("@");
        if (parts.length != 2) {

            throw new ParameterException(FspSecondaryCodeEnum.INVALID_FILE_TOKEN);
        }

        return new FspFileTokenBo(parts[1], YearMonth.parse(parts[0], FspConstants.YYYY_MM));
    }

    public String format() throws AbstractException {
        String plainText = this.date.format(FspConstants.YYYY_MM) + "@" + this.name;

        return
                Base64
                        .getEncoder()
                        .withoutPadding()
                        .encodeToString(CryptoStrategy.AES.encrypt(plainText.getBytes(StandardCharsets.UTF_8)).getData());
    }

    public String getName() {
        return name;
    }

    public YearMonth getDate() {
        return date;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FspFileTokenBo that)) return false;
        return Objects.equals(getName(), that.getName()) && Objects.equals(getDate(), that.getDate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getDate());
    }
}
