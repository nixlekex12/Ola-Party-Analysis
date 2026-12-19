package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.MatchInviteSwitch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements d {
    private long a;
    private final boolean b;
    private final long c;
    private final long d;

    @NotNull
    private final List<l> e;
    private final int f;
    private final int g;
    private final int h;

    @Nullable
    private MatchInviteSwitch i;

    @Nullable
    private final i j;

    public g(long r2, boolean r4, long r5, long r7, @NotNull List<l> r9, int r10, int r11, int r12, @Nullable MatchInviteSwitch r13, @Nullable i r14) {
        Intrinsics.checkNotNullParameter(r9, "punishs");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r7;
        this.e = r9;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r14;
    }

    public /* synthetic */ g(long r18, boolean r20, long r21, long r23, List r25, int r26, int r27, int r28, MatchInviteSwitch r29, i r30, int r31, DefaultConstructorMarker r32) {
        if ((r31 & 2) == 0) goto L5;
        boolean r6 = false;
    L7:
        if ((r31 & 4) == 0) goto L9;
        long r7 = 0;
    L11:
        if ((r31 & 8) == 0) goto L13;
        long r9 = 0;
    L15:
        if ((r31 & 32) == 0) goto L17;
        int r12 = 0;
    L19:
        if ((r31 & 64) == 0) goto L21;
        int r13 = 0;
    L23:
        if ((r31 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        int r14 = 0;
    L27:
        if ((r31 & 256) == 0) goto L29;
        MatchInviteSwitch r15 = null;
    L31:
        if ((r31 & 512) == 0) goto L33;
        i r16 = null;
    L34:
        this(r18, r6, r7, r9, r25, r12, r13, r14, r15, r16);
        return;
    L33:
        r16 = r30;
        goto L34
    L29:
        r15 = r29;
        goto L31
    L25:
        r14 = r28;
        goto L27
    L21:
        r13 = r27;
        goto L23
    L17:
        r12 = r26;
        goto L19
    L13:
        r9 = r23;
        goto L15
    L9:
        r7 = r21;
        goto L11
    L5:
        r6 = r20;
        goto L7
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.d;
    }

    public final int c() {
        return this.f;
    }

    @Nullable
    public final MatchInviteSwitch d() {
        return this.i;
    }

    public final int e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    @Nullable
    public final i f() {
        return this.j;
    }

    @NotNull
    public final List<l> g() {
        return this.e;
    }

    public final boolean h() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (((((((((((((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
        MatchInviteSwitch r4 = this.i;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        i r8 = this.j;
        if (r8 == null) goto L14;
        r5 = r8.hashCode();
    L14:
        return r7 + r5;
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final long i() {
        return this.c;
    }

    public final int j() {
        return this.g;
    }

    public final void k(long r1) {
        this.a = r1;
    }

    public final void l(@Nullable MatchInviteSwitch r1) {
        this.i = r1;
    }

    @NotNull
    public String toString() {
        return "PkInviteConfig(duration=" + this.a + ", showRandomMatch=" + this.b + ", start=" + this.c + ", end=" + this.d + ", punishs=" + this.e + ", inviteTime=" + this.f + ", surrenderSeconds=" + this.g + ", matchTime=" + this.h + ", matchConfig=" + this.i + ", ownerIncomeInfo=" + this.j + ')';
    }
}
