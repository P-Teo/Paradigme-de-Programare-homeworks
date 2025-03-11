#imagine de baza java
FROM openjdk:23

#setare director
WORKDIR /app

#copiere fisere sursa
COPY src/ /app/src/
COPY in.txt /app/in.txt

#compilare fisier
RUN javac /app/src/com/company/Main.java

#specificare comanda de rulare
CMD ["java","-cp","/app/src", "com.company.Main"]