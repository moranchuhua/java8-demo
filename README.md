# Java 8 Demo

使用 JDK 8 和 Maven，在项目根目录执行 `mvn test` 运行测试。在 IntelliJ IDEA 中重新加载 Maven 项目，运行 `com.example.java8demo.Java8DemoApplication`，然后打开 [接口测试页面](http://127.0.0.1:8080/test.html)。如需仅允许本机访问，启动参数使用 `--server.address=127.0.0.1`。

在项目根目录打包并启动 Spring Boot 2.7.6 可执行 JAR。

```shell
mvn install
java -jar target/java8-demo-0.0.1-SNAPSHOT.jar
```

运行前请先停止占用 8080 端口的旧实例，或在启动命令末尾加上 `--server.port=8081` 并改用对应端口访问。打包生成的 `.jar.original` 是重打包前的普通 JAR，不能直接启动。

- `GET /api/test/status` 返回服务状态，正常时 data 为 UP。
- `POST /api/test/echo` 接收 application/json，例如 `{"text":"你好 Java 8"}`。响应的 data 保留原文，缺少内容、纯空白或 JSON 解析失败时返回 HTTP 400。

页面入口为 `src/main/resources/static/test.html`。测试接口不保存输入内容。
