package tv.athena.live.player.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class e {
    private int a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    @Nullable
    private String i;

    public e(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10) {
        Intrinsics.g(r3, "euid");
        Intrinsics.g(r4, "cln");
        Intrinsics.g(r5, "appinfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @Nullable
    public final String b() {
        return this.h;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L29:
        return true;
    L5:
        if ((r5 instanceof e) == false) goto L28;
        e r6 = (e) r5;
        if (this.a != r6.a) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L28;
        if (Intrinsics.c(this.b, r6.b) == false) goto L28;
        if (Intrinsics.c(this.c, r6.c) == false) goto L28;
        if (Intrinsics.c(this.d, r6.d) == false) goto L28;
        if (Intrinsics.c(this.e, r6.e) == false) goto L28;
        if (Intrinsics.c(this.f, r6.f) == false) goto L28;
        if (Intrinsics.c(this.g, r6.g) == false) goto L28;
        if (Intrinsics.c(this.h, r6.h) == false) goto L28;
        if (Intrinsics.c(this.i, r6.i) == false) goto L28;
    L9:
        r1 = false;
    L28:
        return false;
    }

    @Nullable
    public final String f() {
        return this.g;
    }

    @Nullable
    public final String g() {
        return this.i;
    }

    @Nullable
    public final String h() {
        return this.e;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.d;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        String r11 = this.e;
        if (r11 == null) goto L17;
        int r12 = r11.hashCode();
    L18:
        int r13 = (r10 + r12) * 31;
        String r14 = this.f;
        if (r14 == null) goto L21;
        int r15 = r14.hashCode();
    L22:
        int r16 = (r13 + r15) * 31;
        String r17 = this.g;
        if (r17 == null) goto L25;
        int r18 = r17.hashCode();
    L26:
        int r19 = (r16 + r18) * 31;
        String r20 = this.h;
        if (r20 == null) goto L29;
        int r21 = r20.hashCode();
    L30:
        int r22 = (r19 + r21) * 31;
        String r23 = this.i;
        if (r23 == null) goto L34;
        r2 = r23.hashCode();
    L34:
        return r22 + r2;
    L29:
        r21 = 0;
        goto L30
    L25:
        r18 = 0;
        goto L26
    L21:
        r15 = 0;
        goto L22
    L17:
        r12 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public final int i() {
        return this.a;
    }

    public final void j(int r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "PlayerStatisticsInfo(scene=" + this.a + ", euid=" + this.b + ", cln=" + this.c + ", appinfo=" + this.d + ", hdid=" + this.e + ", fd1=" + this.f + ", fd2=" + this.g + ", cdnPlaySuffix=" + this.h + ", firstAccessExtend=" + this.i + ")";
    }
}
