package com.github.TavstalDev.nexus.util;

import java.util.LinkedHashSet;
import java.util.List;

/**
 * Utility helpers for creating sets.
 */
public class SetUtil {
    /**
     * Creates a {@link LinkedHashSet} containing the given elements in insertion order.
     *
     * @param elems the elements to include; must not contain {@code null}
     * @param <T>   the element type
     * @return a new ordered set containing the given elements
     * @throws NullPointerException if any element is {@code null}
     */
    @SafeVarargs
    public static <T> LinkedHashSet<T> of(T... elems) {
        return new LinkedHashSet<>(List.of(elems));
    }
}
