package kotlin;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public final class h implements Comparable<h> {

    @NotNull
    public static final a f = null;

    @JvmField
    @NotNull
    public static final h g = null;
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
        g = i.a();
    }

    public h(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = b(r1, r2, r3);
    }

    private final int b(int r4, int r5, int r6) {
        boolean r1 = false;
        if (new IntRange(0, 255).i(r4) == true) goto L5;
    L9:
        if (r1 == false) goto L13;
        return ((r4 << 16) + (r5 << 8)) + r6;
    L13:
        throw new IllegalArgumentException(("Version components are out of range: " + r4 + '.' + r5 + '.' + r6).toString());
    L5:
        if (new IntRange(0, 255).i(r5) == false) goto L9;
        if (new IntRange(0, 255).i(r6) == false) goto L9;
        r1 = true;
        goto L9
    }

    public int a(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return this.d - r2.d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(h r1) {
        return a(r1);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof h) == false) goto L8;
        h r5 = (h) r4;
    L10:
        if (r5 != null) goto L13;
        return false;
    L13:
        if (this.d == r5.d) goto L17;
        return false;
    L17:
        return true;
    L8:
        r5 = null;
        goto L10
    }

    public int hashCode() {
        return this.d;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.a);
        r0.append('.');
        r0.append(this.b);
        r0.append('.');
        r0.append(this.c);
        return r0.toString();
    }
}
