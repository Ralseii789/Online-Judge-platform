# 基础镜像
FROM eclipse-temurin:21-jdk-alpine-3.23

# 指定工作目录
WORKDIR /app

# 将 jar 包添加到工作目录，比如 target/oj-backend-user-service-0.0.1-SNAPSHOT.jar
ADD target/oj-backend-question-service-0.0.1-SNAPSHOT.jar .

# 暴露端口
EXPOSE 8611

# 启动命令
ENTRYPOINT ["java","-jar","/app/oj-backend-question-service-0.0.1-SNAPSHOT.jar","--spring.profiles.active=prod"]
