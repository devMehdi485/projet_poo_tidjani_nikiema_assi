# Script PowerShell pour installer JavaFX automatiquement
# Exécutez ce script en tant qu'administrateur

param(
    [string]$InstallPath = "C:\javafx-sdk-21.0.1"
)

Write-Host "🚀 Configuration automatique de JavaFX pour votre projet" -ForegroundColor Green
Write-Host "=================================================" -ForegroundColor Green

# Vérifier si JavaFX est déjà installé
if (Test-Path $InstallPath) {
    Write-Host "✅ JavaFX semble déjà installé dans $InstallPath" -ForegroundColor Green
    
    # Mettre à jour les scripts batch
    $javafxPath = $InstallPath + "\lib"
    
    # Mise à jour du script de compilation
    $compileScript = @"
@echo off
echo Compilation du projet JavaFX...

set JAVAFX_PATH=$javafxPath

cd src

javac --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml models\*.java interfaces\*.java exceptions\*.java services\*.java controllers\*.java ui\*.java Main.java AppLauncher.java

if %errorlevel% equ 0 (
    echo ✅ Compilation réussie!
    echo Vous pouvez maintenant exécuter l'application avec run-javafx.bat
) else (
    echo ❌ Erreur de compilation
)

pause
"@
    
    $compileScript | Out-File -FilePath "compile-javafx.bat" -Encoding ASCII
    
    # Mise à jour du script d'exécution JavaFX
    $runJavaFXScript = @"
@echo off
echo Lancement de l'application JavaFX...

set JAVAFX_PATH=$javafxPath

cd src

java --module-path "%JAVAFX_PATH%" --add-modules javafx.controls,javafx.fxml ui.ReservationApp

pause
"@
    
    $runJavaFXScript | Out-File -FilePath "run-javafx.bat" -Encoding ASCII
    
    Write-Host "✅ Scripts batch mis à jour avec le bon chemin JavaFX" -ForegroundColor Green
    Write-Host ""
    Write-Host "🎯 Prochaines étapes:" -ForegroundColor Yellow
    Write-Host "1. Exécutez compile-javafx.bat pour compiler le projet" -ForegroundColor White
    Write-Host "2. Exécutez run-javafx.bat pour lancer l'interface graphique" -ForegroundColor White
    Write-Host "3. Ou exécutez run-console.bat pour l'interface console" -ForegroundColor White
    
} else {
    Write-Host "❌ JavaFX n'est pas installé." -ForegroundColor Red
    Write-Host ""
    Write-Host "📥 Instructions d'installation manuelle:" -ForegroundColor Yellow
    Write-Host "1. Allez sur https://openjfx.io/" -ForegroundColor White
    Write-Host "2. Téléchargez JavaFX SDK 21 ou plus récent" -ForegroundColor White
    Write-Host "3. Décompressez dans C:\javafx-sdk-21.0.1\" -ForegroundColor White
    Write-Host "4. Relancez ce script" -ForegroundColor White
    Write-Host ""
    Write-Host "🌐 Ou utilisez ce lien direct: https://download2.gluonhq.com/openjfx/21.0.1/openjfx-21.0.1_windows-x64_bin-sdk.zip" -ForegroundColor Cyan
}

Write-Host ""
Write-Host "📋 Structure de votre projet:" -ForegroundColor Blue
Write-Host "├── src/" -ForegroundColor White
Write-Host "│   ├── Main.java (Interface console)" -ForegroundColor White
Write-Host "│   ├── AppLauncher.java (Détection automatique)" -ForegroundColor White
Write-Host "│   └── ui/ReservationApp.java (Interface JavaFX)" -ForegroundColor White
Write-Host "├── compile-javafx.bat (Compilation)" -ForegroundColor White
Write-Host "├── run-javafx.bat (Interface graphique)" -ForegroundColor White
Write-Host "└── run-console.bat (Interface console)" -ForegroundColor White

Read-Host "Appuyez sur Entrée pour continuer..."