package com.yy.hiyo.voice.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;

    @NotNull
    private String i;
    private float j;

    public g() {
        this(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 1023, null);
    }

    public g(@NotNull String r2, @NotNull String r3, @NotNull String r4, float r5, float r6, float r7, float r8, float r9, @NotNull String r10, float r11) {
        Intrinsics.checkNotNullParameter(r2, "stickerDirPath");
        Intrinsics.checkNotNullParameter(r3, "arGiftDirPath");
        Intrinsics.checkNotNullParameter(r4, "lookupTablePath");
        Intrinsics.checkNotNullParameter(r10, "beauty5EffectPath");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    public /* synthetic */ g(String r13, String r14, String r15, float r16, float r17, float r18, float r19, float r20, String r21, float r22, int r23, DefaultConstructorMarker r24) {
        String r2 = "invalid";
        if ((r23 & 1) == 0) goto L5;
        String r1 = "invalid";
    L7:
        if ((r23 & 2) == 0) goto L9;
        String r3 = "invalid";
    L11:
        if ((r23 & 4) == 0) goto L13;
        String r4 = "invalid";
    L14:
        float r6 = -1.0f;
        if ((r23 & 8) == 0) goto L17;
        float r5 = -1.0f;
    L19:
        if ((r23 & 16) == 0) goto L21;
        float r7 = -1.0f;
    L23:
        if ((r23 & 32) == 0) goto L25;
        float r8 = -1.0f;
    L27:
        if ((r23 & 64) == 0) goto L29;
        float r9 = -1.0f;
    L31:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        float r10 = -1.0f;
    L35:
        if ((r23 & 256) != 0) goto L39;
        r2 = r21;
    L39:
        if ((r23 & 512) != 0) goto L42;
        r6 = r22;
    L42:
        this(r1, r3, r4, r5, r7, r8, r9, r10, r2, r6);
        return;
    L33:
        r10 = r20;
        goto L35
    L29:
        r9 = r19;
        goto L31
    L25:
        r8 = r18;
        goto L27
    L21:
        r7 = r17;
        goto L23
    L17:
        r5 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L14
    L9:
        r3 = r14;
        goto L11
    L5:
        r1 = r13;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.i;
    }

    public final float b() {
        return this.d;
    }

    public final float c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Float.compare(this.d, r6.d) == 0) goto L21;
        return false;
    L21:
        if (Float.compare(this.e, r6.e) == 0) goto L24;
        return false;
    L24:
        if (Float.compare(this.f, r6.f) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(this.g, r6.g) == 0) goto L30;
        return false;
    L30:
        if (Float.compare(this.h, r6.h) == 0) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (Float.compare(this.j, r6.j) == 0) goto L38;
        return false;
    L38:
        return true;
    }

    public final float f() {
        return this.e;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void h(float r1) {
        this.d = r1;
    }

    public int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f)) * 31) + Float.floatToIntBits(this.g)) * 31) + Float.floatToIntBits(this.h)) * 31) + this.i.hashCode()) * 31) + Float.floatToIntBits(this.j);
    }

    public final void i(float r1) {
        this.g = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void k(float r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "VideoEffect(stickerDirPath=" + this.a + ", arGiftDirPath=" + this.b + ", lookupTablePath=" + this.c + ", beautyParam=" + this.d + ", thinFaceParam=" + this.e + ", bigEyeParam=" + this.f + ", filterLookup=" + this.g + ", beautyOutFilterLookupParam=" + this.h + ", beauty5EffectPath=" + this.i + ", whitenessParam=" + this.j + ')';
    }
}
