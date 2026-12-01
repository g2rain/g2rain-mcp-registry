package com.g2rain.mcp.registry.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * MCP 注册中心配置项，前缀 {@code g2rain.mcp.registry}。
 *
 * <p>Nacos 配置变更后自动重新绑定；未注明需要重启的配置项在下一次使用时生效。</p>
 *
 * @author alpha
 * @since 2026/11/26
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "g2rain.mcp.registry")
public class McpRegistryProperties {

    /**
     * 长耗时 {@code tools/call} 的进度通知间隔（毫秒）。默认 1。
     */
    private long progressNotificationIntervalMs = 1L;

    /**
     * {@code tools/call} 出站读超时（毫秒）；只用于回收挂住的线程与连接，须大于调用方（agent-runtime）的读超时。
     * 默认 360000。修改后需重启服务。
     */
    private long toolReadTimeoutMs = 360_000L;
}
