#!/usr/bin/env python3

import json
from pathlib import Path

config = json.loads(Path("opencode.json").read_text())

assert config["$schema"] == "https://opencode.ai/config.json"
assert config["model"] == "litellm/free-pool"
assert "provider" in config
assert "litellm" in config["provider"]

provider = config["provider"]["litellm"]

assert provider["name"] == "LiteLLM"
assert provider["npm"] == "@ai-sdk/openai-compatible"
assert provider["options"]["baseURL"] == "https://litellm.ta046-fiuba.ar"
assert provider["options"]["apiKey"] == "{file:.litellm-api-key}"
assert "free-pool" in provider["models"]
assert provider["models"]["free-pool"]["name"] == "Free Pool"
