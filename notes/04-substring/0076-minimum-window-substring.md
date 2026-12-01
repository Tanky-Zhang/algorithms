# 76. 最小覆盖子串 · 困难

状态：2026-12-01本人要求第一阶段先练简单/中等，本题暂缓到困难题阶段；仅创建模板和测试，未实现、不计完成或练习次数。保留现有测试，不跳过或伪装通过。下一新题53. 最大子数组和。

来源：[力扣官方题目](https://leetcode.cn/problems/minimum-window-substring/description/)，2026-12-01核对。

在s中找到最短连续子串，包含t的所有字符及其重复数量；允许多出其他字符。大小写不同，无解返回空字符串，题目保证答案唯一。

约束：1≤s.length,t.length≤100000，均为英文字母。进阶目标O(m+n)。

"ADOBECODEBANC","ABC" → "BANC"；"a","a" → "a"；"a","aa" → ""。

模板：src/main/java/com/tanky/hot100/substring/MinimumWindowSubstring.java。
测试：src/test/java/com/tanky/hot100/substring/MinimumWindowSubstringTest.java。
运行：mvn -Dtest=MinimumWindowSubstringTest test。

12组测试覆盖官方示例、无解、大小写、重复需求、首尾窗口、整串、左端多余字符及最大规模。

## 本人思路与提示

待本人分析；先比较与438固定长度异位词窗口的区别，不提前提供核心实现。

## 错误与复杂度

待实现后审查，模板不计完成。

## 通用思想与面试表达

待练习后总结。
