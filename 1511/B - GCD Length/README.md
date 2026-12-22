<h2><a href="https://codeforces.com/contest/1511/problem/B" target="_blank" rel="noopener noreferrer">1511B — GCD Length</a></h2>

| | |
|---|---|
| **Difficulty** | 1100 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1511B](https://codeforces.com/contest/1511/problem/B) |

## Topics
`constructive algorithms` `math` `number theory`

---

## Problem Statement

<div class="header" bis_skin_checked="1"><div class="title" bis_skin_checked="1">B. GCD Length</div><div class="time-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">time limit per test</div>2 seconds</div><div class="memory-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">memory limit per test</div>256 megabytes</div><div class="input-file input-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">input</div>standard input</div><div class="output-file output-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">output</div>standard output</div></div><div bis_skin_checked="1"><p>You are given three integers $$$a$$$, $$$b$$$ and $$$c$$$.</p><p>Find two positive integers $$$x$$$ and $$$y$$$ ($$$x  \gt  0$$$, $$$y  \gt  0$$$) such that: </p><ul> <li> the decimal representation of $$$x$$$ without leading zeroes consists of $$$a$$$ digits; </li><li> the decimal representation of $$$y$$$ without leading zeroes consists of $$$b$$$ digits; </li><li> the decimal representation of $$$gcd(x, y)$$$ without leading zeroes consists of $$$c$$$ digits. </li></ul><p>$$$gcd(x, y)$$$ denotes the <a href="https://en.wikipedia.org/wiki/Greatest_common_divisor" bis_skin_checked="1">greatest common divisor (GCD)</a> of integers $$$x$$$ and $$$y$$$.</p><p>Output $$$x$$$ and $$$y$$$. If there are multiple answers, output any of them.</p></div><div class="input-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Input</div><p>The first line contains a single integer $$$t$$$ ($$$1 \le t \le 285$$$) — the number of testcases.</p><p>Each of the next $$$t$$$ lines contains three integers $$$a$$$, $$$b$$$ and $$$c$$$ ($$$1 \le a, b \le 9$$$, $$$1 \le c \le min(a, b)$$$) — the required lengths of the numbers.</p><p>It can be shown that the answer exists for all testcases under the given constraints.</p><p>Additional constraint on the input: all testcases are different.</p></div><div class="output-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Output</div><p>For each testcase print two positive integers — $$$x$$$ and $$$y$$$ ($$$x  \gt  0$$$, $$$y  \gt  0$$$) such that </p><ul> <li> the decimal representation of $$$x$$$ without leading zeroes consists of $$$a$$$ digits; </li><li> the decimal representation of $$$y$$$ without leading zeroes consists of $$$b$$$ digits; </li><li> the decimal representation of $$$gcd(x, y)$$$ without leading zeroes consists of $$$c$$$ digits. </li></ul></div><div class="sample-tests" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Example</div><div class="sample-test" bis_skin_checked="1"><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id0034701308851593726" id="id009067288220672888" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id0034701308851593726">4
2 3 1
2 2 2
6 6 2
1 1 1
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id002990508454963069" id="id0012009522666042804" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id002990508454963069">11 492
13 26
140133 160776
1 1
</pre></div></div></div><div class="note" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Note</div><p>In the example: </p><ol> <li> $$$gcd(11, 492) = 1$$$ </li><li> $$$gcd(13, 26) = 13$$$ </li><li> $$$gcd(140133, 160776) = 21$$$ </li><li> $$$gcd(1, 1) = 1$$$ </li></ol></div>