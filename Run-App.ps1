# Script PowerShell pour lancer l'application JavaFX
param(
    [switch]$Console
)

$JAVAFX_PATH = "C:\Program Files\javafx-sdk-25.0.2\lib"

Write-Host "🚀 Système de Réservation Multi-Services - JavaFX" -ForegroundColor Green
Write-Host "=================================================" -ForegroundColor Green

# Vérifier si JavaFX existe
if (-not (Test-Path $JAVAFX_PATH)) {
    Write-Host "❌ JavaFX non trouvé dans : $JAVAFX_PATH" -ForegroundColor Red
    Write-Host "Veuillez installer JavaFX SDK 25 ou plus récent depuis https://openjfx.io/" -ForegroundColor Yellow
    exit 1
}

Set-Location src

if ($Console) {
    Write-Host "🖥️  Lancement en mode console..." -ForegroundColor Blue
    java Main
} else {
    Write-Host "🎨 Lancement de l'interface graphique JavaFX..." -ForegroundColor Blue
    $javaArgs = @(
        "--module-path", "`"$JAVAFX_PATH`""
        "--add-modules", "javafx.controls,javafx.fxml"
        "--enable-native-access=javafx.graphics"
        "ui.ReservationApp"
    )
    
    Start-Process -FilePath "java" -ArgumentList $javaArgs -Wait
}

Write-Host ""
Write-Host "✅ Application terminée" -ForegroundColor Green