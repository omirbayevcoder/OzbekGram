import re
import sys

# Yig'ish paytida Telegram Sozlamalar ekraniga "OzbekGram sozlamalari" tugmasini qo'shadi.
PATH = "TMessagesProj/src/main/java/org/telegram/ui/SettingsActivity.java"
ITEM_ID = 1001

with open(PATH, encoding="utf-8") as f:
    source = f.read()

if "OzbekGramSettingsActivity" in source:
    print("Sozlamalar patchi allaqachon qo'llangan")
    sys.exit(0)


def fail(message):
    print("XATO: " + message)
    sys.exit(1)


# 1) Tugma: "Akkaunt" qatoridan oldin, alohida bo'limda
rows = list(re.finditer(r"^([ \t]*)items\.add\(SettingCell\.Factory\.of\(1, ", source, re.MULTILINE))
if len(rows) != 1:
    fail("sozlamalar ro'yxatidagi birinchi qator topilmadi")

indent = rows[0].group(1)
button = (
    f"{indent}items.add(SettingCell.Factory.of({ITEM_ID}, 0xFF1BA4ED, 0xFF1488E1, "
    f"R.drawable.settings_features, \"OzbekGram sozlamalari\"));\n"
    f"{indent}items.add(UItem.asShadow(null));\n"
)
source = source[:rows[0].start()] + button + source[rows[0].start():]

# 2) Bosilganda yangi sahifani ochish
start = source.find("private void onClick(UItem item")
if start < 0:
    fail("onClick topilmadi")

switch = re.compile(r"^([ \t]*)switch \(item\.id\) \{[ \t]*\r?\n", re.MULTILINE).search(source, start)
if not switch:
    fail("switch (item.id) topilmadi")

indent = switch.group(1) + "    "
case = (
    f"{indent}case {ITEM_ID}:\n"
    f"{indent}    presentSettingFragment(new OzbekGramSettingsActivity());\n"
    f"{indent}    break;\n"
)
source = source[:switch.end()] + case + source[switch.end():]

with open(PATH, "w", encoding="utf-8") as f:
    f.write(source)

print("Sozlamalar patchi qo'llandi")
