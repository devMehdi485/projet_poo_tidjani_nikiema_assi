@echo off
echo Lancement de l'application JavaFX...

REM Chemin vers votre installation JavaFX SDK 25.0.2
set JAVAFX_PATH=C:\Program Files\javafx-sdk-25.0.2\lib

cd src

java --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics ui.ReservationApp

pause