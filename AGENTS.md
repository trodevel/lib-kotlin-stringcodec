# Developer & AI Agent Guidelines

This document provides architectural guidance and technical standards for AI agents and developers modifying or extending the **`stringcodec`** library codebase.

---

## Codebase Map

| File Path | Description |
|---|---|
| `src/main/kotlin/com/trodevel/stringcodec/StringCodec.kt` | Core Kotlin `object StringCodec` implementation for lossless single-line string encoding (`encode`) and decoding (`decode`). |
| `src/test/kotlin/com/trodevel/stringcodec/StringCodecTest.kt` | Unit test suite verifying round-trip equality, collision safety, and single-pass decoding. |
| `build.gradle.kts` | Subproject Gradle build configuration. |
| `README.md` | General overview, transformation reference, and usage examples for the library. |

---

## Key Architectural Patterns & Guidelines

### 1. Encoding Rules & Escaping Scheme
- **Space Handling**: Spaces (` `) are encoded as plus (`+`).
- **Plus Escaping**: Literal plus characters (`+`) are encoded as `\+` (`\\+`) to eliminate collisions with encoded spaces.
- **Backslash Escaping**: Literal backslashes (`\`) are encoded as `\\` (`\\\\`).
- **Newline Escaping**: Newlines (`\n`) are encoded as literal backslash followed by 'n' (`\n` / `\\n`).
- **Deterministic & Reversible**: `decode(encode(s)) == s` must hold true for all valid string inputs.

### 2. Single-Pass Scanning Decoder
- `decode` MUST be implemented as a strict left-to-right single-pass scanner to avoid ambiguous or double-decoding defects.
- Escape Sequences:
  - `\\` followed by `\\` -> `'\\'` (backslash)
  - `\\` followed by `n`  -> `'\n'` (newline)
  - `\\` followed by `+`  -> `'+'` (plus)
  - `+`                   -> `' '` (space)
  - trailing or unknown `\` -> literal character

### 3. Build & Verification
- Prior to submitting changes, run unit tests to verify behavior:
  ```bash
  ./gradlew :stringcodec:testDebugUnitTest
  ```
