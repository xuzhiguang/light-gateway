package com.xuzhiguang.light.gateway.core.filter;

import com.xuzhiguang.light.gateway.common.response.DefaultHttpGatewayResponse;
import com.xuzhiguang.light.gateway.core.context.GatewayContext;

/**
 * @author xuzhiguang
 */
public class WriteResponseGatewayFilter implements GatewayFilter {

    private static final int ORDER = 20000;

    @Override
    public boolean shouldRun(GatewayContext context) {
        return true;
    }

    @Override
    public void doFilter(GatewayContext context, GatewayFilterChain chain) throws Throwable {

        if (context.isError()) {
            context.getRequestContext().writeAndFlush(new DefaultHttpGatewayResponse(500, "Internal Server Error"));
        } else if (context.getResponse() == null) {
            context.getRequestContext().writeAndFlush(new DefaultHttpGatewayResponse(502, "Bad Gateway"));
        } else {
            context.getRequestContext().writeAndFlush(context.getResponse());
        }
    }

    @Override
    public int getOrder() {
        return ORDER;
    }
}
