@echo off
echo Compilando versao simplificada...

mkdir bin 2>nul

javac -d bin -cp "lib\h2-2.2.220.jar" src\main\java\com\exemplo\model\ProdutoSimples.java src\main\java\com\exemplo\MainSimples.java

if %ERRORLEVEL% EQU 0 (
    echo Compilacao concluida! Executando...
    echo.
    echo ==========================================
    java -cp "bin;lib\h2-2.2.220.jar" com.exemplo.MainSimples
    echo ==========================================
) else (
    echo Erro na compilacao!
)

pause
