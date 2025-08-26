package org.example.homework.raid.pool;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Supplier;

public final class ObjectPool<T> {
    private final Deque<T> available = new ArrayDeque<>();
    private final Supplier<T> creator;

    public ObjectPool(Supplier<T> creator) { this.creator = creator; }
    public T acquire() { T t = available.pollFirst(); return (t != null) ? t : creator.get(); }
    public void release(T t) { if (t != null) available.addFirst(t); }
}


