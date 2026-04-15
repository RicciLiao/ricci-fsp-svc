package ricciliao.fsp.common;

import ricciliao.x.component.payload.response.code.SecondaryCode;

public enum FspSecondaryCodeEnum implements SecondaryCode {
    FAILED_TO_UPLOAD(1, "Upload failed."),
    INVALID_FILE_TOKEN(2, "Invalid file token."),
    FILE_TOKEN_NOT_EXISTED(3, "File token not existed."),
    FAILED_TO_DELETE(4, "Delete failed."),
    FAILED_TO_READ_FILE(5, "Read file failed."),
    ;

    FspSecondaryCodeEnum(int id, String message) {
        this.id = id;
        this.message = message;
    }

    private final int id;
    private final String message;

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
