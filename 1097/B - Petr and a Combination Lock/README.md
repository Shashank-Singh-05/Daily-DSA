<h2><a href="https://codeforces.com/contest/1097/problem/B" target="_blank" rel="noopener noreferrer">1097B — Petr and a Combination Lock</a></h2>

| | |
|---|---|
| **Difficulty** | 1200 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1097B](https://codeforces.com/contest/1097/problem/B) |

## Topics
`bitmasks` `brute force` `dp`

---

## Problem Statement

<div class="header" bis_skin_checked="1"><div class="title" bis_skin_checked="1">B. Petr and a Combination Lock</div><div class="time-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">time limit per test</div>1 second</div><div class="memory-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">memory limit per test</div>256 megabytes</div><div class="input-file input-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">input</div>standard input</div><div class="output-file output-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">output</div>standard output</div></div><div bis_skin_checked="1"><p>Petr has just bought a new car. He's just arrived at the most known Petersburg's petrol station to refuel it when he suddenly discovered that the petrol tank is secured with a combination lock! The lock has a scale of $$$360$$$ degrees and a pointer which initially points at zero:</p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/f7117555982acf5711ed387490b8ba9fc00be3f4.png" style="max-width: 100.0%;max-height: 100.0%;"> </center><p>Petr called his car dealer, who instructed him to rotate the lock's wheel exactly $$$n$$$ times. The $$$i$$$-th rotation should be $$$a_i$$$ degrees, either clockwise or counterclockwise, and after all $$$n$$$ rotations the pointer should again point at zero.</p><p>This confused Petr a little bit as he isn't sure which rotations should be done clockwise and which should be done counterclockwise. As there are many possible ways of rotating the lock, help him and find out whether there exists at least one, such that after all $$$n$$$ rotations the pointer will point at zero again.</p></div><div class="input-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Input</div><p>The first line contains one integer $$$n$$$ ($$$1 \leq n \leq 15$$$) — the number of rotations.</p><p>Each of the following $$$n$$$ lines contains one integer $$$a_i$$$ ($$$1 \leq a_i \leq 180$$$) — the angle of the $$$i$$$-th rotation in degrees.</p></div><div class="output-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Output</div><p>If it is possible to do all the rotations so that the pointer will point at zero after all of them are performed, print a single word "<span class="tex-font-style-tt">YES</span>". Otherwise, print "<span class="tex-font-style-tt">NO</span>". Petr will probably buy a new car in this case.</p><p>You can print each letter in any case (upper or lower).</p></div><div class="sample-tests" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Examples</div><div class="sample-test" bis_skin_checked="1"><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id00596867963769052" id="id009617782454497855" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id00596867963769052">3
10
20
30
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id0023933068533189372" id="id0008560936307332356" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id0023933068533189372">YES
</pre></div><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id002631041290011856" id="id00570822978627601" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id002631041290011856">3
10
10
10
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id00849713312000227" id="id0006979293223134386" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id00849713312000227">NO
</pre></div><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id0034889741555313214" id="id008561196490285665" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id0034889741555313214">3
120
120
120
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id004202033383062296" id="id007086679563127264" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id004202033383062296">YES
</pre></div></div></div><div class="note" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Note</div><p>In the first example, we can achieve our goal by applying the first and the second rotation clockwise, and performing the third rotation counterclockwise.</p><p>In the second example, it's impossible to perform the rotations in order to make the pointer point at zero in the end.</p><p>In the third example, Petr can do all three rotations clockwise. In this case, the whole wheel will be rotated by $$$360$$$ degrees clockwise and the pointer will point at zero again.</p></div>