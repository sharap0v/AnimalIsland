#!/bin/bash
#cd ~/Documents/0_JavaRush/AnimalIsland

mvn clean package

mkdir -p dist/{windows,macos,linux}

# Скопировать JAR
cp target/*-jar-with-dependencies.jar dist/windows/
cp target/*-jar-with-dependencies.jar dist/macos/
cp target/*-jar-with-dependencies.jar dist/linux/

cp -r javafx-sdks/windows/javafx-sdk dist/windows/
cp -r javafx-sdks/macos/javafx-sdk dist/macos/
cp -r javafx-sdks/linux/javafx-sdk dist/linux/

# Создать скрипты запуска

# Windows (run.bat)
echo '@echo off' > dist/windows/run.bat
echo 'java --module-path "javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml -jar AnimalIsland-1.0-SNAPSHOT-jar-with-dependencies.jar' >> dist/windows/run.bat
echo 'pause' >> dist/windows/run.bat

# macOS/Linux (run.sh)
echo '#!/bin/bash' > dist/macos/run.sh
echo 'cd "$(dirname "$0")"' >> dist/macos/run.sh
echo 'java --module-path "./javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -jar AnimalIsland-1.0-SNAPSHOT-jar-with-dependencies.jar' >> dist/macos/run.sh

cp dist/macos/run.sh dist/linux/run.sh

# Сделать скрипты исполняемыми
chmod +x dist/macos/run.sh
chmod +x dist/linux/run.sh

echo "✅ Дистрибутивы созданы в папке dist/"
echo "📦 Windows: dist/windows/"
echo "🍎 macOS: dist/macos/"
echo "🐧 Linux: dist/linux/"