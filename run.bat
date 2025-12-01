@echo off
echo Baixando dependencias...

mkdir lib 2>nul

echo Baixando Hibernate...
curl -L -o lib\hibernate-core-6.2.7.Final.jar https://repo1.maven.org/maven2/org/hibernate/hibernate-core/6.2.7.Final/hibernate-core-6.2.7.Final.jar

echo Baixando H2 Database...
curl -L -o lib\h2-2.2.220.jar https://repo1.maven.org/maven2/com/h2database/h2/2.2.220/h2-2.2.220.jar

echo Baixando Jakarta Persistence API...
curl -L -o lib\jakarta.persistence-api-3.1.0.jar https://repo1.maven.org/maven2/jakarta/persistence/jakarta.persistence-api/3.1.0/jakarta.persistence-api-3.1.0.jar

echo Baixando dependencias do Hibernate...
curl -L -o lib\jandex-3.0.5.jar https://repo1.maven.org/maven2/io/smallrye/jandex/3.0.5/jandex-3.0.5.jar
curl -L -o lib\byte-buddy-1.14.5.jar https://repo1.maven.org/maven2/net/bytebuddy/byte-buddy/1.14.5/byte-buddy-1.14.5.jar
curl -L -o lib\jboss-logging-3.5.0.Final.jar https://repo1.maven.org/maven2/org/jboss/logging/jboss-logging/3.5.0.Final/jboss-logging-3.5.0.Final.jar
curl -L -o lib\hibernate-commons-annotations-6.0.6.Final.jar https://repo1.maven.org/maven2/org/hibernate/common/hibernate-commons-annotations/6.0.6.Final/hibernate-commons-annotations-6.0.6.Final.jar
curl -L -o lib\classmate-1.5.1.jar https://repo1.maven.org/maven2/com/fasterxml/classmate/1.5.1/classmate-1.5.1.jar
curl -L -o lib\antlr4-runtime-4.10.1.jar https://repo1.maven.org/maven2/org/antlr/antlr4-runtime/4.10.1/antlr4-runtime-4.10.1.jar
curl -L -o lib\jakarta.transaction-api-2.0.1.jar https://repo1.maven.org/maven2/jakarta/transaction/jakarta.transaction-api/2.0.1/jakarta.transaction-api-2.0.1.jar

echo.
echo Compilando o projeto...
mkdir bin 2>nul

javac -d bin -cp "lib\*" src\main\java\com\exemplo\model\Produto.java src\main\java\com\exemplo\Main.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacao concluida! Executando...
    echo.
    echo ==========================================
    java -cp "bin;lib\*;src\main\resources" com.exemplo.Main
    echo ==========================================
) else (
    echo Erro na compilacao!
)
