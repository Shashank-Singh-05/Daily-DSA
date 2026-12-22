<h2><a href="https://codeforces.com/contest/2304/problem/F1" target="_blank" rel="noopener noreferrer">2304F1 — Monkey on Trees (Easy Version)</a></h2>

| | |
|---|---|
| **Difficulty** | Unrated |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 2304F1](https://codeforces.com/contest/2304/problem/F1) |

## Topics
_No tags available_

---

## Problem Statement

<div class="header" bis_skin_checked="1"><div class="title" bis_skin_checked="1">F1. Monkey on Trees (Easy Version)</div><div class="time-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">time limit per test</div>2 seconds</div><div class="memory-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">memory limit per test</div>256 megabytes</div><div class="input-file input-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">input</div>standard input</div><div class="output-file output-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">output</div>standard output</div></div><div bis_skin_checked="1"><p> </p><p><span class="tex-font-style-bf">This is the easy version of the problem. In this version, no trees fall. In the hard version, the wind blows down exactly $$$k$$$ trees before the monkey chooses its route. You can make hacks only if both versions of the problem are solved.</span></p><p>There are $$$n$$$ trees growing on a straight line. They are numbered from left to right from $$$1$$$ to $$$n$$$. The $$$i$$$-th tree is described by two positive integers $$$x_i$$$ and $$$h_i$$$ — its coordinate and its height. It is guaranteed that the coordinates are strictly increasing.</p><p>A monkey starts on the top of tree $$$1$$$. From tree $$$i$$$, it can jump only to a tree $$$j$$$ to the right, i.e., $$$i  \lt  j$$$.</p><p>Before jumping from tree $$$i$$$, the monkey may rest on that tree. Its <span class="tex-font-style-it">jump power</span> is $$$h_i$$$ without resting and $$$h_i+1$$$ after resting. The monkey can rest on each tree <span class="tex-font-style-bf">at most once</span>, so its jump power on tree $$$i$$$ is either $$$h_i$$$ (the monkey does not rest on tree $$$i$$$) or $$$h_i+1$$$ (the monkey rests on tree $$$i$$$).</p><p>The monkey can jump from tree $$$i$$$ to tree $$$j$$$ if and only if $$$i \lt j$$$ and $$$(x_j-x_i)+h_j$$$ is not greater than its <span class="tex-font-style-it">jump power</span>. After the jump, the monkey lands on top of tree $$$j$$$ and has not yet rested there.</p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/e4eb726a587e9b66401c7a378364b290240a7d3e.png" style="max-width: 100.0%;max-height: 100.0%;" width="491px"><p><span class="tex-font-size-small">The jumps in the second test case. $$$+1$$$ is the extra jump power gained by resting.</span> </p></center><p>Find the minimum number of trees on which the monkey has to rest in order to reach tree $$$n$$$, or print $$$-1$$$ if it is impossible.</p></div><div class="input-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Input</div><p>Each test contains multiple test cases. The first line contains the number of test cases $$$t$$$ ($$$1 \le t \le 10^4$$$). The description of the test cases follows.</p><p>The first line of each test case contains a single integer $$$n$$$ ($$$2 \le n \le 5\cdot 10^5$$$) — the number of trees.</p><p>Then $$$n$$$ lines follow, the $$$i$$$-th line containing two integers $$$x_i$$$ and $$$h_i$$$ ($$$1 \le x_i,h_i \le 10^9$$$) — the coordinate and the height of the $$$i$$$-th tree. It is guaranteed that $$$x_1  \lt  x_2  \lt  \cdots  \lt  x_n$$$.</p><p>It is guaranteed that the sum of $$$n$$$ over all test cases does not exceed $$$5\cdot 10^5$$$.</p></div><div class="output-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Output</div><p>For each test case, print a single integer — the minimum number of trees on which the monkey has to rest, or $$$-1$$$ if it cannot reach tree $$$n$$$.</p></div><div class="sample-tests" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Example</div><div class="sample-test" bis_skin_checked="1"><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id007279791230713478" id="id007370757968636988" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre data-content="7
2
1 10
2 1
3
1 2
3 1
4 1
2
1 2
3 2
3
1 5
2 1
4 1
4
1 5
3 1
5 2
7 1
5
1 8
2 2
4 7
5 2
8 3
5
1 4
2 5
3 3
4 3
5 1
" id="id007279791230713478"><div class="test-example-line test-example-line-even test-example-line-0" bis_skin_checked="1">7</div><div class="test-example-line test-example-line-odd test-example-line-1" bis_skin_checked="1">2</div><div class="test-example-line test-example-line-odd test-example-line-1" bis_skin_checked="1">1 10</div><div class="test-example-line test-example-line-odd test-example-line-1" bis_skin_checked="1">2 1</div><div class="test-example-line test-example-line-even test-example-line-2" bis_skin_checked="1">3</div><div class="test-example-line test-example-line-even test-example-line-2" bis_skin_checked="1">1 2</div><div class="test-example-line test-example-line-even test-example-line-2" bis_skin_checked="1">3 1</div><div class="test-example-line test-example-line-even test-example-line-2" bis_skin_checked="1">4 1</div><div class="test-example-line test-example-line-odd test-example-line-3" bis_skin_checked="1">2</div><div class="test-example-line test-example-line-odd test-example-line-3" bis_skin_checked="1">1 2</div><div class="test-example-line test-example-line-odd test-example-line-3" bis_skin_checked="1">3 2</div><div class="test-example-line test-example-line-even test-example-line-4" bis_skin_checked="1">3</div><div class="test-example-line test-example-line-even test-example-line-4" bis_skin_checked="1">1 5</div><div class="test-example-line test-example-line-even test-example-line-4" bis_skin_checked="1">2 1</div><div class="test-example-line test-example-line-even test-example-line-4" bis_skin_checked="1">4 1</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">4</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">1 5</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">3 1</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">5 2</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">7 1</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">5</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">1 8</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">2 2</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">4 7</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">5 2</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">8 3</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">5</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">1 4</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">2 5</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">3 3</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">4 3</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">5 1</div></pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id00520337390716102" id="id008501238567538439" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre data-content="0
2
-1
0
2
-1
1
" id="id00520337390716102"><div class="test-example-line test-example-line-odd test-example-line-1" bis_skin_checked="1">0</div><div class="test-example-line test-example-line-even test-example-line-2" bis_skin_checked="1">2</div><div class="test-example-line test-example-line-odd test-example-line-3" bis_skin_checked="1">-1</div><div class="test-example-line test-example-line-even test-example-line-4" bis_skin_checked="1">0</div><div class="test-example-line test-example-line-odd test-example-line-5" bis_skin_checked="1">2</div><div class="test-example-line test-example-line-even test-example-line-6" bis_skin_checked="1">-1</div><div class="test-example-line test-example-line-odd test-example-line-7" bis_skin_checked="1">1</div></pre></div></div></div><div class="note" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Note</div><p>In the first test case, the monkey can jump directly from tree $$$1$$$ to tree $$$2$$$ without resting.</p><p>In the second test case, the monkey can jump from tree $$$1$$$ to tree $$$2$$$ after resting on tree $$$1$$$, and then from tree $$$2$$$ to tree $$$3$$$ after resting on tree $$$2$$$.</p><p>In the third test case, jumping from tree $$$1$$$ to tree $$$2$$$ requires a jump power of at least $$$4$$$. The monkey can rest on tree $$$1$$$ at most once, so its jump power is at most $$$3$$$, and the answer is $$$-1$$$.</p></div>