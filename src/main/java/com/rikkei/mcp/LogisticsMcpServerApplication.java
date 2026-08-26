package com.rikkei.mcp;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ===================================================================
 * SS12-BT02 - KHẮC PHỤC BẪY Ô NHIỄM STANDARD OUTPUT (STDIO POLLUTION)
 * ===================================================================
 *
 * Bản vá mã nguồn: Tắt hoàn toàn Banner khởi động của Spring Boot.
 *
 * Lý do:
 * - MCP Server Stdio giao tiếp với MCP Client (Claude Desktop) qua chuẩn
 *   JSON-RPC ghi/đọc trên luồng Standard Output.
 * - Cơ chế mặc định của Spring Boot in Banner ASCII và toàn bộ log Logback
 *   ra System.out (stdout), làm biến dạng chuỗi JSON-RPC.
 * - Kết quả Claude Desktop báo lỗi: "Failed to parse JSON-RPC message",
 *   "Unexpected token '  .   ____          _            __ _ _'",
 *   "Connection terminated unexpectedly."
 *
 * Cơ chế bản vá:
 * - Banner.Mode.OFF: tắt hoàn toàn việc in Banner ASCII quảng cáo.
 * - Kết hợp với logback-spring.xml chuyển toàn bộ log sang System.err
 *   (xem file logback-spring.xml trong src/main/resources) để stdout chỉ
 *   còn phục vụ luồng tin JSON-RPC của giao thức MCP.
 */
@SpringBootApplication
public class LogisticsMcpServerApplication {

    /**
     * Khởi động ứng dụng Spring Boot MCP Server mà KHÔNG in Banner ra stdout.
     *
     * @param args Các tham số dòng lệnh truyền vào khi chạy ứng dụng
     */
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(LogisticsMcpServerApplication.class);

        // BẢN VÁ: Tắt hoàn toàn Banner khởi động của Spring Boot.
        // Trước đây: SpringApplication.run(LogisticsMcpServerApplication.class, args)
        // -> mặc định in Banner ASCII " ... ____  _ ..." ra System.out làm hỏng JSON-RPC.
        app.setBannerMode(Banner.Mode.OFF);

        // Chạy ứng dụng. Mọi log logback sẽ được Ghi ra System.err (xem logback-spring.xml).
        app.run(args);
    }
}