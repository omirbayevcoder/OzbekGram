import re
import sys

# Yig'ish paytida ConnectionsManager.java ga ghost rejim tekshiruvini qo'shadi.
PATH = "TMessagesProj/src/main/java/org/telegram/tgnet/ConnectionsManager.java"

with open(PATH, encoding="utf-8") as f:
    source = f.read()

if "GhostMode.shouldBlockRequest" in source:
    print("Ghost patch allaqachon qo'llangan")
    sys.exit(0)

pattern = re.compile(r"private void sendRequestInternal\([^)]*\)\s*\{\r?\n")
match = pattern.search(source)
if not match:
    print("XATO: sendRequestInternal topilmadi")
    sys.exit(1)

block = (
    "        if (org.telegram.messenger.GhostMode.shouldBlockRequest(object)) {\n"
    "            return;\n"
    "        }\n"
)

source = source[:match.end()] + block + source[match.end():]

with open(PATH, "w", encoding="utf-8") as f:
    f.write(source)

print("Ghost patch qo'llandi")
