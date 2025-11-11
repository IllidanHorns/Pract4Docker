FROM eclipse-temurin:21

ENV DISPLAY=host.docker.internal:0

WORKDIR /app

COPY GuessNumber.java .

RUN javac -d out GuessNumber.java 
RUN jar --create --file GuessNumber.jar --main-class GuessNumber -C out .
RUN apt-get update && apt-get install -y x11-apps xauth openjdk-17-jre && rm -r /var/lib/apt/lists/*

CMD ["java", "-jar", "/app/GuessNumber.jar"]
