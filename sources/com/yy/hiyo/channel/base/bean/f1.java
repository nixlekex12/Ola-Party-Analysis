package com.yy.hiyo.channel.base.bean;

import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.room.srv.teamupmatch.ConveneInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 {

    @NotNull
    private final ChannelInfo a;

    @NotNull
    private final ChannelPluginData b;
    private final long c;

    @NotNull
    private final List<Long> d;
    private final boolean e;

    @Nullable
    private final ConveneInfo f;
    private final int g;

    @NotNull
    private final String h;

    @Nullable
    private final ShareStatus i;
    private final int j;

    public f1(@NotNull ChannelInfo r2, @NotNull ChannelPluginData r3, long r4, @NotNull List<Long> r6, boolean r7, @Nullable ConveneInfo r8, int r9, @NotNull String r10, @Nullable ShareStatus r11, int r12) {
        Intrinsics.checkNotNullParameter(r2, "channelInfo");
        Intrinsics.checkNotNullParameter(r3, "pluginInfo");
        Intrinsics.checkNotNullParameter(r6, "uidList");
        Intrinsics.checkNotNullParameter(r10, "tagIcon");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
    }

    public /* synthetic */ f1(ChannelInfo r16, ChannelPluginData r17, long r18, List r20, boolean r21, ConveneInfo r22, int r23, String r24, ShareStatus r25, int r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 16) == 0) goto L5;
        boolean r9 = false;
    L7:
        if ((r27 & 32) == 0) goto L9;
        ConveneInfo r10 = null;
    L11:
        if ((r27 & 64) == 0) goto L13;
        int r11 = 0;
    L15:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        String r12 = "";
    L19:
        if ((r27 & 256) == 0) goto L21;
        ShareStatus r13 = null;
    L23:
        if ((r27 & 512) == 0) goto L25;
        int r14 = 0;
    L26:
        this(r16, r17, r18, r20, r9, r10, r11, r12, r13, r14);
        return;
    L25:
        r14 = r26;
        goto L26
    L21:
        r13 = r25;
        goto L23
    L17:
        r12 = r24;
        goto L19
    L13:
        r11 = r23;
        goto L15
    L9:
        r10 = r22;
        goto L11
    L5:
        r9 = r21;
        goto L7
    }

    @NotNull
    public final ChannelInfo a() {
        return this.a;
    }

    @Nullable
    public final ConveneInfo b() {
        return this.f;
    }

    public final int c() {
        return this.g;
    }

    public final long d() {
        return this.c;
    }

    @NotNull
    public final ChannelPluginData e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f1) == true) goto L8;
        return false;
    L8:
        f1 r9 = (f1) r8;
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
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L38;
        return false;
    L38:
        return true;
    }

    public final int f() {
        return this.j;
    }

    @Nullable
    public final ShareStatus g() {
        return this.i;
    }

    @NotNull
    public final String h() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public int hashCode() {
        int r0 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode()) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        ConveneInfo r4 = this.f;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (((((r3 + r6) * 31) + this.g) * 31) + this.h.hashCode()) * 31;
        ShareStatus r8 = this.i;
        if (r8 == null) goto L14;
        r5 = r8.hashCode();
    L14:
        return ((r7 + r5) * 31) + this.j;
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    @NotNull
    public final List<Long> i() {
        return this.d;
    }

    public final boolean j() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "PartyRoomBean(channelInfo=" + this.a + ", pluginInfo=" + this.b + ", onlineCount=" + this.c + ", uidList=" + this.d + ", isFront=" + this.e + ", gangupInfo=" + this.f + ", gangupStatus=" + this.g + ", tagIcon=" + this.h + ", shareStatus=" + this.i + ", role=" + this.j + ')';
    }
}
