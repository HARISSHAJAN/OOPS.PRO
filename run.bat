@echo off
echo Setting up Bank Account Management System...

REM Execute SQL script to create database
mysql -u root < create_database.sql

REM Compile Java files
javac -cp mysql-connector-java-8.0.33.jar com/bank/*.java

REM Run the application
java -cp .;mysql-connector-java-8.0.33.jar com.bank.Main

pause
