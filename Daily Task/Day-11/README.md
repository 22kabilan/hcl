# Day 11 - Memory Lab

## Task
StackOverflowError depth with different `-Xss`; OutOfMemoryError with `-Xmx64m`; `String +=` vs `StringBuilder` timing; `-Xlog:gc` output; Integer cache `==` pitfall. Results recorded in a table.

## Files
- `MemoryLab.java` - one class, one experiment per argument (`stack`, `oom`, `string`, `gc`, `integer`)
- `run.sh` / `run.bat` - run every experiment (Linux/Mac and Windows)

## Run (JDK 17+)
```bash
javac MemoryLab.java
java -Xss512k MemoryLab stack
java -Xmx64m MemoryLab oom
java MemoryLab string
java -Xmx64m -Xlog:gc MemoryLab gc
java MemoryLab integer
```
Or run everything: `run.bat` (Windows) / `./run.sh` (Linux, Mac).

## Results
Measured on JDK 21 (3 runs each). Exact numbers depend on your machine and JIT state, so re-run `run.bat` and compare. The pattern is what matters.

### 1. StackOverflowError depth vs `-Xss`
| `-Xss` | Depth reached (3 runs) |
|--------|------------------------|
| 256k | 1,794 / 3,642 / 1,794 |
| 512k | 10,196 / 4,773 / 6,206 |
| 1m | 10,731 / 10,731 / 10,731 |
| 2m | 72,417 / 35,792 / 49,518 |
| 4m | 87,922 / 155,601 / 101,946 |

Doubling the stack size roughly doubles (or better) the recursion depth. The depth varies between runs because the JIT compiler turns the recursive method into smaller frames part-way through.

### 2. OutOfMemoryError with `-Xmx64m`
| Setting | Result |
|---------|--------|
| `-Xmx64m`, allocating 1 MB `byte[]` blocks in a list | `OutOfMemoryError: Java heap space` after **60 MB** (all 3 runs) |

The heap limit is 64 MB, but the JVM itself and other objects use a few MB, so about 60 MB of live data fits.

### 3. `String +=` vs `StringBuilder` (100,000 appends)
| Run | `String +=` | `StringBuilder` |
|-----|-------------|-----------------|
| 1 | 367 ms | 9 ms |
| 2 | 373 ms | 4 ms |
| 3 | 407 ms | 7 ms |

`+=` creates a new String and copies all previous characters on every iteration (O(n^2)). `StringBuilder` appends into one growing buffer (O(n)), so it is roughly 50x or more faster here.

### 4. `-Xlog:gc` output (`-Xmx64m`)
Sample from the run (allocates about 195 MB of short-lived 10 KB arrays, keeps 10 alive):
```
[0.003s][info][gc] Using Serial
[0.037s][info][gc] GC(0) Pause Young (Allocation Failure) 18M->1M(61M) 0.600ms
[0.039s][info][gc] GC(1) Pause Young (Allocation Failure) 18M->1M(61M) 0.243ms
[0.041s][info][gc] GC(2) Pause Young (Allocation Failure) 18M->1M(61M) 0.215ms
...
[0.048s][info][gc] GC(10) Pause Young (Allocation Failure) 18M->1M(61M) 0.166ms
```
How to read a line: `18M->1M(61M)` means heap used was 18 MB before the collection, 1 MB after, and the total heap size is 61 MB. Every collection is a young-generation pause (under 1 ms) because the temporary arrays die immediately. (The collector shown, Serial, was picked automatically on a 1-CPU machine; on a multi-core machine you will likely see G1.)

### 5. Integer cache pitfall
| Expression | `==` | `equals()` |
|------------|------|------------|
| `Integer a = 127, b = 127` | **true** | true |
| `Integer c = 128, d = 128` | **false** | true |
| `Integer e = 1000, f = 1000` | **false** | true |
| `Integer.valueOf(-128)` twice | true | |
| `Integer.valueOf(-129)` twice | false | |

`Integer` objects between -128 and 127 come from a cache, so `==` happens to work. Outside that range each boxing creates a new object and `==` compares references. Always compare wrapper objects with `equals()`.
