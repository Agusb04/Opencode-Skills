#!/usr/bin/env python3

import re
import sys
from pathlib import Path


def fail(message: str) -> None:
    raise SystemExit(message)


def parse_frontmatter(text: str) -> tuple[dict[str, str], str]:
    if not text.startswith("---\n"):
        fail("missing YAML frontmatter")

    parts = text.split("\n---\n", 1)
    if len(parts) != 2:
        fail("frontmatter is not closed")

    frontmatter_text = parts[0].removeprefix("---\n")
    body = parts[1]
    data: dict[str, str] = {}

    for raw_line in frontmatter_text.splitlines():
        line = raw_line.strip()
        if not line or line.startswith("#"):
            continue
        if ":" not in line:
            continue
        key, value = line.split(":", 1)
        data[key.strip()] = value.strip().strip('"').strip("'")

    return data, body


def main() -> None:
    if len(sys.argv) < 4:
        fail("usage: check_skill_file.py <path> <expected-name> <substring> [<substring> ...]")

    path = Path(sys.argv[1])
    expected_name = sys.argv[2]
    required_substrings = [value.lower() for value in sys.argv[3:]]

    if not path.exists():
        fail(f"missing skill file: {path}")

    text = path.read_text()
    frontmatter, body = parse_frontmatter(text)

    name = frontmatter.get("name", "")
    description = frontmatter.get("description", "")

    if name != expected_name:
        fail(f"skill name must be {expected_name!r}")

    if path.parent.name != expected_name:
        fail("skill directory name must match frontmatter name")

    if not re.fullmatch(r"[a-z0-9]+(-[a-z0-9]+)*", name):
        fail("skill name must be lowercase kebab-case")

    if not description:
        fail("skill description is required")

    body_lower = body.lower()
    for substring in required_substrings:
        if substring not in body_lower:
            fail(f"missing expected content: {substring}")


if __name__ == "__main__":
    main()
