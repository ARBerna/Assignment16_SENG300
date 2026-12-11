# Assignment16_SENG300

## Deliverable C: Notes, Assumptions, and Edge Cases

### 1. Unique Characters ('UniqueCharacters.java')
* **Assumptions** Assumes the input string uses standard ASCII characters (128 total characters). If a string's length exceeds 128, it must contain duplicates, allowing an immediate `O(1)` return.
* **Special Input Cases Tested:**
    * Empty string (`""` -> `true`) and single character (`"a"` -> `true`)
    * Case sensitivity (`"Aa"` -> `true`, since `'A'` and `'a'` have distinct ASCII values)
    * Whitespace sensitivity (`"ab c d"` -> `false`, since repeated spaces count as duplicate characters)
* **Conclusion:** Using a fixed size `boolean[128]` array achieves `O(n)` time complexity (capped at 128 iterations) and `O(1)` extra space.