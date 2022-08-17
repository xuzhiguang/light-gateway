package com.xuzhiguang.light.gateway.common.response;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Basic HTTP response used by the gateway itself for local errors.
 */
public class DefaultHttpGatewayResponse extends AbstractHttpGatewayResponse {

    private final int statusCode;

    private final Map<String, Object> headers;

    private final byte[] body;

    private final long responseTime;

    public DefaultHttpGatewayResponse(int statusCode, String body) {
        this.statusCode = statusCode;
        this.body = body == null ? new byte[0] : body.getBytes(StandardCharsets.UTF_8);
        this.responseTime = System.currentTimeMillis();

        Map<String, Object> responseHeaders = new HashMap<>();
        responseHeaders.put("Content-Type", "text/plain; charset=utf-8");
        this.headers = Collections.unmodifiableMap(responseHeaders);
    }

    @Override
    public int getStatusCode() {
        return statusCode;
    }

    @Override
    public long getResponseTime() {
        return responseTime;
    }

    @Override
    public Map<String, Object> getHeaders() {
        return headers;
    }

    @Override
    public byte[] getBody() {
        return body;
    }
}
