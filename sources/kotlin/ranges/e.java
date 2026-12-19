package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class e implements f {
    private final float a;
    private final float b;

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable a() {
        return c();
    }

    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ Comparable b() {
        return d();
    }

    @NotNull
    public Float c() {
        return Float.valueOf(this.b);
    }

    @NotNull
    public Float d() {
        return Float.valueOf(this.a);
    }

    public boolean e() {
        if (this.a <= this.b) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof e) == true) goto L5;
    L19:
        return false;
    L5:
        if (e() == true) goto L7;
    L8:
        e r6 = (e) r5;
        if (this.a != r6.a) goto L11;
        boolean r0 = true;
    L12:
        if (r0 == false) goto L19;
        if (this.b != r6.b) goto L16;
        boolean r7 = true;
    L17:
        if (r7 == false) goto L19;
        return true;
    L16:
        r7 = false;
        goto L17
    L11:
        r0 = false;
        goto L12
    L7:
        if (((e) r5).e() == false) goto L8;
        return true;
    }

    public int hashCode() {
        if (e() == false) goto L6;
        return -1;
    L6:
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    @NotNull
    public String toString() {
        return this.a + ".." + this.b;
    }
}
