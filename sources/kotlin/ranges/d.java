package kotlin.ranges;

import com.inmobi.media.cg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class d implements f {
    private final double a;
    private final double b;

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable a() {
        return c();
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable b() {
        return d();
    }

    @NotNull
    public Double c() {
        return Double.valueOf(this.b);
    }

    @NotNull
    public Double d() {
        return Double.valueOf(this.a);
    }

    public boolean e() {
        if (this.a <= this.b) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(@Nullable Object r8) {
        if ((r8 instanceof d) == true) goto L5;
    L19:
        return false;
    L5:
        if (e() == true) goto L7;
    L8:
        d r9 = (d) r8;
        if (this.a != r9.a) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L19;
        if (this.b != r9.b) goto L16;
        boolean r10 = true;
    L17:
        if (r10 == false) goto L19;
        return true;
    L16:
        r10 = false;
        goto L17
    L11:
        r0 = false;
        goto L12
    L7:
        if (((d) r8).e() == false) goto L8;
        return true;
    }

    public int hashCode() {
        if (e() == false) goto L6;
        return -1;
    L6:
        return (cg.a(this.a) * 31) + cg.a(this.b);
    }

    @NotNull
    public String toString() {
        return this.a + ".." + this.b;
    }
}
