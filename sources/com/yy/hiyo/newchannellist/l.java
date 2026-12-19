package com.yy.hiyo.newchannellist;

import biz.CInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.api.rrec.V5RecReason;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {
    private int a;
    private int b;
    private long c;

    @NotNull
    private String d;
    private long e;
    private int f;

    @NotNull
    private String g;

    @NotNull
    private String h;
    private long i;
    private boolean j;
    private boolean k;
    private boolean l;
    private long m;
    private int n;

    @NotNull
    private String o;
    private int p;
    private int q;
    private long r;

    @NotNull
    private String s;

    @NotNull
    private String t;
    private int u;
    private long v;

    @Nullable
    private Object w;

    public l() {
        this.b = -1;
        this.c = -1;
        this.d = "";
        this.e = -1;
        this.f = -1;
        this.g = "";
        this.h = "";
        this.i = -1;
        this.m = -1;
        this.n = -1;
        this.o = "";
        this.p = -1;
        this.q = -1;
        this.s = "";
        this.t = "";
        this.v = -1;
    }

    public final boolean A() {
        return this.l;
    }

    public final void B(@NotNull RoomTabItem r9, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        String r0 = r9.id;
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        this.o = r0;
        this.a = r9.getEvent_tracking_idValue();
        this.e = CommonExtensionsKt.p(r9.player_num);
        this.f = CommonExtensionsKt.o(r9.free_seat_num);
        if (r10 != null) goto L8;
        r10 = "";
    L8:
        this.h = r10;
        String r11 = r9.owner_country;
        if (r11 != null) goto L11;
        r11 = "";
    L11:
        this.g = r11;
        V5RecReason r12 = r9.rec_reason;
        Integer r2 = null;
        if (r12 == null) goto L14;
        Long r13 = r12.id;
    L15:
        if (r13 != null) goto L17;
        long r3 = -1;
    L18:
        this.c = r3;
        d0 r14 = d0.a;
        Integer r4 = r9.plugin_type;
        int r5 = 0;
        if (r4 != null) goto L21;
        int r6 = 0;
    L22:
        String r7 = r9.gameid;
        if (r7 != null) goto L25;
        r7 = "";
    L25:
        this.d = r14.a(r6, r7);
        Boolean r15 = r9.sharing_gangup_screen;
        if (r15 != null) goto L28;
        boolean r16 = false;
    L29:
        this.j = r16;
        Boolean r17 = r9.mic_connected;
        if (r17 != null) goto L32;
        boolean r18 = false;
    L33:
        this.k = r18;
        Boolean r19 = r9.video;
        if (r19 != null) goto L36;
        boolean r110 = false;
    L37:
        this.l = r110;
        Long r111 = r9.recom_tag_id;
        long r8 = 0;
        if (r111 != null) goto L40;
        long r20 = 0;
    L41:
        this.v = r20;
        Long r112 = r9.content_tag_id;
        if (r112 != null) goto L44;
        long r21 = 0;
    L45:
        this.m = r21;
        Integer r113 = r9.cat_id;
        if (r113 != null) goto L48;
        int r114 = 0;
    L49:
        this.n = r114;
        CInfo r115 = r9.cinfo;
        if (r115 == null) goto L52;
        r2 = r115.carousel_type;
    L52:
        if (r2 != null) goto L54;
        int r116 = -1;
    L55:
        this.p = r116;
        Integer r117 = r9.new_label;
        if (r117 != null) goto L58;
        int r118 = 0;
    L59:
        this.q = r118;
        Long r119 = r9.owner;
        if (r119 == null) goto L63;
        r8 = r119.longValue();
    L63:
        this.r = r8;
        String r120 = r9.url;
        if (r120 != null) goto L66;
        r120 = "";
    L66:
        this.t = r120;
        String r121 = r9.nick_name;
        if (r121 == null) goto L70;
        r1 = r121;
    L70:
        this.s = r1;
        Integer r22 = r9.plugin_type;
        if (r22 == null) goto L74;
        r5 = r22.intValue();
    L74:
        this.u = r5;
        return;
    L58:
        r118 = r117.intValue();
        goto L59
    L54:
        r116 = r2.intValue();
        goto L55
    L48:
        r114 = r113.intValue();
        goto L49
    L44:
        r21 = r112.longValue();
        goto L45
    L40:
        r20 = r111.longValue();
        goto L41
    L36:
        r110 = r19.booleanValue();
        goto L37
    L32:
        r18 = r17.booleanValue();
        goto L33
    L28:
        r16 = r15.booleanValue();
        goto L29
    L21:
        r6 = r4.intValue();
        goto L22
    L17:
        r3 = r13.longValue();
        goto L18
    L14:
        r13 = null;
        goto L15
    }

    public final void C(int r1) {
        this.b = r1;
    }

    public final void D(@Nullable Object r1) {
        this.w = r1;
    }

    public final void E(long r1) {
        this.i = r1;
    }

    public final void F(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final int e() {
        return this.p;
    }

    public final int f() {
        return this.n;
    }

    @NotNull
    public final String g() {
        return this.o;
    }

    public final long h() {
        return this.m;
    }

    public final int i() {
        return this.b;
    }

    public final int j() {
        return this.f;
    }

    public final int k() {
        return this.a;
    }

    @NotNull
    public final String l() {
        return this.d;
    }

    public final int m() {
        return this.q;
    }

    public final boolean n() {
        return this.k;
    }

    @NotNull
    public final String o() {
        return this.g;
    }

    @Nullable
    public final Object p() {
        return this.w;
    }

    public final long q() {
        return this.e;
    }

    public final long r() {
        return this.r;
    }

    @NotNull
    public final String s() {
        return this.s;
    }

    @NotNull
    public final String t() {
        return this.t;
    }

    public final int u() {
        return this.u;
    }

    public final long v() {
        return this.c;
    }

    public final long w() {
        return this.v;
    }

    public final boolean x() {
        return this.j;
    }

    public final long y() {
        return this.i;
    }

    @NotNull
    public final String z() {
        return this.h;
    }
}
