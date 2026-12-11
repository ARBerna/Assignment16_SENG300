# Assignment16_SENG300

## Deliverable C: Notes, Assumptions, and Edge Cases

### 1. Unique Characters ('UniqueCharacters.java')
* **Assumptions** Assumes the input string uses standard ASCII characters (128 total characters). If a string's length exceeds 128, it must contain duplicates, allowing an immediate `O(1)` return.
* **Special Input Cases Tested:**
    * Empty string (`""` -> `true`) and single character (`"a"` -> `true`)
    * Case sensitivity (`"Aa"` -> `true`, since `'A'` and `'a'` have distinct ASCII values)
    * Whitespace sensitivity (`"ab c d"` -> `false`, since repeated spaces count as duplicate characters)
* **Conclusion:** Using a fixed size `boolean[128]` array achieves `O(n)` time complexity (capped at 128 iterations) and `O(1)` extra space.
### 2. Permutations (`CheckPermutation.java`)
* **Assumptions:** Assumes standard ASCII characters (128 total) and that comparisons are case-sensitive and whitespace-sensitive.
* **Special Input Cases Tested:**
  * Different lengths (`"abc"` & `"abcd"` -> `false`)
  * Empty strings (`""` & `""` -> `true`)
  * Case sensitivity (`"God"` & `"dog"` -> `false`)
  * Whitespace sensitivity (`"dog "` & `"god"` -> `false`)
  * Repeated characters (`"aabb"` & `"abab"` -> `true`)
* **Conclusion:** Counting character frequencies in an `int[128]` array runs in `O(n)` time and `O(1)` extra space, which is faster than sorting both strings (`O(n log n)`).

### 3. Zero Matrix (`ZeroMatrix.java`)
* **Assumptions:** Assumes a valid rectangular 2D integer matrix (M x N) that can be modified in-place.
* **Special Input Cases Tested:**
  * Rectangular (3 x 4) matrix with a single interior zero
  * Zero located in the first row/column (`[0][0]`), verifying that using the first row/column as marker storage does not cause false positives
  * Matrix containing no zeros (remains unchanged)
  * Null or empty matrix guard check
* **Conclusion:** Using the first row and first column of the matrix itself to track which rows and columns need to be zeroed achieves `O(M * N)` time complexity and `O(1)` extra space, avoiding extra row/column boolean arrays.

### 4. Magic Index (`MagicIndex.java`)
* **Assumptions:** Assumes the input array is sorted in ascending order and contains distinct (non-duplicate) integers. *(Note: If duplicate values were allowed, both left and right subarrays would need to be searched recursively with adjusted bounds).*
* **Special Input Cases Tested:**
  * Magic index in the right half (`index 7`)
  * Magic index at the very beginning (`index 0`) and very end (`index 4`)
  * Array with no magic index (returns `-1`)
  * Empty array (returns `-1`)
* **Conclusion:** Using binary search reduces the time complexity from `O(n)` (brute force linear scan) to `O(log n)`, with `O(log n)` recursion stack space.

### 5. Paint Fill (`PaintFill.java`)
* **Assumptions:** Represents pixels as a 2D `char[][]` grid and uses 4-directional adjacency (up, down, left, right—not diagonal).
* **Special Input Cases Tested:**
  * Filling a connected interior region (`'R'` -> `'Y'`) without crossing color boundaries (`'B'` and `'G'`)
  * Filling a pixel whose color already matches `newColor` (returns `false` immediately to prevent infinite recursion)
  * Out-of-bounds coordinates such as `(-1, 0)` (safely returns `false` without throwing an `ArrayIndexOutOfBoundsException`)
* **Conclusion:** Recursive Depth-First Search (flood fill) visits each connected pixel once, running in `O(M * N)` worst-case time and `O(M * N)` recursion stack space.