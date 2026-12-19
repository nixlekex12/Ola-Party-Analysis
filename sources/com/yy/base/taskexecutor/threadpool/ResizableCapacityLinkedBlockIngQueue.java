package com.yy.base.taskexecutor.threadpool;

import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public class ResizableCapacityLinkedBlockIngQueue<E> extends AbstractQueue<E> implements BlockingQueue<E>, Serializable {
    private static final long serialVersionUID = -6903933977591709194L;
    private volatile int capacity;
    private final AtomicInteger count;
    transient c<E> head;
    private transient c<E> last;
    private final Condition notEmpty;
    private final Condition notFull;
    private final ReentrantLock putLock;
    private final ReentrantLock takeLock;

    private class a implements Iterator<E> {
        private c<E> a;
        private c<E> b;
        private E c;
        final /* synthetic */ ResizableCapacityLinkedBlockIngQueue d;

        a(ResizableCapacityLinkedBlockIngQueue r2) {
            this.d = r2;
            r2.fullyLock();
            c<E> r0 = r2.head.b;     // Catch: Throwable -> L8
            this.a = r0;     // Catch: Throwable -> L8
            if (r0 == null) goto L6;
            this.c = r0.a;     // Catch: Throwable -> L8
        L6:
            r2.fullyUnlock();
            return;
        L8:
            th = move-exception;
            r2.fullyUnlock();
            throw th;
        }

        private c<E> a(c<E> r2) {
        L2:
            c<E> r0 = r2.b;
            if (r0 == r2) goto L5;
            if (r0 == null) goto L11;
            if (r0.a != null) goto L11;
            r2 = r0;
        L11:
            return r0;
        L5:
            return this.d.head.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            this.d.fullyLock();
            c<E> r0 = this.a;     // Catch: Throwable -> L14
            if (r0 == null) goto L13;
            E r1 = this.c;     // Catch: Throwable -> L14
            this.b = r0;     // Catch: Throwable -> L14
            c<E> r2 = a(r0);     // Catch: Throwable -> L14
            this.a = r2;     // Catch: Throwable -> L14
            if (r2 != null) goto L8;
            E r3 = null;
        L9:
            this.c = r3;     // Catch: Throwable -> L14
            this.d.fullyUnlock();
            return r1;
        L8:
            r3 = r2.a;     // Catch: Throwable -> L14
            goto L9
        L13:
            throw new NoSuchElementException();     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            this.d.fullyUnlock();
            throw th;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.b == null) goto L16;
            this.d.fullyLock();
            c<E> r0 = this.b;     // Catch: Throwable -> L12
            this.b = null;     // Catch: Throwable -> L12
            c<E> r1 = this.d.head;     // Catch: Throwable -> L12
        L6:
            c<E> r2 = r1;
            r1 = r1.b;     // Catch: Throwable -> L12
            if (r1 == null) goto L10;
            if (r1 != r0) goto L6;
            this.d.unlink(r1, r2);     // Catch: Throwable -> L12
        L10:
            this.d.fullyUnlock();
            return;
        L12:
            th = move-exception;
            this.d.fullyUnlock();
            throw th;
        L16:
            throw new IllegalStateException();
        }
    }

    @RequiresApi
    static final class b<E> implements Spliterator<E> {
        final ResizableCapacityLinkedBlockIngQueue<E> a;
        c<E> b;
        int c;
        boolean d;
        long e;

        b(ResizableCapacityLinkedBlockIngQueue<E> r3) {
            this.a = r3;
            this.e = r3.size();
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4368;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.e;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> r4) {
            r4.getClass();
            ResizableCapacityLinkedBlockIngQueue<E> r0 = this.a;
            if (this.d == true) goto L20;
            this.d = true;
            c<E> r1 = this.b;
        L5:
            E r2 = null;
            r0.fullyLock();
            if (r1 != null) goto L10;
            r1 = r0.head.b;     // Catch: Throwable -> L8
        L8:
            th = move-exception;
            r0.fullyUnlock();
            throw th;
        L10:
            if (r1 == null) goto L16;
            r2 = r1.a;     // Catch: Throwable -> L8
            r1 = r1.b;     // Catch: Throwable -> L8
            if (r2 == null) goto L10;
        L16:
            r0.fullyUnlock();
            if (r2 == null) goto L19;
            com.hgrouter.navigate.utils.d.a(r4, r2);
        L19:
            if (r1 != null) goto L5;
            return;
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> r4) {
            r4.getClass();
            ResizableCapacityLinkedBlockIngQueue<E> r0 = this.a;
            if (this.d == true) goto L21;
            E r1 = null;
            r0.fullyLock();
        L18:
            th = move-exception;
            r0.fullyUnlock();
            throw th;
        L6:
            if (this.b != null) goto L8;
            this.b = r0.head.b;     // Catch: Throwable -> L18
        L8:
            c<E> r2 = this.b;     // Catch: Throwable -> L18
            if (r2 == null) goto L12;
            r1 = r2.a;     // Catch: Throwable -> L18
            this.b = r2.b;     // Catch: Throwable -> L18
            if (r1 == null) goto L8;
        L12:
            r0.fullyUnlock();
            if (this.b != null) goto L15;
            this.d = true;
        L15:
            if (r1 == null) goto L29;
            com.hgrouter.navigate.utils.d.a(r4, r1);
            return true;
        L29:
            return false;
        L21:
            return false;
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            ResizableCapacityLinkedBlockIngQueue<E> r0 = this.a;
            int r1 = this.c;
            int r2 = 33554432;
            if (r1 > 0) goto L5;
            r2 = 1;
        L9:
            if (this.d == true) goto L43;
            c<E> r3 = this.b;
            if (r3 != null) goto L15;
            c<E> r4 = r0.head.b;
            if (r4 != null) goto L17;
            return null;
        L17:
            if (r4.b == null) goto L51;
            Object[] r5 = new Object[r2];
            r0.fullyLock();
            if (r3 == null) goto L45;
        L24:
            int r6 = 0;
        L25:
            E r7 = r3.a;     // Catch: Throwable -> L40
            r5[r6] = r7;     // Catch: Throwable -> L40
            if (r7 == null) goto L28;
            r6 = r6 + 1;     // Catch: Throwable -> L40
        L28:
            r3 = r3.b;     // Catch: Throwable -> L40
            if (r3 == null) goto L31;
            if (r6 < r2) goto L25;
        L31:
            r0.fullyUnlock();
            this.b = r3;
            if (r3 != null) goto L34;
            this.e = 0;
            this.d = true;
        L37:
            if (r6 <= 0) goto L52;
            this.c = r6;
            return e.a(r5, 0, r6, 4368);
        L52:
            return null;
        L34:
            long r8 = this.e - ((long) r6);
            this.e = r8;
            if (r8 >= 0) goto L37;
            this.e = 0;
        L40:
            th = move-exception;
            r0.fullyUnlock();
            throw th;
        L45:
            r3 = r0.head.b;     // Catch: Throwable -> L40
            if (r3 != null) goto L24;
            r6 = 0;
            goto L31
        L51:
            return null;
        L15:
            r4 = r3;
            goto L17
        L43:
            return null;
        L5:
            if (r1 >= 33554432) goto L9;
            r2 = r1 + 1;
            goto L9
        }
    }

    static class c<E> {
        E a;
        c<E> b;

        c(E r1) {
            this.a = r1;
        }
    }

    public ResizableCapacityLinkedBlockIngQueue() {
        this(Integer.MAX_VALUE);
    }

    public ResizableCapacityLinkedBlockIngQueue(int r2) {
        this.count = new AtomicInteger();
        ReentrantLock r0 = new ReentrantLock();
        this.takeLock = r0;
        this.notEmpty = r0.newCondition();
        ReentrantLock r1 = new ReentrantLock();
        this.putLock = r1;
        this.notFull = r1.newCondition();
        if (r2 <= 0) goto L7;
        this.capacity = r2;
        c<E> r3 = new c(null);
        this.head = r3;
        this.last = r3;
        return;
    L7:
        throw new IllegalArgumentException();
    }

    public ResizableCapacityLinkedBlockIngQueue(Collection<? extends E> r5) {
        this(Integer.MAX_VALUE);
        ReentrantLock r0 = this.putLock;
        r0.lock();
        int r1 = 0;
        Iterator<? extends E> r6 = r5.iterator();     // Catch: Throwable -> L18
    L5:
        if (r6.hasNext() == false) goto L15;
        E r2 = r6.next();     // Catch: Throwable -> L18
        if (r2 == null) goto L14;
        if (r1 == this.capacity) goto L12;
        enqueue(new c(r2));     // Catch: Throwable -> L18
        r1 = r1 + 1;     // Catch: Throwable -> L18
        goto L5
    L12:
        throw new IllegalStateException("Queue full");     // Catch: Throwable -> L18
    L14:
        throw new NullPointerException();     // Catch: Throwable -> L18
    L15:
        this.count.set(r1);     // Catch: Throwable -> L18
        r0.unlock();
        return;
    L18:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    private E dequeue() {
        c<E> r0 = this.head;
        c<E> r1 = r0.b;
        r0.b = r0;
        this.head = r1;
        E r2 = r1.a;
        r1.a = null;
        return r2;
    }

    private void enqueue(c<E> r2) {
        this.last.b = r2;
        this.last = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        r3.defaultReadObject();
        this.count.set(0);
        c<E> r0 = new c(null);
        this.head = r0;
        this.last = r0;
    L3:
        Object r1 = r3.readObject();
        if (r1 == null) goto L5;
        add(r1);
        goto L3
    }

    private void signalNotEmpty() {
        ReentrantLock r0 = this.takeLock;
        r0.lock();
        this.notEmpty.signal();     // Catch: Throwable -> L6
        r0.unlock();
        return;
    L6:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    private void signalNotFull() {
        ReentrantLock r0 = this.putLock;
        r0.lock();
        this.notFull.signal();     // Catch: Throwable -> L6
        r0.unlock();
        return;
    L6:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        fullyLock();
        r3.defaultWriteObject();     // Catch: Throwable -> L10
        c<E> r0 = this.head;     // Catch: Throwable -> L10
    L4:
        r0 = r0.b;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        r3.writeObject(r0.a);     // Catch: Throwable -> L10
        goto L4
    L7:
        r3.writeObject(null);     // Catch: Throwable -> L10
        fullyUnlock();
        return;
    L10:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        fullyLock();
        c<E> r0 = this.head;     // Catch: Throwable -> L12
    L4:
        c<E> r1 = r0.b;     // Catch: Throwable -> L12
        if (r1 == null) goto L7;
        r0.b = r0;     // Catch: Throwable -> L12
        r1.a = null;     // Catch: Throwable -> L12
        r0 = r1;
        goto L4
    L7:
        this.head = this.last;     // Catch: Throwable -> L12
        if (this.count.getAndSet(0) != this.capacity) goto L10;
        this.notFull.signal();     // Catch: Throwable -> L12
    L10:
        fullyUnlock();
        return;
    L12:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean contains(Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        fullyLock();
        c<E> r1 = this.head;     // Catch: Throwable -> L15
    L7:
        r1 = r1.b;     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        if (r4.equals(r1.a) == false) goto L7;
        fullyUnlock();
        return true;
    L13:
        fullyUnlock();
        return false;
    L15:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> r2) {
        return drainTo(r2, Integer.MAX_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> r8, int r9) {
        r8.getClass();
        if (r8 == this) goto L34;
        boolean r0 = false;
        if (r9 > 0) goto L7;
        return 0;
    L7:
        ReentrantLock r1 = this.takeLock;
        r1.lock();
        int r10 = Math.min(r9, this.count.get());     // Catch: Throwable -> L28
        c<E> r2 = this.head;     // Catch: Throwable -> L28
        int r3 = 0;
    L11:
        if (r3 >= r10) goto L20;
        c<E> r5 = r2.b;     // Catch: Throwable -> L14
        r8.add(r5.a);     // Catch: Throwable -> L14
        r5.a = null;     // Catch: Throwable -> L14
        r2.b = r2;     // Catch: Throwable -> L14
        r3 = r3 + 1;
        r2 = r5;
        goto L11
    L14:
        th = move-exception;
        if (r3 <= 0) goto L19;
        this.head = r2;     // Catch: Throwable -> L28
        if (this.count.getAndAdd(-r3) == this.capacity) goto L19;
    L19:
        throw th;     // Catch: Throwable -> L28
    L20:
        if (r3 <= 0) goto L24;
        this.head = r2;     // Catch: Throwable -> L28
        if (this.count.getAndAdd(-r3) != this.capacity) goto L24;
        r0 = true;
    L24:
        r1.unlock();
        if (r0 == false) goto L27;
        signalNotFull();
    L27:
        return r10;
    L28:
        th = move-exception;
        r1.unlock();
        if (0 == 0) goto L32;
        signalNotFull();
    L32:
        throw th;
    L34:
        throw new IllegalArgumentException();
    }

    void fullyLock() {
        this.putLock.lock();
        this.takeLock.lock();
    }

    void fullyUnlock() {
        this.takeLock.unlock();
        this.putLock.unlock();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new a(this);
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(E r7) {
        r7.getClass();
        AtomicInteger r0 = this.count;
        if (r0.get() != this.capacity) goto L5;
        return false;
    L5:
        int r1 = -1;
        c<E> r2 = new c(r7);
        ReentrantLock r8 = this.putLock;
        r8.lock();
    L17:
        th = move-exception;
        r8.unlock();
        throw th;
    L7:
        if (r0.get() >= this.capacity) goto L11;
        enqueue(r2);     // Catch: Throwable -> L17
        r1 = r0.getAndIncrement();     // Catch: Throwable -> L17
        if ((r1 + 1) >= this.capacity) goto L11;
        this.notFull.signal();     // Catch: Throwable -> L17
    L11:
        r8.unlock();
        if (r1 != 0) goto L14;
        signalNotEmpty();
    L14:
        if (r1 < 0) goto L22;
        return true;
    L22:
        return false;
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E r5, long r6, TimeUnit r8) throws InterruptedException {
        r5.getClass();
        long r7 = r8.toNanos(r6);
        ReentrantLock r9 = this.putLock;
        AtomicInteger r0 = this.count;
        r9.lockInterruptibly();
    L21:
    L18:
        th = move-exception;
        r9.unlock();
        throw th;
    L4:
        if (r0.get() != this.capacity) goto L10;
        if (r7 <= 0) goto L7;
        r7 = this.notFull.awaitNanos(r7);     // Catch: Throwable -> L18
        goto L21
    L7:
        r9.unlock();
        return false;
    L10:
        enqueue(new c(r5));     // Catch: Throwable -> L18
        int r10 = r0.getAndIncrement();     // Catch: Throwable -> L18
        if ((r10 + 1) >= this.capacity) goto L13;
        this.notFull.signal();     // Catch: Throwable -> L18
    L13:
        r9.unlock();
        if (r10 != 0) goto L25;
        signalNotEmpty();
        return true;
    L25:
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        if (this.count.get() != 0) goto L5;
        return null;
    L5:
        ReentrantLock r0 = this.takeLock;
        r0.lock();
        c<E> r2 = this.head.b;     // Catch: Throwable -> L13
        if (r2 != null) goto L10;
        r0.unlock();
        return null;
    L10:
        E r1 = r2.a;     // Catch: Throwable -> L13
        r0.unlock();
        return r1;
    L13:
        th = move-exception;
        r0.unlock();
        throw th;
    }

    @Override // java.util.Queue
    public E poll() {
        AtomicInteger r0 = this.count;
        E r2 = null;
        if (r0.get() != 0) goto L5;
        return null;
    L5:
        int r1 = -1;
        ReentrantLock r3 = this.takeLock;
        r3.lock();
    L15:
        th = move-exception;
        r3.unlock();
        throw th;
    L7:
        if (r0.get() <= 0) goto L11;
        r2 = dequeue();     // Catch: Throwable -> L15
        r1 = r0.getAndDecrement();     // Catch: Throwable -> L15
        if (r1 <= 1) goto L11;
        this.notEmpty.signal();     // Catch: Throwable -> L15
    L11:
        r3.unlock();
        if (r1 != this.capacity) goto L14;
        signalNotFull();
    L14:
        return r2;
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long r5, TimeUnit r7) throws InterruptedException {
        long r6 = r7.toNanos(r5);
        AtomicInteger r8 = this.count;
        ReentrantLock r0 = this.takeLock;
        r0.lockInterruptibly();
    L20:
    L17:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (r8.get() != 0) goto L10;
        if (r6 <= 0) goto L7;
        r6 = this.notEmpty.awaitNanos(r6);     // Catch: Throwable -> L17
        goto L20
    L7:
        r0.unlock();
        return null;
    L10:
        E r9 = dequeue();     // Catch: Throwable -> L17
        int r10 = r8.getAndDecrement();     // Catch: Throwable -> L17
        if (r10 <= 1) goto L13;
        this.notEmpty.signal();     // Catch: Throwable -> L17
    L13:
        r0.unlock();
        if (r10 != this.capacity) goto L16;
        signalNotFull();
    L16:
        return r9;
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E r5) throws InterruptedException {
        r5.getClass();
        c<E> r0 = new c(r5);
        ReentrantLock r6 = this.putLock;
        AtomicInteger r1 = this.count;
        r6.lockInterruptibly();
    L16:
    L13:
        th = move-exception;
        r6.unlock();
        throw th;
    L4:
        if (r1.get() != this.capacity) goto L6;
        this.notFull.await();     // Catch: Throwable -> L13
        goto L16
    L6:
        enqueue(r0);     // Catch: Throwable -> L13
        int r2 = r1.getAndIncrement();     // Catch: Throwable -> L13
        if ((r2 + 1) >= this.capacity) goto L9;
        this.notFull.signal();     // Catch: Throwable -> L13
    L9:
        r6.unlock();
        if (r2 != 0) goto L19;
        signalNotEmpty();
        return;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.capacity - this.count.get();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public boolean remove(Object r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        fullyLock();
        c<E> r1 = this.head;     // Catch: Throwable -> L16
    L7:
        c<E> r2 = r1;
        r1 = r1.b;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        if (r6.equals(r1.a) == false) goto L7;
        unlink(r1, r2);     // Catch: Throwable -> L16
        fullyUnlock();
        return true;
    L14:
        fullyUnlock();
        return false;
    L16:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    public void setCapacity(int r1) {
        this.capacity = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.count.get();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @RequiresApi
    public Spliterator<E> spliterator() {
        return new b(this);
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        AtomicInteger r0 = this.count;
        ReentrantLock r1 = this.takeLock;
        r1.lockInterruptibly();
    L16:
    L13:
        th = move-exception;
        r1.unlock();
        throw th;
    L4:
        if (r0.get() != 0) goto L6;
        this.notEmpty.await();     // Catch: Throwable -> L13
        goto L16
    L6:
        E r2 = dequeue();     // Catch: Throwable -> L13
        int r3 = r0.getAndDecrement();     // Catch: Throwable -> L13
        if (r3 <= 1) goto L9;
        this.notEmpty.signal();     // Catch: Throwable -> L13
    L9:
        r1.unlock();
        if (r3 != this.capacity) goto L12;
        signalNotFull();
    L12:
        return r2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        fullyLock();
        Object[] r0 = new Object[this.count.get()];     // Catch: Throwable -> L9
        int r1 = 0;
        c<E> r2 = this.head.b;     // Catch: Throwable -> L9
    L4:
        if (r2 == null) goto L7;
        int r3 = r1 + 1;     // Catch: Throwable -> L9
        r0[r1] = r2.a;     // Catch: Throwable -> L9
        r2 = r2.b;     // Catch: Throwable -> L9
        r1 = r3;
        goto L4
    L7:
        fullyUnlock();
        return r0;
    L9:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] r5) {
        fullyLock();
        int r0 = this.count.get();     // Catch: Throwable -> L14
        if (r5.length >= r0) goto L6;
        r5 = (T[]) ((Object[]) Array.newInstance(r5.getClass().getComponentType(), r0));
    L6:
        int r1 = 0;
        c<E> r2 = this.head.b;     // Catch: Throwable -> L14
    L7:
        if (r2 == null) goto L10;
        T[] r6 = r5;
        r6[r1] = r2.a;     // Catch: Throwable -> L14
        r2 = r2.b;     // Catch: Throwable -> L14
        r1 = r1 + 1;     // Catch: Throwable -> L14
        goto L7
    L10:
        if (r5.length <= r1) goto L12;
        r5[r1] = null;     // Catch: Throwable -> L14
    L12:
        fullyUnlock();
        return r5;
    L14:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        fullyLock();
        c<E> r0 = this.head.b;     // Catch: Throwable -> L20
        if (r0 == null) goto L6;
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L20
        r1.append('[');     // Catch: Throwable -> L20
    L9:
        Object r2 = r0.a;     // Catch: Throwable -> L20
        if (r2 != this) goto L12;
        r2 = "(this Collection)";
    L12:
        r1.append(r2);     // Catch: Throwable -> L20
        r0 = r0.b;     // Catch: Throwable -> L20
        if (r0 == null) goto L14;
        r1.append(',');     // Catch: Throwable -> L20
        r1.append(' ');     // Catch: Throwable -> L20
        goto L9
    L14:
        r1.append(']');     // Catch: Throwable -> L20
        String r3 = r1.toString();     // Catch: Throwable -> L20
        fullyUnlock();
        return r3;
    L6:
        fullyUnlock();
        return "[]";
    L20:
        th = move-exception;
        fullyUnlock();
        throw th;
    }

    void unlink(c<E> r2, c<E> r3) {
        r2.a = null;
        r3.b = r2.b;
        if (this.last != r2) goto L6;
        this.last = r3;
    L6:
        if (this.count.getAndDecrement() != this.capacity) goto L9;
        this.notFull.signal();
        return;
    }
}
