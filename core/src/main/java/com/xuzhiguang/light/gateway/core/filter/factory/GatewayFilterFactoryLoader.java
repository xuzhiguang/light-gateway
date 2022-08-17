package com.xuzhiguang.light.gateway.core.filter.factory;

import lombok.extern.slf4j.Slf4j;

/**
 * @author xuzhiguang
 */
@Slf4j
public class GatewayFilterFactoryLoader {

    private static final String PATTEN = "com.xuzhiguang.light.gateway.core.filter.factory.%sGatewayFilterFactory";

    public static GatewayFilterFactory load(String name) {

        GatewayFilterFactory factory = null;
        try {
            Class<?> c = Class.forName(String.format(PATTEN, name));
            factory = (GatewayFilterFactory) c.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            log.warn("GatewayFilterFactory:[{}] load failed", name, e);
        }
        return factory;
    }
}
