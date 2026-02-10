# Script para ejecutar la app BioSystem con autenticación automática
Set-Location 'd:\Documentos\Mateo\BioSystem-Lab'

Write-Host "Iniciando BioSystem Laboratory..." -ForegroundColor Cyan
Write-Host "Credenciales: usuario='patmic', contraseña='123'" -ForegroundColor Yellow
Write-Host ""

# Lanzar Maven con la app
$process = Start-Process -FilePath 'C:\Program Files\apache-maven-3.9.10\bin\mvn.cmd' `
    -ArgumentList '-Djava.awt.headless=false','javafx:run' `
    -PassThru `
    -NoNewWindow

# Esperar a que la app pida credenciales y automáticamente proporcionar
Start-Sleep -Seconds 2

# Usar el PID del proceso para interactuar con él (método alternativo: usar echo en pipes)
# Aquí intentamos enviar las credenciales vía stdin
$input = @"
patmic
123
"@

# Enviar las credenciales al proceso
$process.StandardInput.WriteLine("patmic")
$process.StandardInput.WriteLine("123")

# Esperar a que la app se ejecute
$process.WaitForExit()
