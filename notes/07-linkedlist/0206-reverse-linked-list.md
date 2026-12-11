# 206. 反转链表 · 简单

来源：[力扣官方题目](https://leetcode.cn/problems/reverse-linked-list/)，2026-12-11核对。

反转单链表，返回新头节点。练习要求反转原节点的next连接，不仅交换节点值，也不新建一条替代链表。

约束：节点数0～5000，节点值-5000～5000。空链表返回null。

1→2→3→4→5→null → 5→4→3→2→1→null。
1→2→null → 2→1→null；null → null。

模板：src/main/java/com/tanky/hot100/linkedlist/ReverseLinkedList.java。
节点：同包ListNode.java。
测试：src/test/java/com/tanky/hot100/linkedlist/ReverseLinkedListTest.java。
运行：mvn -Dtest=ReverseLinkedListTest test。

6组用例覆盖官方示例、空链表、单节点、重复值和负值，按节点引用与next遍历验证真实连接反转且末尾无环。

## 本人思路与提示

本人正确指出先保存next防止丢链，prev初始null，结束返回prev。指针推进最初误答current=prev，经提示改为保存的next；尚需独立落实顺序。

## 错误与复杂度

2026-12-11 19:56 +08:00：运行mvn -Dtest=ReverseLinkedListTest test，当前实现先pre=current，再current=current.next，最后current.next=pre，造成原1→2中2.next=1而1.next仍为2，形成环，循环不能正常结束。current走到null时也会取next触发空指针（例如单节点）。未完成测试汇总，已用Ctrl+C中止本次命令（退出130），不可计为通过。教练未修改算法；需保存next后先改当前连接，再推进prev/current。

## 通用思想与面试表达

2026-12-11 19:59复查：本人修正为保存next、current.next=pre、pre=current、current=next，运行mvn -Dtest=ReverseLinkedListTest test，6/6通过，无失败、错误或跳过。教练未修改算法。

正确性：pre指向已反转前缀，current指向未处理后缀；保存next后反转当前连接，不丢失后续节点，再推进两指针维持不变量。结束时current=null，pre为新头；空链表自然返回null，原头成为尾且next=null，无环。测试按节点引用核对，不是交换val或新建替代节点。

时间O(n)，额外空间O(1)。可自行删除旧TODO/异常注释、统一格式，命名pre或prev均可。递归进阶尚未讨论实现。

面试表达：用前驱和当前指针逐个反转next，改连接前保存下一节点，最后返回前驱。关键是先保留未处理部分入口，再修改连接，防止断链或成环。

提示后完成，待独立复现；D+1/3/7/14为12月12、14、18、25日。
