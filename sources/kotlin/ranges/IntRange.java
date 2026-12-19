package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class IntRange extends g implements f<Integer> {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final IntRange g = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final IntRange a() {
            return IntRange.h();
        }
    }

    static {
        f = new a(null);
        g = new IntRange(1, 0);
    }

    public IntRange(int r2, int r3) {
        super(r2, r3, 1);
    }

    public static final /* synthetic */ IntRange h() {
        return g;
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable a() {
        return j();
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable b() {
        return k();
    }

    @Override // kotlin.ranges.g
    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof IntRange) == true) goto L5;
    L13:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        IntRange r4 = (IntRange) r3;
        if (d() != r4.d()) goto L13;
        if (e() != r4.e()) goto L13;
    L12:
        return true;
    L7:
        if (((IntRange) r3).isEmpty() == true) goto L12;
        goto L8
    }

    @Override // kotlin.ranges.g
    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (d() * 31) + e();
    }

    public boolean i(int r2) {
        if (d() <= r2) goto L5;
    L7:
        return false;
    L5:
        if (r2 > e()) goto L7;
        return true;
    }

    @Override // kotlin.ranges.g
    public boolean isEmpty() {
        if (d() <= e()) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public Integer j() {
        return Integer.valueOf(e());
    }

    @NotNull
    public Integer k() {
        return Integer.valueOf(d());
    }

    @Override // kotlin.ranges.g
    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}
