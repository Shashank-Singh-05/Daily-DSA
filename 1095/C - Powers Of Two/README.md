<h2><a href="https://codeforces.com/contest/1095/problem/C" target="_blank" rel="noopener noreferrer">1095C — Powers Of Two</a></h2>

| | |
|---|---|
| **Difficulty** | 1400 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1095C](https://codeforces.com/contest/1095/problem/C) |

## Topics
`bitmasks` `greedy`

---

## Problem Statement

<div class="header" bis_skin_checked="1"><div class="title" bis_skin_checked="1">C. Powers Of Two</div><div class="time-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">time limit per test</div>4 seconds</div><div class="memory-limit" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">memory limit per test</div>256 megabytes</div><div class="input-file input-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">input</div>standard input</div><div class="output-file output-standard" bis_skin_checked="1"><div class="property-title" bis_skin_checked="1">output</div>standard output</div></div><div bis_skin_checked="1"><p>A positive integer $$$x$$$ is called a <span class="tex-font-style-it">power of two</span> if it can be represented as $$$x = 2^y$$$, where $$$y$$$ is a non-negative integer. So, the <span class="tex-font-style-it">powers of two</span> are $$$1, 2, 4, 8, 16, \dots$$$.</p><p>You are given two positive integers $$$n$$$ and $$$k$$$. Your task is to represent $$$n$$$ as the <span class="tex-font-style-bf">sum</span> of <span class="tex-font-style-bf">exactly</span> $$$k$$$ <span class="tex-font-style-it">powers of two</span>.</p></div><div class="input-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Input</div><p>The only line of the input contains two integers $$$n$$$ and $$$k$$$ ($$$1 \le n \le 10^9$$$, $$$1 \le k \le 2 \cdot 10^5$$$).</p></div><div class="output-specification" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Output</div><p>If it is impossible to represent $$$n$$$ as the sum of $$$k$$$ powers of two, print <span class="tex-font-style-tt">NO</span>.</p><p>Otherwise, print <span class="tex-font-style-tt">YES</span>, and then print $$$k$$$ positive integers $$$b_1, b_2, \dots, b_k$$$ such that each of $$$b_i$$$ is a power of two, and $$$\sum \limits_{i = 1}^{k} b_i = n$$$. If there are multiple answers, you may print any of them.</p></div><div class="sample-tests" bis_skin_checked="1"><div class="section-title" bis_skin_checked="1">Examples</div><div class="sample-test" bis_skin_checked="1"><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id009058942122550634" id="id009969845593756712" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id009058942122550634">9 4
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id006531403289584827" id="id009317870143317508" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id006531403289584827">YES
1 2 2 4 
</pre></div><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id004652618823626108" id="id005381660111075117" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id004652618823626108">8 1
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id005869238741335543" id="id006238890317987112" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id005869238741335543">YES
8 
</pre></div><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id0023373148029847202" id="id0014897074069944594" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id0023373148029847202">5 1
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id00181073110252864" id="id0018136639755315642" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id00181073110252864">NO
</pre></div><div class="input" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Input<div title="Copy" data-clipboard-target="#id008415325650938198" id="id0029528729418894906" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id008415325650938198">3 7
</pre></div><div class="output" bis_skin_checked="1"><div class="title" bis_skin_checked="1">Output<div title="Copy" data-clipboard-target="#id0026997039478828133" id="id005830131406245878" class="input-output-copier" bis_skin_checked="1">Copy</div></div><pre id="id0026997039478828133">NO
</pre></div></div></div>