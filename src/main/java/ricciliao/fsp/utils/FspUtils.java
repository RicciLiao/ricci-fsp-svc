package ricciliao.fsp.utils;

import ricciliao.fsp.pojo.bo.FspFilePathBo;
import ricciliao.fsp.pojo.bo.FspFileTokenBo;
import ricciliao.x.component.exception.AbstractException;

import java.io.File;

public class FspUtils {

    private FspUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static String parseFilePath(String consumer, String token) throws AbstractException {
        FspFileTokenBo tokenBo = FspFileTokenBo.parse(token);

        return new FspFilePathBo(consumer, tokenBo.getDate()).format() + File.separator + tokenBo.getName();
    }

}
