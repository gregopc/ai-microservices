package com.distributedsystems.ai_service.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TracingHeadersFilter extends OncePerRequestFilter {

    private static final Logger log =
            LoggerFactory.getLogger(TracingHeadersFilter.class);

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {

        log.info(
                "Tracing headers - traceparent: {}, X-B3-TraceId: {}, X-B3-SpanId: {}, X-B3-Sampled: {}",
                request.getHeader("traceparent"),
                request.getHeader("X-B3-TraceId"),
                request.getHeader("X-B3-SpanId"),
                request.getHeader("X-B3-Sampled")
        );

        filterChain.doFilter(request, response);
    }
}