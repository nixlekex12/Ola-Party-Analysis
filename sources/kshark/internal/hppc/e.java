package kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    private long[] a;
    private int b;
    private int c;
    private int d;
    private boolean e;
    private final double f;

    public e(int r3) {
        this.a = new long[0];
        this.f = 0.75d;
        e(r3);
    }

    public /* synthetic */ e(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 4;
    L5:
        this(r1);
    }

    private final void b(int r9) {
        long[] r0 = this.a;
        this.a = new long[r9 + 1];     // Catch: OutOfMemoryError -> L6
        this.d = a.a.a(r9, this.f);
        this.c = r9 - 1;
        return;
    L6:
        e = move-exception;
        this.a = r0;
        d0 r3 = d0.a;
        String r10 = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(j()), Integer.valueOf(r9)}, 2));
        Intrinsics.checkNotNullExpressionValue(r10, "format(locale, format, *args)");
        throw new RuntimeException(r10, e);
    }

    private final void c(int r7, long r8) {
        long[] r0 = this.a;
        b(a.a.d(this.c + 1, j(), this.f));
        r0[r7] = r8;
        g(r0);
    }

    private final int f(long r2) {
        return a.a.c(r2);
    }

    private final void g(long[] r12) {
        long[] r0 = this.a;
        int r1 = this.c;
        int r2 = r12.length - 1;
    L3:
        r2 = r2 - 1;
        if (r2 < 0) goto L12;
        long r3 = r12[r2];
        if (r3 == 0) goto L3;
        int r7 = f(r3);
    L8:
        int r8 = r7 & r1;
        if (r0[r8] == 0) goto L11;
        r7 = r8 + 1;
        goto L8
    L11:
        r0[r8] = r3;
        goto L3
    }

    private final void i(int r11) {
        long[] r0 = this.a;
        int r1 = this.c;
    L3:
        int r3 = 0;
    L4:
        r3 = r3 + 1;
        int r4 = (r11 + r3) & r1;
        long r5 = r0[r4];
        if (r5 == 0) goto L6;
        if (((r4 - f(r5)) & r1) < r3) goto L4;
        r0[r11] = r5;
        r11 = r4;
        goto L3
    L6:
        r0[r11] = 0;
        this.b--;
    }

    public final boolean a(long r10) {
        if (r10 != 0) goto L6;
        boolean r11 = !this.e;
        this.e = true;
        return r11;
    L6:
        long[] r3 = this.a;
        int r4 = this.c;
        int r5 = f(r10) & r4;
        long r6 = r3[r5];
    L8:
        if (r6 == 0) goto L15;
        if (r6 == r10) goto L11;
        r5 = (r5 + 1) & r4;
        r6 = r3[r5];
        goto L8
    L11:
        return false;
    L15:
        if (this.b != this.d) goto L17;
        c(r5, r10);
    L18:
        this.b++;
        return true;
    L17:
        r3[r5] = r10;
        goto L18
    }

    public final boolean d(long r10) {
        if (r10 == 0) goto L5;
        long[] r2 = this.a;
        int r3 = this.c;
        int r4 = f(r10) & r3;
        long r5 = r2[r4];
    L8:
        if (r5 == 0) goto L13;
        if (r5 == r10) goto L11;
        r4 = (r4 + 1) & r3;
        r5 = r2[r4];
        goto L8
    L11:
        return true;
    L13:
        return false;
    L5:
        return this.e;
    }

    public final void e(int r5) {
        if (r5 <= this.d) goto L8;
        long[] r0 = this.a;
        b(a.a.b(r5, this.f));
        if (j() == 0) goto L9;
        g(r0);
        return;
    L9:
        return;
    }

    public final boolean h(long r10) {
        if (r10 != 0) goto L5;
        boolean r11 = this.e;
        this.e = false;
        return r11;
    L5:
        long[] r3 = this.a;
        int r4 = this.c;
        int r5 = f(r10) & r4;
        long r6 = r3[r5];
    L7:
        if (r6 == 0) goto L16;
        if (r6 == r10) goto L10;
        r5 = (r5 + 1) & r4;
        r6 = r3[r5];
        goto L7
    L10:
        i(r5);
        return true;
    L16:
        return false;
    }

    public final int j() {
        return this.b + (this.e ? 1 : 0);
    }
}
