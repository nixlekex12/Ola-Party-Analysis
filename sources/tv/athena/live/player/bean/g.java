package tv.athena.live.player.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class g {

    @Nullable
    private String a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private float o;
    private int p;

    public g(@Nullable String r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, float r17, int r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
        this.l = r14;
        this.m = r15;
        this.n = r16;
        this.o = r17;
        this.p = r18;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L82:
        return true;
    L5:
        if ((r5 instanceof g) == false) goto L81;
        g r6 = (g) r5;
        if (Intrinsics.c(this.a, r6.a) == false) goto L81;
        if (this.b != r6.b) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L81;
        if (this.c != r6.c) goto L16;
        boolean r2 = true;
    L17:
        if (r2 == false) goto L81;
        if (this.d != r6.d) goto L21;
        boolean r3 = true;
    L22:
        if (r3 == false) goto L81;
        if (this.e != r6.e) goto L26;
        boolean r4 = true;
    L27:
        if (r4 == false) goto L81;
        if (this.f != r6.f) goto L31;
        boolean r7 = true;
    L32:
        if (r7 == false) goto L81;
        if (this.g != r6.g) goto L36;
        boolean r8 = true;
    L37:
        if (r8 == false) goto L81;
        if (this.h != r6.h) goto L41;
        boolean r9 = true;
    L42:
        if (r9 == false) goto L81;
        if (this.i != r6.i) goto L46;
        boolean r10 = true;
    L47:
        if (r10 == false) goto L81;
        if (this.j != r6.j) goto L51;
        boolean r11 = true;
    L52:
        if (r11 == false) goto L81;
        if (this.k != r6.k) goto L56;
        boolean r12 = true;
    L57:
        if (r12 == false) goto L81;
        if (this.l != r6.l) goto L61;
        boolean r13 = true;
    L62:
        if (r13 == false) goto L81;
        if (this.m != r6.m) goto L66;
        boolean r14 = true;
    L67:
        if (r14 == false) goto L81;
        if (this.n != r6.n) goto L71;
        boolean r15 = true;
    L72:
        if (r15 == false) goto L81;
        if (Float.compare(this.o, r6.o) != 0) goto L81;
        if (this.p != r6.p) goto L78;
        boolean r16 = true;
    L79:
        if (r16 == false) goto L81;
    L78:
        r16 = false;
        goto L79
    L71:
        r15 = false;
        goto L72
    L66:
        r14 = false;
        goto L67
    L61:
        r13 = false;
        goto L62
    L56:
        r12 = false;
        goto L57
    L51:
        r11 = false;
        goto L52
    L46:
        r10 = false;
        goto L47
    L41:
        r9 = false;
        goto L42
    L36:
        r8 = false;
        goto L37
    L31:
        r7 = false;
        goto L32
    L26:
        r4 = false;
        goto L27
    L21:
        r3 = false;
        goto L22
    L16:
        r2 = false;
        goto L17
    L11:
        r1 = false;
    L81:
        return false;
    }

    public int hashCode() {
        String r0 = this.a;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (((((((((((((((((((((((((((((r1 * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31) + Float.floatToIntBits(this.o)) * 31) + this.p;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "ProxyBlitzMixVideoInfo(uid=" + this.a + ", width=" + this.b + ", height=" + this.c + ", cropX=" + this.d + ", cropY=" + this.e + ", cropW=" + this.f + ", cropH=" + this.g + ", layoutX=" + this.h + ", layoutY=" + this.i + ", layoutW=" + this.j + ", layoutH=" + this.k + ", canvasW=" + this.l + ", canvasH=" + this.m + ", zOrder=" + this.n + ", alpha=" + this.o + ", frameContentType=" + this.p + ")";
    }
}
