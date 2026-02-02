@echo off
echo Compilation du projet JavaFX...

REM Chemin vers votre installation JavaFX SDK 25.0.2
set JAVAFX_PATH=C:\Program Files\javafx-sdk-25.0.2\lib

cd src

javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml models\*.java interfaces\*.java exceptions\*.java services\*.java controllers\*.java ui\*.java Main.java

if %errorlevel% equ 0 (
    echo ✅ Compilation réussie!
) else (
    echo ❌ Erreur de compilation
)

pause