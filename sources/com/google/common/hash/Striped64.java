package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class Striped64 extends Number {
    static final int NCPU = 0;
    private static final Unsafe UNSAFE = null;
    private static final long baseOffset = 0;
    private static final long busyOffset = 0;
    static final Random rng = null;
    static final ThreadLocal<int[]> threadHashCode = null;
    volatile transient long base;
    volatile transient int busy;

    @CheckForNull
    volatile transient b[] cells;

    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        public Unsafe a() throws Exception {
            Field[] r1 = Unsafe.class.getDeclaredFields();
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L10;
            Field r4 = r1[r3];
            r4.setAccessible(true);
            Object r5 = r4.get(null);
            if (Unsafe.class.isInstance(r5) == true) goto L7;
            r3 = r3 + 1;
            goto L3
        L7:
            return (Unsafe) Unsafe.class.cast(r5);
        L10:
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // java.security.PrivilegedExceptionAction
        public /* bridge */ /* synthetic */ Unsafe run() throws Exception {
            return a();
        }
    }

    static final class b {
        private static final Unsafe b = null;
        private static final long c = 0;
        volatile long a;

        static {
            Unsafe r0 = Striped64.access$000();     // Catch: Exception -> L4
            b = r0;     // Catch: Exception -> L4
            c = r0.objectFieldOffset(b.class.getDeclaredField("a"));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            throw new Error(e);
        }

        b(long r1) {
            this.a = r1;
        }

        final boolean a(long r9, long r11) {
            return b.compareAndSwapLong(this, c, r9, r11);
        }
    }

    static {
        threadHashCode = new ThreadLocal();
        rng = new Random();
        NCPU = Runtime.getRuntime().availableProcessors();
        Unsafe r0 = getUnsafe();     // Catch: Exception -> L5
        UNSAFE = r0;     // Catch: Exception -> L5
        baseOffset = r0.objectFieldOffset(Striped64.class.getDeclaredField("base"));     // Catch: Exception -> L5
        busyOffset = r0.objectFieldOffset(Striped64.class.getDeclaredField("busy"));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new Error(e);
    }

    Striped64() {
    }

    static /* synthetic */ Unsafe access$000() {
        return getUnsafe();
    }

    private static Unsafe getUnsafe() {
        return Unsafe.getUnsafe();
    L4:
        return (Unsafe) AccessController.doPrivileged(new a());
    L6:
        e = move-exception;
        throw new RuntimeException("Could not initialize intrinsics", e.getCause());
    }

    final boolean casBase(long r9, long r11) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, r9, r11);
    }

    final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    abstract long fn(long r1, long r3);

    final void internalReset(long r5) {
        b[] r0 = this.cells;
        this.base = r5;
        if (r0 == null) goto L10;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L14;
        b r3 = r0[r2];
        if (r3 == null) goto L9;
        r3.a = r5;
    L9:
        r2 = r2 + 1;
        goto L5
    L14:
        return;
    }

    final void retryUpdate(long r17, @CheckForNull int[] r19, boolean r20) {
        if (r19 != null) goto L8;
        int[] r6 = new int[1];
        threadHashCode.set(r6);
        int r5 = rng.nextInt();
        if (r5 != 0) goto L7;
        r5 = 1;
    L7:
        r6[0] = r5;
    L9:
        int r7 = r5;
        boolean r8 = false;
        boolean r9 = r20;
    L10:
        b[] r10 = this.cells;
        if (r10 == null) goto L66;
        int r11 = r10.length;
        if (r11 <= 0) goto L66;
        b r12 = r10[(r11 - 1) & r7];
        if (r12 == null) goto L17;
        if (r9 == false) goto L39;
        long r13 = r12.a;
        if (r12.a(r13, fn(r13, r17)) == true) goto L119;
        if (r11 >= NCPU) goto L37;
        if (this.cells != r10) goto L37;
        if (r8 == false) goto L49;
        if (this.busy != 0) goto L64;
        if (casBusy() == false) goto L64;
        if (this.cells != r10) goto L60;
        b[] r14 = new b[r11 << 1];     // Catch: Throwable -> L61
        int r15 = 0;
    L57:
        if (r15 >= r11) goto L59;
        r14[r15] = r10[r15];     // Catch: Throwable -> L61
        r15 = r15 + 1;     // Catch: Throwable -> L61
        goto L57
    L59:
        this.cells = r14;     // Catch: Throwable -> L61
    L60:
        this.busy = 0;
        r8 = false;
    L61:
        th = move-exception;
        this.busy = 0;
        throw th;
    L64:
        int r16 = r7 ^ (r7 << 13);
        int r18 = r16 ^ (r16 >>> 17);
        r7 = r18 ^ (r18 << 5);
        r6[0] = r7;
        goto L10
    L49:
        r8 = true;
    L37:
        r8 = false;
        goto L64
    L119:
        return;
    L39:
        r9 = true;
        goto L64
    L17:
        if (this.busy != 0) goto L37;
        b r21 = new b(r17);
        if (this.busy != 0) goto L37;
        if (casBusy() == false) goto L37;
        b[] r110 = this.cells;     // Catch: Throwable -> L34
        if (r110 == null) goto L30;
        int r111 = r110.length;     // Catch: Throwable -> L34
        if (r111 <= 0) goto L30;
        int r112 = (r111 - 1) & r7;     // Catch: Throwable -> L34
        if (r110[r112] != null) goto L30;
        r110[r112] = r21;     // Catch: Throwable -> L34
        boolean r22 = true;
    L31:
        this.busy = 0;
        if (r22 == false) goto L10;
        return;
    L30:
        r22 = false;
    L34:
        th = move-exception;
        this.busy = 0;
        throw th;
    L66:
        if (this.busy != 0) goto L82;
        if (this.cells != r10) goto L82;
        if (casBusy() == false) goto L82;
    L79:
        th = move-exception;
        this.busy = 0;
        throw th;
    L72:
        if (this.cells != r10) goto L75;
        b[] r23 = new b[2];     // Catch: Throwable -> L79
        r23[r7 & 1] = new b(r17);     // Catch: Throwable -> L79
        this.cells = r23;     // Catch: Throwable -> L79
        boolean r24 = true;
    L76:
        this.busy = 0;
        if (r24 == false) goto L10;
        return;
    L75:
        r24 = false;
    L82:
        long r25 = this.base;
        if (casBase(r25, fn(r25, r17)) == false) goto L10;
        return;
    L8:
        r5 = r19[0];
        r6 = r19;
        goto L9
    }
}
