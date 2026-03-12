#!/usr/bin/env bash

set -euo pipefail

test -z "$(git ls-files -- .course scripts/course)"
