# 160. 相交链表 · 简单

## 本人明确请求后的结构优化

本人要求“你帮我优化一下代码结构”，教练保留两个公开方法，提取length与advance辅助方法，将对齐后的三份同步扫描合并为一份，使用nodeA/nodeB局部引用，清理导入、旧注释与格式。对齐后剩余长度相同，while(nodeA!=nodeB)结束时要么同一交点，要么同时null，不会单侧null时继续取next。Set版保留原策略，改用for循环和明确变量名。测试两个版本14/14通过，复杂度不变；此次为教练重构，不计独立编码或额外次数，以前未改算法指此前审查阶段。

## 对齐版检查（2026-12-11）

19:45本人修正后，执行mvn -Dtest=IntersectionOfTwoLinkedListsTest test，Set版和对齐版各7项，共14/14通过，失败0、错误0、跳过0。长链表走长度差后剩余长度相同，同步移动不会漏掉首交点；走到null即不相交。只修改局部引用而不写next/val，不破坏输入结构。时间O(m+n)、额外空间O(1)。教练未修改算法；同轮进阶不重复计次数、不提升独立等级，复习日期保持12月12日。

可选重构：对齐后统一两个局部指针的同步扫描，避免三段相同逻辑；清理导入、旧注释和空行。不要求改写正确实现。

本人正确说明长链表先走长度差，对齐到尾部距离后同步比较引用，并新增getIntersectionNodeAligned。教练为对齐版添加同组7项引用与结构保持测试，保留Set测试。执行mvn -Dtest=IntersectionOfTwoLinkedListsTest test编译失败：headeA/headeB拼写错误，JUnit未执行。

静态审查：n<n永远不成立，应对应B比A长的条件；两个while(d>=0)会走d+1步，长度差只应走d步。长度统计及等长同步比较结构符合思路。未修改本人算法，O(1)进阶尚未完成，不额外增加次数。

来源：[力扣官方题目](https://leetcode.cn/problems/intersection-of-two-linked-lists/description/)，2026-12-11核对。

给定两个无环单链表头节点，返回第一个共享节点对象，不相交返回null。节点值相同不代表相交，返回后原链表结构必须保持不变。

约束：两链表节点数各1～30000，节点值1～100000。目标进阶O(m+n)时间、O(1)额外空间。

示例：A的独立段4→1、B的独立段5→6→1，均指向同一段8→4→5，返回共享的8节点。两个独立创建的[1,2,3]不相交。

节点类：src/main/java/com/tanky/hot100/linkedlist/ListNode.java。
模板：src/main/java/com/tanky/hot100/linkedlist/IntersectionOfTwoLinkedLists.java。
测试：src/test/java/com/tanky/hot100/linkedlist/IntersectionOfTwoLinkedListsTest.java。
运行：mvn -Dtest=IntersectionOfTwoLinkedListsTest test。

7组测试覆盖长度不同的共享尾段、同头、交点为一方头、仅尾节点共享、同值但不共享、单元素不相交及不同长度不相交；断言对象引用一致且原值/next不变。

## 本人思路与提示

本人知道独立new的同值节点不相交，但最初误答比较val；经引用示例纠正为比较节点对象。本人提出Set/Map，明确只需存在性后采用HashSet保存A节点再扫描B。

## 错误与复杂度

2026-12-11 19:29 +08:00：运行mvn -Dtest=IntersectionOfTwoLinkedListsTest test，7/7通过，无失败、错误或跳过。教练未修改算法。

正确性：Set保存A所有节点对象，沿B从头找到首个属于该集合的节点即首交点；未命中返回null。ListNode未重写equals/hashCode，HashSet按对象身份判断，避免同值不同对象误判。未改动节点val/next，结构保持断言通过；代码也自然支持空头，但官方用例节点数均至少1。

期望时间O(m+n)，额外空间O(m)，并非O(1)进阶。可自行整理java .util.HashSet导入空格、删除旧注释并统一格式，不要求修改正确逻辑。

## 通用思想与面试表达

通用思想：相交是对象共享，不是值相等；使用访问集合将两两比较转为存在性查询。面试说明返回节点本身，且不改变链表结构。

提示后完成，独立能力待复习验证；D+1/3/7/14：12月12、14、18、25日。常量空间版本尚未讨论实现。
