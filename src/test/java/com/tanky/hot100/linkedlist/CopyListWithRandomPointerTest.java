package com.tanky.hot100.linkedlist;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.*;

class CopyListWithRandomPointerTest {
    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{}, new int[]{}),
                Arguments.of(new int[]{7}, new int[]{0}),
                Arguments.of(new int[]{7, 13}, new int[]{-1, 0}),
                Arguments.of(new int[]{7, 13, 11, 10, 1}, new int[]{2, 0, 4, 2, 0}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{1, 1, 1}),
                Arguments.of(new int[]{1, 2, 3}, new int[]{-1, -1, -1}),
                Arguments.of(new int[]{5, 5, 5, 5}, new int[]{3, 2, 1, 0}),
                Arguments.of(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, new int[]{2, -1, 0})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void copiesValuesNextAndRandomWithoutSharingNodes(int[] values, int[] randomIndices) {
        CopyListWithRandomPointer.RandomNode[] original = new CopyListWithRandomPointer.RandomNode[values.length];
        for (int i = 0; i < values.length; i++) original[i] = new CopyListWithRandomPointer.RandomNode(values[i]);
        for (int i = 0; i + 1 < values.length; i++) original[i].next = original[i + 1];
        for (int i = 0; i < values.length; i++) {
            original[i].random = randomIndices[i] < 0 ? null : original[randomIndices[i]];
        }

        CopyListWithRandomPointer.RandomNode copy = new CopyListWithRandomPointer().copyRandomList(values.length == 0 ? null : original[0]);
        Map<CopyListWithRandomPointer.RandomNode, Integer> positions = new IdentityHashMap<>();
        for (int i = 0; i < values.length; i++) positions.put(original[i], i);
        CopyListWithRandomPointer.RandomNode current = copy;
        for (int i = 0; i < values.length; i++) {
            assertNotNull(current);
            assertNotSame(original[i], current);
            assertEquals(values[i], current.val);
            assertSame(original[i].random == null ? null : copyAt(copy, positions, original[i].random), current.random);
            current = current.next;
        }
        assertNull(current);
        if (values.length == 0) assertNull(copy);
    }

    private CopyListWithRandomPointer.RandomNode copyAt(CopyListWithRandomPointer.RandomNode head,
                                                         Map<CopyListWithRandomPointer.RandomNode, Integer> positions,
                                                         CopyListWithRandomPointer.RandomNode target) {
        int index = positions.get(target);
        for (int i = 0; i < index; i++) head = head.next;
        return head;
    }
}
