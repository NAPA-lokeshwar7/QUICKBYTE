FROM tomcat:10.1-jdk21-temurin

# Remove Tomcat's default application
RUN rm -rf /usr/local/tomcat/webapps/*

ADD https://github.com/NAPA-lokeshwar7/QUICKBYTE/releases/download/v1.1/FoodDeliveryApp.war /usr/local/tomcat/webapps/ROOT.war

# Render uses port 10000 by default
EXPOSE 10000

# Start Tomcat using Render's PORT
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-10000}\\\"/\" /usr/local/tomcat/conf/server.xml && catalina.sh run"]