FROM maven:3-openjdk-11 as maven
COPY ./pom.xml ./pom.xml
COPY ./checkstyle.xml ./checkstyle.xml
COPY ./suppression.xml ./suppression.xml
COPY ./src ./src
RUN mvn checkstyle:check
