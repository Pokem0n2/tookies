#!/usr/bin/env bash
# tookies 壳里纯逻辑类的桌面用例：从 MainActivity.java 抽出指定类，编译并跑对应用例。
# 用法：tests/shell/run.sh
set -e
HERE="$(cd "$(dirname "$0")" && pwd)"
REPO="$(cd "$HERE/../.." && pwd)"
OUT="$REPO/tests/build/shell"
AJ="$HOME/android-sdk/platforms/android-34/android.jar"
rm -rf "$REPO/tests/build"
mkdir -p "$OUT"
python3 "$HERE/extract_class.py" "$REPO/apk/src/com/tookies/app/MainActivity.java" PortraitPages "$OUT/PortraitPages.java"
cp "$HERE/PortraitPagesTest.java" "$OUT/"
javac -nowarn -source 8 -target 8 -bootclasspath "$AJ" -d "$OUT" "$OUT/PortraitPages.java" "$OUT/PortraitPagesTest.java" 2>&1 | grep -v "bootstrap class path\|source value 8\|target value 8\|已过时\|obsolete\|警告" || true
test -f "$OUT/PortraitPagesTest.class" || { echo "编译失败"; exit 2; }
java -cp "$OUT" PortraitPagesTest
