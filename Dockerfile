FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

COPY Palindrome.java .

RUN javac Palindrome.java

CMD ["java", "Palindrome"]
