# Decompiled code

Readable, Java-like code made from the APK. The original source is not available, so this is the best way to see what the app does.

**It does not compile.** Class, method and field names are the originals, but local variable names are lost:

- `p1`, `p2`: method parameters. `v3`: a temporary value.
- `λ name(...)`: a lambda.
- `goto L12` / `continue L12`: a jump that was not turned back into an `if` or a loop.
- `0` can also mean `null` or `false`.

To make it again, run `dexdump -d classes.dex > dis.txt` (from the Android SDK build tools), then `python tools/undex.py classes.dex dis.txt decompiled`. `tools/check.py` checks that no method call or text string from the app is missing.
