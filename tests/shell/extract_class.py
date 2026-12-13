# 从壳源码里把指定的 static 嵌套类原样抽成顶层类（桌面用例用），测的就是壳里那份代码。
# 用法：extract_class.py <MainActivity.java> <类简单名> <输出 .java>
import sys

src, name, out = sys.argv[1], sys.argv[2], sys.argv[3]
s = open(src, encoding='utf-8').read()
key = 'static class %s {' % name
assert s.count(key) == 1, '%s 应恰好定义一次（实际 %d 次）' % (name, s.count(key))
i = s.index(key)
k = i + len(key) - 1          # 指向类体开头的 {
depth = 0
while True:
    c = s[k]
    if c == '{':
        depth += 1
    elif c == '}':
        depth -= 1
        if depth == 0:
            break
    k += 1
body = s[i:k + 1].replace(key, 'class %s {' % name, 1)
open(out, 'w', encoding='utf-8').write('// 由 extract_class.py 从壳源码抽取（仅供桌面用例），勿手改\n' + body + '\n')
print('已抽取 %s：%d 行' % (name, body.count('\n')))
