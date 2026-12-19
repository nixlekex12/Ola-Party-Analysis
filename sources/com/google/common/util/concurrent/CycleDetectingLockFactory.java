package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
@CanIgnoreReturnValue
public class CycleDetectingLockFactory {
    private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, c>> b = null;
    private static final Logger c = null;
    private static final ThreadLocal<ArrayList<c>> d = null;
    final d a;

    final class CycleDetectingReentrantLock extends ReentrantLock implements b {
        private final c lockGraphNode;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        private CycleDetectingReentrantLock(CycleDetectingLockFactory r1, c r2, boolean r3) {
            this.this$0 = r1;
            super(r3);
            this.lockGraphNode = (c) com.google.common.base.o.p(r2);
        }

        /* synthetic */ CycleDetectingReentrantLock(CycleDetectingLockFactory r1, c r2, boolean r3, a r4) {
            this(r1, r2, r3);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public c getLockGraphNode() {
            return this.lockGraphNode;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public boolean isAcquiredByCurrentThread() {
            return isHeldByCurrentThread();
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.c(this.this$0, this);
            super.lock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this);
            super.lockInterruptibly();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.c(this.this$0, this);
            boolean r0 = super.tryLock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this);
            return r0;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long r2, TimeUnit r4) throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this);
            boolean r3 = super.tryLock(r2, r4);     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this);
            return r3;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            super.unlock();     // Catch: Throwable -> L5
            CycleDetectingLockFactory.d(this);
            return;
        L5:
            th = move-exception;
            CycleDetectingLockFactory.d(this);
            throw th;
        }
    }

    private class CycleDetectingReentrantReadLock extends ReentrantReadWriteLock.ReadLock {

        @Weak
        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        CycleDetectingReentrantReadLock(CycleDetectingLockFactory r1, CycleDetectingReentrantReadWriteLock r2) {
            this.this$0 = r1;
            super(r2);
            this.readWriteLock = r2;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            super.lock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            super.lockInterruptibly();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            boolean r0 = super.tryLock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return r0;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long r3, TimeUnit r5) throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            boolean r4 = super.tryLock(r3, r5);     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return r4;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock, java.util.concurrent.locks.Lock
        public void unlock() {
            super.unlock();     // Catch: Throwable -> L5
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L5:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }
    }

    final class CycleDetectingReentrantReadWriteLock extends ReentrantReadWriteLock implements b {
        private final c lockGraphNode;
        private final CycleDetectingReentrantReadLock readLock;
        private final CycleDetectingReentrantWriteLock writeLock;

        private CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory r1, c r2, boolean r3) {
            super(r3);
            this.readLock = new CycleDetectingReentrantReadLock(r1, this);
            this.writeLock = new CycleDetectingReentrantWriteLock(r1, this);
            this.lockGraphNode = (c) com.google.common.base.o.p(r2);
        }

        /* synthetic */ CycleDetectingReentrantReadWriteLock(CycleDetectingLockFactory r1, c r2, boolean r3, a r4) {
            this(r1, r2, r3);
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public c getLockGraphNode() {
            return this.lockGraphNode;
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.b
        public boolean isAcquiredByCurrentThread() {
            if (isWriteLockedByCurrentThread() == false) goto L5;
        L8:
            return true;
        L5:
            if (getReadHoldCount() > 0) goto L8;
            return false;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public /* bridge */ /* synthetic */ Lock readLock() {
            return readLock();
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.ReadLock readLock() {
            return this.readLock;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public /* bridge */ /* synthetic */ Lock writeLock() {
            return writeLock();
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock, java.util.concurrent.locks.ReadWriteLock
        public ReentrantReadWriteLock.WriteLock writeLock() {
            return this.writeLock;
        }
    }

    private class CycleDetectingReentrantWriteLock extends ReentrantReadWriteLock.WriteLock {

        @Weak
        final CycleDetectingReentrantReadWriteLock readWriteLock;
        final /* synthetic */ CycleDetectingLockFactory this$0;

        CycleDetectingReentrantWriteLock(CycleDetectingLockFactory r1, CycleDetectingReentrantReadWriteLock r2) {
            this.this$0 = r1;
            super(r2);
            this.readWriteLock = r2;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lock() {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            super.lock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            super.lockInterruptibly();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock() {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            boolean r0 = super.tryLock();     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return r0;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public boolean tryLock(long r3, TimeUnit r5) throws InterruptedException {
            CycleDetectingLockFactory.c(this.this$0, this.readWriteLock);
            boolean r4 = super.tryLock(r3, r5);     // Catch: Throwable -> L6
            CycleDetectingLockFactory.d(this.readWriteLock);
            return r4;
        L6:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }

        @Override // java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock, java.util.concurrent.locks.Lock
        public void unlock() {
            super.unlock();     // Catch: Throwable -> L5
            CycleDetectingLockFactory.d(this.readWriteLock);
            return;
        L5:
            th = move-exception;
            CycleDetectingLockFactory.d(this.readWriteLock);
            throw th;
        }
    }

    private static class ExampleStackTrace extends IllegalStateException {
        static final StackTraceElement[] EMPTY_STACK_TRACE = null;
        static final ImmutableSet<String> EXCLUDED_CLASS_NAMES = null;

        static {
            EMPTY_STACK_TRACE = new StackTraceElement[0];
            EXCLUDED_CLASS_NAMES = ImmutableSet.of(CycleDetectingLockFactory.class.getName(), ExampleStackTrace.class.getName(), c.class.getName());
        }

        ExampleStackTrace(c r4, c r5) {
            String r6 = r4.d();
            String r7 = r5.d();
            StringBuilder r1 = new StringBuilder((String.valueOf(r6).length() + 4) + String.valueOf(r7).length());
            r1.append(r6);
            r1.append(" -> ");
            r1.append(r7);
            super(r1.toString());
            StackTraceElement[] r8 = getStackTrace();
            int r9 = r8.length;
            int r0 = 0;
        L3:
            if (r0 >= r9) goto L16;
            if (e.class.getName().equals(r8[r0].getClassName()) == true) goto L6;
            if (EXCLUDED_CLASS_NAMES.contains(r8[r0].getClassName()) == false) goto L9;
            r0 = r0 + 1;
            goto L3
        L9:
            setStackTrace((StackTraceElement[]) Arrays.copyOfRange(r8, r0, r9));
            return;
        L6:
            setStackTrace(EMPTY_STACK_TRACE);
            return;
        }
    }

    @Beta
    public static abstract enum Policies extends Enum<Policies> implements d {
        private static final /* synthetic */ Policies[] $VALUES = null;
        public static final Policies DISABLED = null;
        public static final Policies THROW = null;
        public static final Policies WARN = null;

        private static /* synthetic */ Policies[] $values() {
            return new Policies[]{THROW, WARN, DISABLED};
        }

        static {
            final String r1 = "THROW";
            final int r2 = 0;
            THROW = new AnonymousClass1(r1, r2);
            final String r3 = "WARN";
            final int r4 = 1;
            WARN = new AnonymousClass2(r3, r4);
            final String r5 = "DISABLED";
            final int r6 = 2;
            DISABLED = new AnonymousClass3(r5, r6);
            $VALUES = $values();
        }

        private Policies(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ Policies(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static Policies valueOf(String r1) {
            return (Policies) Enum.valueOf(Policies.class, r1);
        }

        public static Policies[] values() {
            return (Policies[]) $VALUES.clone();
        }

        @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.d
        public abstract /* synthetic */ void handlePotentialDeadlock(PotentialDeadlockException r1);
    }

    @Beta
    public static final class PotentialDeadlockException extends ExampleStackTrace {
        private final ExampleStackTrace conflictingStackTrace;

        private PotentialDeadlockException(c r1, c r2, ExampleStackTrace r3) {
            super(r1, r2);
            this.conflictingStackTrace = r3;
            initCause(r3);
        }

        /* synthetic */ PotentialDeadlockException(c r1, c r2, ExampleStackTrace r3, a r4) {
            this(r1, r2, r3);
        }

        public ExampleStackTrace getConflictingStackTrace() {
            return this.conflictingStackTrace;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String r1 = super.getMessage();
            Objects.requireNonNull(r1);
            StringBuilder r0 = new StringBuilder(r1);
            Throwable r2 = this.conflictingStackTrace;
        L3:
            if (r2 == null) goto L6;
            r0.append(", ");
            r0.append(r2.getMessage());
            r2 = r2.getCause();
            goto L3
        L6:
            return r0.toString();
        }
    }

    class a extends ThreadLocal<ArrayList<c>> {
        a() {
        }

        protected ArrayList<c> a() {
            return Lists.l(3);
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ ArrayList<c> initialValue() {
            return a();
        }
    }

    private interface b {
        c getLockGraphNode();

        boolean isAcquiredByCurrentThread();
    }

    private static class c {
        final Map<c, ExampleStackTrace> a;
        final Map<c, PotentialDeadlockException> b;
        final String c;

        @CheckForNull
        private ExampleStackTrace c(c r6, Set<c> r7) {
            if (r7.add(this) == true) goto L5;
            return null;
        L5:
            ExampleStackTrace r0 = this.a.get(r6);
            if (r0 == null) goto L8;
            return r0;
        L8:
            Iterator<Map.Entry<c, ExampleStackTrace>> r1 = this.a.entrySet().iterator();
        L10:
            if (r1.hasNext() == false) goto L15;
            Map.Entry<c, ExampleStackTrace> r2 = r1.next();
            c r3 = r2.getKey();
            ExampleStackTrace r4 = r3.c(r6, r7);
            if (r4 == null) goto L10;
            ExampleStackTrace r8 = new ExampleStackTrace(r3, this);
            r8.setStackTrace(r2.getValue().getStackTrace());
            r8.initCause(r4);
            return r8;
        L15:
            return null;
        }

        void a(d r4, c r5) {
            if (this == r5) goto L4;
            boolean r0 = true;
        L5:
            com.google.common.base.o.z(r0, "Attempted to acquire multiple locks with the same rank %s", r5.d());
            if (this.a.containsKey(r5) == false) goto L8;
            return;
        L8:
            PotentialDeadlockException r1 = this.b.get(r5);
            a r2 = null;
            if (r1 == null) goto L12;
            r4.handlePotentialDeadlock(new PotentialDeadlockException(r5, this, r1.getConflictingStackTrace(), r2));
            return;
        L12:
            ExampleStackTrace r3 = r5.c(this, Sets.e());
            if (r3 != null) goto L15;
            this.a.put(r5, new ExampleStackTrace(r5, this));
            return;
        L15:
            PotentialDeadlockException r6 = new PotentialDeadlockException(r5, this, r3, r2);
            this.b.put(r5, r6);
            r4.handlePotentialDeadlock(r6);
            return;
        L4:
            r0 = false;
            goto L5
        }

        void b(d r2, List<c> r3) {
            Iterator<c> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            a(r2, r4.next());
            goto L4
        }

        String d() {
            return this.c;
        }
    }

    @Beta
    public interface d {
        void handlePotentialDeadlock(PotentialDeadlockException r1);
    }

    @Beta
    public static final class e<E extends Enum<E>> extends CycleDetectingLockFactory {
    }

    static {
        b = new MapMaker().l().i();
        c = Logger.getLogger(CycleDetectingLockFactory.class.getName());
        d = new a();
    }

    private void a(b r3) {
        if (r3.isAcquiredByCurrentThread() == true) goto L6;
        ArrayList<c> r0 = d.get();
        c r4 = r3.getLockGraphNode();
        r4.b(this.a, r0);
        r0.add(r4);
        return;
    }

    static /* synthetic */ Logger b() {
        return c;
    }

    static /* synthetic */ void c(CycleDetectingLockFactory r0, b r1) {
        r0.a(r1);
    }

    static /* synthetic */ void d(b r0) {
        e(r0);
    }

    private static void e(b r3) {
        if (r3.isAcquiredByCurrentThread() == true) goto L10;
        ArrayList<c> r0 = d.get();
        c r4 = r3.getLockGraphNode();
        int r1 = r0.size() - 1;
    L5:
        if (r1 < 0) goto L14;
        if (r0.get(r1) == r4) goto L8;
        r1 = r1 - 1;
        goto L5
    L8:
        r0.remove(r1);
        return;
    L14:
        return;
    }
}
