#!/bin/bash

# Скрипт для сборки ProgLab2.jar с включением Pokemon.jar внутрь
# Сохраните как build.sh и запустите: chmod +x build.sh && ./build.sh

echo "=== Начало сборки ProgLab2.jar ==="

# Создаем временную директорию
echo "1. Создаем временную директорию..."
mkdir -p temp
if [ $? -ne 0 ]; then
    echo "Ошибка: Не удалось создать временную директорию"
    exit 1
fi

cd temp

# Распаковываем Pokemon.jar
echo "2. Распаковываем Pokemon.jar..."
jar xf ../Pokemon.jar
if [ $? -ne 0 ]; then
    echo "Ошибка: Не удалось распаковать Pokemon.jar"
    cd ..
    exit 1
fi

# Компилируем Java файлы
echo "3. Компилируем Java файлы..."
javac -cp "../Pokemon.jar" ../*.java
if [ $? -ne 0 ]; then
    echo "Ошибка: Компиляция не удалась"
    cd ..
    exit 1
fi

# Копируем скомпилированные .class файлы
echo "4. Копируем .class файлы..."
cp ../*.class ./
if [ $? -ne 0 ]; then
    echo "Ошибка: Не удалось скопировать .class файлы"
    cd ..
    exit 1
fi

# Создаем MANIFEST.MF
echo "5. Создаем MANIFEST.MF..."
cat > MANIFEST.MF << EOF
Manifest-Version: 1.0
Main-Class: Main

EOF

# Проверяем, что Main.class существует
if [ ! -f "Main.class" ]; then
    echo "Ошибка: Main.class не найден"
    cd ..
    exit 1
fi

# Собираем все в один JAR
echo "6. Собираем ProgLab2-complete.jar..."
jar cfm ../ProgLab2-complete.jar MANIFEST.MF *
if [ $? -ne 0 ]; then
    echo "Ошибка: Не удалось создать JAR файл"
    cd ..
    exit 1
fi

# Возвращаемся в исходную директорию и чистим временные файлы
cd ..
echo "7. Очищаем временные файлы..."
rm -rf temp
rm -f *.class

echo "=== Сборка завершена успешно! ==="
echo "Создан файл: ProgLab2-complete.jar"
echo ""
echo "Для запуска выполните:"
echo "java -jar ProgLab2-complete.jar"
