package ricciliao.fsp.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("ricciliao.fsp")
public class FspAutoProperties {

    private String path;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

}
