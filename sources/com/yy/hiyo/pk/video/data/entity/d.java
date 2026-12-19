package com.yy.hiyo.pk.video.data.entity;

import biz.UserInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.pksys.StageLv;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements a {

    @Nullable
    private final UserInfo a;

    @Nullable
    private final StageLv b;
    private final long c;

    @Nullable
    private final StageLv d;

    @NotNull
    private final List<l> f;
    private final int g;
    private final boolean h;
    private final long i;
    private final long j;
    private final long k;
    private final long l;

    public d() {
        this(null, null, 0, null, null, 0, false, 0, 0, 0, 0, 2047, null);
    }

    public d(@Nullable UserInfo r5, @Nullable StageLv r6, long r7, @Nullable StageLv r9, @NotNull List<l> r10, int r11, boolean r12, long r13, long r15, long r17, long r19) {
        Intrinsics.checkNotNullParameter(r10, "nextRewards");
        this.a = r5;
        this.b = r6;
        this.c = r7;
        this.d = r9;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r15;
        this.k = r17;
        this.l = r19;
    }

    public /* synthetic */ d(UserInfo r18, StageLv r19, long r20, StageLv r22, List r23, int r24, boolean r25, long r26, long r28, long r30, long r32, int r34, DefaultConstructorMarker r35) {
        StageLv r2 = null;
        if ((r34 & 1) == 0) goto L5;
        UserInfo r1 = null;
    L7:
        if ((r34 & 2) == 0) goto L9;
        StageLv r3 = null;
    L10:
        long r5 = 0;
        if ((r34 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r34 & 8) != 0) goto L19;
        r2 = r22;
    L19:
        if ((r34 & 16) == 0) goto L21;
        List r4 = new ArrayList();
    L22:
        boolean r10 = false;
        if ((r34 & 32) == 0) goto L25;
        int r9 = 0;
    L27:
        if ((r34 & 64) != 0) goto L31;
        r10 = r25;
    L31:
        if ((r34 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        long r11 = 0;
    L35:
        if ((r34 & 256) == 0) goto L37;
        long r13 = 0;
    L39:
        if ((r34 & 512) == 0) goto L41;
        long r15 = 0;
    L43:
        if ((r34 & Segment.SHARE_MINIMUM) != 0) goto L46;
        r5 = r32;
    L46:
        this(r1, r3, r7, r2, r4, r9, r10, r11, r13, r15, r5);
        return;
    L41:
        r15 = r30;
        goto L43
    L37:
        r13 = r28;
        goto L39
    L33:
        r11 = r26;
        goto L35
    L25:
        r9 = r24;
        goto L27
    L21:
        r4 = r23;
        goto L22
    L13:
        r7 = r20;
        goto L15
    L9:
        r3 = r19;
        goto L10
    L5:
        r1 = r18;
        goto L7
    }

    @Nullable
    public final UserInfo a() {
        return this.a;
    }

    @Nullable
    public final StageLv b() {
        return this.b;
    }

    public final int c() {
        return this.g;
    }

    @NotNull
    public final List<l> d() {
        return this.f;
    }

    @Nullable
    public final StageLv e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f, r9.f) == true) goto L24;
        return false;
    L24:
        if (this.g == r9.g) goto L27;
        return false;
    L27:
        if (this.h == r9.h) goto L30;
        return false;
    L30:
        if (this.i == r9.i) goto L33;
        return false;
    L33:
        if (this.j == r9.j) goto L36;
        return false;
    L36:
        if (this.k == r9.k) goto L39;
        return false;
    L39:
        if (this.l == r9.l) goto L41;
        return false;
    L41:
        return true;
    }

    public final long f() {
        return this.c;
    }

    public final long g() {
        return this.j;
    }

    public final long h() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public int hashCode() {
        UserInfo r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        StageLv r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (((r3 + r5) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        StageLv r7 = this.d;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        int r8 = (((((r6 + r1) * 31) + this.f.hashCode()) * 31) + this.g) * 31;
        boolean r9 = this.h;
        ?? r10 = r9;
        if (r9 == false) goto L18;
        r10 = 1;
    L18:
        return ((((((((r8 + r10) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.k)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.l);
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final long i() {
        return this.i;
    }

    public final long j() {
        return this.k;
    }

    public final boolean k() {
        return this.h;
    }

    @NotNull
    public String toString() {
        return "PkLevelInfo(anchor=" + this.a + ", curStageLv=" + this.b + ", rank=" + this.c + ", nextStageLv=" + this.d + ", nextRewards=" + this.f + ", lvStarSize=" + this.g + ", isLevelTop=" + this.h + ", seasonNum=" + this.i + ", remainEndTime=" + this.j + ", seasonStartTime=" + this.k + ", seasonEndTime=" + this.l + ')';
    }
}
