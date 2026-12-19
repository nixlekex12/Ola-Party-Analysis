package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    private final byte[] a;
    private final int b;
    private final boolean c;
    private final int d;
    private int e;

    public b(@NotNull byte[] r2, int r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "array");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r4 - 1;
    }

    public final byte a() {
        int r0 = this.e;
        this.e = r0 + 1;
        boolean r1 = false;
        if (r0 >= 0) goto L5;
    L7:
        if (r1 == false) goto L11;
        return this.a[this.b + r0];
    L11:
        throw new IllegalArgumentException(("Index " + r0 + " should be between 0 and " + this.d).toString());
    L5:
        if (r0 > this.d) goto L7;
        r1 = true;
        goto L7
    }

    public final long b() {
        if (this.c == false) goto L6;
        return d();
    L6:
        return c();
    }

    public final int c() {
        int r0 = this.e;
        this.e = r0 + 4;
        if (r0 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        StringBuilder r2 = new StringBuilder();
        r2.append("Index ");
        r2.append(r0);
        r2.append(" should be between 0 and ");
        r2.append(this.d - 3);
        throw new IllegalArgumentException(r2.toString().toString());
    L10:
        return c.a(this.a, this.b + r0);
    L5:
        if (r0 > (this.d - 3)) goto L7;
        r1 = true;
        goto L8
    }

    public final long d() {
        int r0 = this.e;
        this.e = r0 + 8;
        if (r0 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
        StringBuilder r2 = new StringBuilder();
        r2.append("Index ");
        r2.append(r0);
        r2.append(" should be between 0 and ");
        r2.append(this.d - 7);
        throw new IllegalArgumentException(r2.toString().toString());
    L10:
        return c.b(this.a, this.b + r0);
    L5:
        if (r0 > (this.d - 7)) goto L7;
        r1 = true;
        goto L8
    }

    public final long e(int r11) {
        int r0 = this.e;
        this.e = r0 + r11;
        if (r0 >= 0) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L16;
        int r3 = this.b + r0;
        byte[] r1 = this.a;
        long r4 = 0;
        int r12 = (r11 - 1) * 8;
    L11:
        if (r12 < 8) goto L14;
        r4 = r4 | ((255 & ((long) r1[r3])) << r12);
        r12 = r12 - 8;
        r3 = r3 + 1;
        goto L11
    L14:
        return (((long) r1[r3]) & 255) | r4;
    L16:
        throw new IllegalArgumentException(("Index " + r0 + " should be between 0 and " + (this.d - (r11 - 1))).toString());
    L5:
        if (r0 > (this.d - (r11 - 1))) goto L7;
        r2 = true;
        goto L8
    }
}
