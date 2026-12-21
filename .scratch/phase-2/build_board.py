"""Regenerate the offline Kanban board from the Phase 2 Markdown tickets."""

import argparse
import json
import re
from pathlib import Path


PHASE = Path(__file__).resolve().parent
FIELDS = ("What to build", "Blocked by", "Status", "Assignee", "Sprint")


def read_ticket(path):
    heading, _, rest = path.read_text(encoding="utf-8").partition("\n")
    title = re.fullmatch(r"# (\d{2}): (.+)", heading)
    if not title or not path.name.startswith(f"{title[1]}-"):
        raise ValueError(f"{path.name}: expected a matching numbered heading")
    fields = {}
    for field in FIELDS:
        match = re.search(rf"^\*\*{field}:\*\* (\S.*)$", rest, re.M)
        if not match:
            raise ValueError(f"{path.name}: missing {field}")
        fields[field] = match[1]
        rest = rest[:match.start()] + rest[match.end():]
    dependencies = fields["Blocked by"]
    blockers = []
    if dependencies != "None (can start immediately)":
        for entry in dependencies.split("; "):
            match = re.fullmatch(r"(\d{2}) — .+", entry)
            if not match or match[1] == title[1]:
                raise ValueError(f"{path.name}: invalid prerequisite {entry}")
            blockers.append(match[1])
    if not re.fullmatch(r"\d+ — .+", fields["Sprint"]):
        raise ValueError(f"{path.name}: expected a numbered sprint")
    return dict(id=title[1], title=title[2], path=path.name, blockers=blockers,
                summary=fields["What to build"], status=fields["Status"],
                assignee=fields["Assignee"], sprint=fields["Sprint"], details=rest.strip())


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true", help="Fail if the committed HTML needs regeneration")
    args = parser.parse_args()
    tickets = [read_ticket(path) for path in sorted((PHASE / "issues").glob("*.md"))]
    ids = {ticket["id"] for ticket in tickets}
    if not ids or len(ids) != len(tickets):
        raise SystemExit("Expected nonempty, unique ticket IDs")
    for ticket in tickets:
        missing = set(ticket["blockers"]) - ids
        if missing:
            raise SystemExit(f"Ticket {ticket['id']}: unknown prerequisite(s) {', '.join(sorted(missing))}")

    template = (PHASE / "board.template.html").read_text(encoding="utf-8")
    # Prevent ticket text from ever closing the embedded JSON script element.
    data = json.dumps(tickets, ensure_ascii=False, indent=2).replace("<", "\\u003c")
    html = template.replace("<!-- TICKET DATA -->", data)
    output = PHASE / "board.html"
    if args.check:
        if not output.exists() or output.read_text(encoding="utf-8") != html:
            raise SystemExit("board.html is stale; rerun build_board.py without --check")
    else:
        output.write_text(html, encoding="utf-8")


if __name__ == "__main__":
    main()
