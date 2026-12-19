package com.yy.game.gamemodule.pkgame.tools;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.srv.gamemall.GamePropType;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @NotNull
    private final String a;
    private final int b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final GamePropType g;
    private final long h;
    private final int i;

    @NotNull
    private final List<String> j;
    private long k;

    @NotNull
    private String l;

    public g(@NotNull String r10, int r11, long r12, @NotNull String r14, @NotNull String r15, long r16, @NotNull GamePropType r18, long r19, int r21, @NotNull List<String> r22, long r23, @NotNull String r25) {
        Intrinsics.checkNotNullParameter(r10, "id");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r15, "anim");
        Intrinsics.checkNotNullParameter(r18, "type");
        Intrinsics.checkNotNullParameter(r22, "gids");
        Intrinsics.checkNotNullParameter(r25, "avatarSpoofAnim");
        this.a = r10;
        this.b = r11;
        this.c = r12;
        this.d = r14;
        this.e = r15;
        this.f = r16;
        this.g = r18;
        this.h = r19;
        this.i = r21;
        this.j = r22;
        this.k = r23;
        this.l = r25;
    }

    public /* synthetic */ g(String r22, int r23, long r24, String r26, String r27, long r28, GamePropType r30, long r31, int r33, List r34, long r35, String r37, int r38, DefaultConstructorMarker r39) {
        if ((r38 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        long r14 = 0;
    L7:
        if ((r38 & Segment.SHARE_MINIMUM) == 0) goto L9;
        long r18 = 0;
    L11:
        if ((r38 & 2048) == 0) goto L13;
        String r20 = "";
    L14:
        this(r22, r23, r24, r26, r27, r28, r30, r14, r33, r34, r18, r20);
        return;
    L13:
        r20 = r37;
        goto L14
    L9:
        r18 = r35;
        goto L11
    L5:
        r14 = r31;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.l;
    }

    public final long c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final long e() {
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
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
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
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r9.l) == true) goto L44;
        return false;
    L44:
        return true;
    }

    @NotNull
    public final List<String> f() {
        return this.j;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    @NotNull
    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + this.i) * 31) + this.j.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.k)) * 31) + this.l.hashCode();
    }

    public final long i() {
        return this.k;
    }

    public final int j() {
        return this.i;
    }

    @NotNull
    public final GamePropType k() {
        return this.g;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void m(long r1) {
        this.k = r1;
    }

    @NotNull
    public String toString() {
        return "ToolItem(id=" + this.a + ", commodityType=" + this.b + ", commodityId=" + this.c + ", icon=" + this.d + ", anim=" + this.e + ", price=" + this.f + ", type=" + this.g + ", coolDownDuration=" + this.h + ", spanSize=" + this.i + ", gids=" + this.j + ", lastUseAt=" + this.k + ", avatarSpoofAnim=" + this.l + ')';
    }
}
