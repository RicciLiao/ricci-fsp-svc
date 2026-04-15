package ricciliao.fsp.filter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;
import ricciliao.x.component.servlet.ContentCachingFilter;
import ricciliao.x.log.api.XLogger;
import ricciliao.x.log.api.XLoggerFactory;

import java.io.IOException;

public class FspFilter extends ContentCachingFilter {

    private static final XLogger logger = XLoggerFactory.getLogger(FspFilter.class);

    @Override
    public void doFilter(ContentCachingRequestWrapper requestWrapper, ContentCachingResponseWrapper responseWrapper, FilterChain chain) throws ServletException, IOException {
        logger.duration().start().info("FSP filter received.");
        chain.doFilter(requestWrapper, responseWrapper);
        logger.duration().stop().info("FSP filter completed.");
    }

}




























