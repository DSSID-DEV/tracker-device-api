package com.dssid.dev.tracker_device_api.api.configs;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

import java.io.IOException;

import static com.dssid.dev.tracker_device_api.api.configs.ApiConstants.*;


@Configuration
public class AppConfigFilter implements Filter {



    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        var clientId = req.getHeader(CLIENT_ID);

        if(!StringUtils.hasText(clientId) || !CLIENT_VALIDOS.contains(clientId)) {
            res.setStatus(HttpServletResponse.SC_FORBIDDEN);
            res.getWriter().write(CLIENTE_INVALIDO_OU_NAO_ENVIADO);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
