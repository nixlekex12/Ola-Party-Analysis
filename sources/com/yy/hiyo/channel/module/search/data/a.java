package com.yy.hiyo.channel.module.search.data;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final int e;
    private boolean f;

    @Nullable
    private Long g;

    @Nullable
    private Integer h;

    @NotNull
    private String i;
    private long j;
    private int k;
    private int l;
    private int m;

    @Nullable
    private GroupChatClassificationData n;

    public a(@NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, int r12, boolean r13, @Nullable Long r14, @Nullable Integer r15, @NotNull String r16, long r17, int r19, int r20, int r21, @Nullable GroupChatClassificationData r22) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r9, "vcid");
        Intrinsics.checkNotNullParameter(r10, "avatarUrl");
        Intrinsics.checkNotNullParameter(r11, "name");
        Intrinsics.checkNotNullParameter(r16, "channelAvatar");
        this.a = r8;
        this.b = r9;
        this.c = r10;
        this.d = r11;
        this.e = r12;
        this.f = r13;
        this.g = r14;
        this.h = r15;
        this.i = r16;
        this.j = r17;
        this.k = r19;
        this.l = r20;
        this.m = r21;
        this.n = r22;
    }

    public /* synthetic */ a(String r20, String r21, String r22, String r23, int r24, boolean r25, Long r26, Integer r27, String r28, long r29, int r31, int r32, int r33, GroupChatClassificationData r34, int r35, DefaultConstructorMarker r36) {
        if ((r35 & 64) == 0) goto L5;
        Long r10 = null;
    L7:
        if ((r35 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        Integer r11 = null;
    L11:
        if ((r35 & 256) == 0) goto L13;
        String r12 = "";
    L15:
        if ((r35 & 2048) == 0) goto L17;
        int r16 = 0;
    L19:
        if ((r35 & 4096) == 0) goto L21;
        int r17 = 0;
    L23:
        if ((r35 & Segment.SIZE) == 0) goto L25;
        GroupChatClassificationData r18 = null;
    L26:
        this(r20, r21, r22, r23, r24, r25, r10, r11, r12, r29, r31, r16, r17, r18);
        return;
    L25:
        r18 = r34;
        goto L26
    L21:
        r17 = r33;
        goto L23
    L17:
        r16 = r32;
        goto L19
    L13:
        r12 = r28;
        goto L15
    L9:
        r11 = r27;
        goto L11
    L5:
        r10 = r26;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.i;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.k;
    }

    @Nullable
    public final GroupChatClassificationData d() {
        return this.n;
    }

    public final int e() {
        return this.m;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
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
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r9.n) == true) goto L50;
        return false;
    L50:
        return true;
    }

    public final boolean f() {
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    public final void h(@Nullable GroupChatClassificationData r1) {
        this.n = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    public int hashCode() {
        int r0 = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31;
        boolean r1 = this.f;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        Long r4 = this.g;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        Integer r8 = this.h;
        if (r8 != null) goto L12;
        int r9 = 0;
    L13:
        int r10 = (((((((((((r7 + r9) * 31) + this.i.hashCode()) * 31) + b.a(this.j)) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31;
        GroupChatClassificationData r11 = this.n;
        if (r11 == null) goto L18;
        r5 = r11.hashCode();
    L18:
        return r10 + r5;
    L12:
        r9 = r8.hashCode();
        goto L13
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final void i(boolean r1) {
        this.f = r1;
    }

    @NotNull
    public String toString() {
        return "ChannelSearchResult(channelId=" + this.a + ", vcid=" + this.b + ", avatarUrl=" + this.c + ", name=" + this.d + ", onlineCounts=" + this.e + ", hasJoined=" + this.f + ", distance=" + this.g + ", moduleCatId=" + this.h + ", channelAvatar=" + this.i + ", topOnlineCounts=" + this.j + ", channelVersion=" + this.k + ", cmemberTotal=" + this.l + ", cmemberJoined=" + this.m + ", classificationData=" + this.n + ')';
    }
}
