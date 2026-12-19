package kotlin.ranges;

import java.util.Iterator;
import kotlin.collections.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g implements Iterable<Integer>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final a d = null;
    private final int a;
    private final int b;
    private final int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final g a(int r2, int r3, int r4) {
            return new g(r2, r3, r4);
        }
    }

    static {
        d = new a(null);
    }

    public g(int r2, int r3, int r4) {
        if (r4 == 0) goto L11;
        if (r4 == Integer.MIN_VALUE) goto L9;
        this.a = r2;
        this.b = kotlin.internal.c.c(r2, r3, r4);
        this.c = r4;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof g) == true) goto L5;
    L15:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        g r4 = (g) r3;
        if (this.a != r4.a) goto L15;
        if (this.b != r4.b) goto L15;
        if (this.c != r4.c) goto L15;
    L14:
        return true;
    L7:
        if (((g) r3).isEmpty() == true) goto L14;
        goto L8
    }

    public final int f() {
        return this.c;
    }

    @NotNull
    public g0 g() {
        return new h(this.a, this.b, this.c);
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        if (this.c <= 0) goto L8;
        if (this.a > this.b) goto L12;
    L10:
        return false;
    L12:
        return true;
    L8:
        if (this.a >= this.b) goto L10;
        return true;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Integer> iterator() {
        return g();
    }

    @NotNull
    public String toString() {
        if (this.c <= 0) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(this.a);
        r0.append("..");
        r0.append(this.b);
        r0.append(" step ");
        int r1 = this.c;
    L6:
        r0.append(r1);
        return r0.toString();
    L5:
        r0 = new StringBuilder();
        r0.append(this.a);
        r0.append(" downTo ");
        r0.append(this.b);
        r0.append(" step ");
        r1 = -this.c;
        goto L6
    }
}
