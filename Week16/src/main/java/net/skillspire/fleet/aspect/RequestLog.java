package net.skillspire.fleet.aspect;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerMapping;

@Component
class RequestLog extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res,
                                    FilterChain chain) throws ServletException, IOException {
        long start = System.nanoTime();
        boolean finished = false;
        try {
            chain.doFilter(req, res);
            finished = true;
        } finally {
            LoggerFactory.getLogger(RequestLog.class).info(
                "fleet_request method={} route={} status={} durationUs={}",
                req.getMethod(), req.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE),
                finished ? res.getStatus() : 500, (System.nanoTime()-start)/1000);
        }
    }
}
