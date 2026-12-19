package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class r<E> {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater f = null;

    @NotNull
    private static final AtomicLongFieldUpdater g = null;

    @JvmField
    @NotNull
    public static final d0 h = null;

    @Volatile
    @Nullable
    private volatile Object _next;

    @Volatile
    private volatile long _state;
    private final int a;
    private final boolean b;
    private final int c;

    @NotNull
    private final AtomicReferenceArray d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(long r4) {
            if ((r4 & 2305843009213693952L) == 0) goto L5;
            return 2;
        L5:
            return 1;
        }

        public final long b(long r3, int r5) {
            return d(r3, 1073741823) | (((long) r5) << 0);
        }

        public final long c(long r3, int r5) {
            return d(r3, 1152921503533105152L) | (((long) r5) << 30);
        }

        public final long d(long r1, long r3) {
            return r1 & (~r3);
        }
    }

    public static final class b {

        @JvmField
        public final int a;

        public b(int r1) {
            this.a = r1;
        }
    }

    static {
        e = new a(null);
        f = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_next");
        g = AtomicLongFieldUpdater.newUpdater(r.class, "_state");
        h = new d0("REMOVE_FROZEN");
    }

    public r(int r5, boolean r6) {
        this.a = r5;
        this.b = r6;
        int r7 = r5 - 1;
        this.c = r7;
        this.d = new AtomicReferenceArray(r5);
        boolean r0 = false;
        if (r7 > 1073741823) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L16;
        if ((r5 & r7) != 0) goto L11;
        r0 = true;
    L11:
        if (r0 == false) goto L14;
        return;
    L14:
        throw new IllegalStateException("Check failed.".toString());
    L16:
        throw new IllegalStateException("Check failed.".toString());
    L5:
        r2 = false;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final r<E> b(long r7) {
        r<E> r0 = new r(this.a * 2, this.b);
        int r2 = (int) ((1073741823 & r7) >> 0);
        int r1 = (int) ((1152921503533105152L & r7) >> 30);
    L3:
        int r3 = this.c;
        if ((r2 & r3) == (r1 & r3)) goto L9;
        Object r4 = this.d.get(r3 & r2);
        if (r4 != null) goto L8;
        r4 = new b(r2);
    L8:
        r0.d.set(r0.c & r2, r4);
        r2 = r2 + 1;
        goto L3
    L9:
        g.set(r0, e.d(r7, 1152921504606846976L));
        return r0;
    }

    private final r<E> c(long r5) {
        AtomicReferenceFieldUpdater r0 = f;
    L3:
        r<E> r1 = (r) r0.get(this);
        if (r1 != null) goto L5;
        androidx.concurrent.futures.a.a(f, this, null, b(r5));
        goto L3
    L5:
        return r1;
    }

    private final r<E> e(int r3, E r4) {
        Object r0 = this.d.get(this.c & r3);
        if ((r0 instanceof b) == true) goto L5;
        return null;
    L5:
        if (((b) r0).a != r3) goto L10;
        this.d.set(r3 & this.c, r4);
        return this;
    L10:
        return null;
    }

    private final long h() {
        AtomicLongFieldUpdater r6 = g;
    L3:
        long r2 = r6.get(this);
        if ((r2 & 1152921504606846976L) != 0) goto L5;
        long r7 = r2 | 1152921504606846976L;
        if (r6.compareAndSet(this, r2, r7) == false) goto L3;
        return r7;
    L5:
        return r2;
    }

    private final r<E> k(int r9, int r10) {
        AtomicLongFieldUpdater r11 = g;
    L3:
        long r2 = r11.get(this);
        int r6 = (int) ((1073741823 & r2) >> 0);
        if ((1152921504606846976L & r2) != 0) goto L6;
        if (g.compareAndSet(this, r2, e.b(r2, r10)) == false) goto L3;
        this.d.set(this.c & r6, null);
        return null;
    L6:
        return i();
    }

    public final int a(@NotNull E r14) {
        AtomicLongFieldUpdater r0 = g;
    L3:
        long r3 = r0.get(this);
        if ((3458764513820540928L & r3) != 0) goto L6;
        int r2 = (int) ((1073741823 & r3) >> 0);
        int r10 = (int) ((1152921503533105152L & r3) >> 30);
        int r11 = this.c;
        if (((r10 + 2) & r11) == (r2 & r11)) goto L9;
        if (this.b == true) goto L19;
        if (this.d.get(r10 & r11) == null) goto L19;
        int r1 = this.a;
        if (r1 < 1024) goto L18;
        if (((r10 - r2) & 1073741823) <= (r1 >> 1)) goto L3;
    L18:
        return 1;
    L19:
        AtomicLongFieldUpdater r4 = g;
        a r5 = e;
        if (r4.compareAndSet(this, r3, r5.c(r3, (r10 + 1) & 1073741823)) == false) goto L3;
        this.d.set(r10 & r11, r14);
        r<E> r6 = this;
    L23:
        if ((g.get(r6) & 1152921504606846976L) == 0) goto L26;
        r6 = r6.i().e(r10, r14);
        if (r6 != null) goto L23;
    L26:
        return 0;
    L9:
        return 1;
    L6:
        return e.a(r3);
    }

    public final boolean d() {
        AtomicLongFieldUpdater r6 = g;
    L3:
        long r2 = r6.get(this);
        if ((r2 & 2305843009213693952L) != 0) goto L5;
        if ((1152921504606846976L & r2) != 0) goto L8;
        if (r6.compareAndSet(this, r2, r2 | 2305843009213693952L) == false) goto L3;
        return true;
    L8:
        return false;
    L5:
        return true;
    }

    public final int f() {
        long r0 = g.get(this);
        int r3 = (int) ((1073741823 & r0) >> 0);
        return 1073741823 & (((int) ((r0 & 1152921503533105152L) >> 30)) - r3);
    }

    public final boolean g() {
        long r0 = g.get(this);
        if (((int) ((1073741823 & r0) >> 0)) != ((int) ((r0 & 1152921503533105152L) >> 30))) goto L6;
        return true;
    L6:
        return false;
    }

    @NotNull
    public final r<E> i() {
        return c(h());
    }

    @Nullable
    public final Object j() {
        AtomicLongFieldUpdater r0 = g;
    L3:
        long r3 = r0.get(this);
        if ((1152921504606846976L & r3) != 0) goto L6;
        int r7 = (int) ((1073741823 & r3) >> 0);
        int r2 = (int) ((1152921503533105152L & r3) >> 30);
        int r1 = this.c;
        if ((r2 & r1) == (r7 & r1)) goto L9;
        Object r9 = this.d.get(r1 & r7);
        if (r9 == null) goto L13;
        if ((r9 instanceof b) == true) goto L17;
        int r10 = (r7 + 1) & 1073741823;
        if (g.compareAndSet(this, r3, e.b(r3, r10)) == true) goto L20;
        if (this.b == false) goto L3;
        r<E> r4 = this;
    L25:
        r4 = r4.k(r7, r10);
        if (r4 != null) goto L25;
        return r9;
    L20:
        this.d.set(this.c & r7, null);
        return r9;
    L17:
        return null;
    L13:
        if (this.b == false) goto L3;
        return null;
    L9:
        return null;
    L6:
        return h;
    }
}
