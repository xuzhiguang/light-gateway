package com.xuzhiguang.light.gateway.core.filter;

import com.xuzhiguang.light.gateway.core.context.GatewayContext;

/**
 * @author xuzhiguang
 */
public abstract class AbstractWriteResponseGatewayFilter implements GatewayFilter {

    @Override
    public boolean shouldRun(GatewayContext context) {
        // 处理异常
        //  return !context.isError();
        return true;
    }

    // response


}
