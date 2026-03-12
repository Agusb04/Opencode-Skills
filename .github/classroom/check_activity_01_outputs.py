#!/usr/bin/env python3

import re
from pathlib import Path


def first_match(directory: Path, pattern: re.Pattern[str]) -> Path:
    candidates = sorted(path for path in directory.iterdir() if path.is_file() and path.name != ".gitkeep")
    for candidate in candidates:
        if pattern.fullmatch(candidate.name):
            return candidate
    raise SystemExit(f"no file matching pattern in {directory}")


def require_sections(path: Path, sections: list[str]) -> None:
    text = path.read_text()
    if len(text.strip()) < 80:
        raise SystemExit(f"file too short: {path}")
    for section in sections:
        if section not in text:
            raise SystemExit(f"missing section {section!r} in {path}")


def main() -> None:
    minuta = first_match(
        Path("entregas/minutas"),
        re.compile(r"\d{4}-\d{2}-\d{2}-meet-[a-z0-9-]+\.md"),
    )
    require_sections(minuta, ["## Objetivo", "## Decisiones", "## Pendientes"])

    entrevista = first_match(
        Path("entregas/entrevistas"),
        re.compile(r"\d{4}-\d{2}-\d{2}-preparacion-entrevista-[a-z0-9-]+\.md"),
    )
    require_sections(
        entrevista,
        [
            "## Objetivo",
            "## Hipotesis de necesidad",
            "## Preguntas abiertas",
            "## Plan de entrevista",
        ],
    )


if __name__ == "__main__":
    main()
