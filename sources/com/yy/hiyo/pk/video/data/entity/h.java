package com.yy.hiyo.pk.video.data.entity;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements a {
    private long a;

    @Nullable
    private String b;

    @NotNull
    private final List<String> c;

    @Nullable
    private List<PkUserData> d;
    private boolean f;

    @Nullable
    private Boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    public h(long r2, @Nullable String r4, @NotNull List<String> r5, @Nullable List<PkUserData> r6, boolean r7, @Nullable Boolean r8, boolean r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r5, "punishTexts");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    public /* synthetic */ h(long r15, String r17, List r18, List r19, boolean r20, Boolean r21, boolean r22, boolean r23, boolean r24, int r25, DefaultConstructorMarker r26) {
        if ((r25 & 16) == 0) goto L5;
        boolean r9 = false;
    L7:
        if ((r25 & 32) == 0) goto L9;
        Boolean r10 = Boolean.FALSE;
    L11:
        if ((r25 & 64) == 0) goto L13;
        boolean r11 = false;
    L15:
        if ((r25 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        boolean r12 = false;
    L19:
        if ((r25 & 256) == 0) goto L21;
        boolean r13 = false;
    L22:
        this(r15, r17, r18, r19, r9, r10, r11, r12, r13);
        return;
    L21:
        r13 = r24;
        goto L22
    L17:
        r12 = r23;
        goto L19
    L13:
        r11 = r22;
        goto L15
    L9:
        r10 = r21;
        goto L11
    L5:
        r9 = r20;
        goto L7
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean c() {
        return this.i;
    }

    @NotNull
    public final List<String> d() {
        return this.c;
    }

    public final boolean e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.f == r9.f) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.g, r9.g) == true) goto L27;
        return false;
    L27:
        if (this.h == r9.h) goto L30;
        return false;
    L30:
        if (this.i == r9.i) goto L33;
        return false;
    L33:
        if (this.j == r9.j) goto L35;
        return false;
    L35:
        return true;
    }

    @Nullable
    public final List<PkUserData> f() {
        return this.d;
    }

    public final boolean g() {
        return this.j;
    }

    public final boolean h() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [int] */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((r0 + r3) * 31) + this.c.hashCode()) * 31;
        List<PkUserData> r5 = this.d;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.f;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L13;
        r10 = 1;
    L13:
        int r11 = (r7 + r10) * 31;
        Boolean r12 = this.g;
        if (r12 == null) goto L17;
        r2 = r12.hashCode();
    L17:
        int r13 = (r11 + r2) * 31;
        boolean r14 = this.h;
        ?? r15 = r14;
        if (r14 == false) goto L20;
        r15 = 1;
    L20:
        int r16 = (r13 + r15) * 31;
        boolean r17 = this.i;
        ?? r18 = r17;
        if (r17 == false) goto L23;
        r18 = 1;
    L23:
        int r19 = (r16 + r18) * 31;
        boolean r20 = this.j;
        if (r20 == true) goto L28;
        r9 = r20;
    L28:
        return r19 + r9;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @Nullable
    public final Boolean i() {
        return this.g;
    }

    public final void j(boolean r1) {
        this.j = r1;
    }

    public final void k(@Nullable String r1) {
        this.b = r1;
    }

    public final void l(long r1) {
        this.a = r1;
    }

    public final void m(boolean r1) {
        this.i = r1;
    }

    public final void n(boolean r1) {
        this.f = r1;
    }

    public final void o(@Nullable Boolean r1) {
        this.g = r1;
    }

    public final void p(@Nullable List<PkUserData> r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "PkPreviewConfig(duration=" + this.a + ", currentPunishText=" + this.b + ", punishTexts=" + this.c + ", users=" + this.d + ", isLoadMore=" + this.f + ", isReInvite=" + this.g + ", showMatchInvite=" + this.h + ", enableMatchInvite=" + this.i + ", isCarousel=" + this.j + ')';
    }
}
