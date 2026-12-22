#!/bin/bash
set -eu
cd "$(dirname "$0")"

# На macOS Homebrew не всегда регистрирует JDK в системном java.
for jdk in /opt/homebrew/opt/openjdk@17 /usr/local/opt/openjdk@17 /opt/homebrew/opt/openjdk /usr/local/opt/openjdk; do
    if [[ -x "$jdk/bin/javac" ]]; then
        export PATH="$jdk/bin:$PATH"
        break
    fi
done

number=${1:-all}
case "$number" in
    all)
        for i in {2..5}; do "$0" "$i"; done
        echo "Приложения с интерфейсом: ./demo.sh 6 и ./demo.sh 7"
        exit ;;
    2|3|4) dir="practice$number" ;;
    5|6|7) dir="practice$number/src/main/java" ;;
    *) echo "Запуск: ./demo.sh [2–7]"; exit 1 ;;
esac

echo "=== Практика $number ===" >&2
classes="out/demo$number"
mkdir -p "$classes"
find "$dir" -name '*.java' > "$classes/sources.txt"
javac -encoding UTF-8 --release 17 -d "$classes" @"$classes/sources.txt"
run() { java -cp "$classes" "$@"; }

case "$number" in
    2|3|4)
        if [[ -n ${2:-} ]]; then
            run "$dir.$2" "${@:3}"
        else
            for file in "$dir"/Task*.java; do
                task=$(basename "$file" .java)
                run "$dir.$task" </dev/null
            done
        fi ;;
    5) run "pavlov24.${2:-Main}" ;;
    6) run pavlov24.ArrowRecognitionApp practice6/data ;;
    7) run pavlov24.imagelab.ImageLabApp ;;
esac
