package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b0 implements h0 {

    @NotNull
    private char[] a;
    private int b;

    public b0() {
        this.a = h.a.b();
    }

    private final void d(int r6, int r7, String r8) {
        int r0 = r8.length();
    L4:
        if (r6 >= r0) goto L17;
        int r9 = f(r7, 2);
        char r2 = r8.charAt(r6);
        if (r2 >= o0.a().length) goto L14;
        byte r3 = o0.a()[r2];
        if (r3 != 0) goto L10;
        int r4 = r9 + 1;
        this.a[r9] = r2;
    L15:
        r7 = r4;
    L16:
        r6 = r6 + 1;
        goto L4
    L10:
        if (r3 != 1) goto L12;
        String r1 = o0.b()[r2];
        Intrinsics.e(r1);
        int r10 = f(r9, r1.length());
        r1.getChars(0, r1.length(), this.a, r10);
        r7 = r10 + r1.length();
    L13:
        this.b = r7;
        goto L16
    L12:
        char[] r5 = this.a;
        r5[r9] = '\\';
        r5[r9 + 1] = (char) r3;
        r7 = r9 + 2;
        goto L13
    L14:
        r4 = r9 + 1;
        this.a[r9] = r2;
        goto L15
    L17:
        int r11 = f(r7, 1);
        this.a[r11] = '\"';
        this.b = r11 + 1;
    }

    private final void e(int r2) {
        f(this.b, r2);
    }

    private final int f(int r3, int r4) {
        int r5 = r4 + r3;
        char[] r0 = this.a;
        if (r0.length > r5) goto L5;
        char[] r6 = Arrays.copyOf(r0, kotlin.ranges.l.c(r5, r3 * 2));
        Intrinsics.checkNotNullExpressionValue(r6, "copyOf(this, newSize)");
        this.a = r6;
    L5:
        return r3;
    }

    @Override // kotlinx.serialization.json.internal.h0
    public void a(char r4) {
        e(1);
        char[] r0 = this.a;
        int r1 = this.b;
        this.b = r1 + 1;
        r0[r1] = r4;
    }

    @Override // kotlinx.serialization.json.internal.h0
    public void b(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "text");
        e(r8.length() + 2);
        char[] r0 = this.a;
        int r1 = this.b;
        int r2 = r1 + 1;
        r0[r1] = '\"';
        int r3 = r8.length();
        r8.getChars(0, r3, r0, r2);
        int r4 = r3 + r2;
        int r5 = r2;
    L3:
        if (r5 >= r4) goto L11;
        char r6 = r0[r5];
        if (r6 >= o0.a().length) goto L10;
        if (o0.a()[r6] == 0) goto L10;
        d(r5 - r2, r5, r8);
        return;
    L10:
        r5 = r5 + 1;
        goto L3
    L11:
        r0[r4] = '\"';
        this.b = r4 + 1;
    }

    @Override // kotlinx.serialization.json.internal.h0
    public void c(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "text");
        int r0 = r6.length();
        if (r0 != 0) goto L5;
        return;
    L5:
        e(r0);
        r6.getChars(0, r6.length(), this.a, this.b);
        this.b += r0;
    }

    public void g() {
        h.a.a(this.a);
    }

    @NotNull
    public String toString() {
        return new String(this.a, 0, this.b);
    }

    @Override // kotlinx.serialization.json.internal.h0
    public void writeLong(long r1) {
        c(String.valueOf(r1));
    }
}
