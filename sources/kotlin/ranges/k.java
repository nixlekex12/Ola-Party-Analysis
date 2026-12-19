package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends i implements f<Long> {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final k g = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = new k(1, 0);
    }

    public k(long r8, long r10) {
        super(r8, r10, 1);
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable a() {
        return h();
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable b() {
        return i();
    }

    public boolean equals(@Nullable Object r6) {
        if ((r6 instanceof k) == true) goto L5;
    L13:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        k r7 = (k) r6;
        if (d() != r7.d()) goto L13;
        if (e() != r7.e()) goto L13;
    L12:
        return true;
    L7:
        if (((k) r6).isEmpty() == true) goto L12;
        goto L8
    }

    public boolean g(long r4) {
        if (d() <= r4) goto L5;
    L7:
        return false;
    L5:
        if (r4 > e()) goto L7;
        return true;
    }

    @NotNull
    public Long h() {
        return Long.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (int) ((((long) 31) * (d() ^ (d() >>> 32))) + (e() ^ (e() >>> 32)));
    }

    @NotNull
    public Long i() {
        return Long.valueOf(d());
    }

    public boolean isEmpty() {
        if (d() <= e()) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}
