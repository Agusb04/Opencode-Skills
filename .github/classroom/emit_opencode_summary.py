#!/usr/bin/env python3

import json
from pathlib import Path

config = json.loads(Path("opencode.json").read_text())
print(f"model={config['model']}")
print(f"base_url={config['provider']['litellm']['options']['baseURL']}")
