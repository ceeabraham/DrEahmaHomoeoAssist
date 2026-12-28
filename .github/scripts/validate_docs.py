#!/usr/bin/env python3
from pathlib import Path
import re
import sys
from urllib.parse import unquote

ROOT = Path(__file__).resolve().parents[2]
MARKDOWN_FILES = sorted(ROOT.glob("*.md")) + sorted((ROOT / "docs").rglob("*.md"))
LINK_PATTERN = re.compile(r"\[[^\]]*\]\(([^)]+)\)")

errors = []
for path in MARKDOWN_FILES:
    relative_path = path.relative_to(ROOT)
    text = path.read_text(encoding="utf-8")

    if text and not text.endswith("\n"):
        errors.append(f"{relative_path}: missing final newline")

    for line_number, line in enumerate(text.splitlines(), start=1):
        if line.rstrip() != line:
            errors.append(f"{relative_path}:{line_number}: trailing whitespace")

        for target in LINK_PATTERN.findall(line):
            target = target.strip()
            if target.startswith("<") and target.endswith(">"):
                target = target[1:-1]
            if target.startswith(("http://", "https://", "mailto:", "#")):
                continue

            local_target = unquote(target.split("#", 1)[0])
            if local_target and not (path.parent / local_target).resolve().exists():
                errors.append(
                    f"{relative_path}:{line_number}: broken local link {target}"
                )

if errors:
    print("\n".join(errors), file=sys.stderr)
    sys.exit(1)

print(f"Validated {len(MARKDOWN_FILES)} Markdown files.")
