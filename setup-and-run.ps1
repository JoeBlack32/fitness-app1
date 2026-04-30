# Скрипт для автоматической установки библиотек и запуска проекта
# Запуск: .\setup-and-run.ps1

Write-Host "=== FitPro Setup & Run ===" -ForegroundColor Cyan
Write-Host ""

# Создаем папку lib если её нет
if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Path "lib" | Out-Null
    Write-Host "[+] Создана папка lib/" -ForegroundColor Green
}

# Функция для скачивания файла
function Download-File {
    param (
        [string]$Url,
        [string]$OutputFile
    )
    
    try {
        Write-Host "Скачивание $OutputFile..." -NoNewline
        Invoke-WebRequest -Uri $Url -OutFile $OutputFile -ErrorAction Stop
        $size = (Get-Item $OutputFile).Length / 1KB
        Write-Host " OK (${size:N0} KB)" -ForegroundColor Green
        return $true
    } catch {
        Write-Host " ОШИБКА!" -ForegroundColor Red
        Write-Host "  Не удалось скачать. Скачай вручную:" -ForegroundColor Yellow
        Write-Host "  $Url" -ForegroundColor Yellow
        return $false
    }
}

# Скачиваем библиотеки
Write-Host "[1/3] Скачивание библиотек..." -ForegroundColor Cyan
Write-Host ""

$libs = @(
    @{
        Url = "https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.9/slf4j-api-2.0.9.jar"
        File = "lib\slf4j-api-2.0.9.jar"
    },
    @{
        Url = "https://repo1.maven.org/maven2/org/slf4j/slf4j-simple/2.0.9/slf4j-simple-2.0.9.jar"
        File = "lib\slf4j-simple-2.0.9.jar"
    },
    @{
        Url = "https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.1.0/sqlite-jdbc-3.45.1.0.jar"
        File = "lib\sqlite-jdbc-3.45.1.0.jar"
    }
)

$allDownloaded = $true
foreach ($lib in $libs) {
    # Проверяем существует ли файл
    if (Test-Path $lib.File) {
        $size = (Get-Item $lib.File).Length / 1KB
        if ($size -gt 5) {
            Write-Host "$($lib.File) уже существует (${size:N0} KB)" -ForegroundColor Gray
            continue
        }
    }
    
    $result = Download-File -Url $lib.Url -OutputFile $lib.File
    if (-not $result) {
        $allDownloaded = $false
    }
}

Write-Host ""

if (-not $allDownloaded) {
    Write-Host "ОШИБКА: Не все библиотеки скачались!" -ForegroundColor Red
    Write-Host "Скачай их вручную по ссылкам выше и положи в папку lib/" -ForegroundColor Yellow
    Write-Host ""
    Read-Host "Нажми Enter чтобы выйти"
    exit 1
}

# Проверяем что библиотеки скачались правильно
Write-Host "[2/3] Проверка библиотек..." -ForegroundColor Cyan
$allCorrect = $true
foreach ($lib in $libs) {
    if (-not (Test-Path $lib.File)) {
        Write-Host "Отсутствует: $($lib.File)" -ForegroundColor Red
        $allCorrect = $false
    } else {
        $size = (Get-Item $lib.File).Length
        if ($size -lt 5KB) {
            Write-Host "Неправильный размер: $($lib.File) ($size байт)" -ForegroundColor Red
            $allCorrect = $false
        }
    }
}

if (-not $allCorrect) {
    Write-Host "ОШИБКА: Библиотеки повреждены или неполные!" -ForegroundColor Red
    exit 1
}

Write-Host "Все библиотеки на месте!" -ForegroundColor Green
Write-Host ""

# Компиляция
Write-Host "[3/3] Компиляция проекта..." -ForegroundColor Cyan

# Создаем папку bin
if (Test-Path "bin") {
    Remove-Item -Recurse -Force "bin" | Out-Null
}
New-Item -ItemType Directory -Path "bin" | Out-Null

# Компилируем
$compileCommand = "javac -encoding UTF-8 -d bin -cp `"lib\*`" src\model\*.java src\factory\*.java src\builder\*.java src\database\*.java src\ui\*.java src\Main.java"

try {
    Invoke-Expression $compileCommand
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Компиляция успешна!" -ForegroundColor Green
    } else {
        Write-Host "Ошибка компиляции!" -ForegroundColor Red
        exit 1
    }
} catch {
    Write-Host "Ошибка компиляции: $_" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "=== Запуск приложения ===" -ForegroundColor Cyan
Write-Host ""

# Запуск
java -Dfile.encoding=UTF-8 -cp "bin;lib\*" Main
