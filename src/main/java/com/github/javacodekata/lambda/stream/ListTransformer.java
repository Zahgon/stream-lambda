package com.github.javacodekata.lambda.stream;

import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.List;
import static com.google.common.base.Preconditions.checkNotNull;

public class ListTransformer {

    private final List<String> values;

    private ListTransformer(List<String> values) {
        this.values = values;
    }

    public static ListTransformer of(List<String> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method should take the String List and sort all the String elements in ascending (ASCII) order.
     * @return The sorted values in ascending ASCII order.
     */
    public List<String> getSortedStrings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method should take the String List and:
     * <ol>
     *     <li>filter the elements that contains one or more digits;</li>
     *     <li>transform (map) the remaining Strings into Integers;</li>
     *     <li>sort the Integers in ascending order.</li>
     * </ol>
     * @return
     */
    public List<Integer> getSortedIntegers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method should take the String List and:
     * <ol>
     *     <li>filter the elements that contains one or more digits;</li>
     *     <li>transform (map) the remaining Strings into Integers;</li>
     *     <li>sort the Integers in descending order.</li>
     * </ol>
     * @return
     */
    public List<Integer> getSortedDescendingIntegers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
