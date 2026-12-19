package com.yy.hiyo.channel.module.recommend.v2.main;

import android.text.TextUtils;
import biz.ChannelCarouselType;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.v2.common.l0;
import com.yy.hiyo.channel.module.recommend.v2.common.o0;
import com.yy.hiyo.channel.module.recommend.v2.common.p0;
import com.yy.hiyo.channel.module.recommend.v2.common.q0;
import com.yy.hiyo.channel.module.recommend.v2.common.r0;
import com.yy.hiyo.channel.module.recommend.v2.common.s0;
import com.yy.hiyo.channel.module.recommend.v2.common.u0;
import com.yy.hiyo.channel.module.recommend.v2.data.DataFetcher;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.CarouselCoverStyle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 {

    @NotNull
    public static final d0 a = null;

    @NotNull
    private static String b;

    static {
        a = new d0();
        b = "0";
    }

    private d0() {
    }

    private final j1 a(com.yy.appbase.recommend.bean.c r5, com.yy.appbase.recommend.bean.p r6, com.yy.hiyo.channel.module.recommend.base.bean.n r7, com.yy.hiyo.channel.module.recommend.base.bean.a0 r8) {
        j1 r0 = new j1();
        b0 r1 = b0.a;
        r0.L(r1.d(r7));
        r0.S(r1.f(r5.getLabel()));
        r0.M(r1.e(r7));
        r0.E(r5.getContentTagId());
        r0.b0(r5.getVideo());
        r0.K(r5.isVideoPkConnected());
        if (r7 == null) goto L6;
        r0.V(String.valueOf(r7.c()));
    L6:
        if (r8 == null) goto L8;
        r0.Q(String.valueOf(r8.b() + 1));
        r0.T(String.valueOf(r8.c() + 1));
        r0.D(String.valueOf(r8.a() + 1));
    L8:
        if (r6 == null) goto L14;
        r0.Y(String.valueOf(r6.q()));
        r0.X(String.valueOf(r6.d()));
        r0.H(String.valueOf(r6.p()));
        r0.U(String.valueOf(r6.k()));
        if (TextUtils.isEmpty(r5.getOwnerCountry()) == true) goto L12;
        String r9 = r5.getOwnerCountry();
    L13:
        r0.N(r9);
        goto L14
    L12:
        r9 = r6.e();
    L14:
        String r10 = r5.getToken();
        if (r10 != null) goto L17;
    L20:
        boolean r11 = true;
    L21:
        if (r11 == true) goto L23;
        r0.a0(r5.getToken());
    L23:
        r0.O("1");
        if ((r7 instanceof x0) == false) goto L26;
    L33:
        r0.R("1");
    L34:
        boolean r12 = r5 instanceof y0;
        if (r12 == true) goto L37;
    L39:
        if (r12 == false) goto L53;
        y0 r13 = (y0) r5;
        if (r13.a() == CarouselCoverStyle.COVER_STYLE_NONE.getValue()) goto L53;
        if (r13.a() != CarouselCoverStyle.SMALL_ANCHOR_PROFILE.getValue()) goto L46;
        String r14 = "2";
    L51:
        r0.G(r14);
        goto L53
    L46:
        if (r13.a() == CarouselCoverStyle.PURE_ANCHOR_PROFILE.getValue()) goto L48;
    L50:
        r14 = "0";
        goto L51
    L48:
        if (r13.g() == false) goto L50;
        r14 = "1";
    L53:
        if (r5.getStyle() != 1) goto L55;
        r0.I("2");
    L56:
        r0.P(b);
        r0.C(r5.getFromColdStart());
        return r0;
    L55:
        r0.I("1");
        goto L56
    L37:
        if (r5.getCarouselType() == ChannelCarouselType.CCT_NONE.getValue()) goto L39;
        r0.B(String.valueOf(r5.getCarouselType()));
        goto L39
    L26:
        if ((r5 instanceof y0) == true) goto L33;
        if ((r5 instanceof com.yy.appbase.recommend.bean.g) == false) goto L34;
        if (Intrinsics.c("radio", ((com.yy.appbase.recommend.bean.g) r5).getGid()) == false) goto L34;
        r0.R("2");
        goto L34
    L17:
        if (kotlin.text.h.C(r10) == true) goto L20;
        r11 = false;
        goto L21
    }

    private final com.yy.hiyo.channel.module.recommend.base.channelhiido.a f(com.yy.appbase.recommend.bean.c r7, com.yy.appbase.recommend.bean.p r8, com.yy.hiyo.channel.module.recommend.base.bean.n r9, com.yy.hiyo.channel.module.recommend.base.bean.a0 r10, com.yy.appbase.common.helper.i r11) {
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        String r1 = "";
        if (r7 == null) goto L6;
        String r2 = r7.getId();
        if (r2 == null) goto L6;
    L7:
        r0.e0(r2);
        b0 r3 = b0.a;
        boolean r4 = false;
        if (r7 == null) goto L10;
        int r5 = r7.getLabel();
    L11:
        r0.f0(r3.f(r5));
        r0.U(r3.d(r9));
        r0.W(r3.e(r9));
        if (r7 == null) goto L15;
        r1 = r3.a(r7);
    L15:
        r0.L(r1);
        if (r7 == null) goto L18;
        long r6 = r7.getContentTagId();
    L19:
        r0.H(r6);
        if (r7 == null) goto L22;
        boolean r12 = r7.getVideo();
    L23:
        r0.n0(r12);
        if (r7 == null) goto L26;
        boolean r13 = r7.isVideoPkConnected();
    L27:
        r0.T(r13);
        if (r9 == null) goto L30;
        r0.i0(String.valueOf(r9.c()));
    L30:
        int r14 = 1;
        if (r10 == null) goto L33;
        r0.b0(String.valueOf(r10.b() + 1));
        r0.g0(String.valueOf(r10.c() + 1));
        r0.G(String.valueOf(r10.a() + 1));
    L33:
        if (r8 == null) goto L44;
        r0.k0(String.valueOf(r8.q()));
        r0.j0(String.valueOf(r8.d()));
        r0.K(String.valueOf(r8.p()));
        r0.h0(String.valueOf(r8.k()));
        String r15 = null;
        if (r7 == null) goto L37;
        String r16 = r7.getOwnerCountry();
    L39:
        if (TextUtils.isEmpty(r16) == true) goto L43;
        if (r7 == null) goto L42;
        r15 = r7.getOwnerCountry();
    L42:
        r0.X(r15);
        goto L44
    L43:
        r0.X(r8.e());
        goto L44
    L37:
        r16 = null;
    L44:
        if (r7 == null) goto L50;
        String r17 = r7.getToken();
        if (r17 == null) goto L50;
        if (kotlin.text.h.C(r17) == true) goto L50;
        boolean r18 = true;
    L51:
        if (r18 == false) goto L53;
        r0.m0(r7.getToken());
    L53:
        r0.Z("1");
        if ((r9 instanceof x0) == false) goto L56;
    L63:
        r0.c0("1");
    L64:
        boolean r19 = r7 instanceof y0;
        if (r19 == false) goto L69;
        y0 r20 = (y0) r7;
        if (r20.getCarouselType() == ChannelCarouselType.CCT_NONE.getValue()) goto L69;
        r0.E(String.valueOf(r20.getCarouselType()));
    L69:
        if (r19 == false) goto L82;
        y0 r21 = (y0) r7;
        if (r21.a() == CarouselCoverStyle.COVER_STYLE_NONE.getValue()) goto L82;
        if (r21.a() != CarouselCoverStyle.SMALL_ANCHOR_PROFILE.getValue()) goto L76;
        String r22 = "2";
    L81:
        r0.I(r22);
        goto L82
    L76:
        if (r21.a() == CarouselCoverStyle.PURE_ANCHOR_PROFILE.getValue()) goto L78;
    L80:
        r22 = "0";
        goto L81
    L78:
        if (r21.g() == false) goto L80;
        r22 = "1";
    L82:
        if (r7 != null) goto L84;
    L86:
        boolean r23 = false;
    L87:
        if (r23 == false) goto L89;
        String r24 = "1";
    L90:
        r0.O(r24);
        if (r7 != null) goto L93;
    L95:
        boolean r25 = false;
    L96:
        if (r25 == false) goto L98;
        String r26 = "1";
    L99:
        r0.P(r26);
        if (DataFetcher.a.r() == false) goto L102;
        String r27 = "1";
    L103:
        r0.M(r27);
        if (r11 == null) goto L106;
        r0.Q(String.valueOf(r11.a()));
        r0.R(String.valueOf(r11.b()));
    L106:
        if (r7 != null) goto L108;
    L110:
        boolean r28 = false;
    L111:
        if (r28 == false) goto L113;
        r0.N("2");
    L114:
        r0.a0(b);
        if (r7 == null) goto L117;
        int r29 = r7.getFreeSeatNum();
    L118:
        r0.J(r29);
        if (r7 == null) goto L121;
        long r30 = r7.getPlayerNum();
    L122:
        r0.Y(r30);
        if (r7 != null) goto L125;
    L127:
        r14 = 0;
    L128:
        r0.d0(r14);
        if (r7 == null) goto L131;
        boolean r31 = r7.getFromColdStart();
    L132:
        r0.F(r31);
        if (r7 == null) goto L135;
        r4 = r7.isScreenLiving();
    L135:
        r0.M = r4;
        return r0;
    L131:
        r31 = false;
        goto L132
    L125:
        if (r7.isSameState() != true) goto L127;
    L121:
        r30 = -1;
        goto L122
    L117:
        r29 = -1;
        goto L118
    L113:
        r0.N("1");
        goto L114
    L108:
        if (r7.getStyle() != 1) goto L110;
        r28 = true;
        goto L111
    L102:
        r27 = "2";
        goto L103
    L98:
        r26 = "2";
        goto L99
    L93:
        if (r7.isOfficialChannel() != true) goto L95;
        r25 = true;
        goto L96
    L89:
        r24 = "2";
        goto L90
    L84:
        if (r7.isCityChannel() != true) goto L86;
        r23 = true;
        goto L87
    L56:
        if ((r7 instanceof y0) == true) goto L63;
        if ((r7 instanceof com.yy.appbase.recommend.bean.g) == false) goto L64;
        if (Intrinsics.c("radio", ((com.yy.appbase.recommend.bean.g) r7).getGid()) == false) goto L64;
        r0.c0("2");
    L50:
        r18 = false;
        goto L51
    L26:
        r13 = false;
        goto L27
    L22:
        r12 = false;
        goto L23
    L18:
        r6 = 0;
        goto L19
    L10:
        r5 = 0;
    L6:
        r2 = "";
        goto L7
    }

    @NotNull
    public final j1 b(@NotNull com.yy.hiyo.channel.module.recommend.v2.common.e0 r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        j1 r0 = new j1();
        r0.L("12");
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r4 = r3.b();
        if (r4 == null) goto L5;
        r0.Q(String.valueOf(r4.b() + 1));
        r0.T(String.valueOf(r4.c() + 1));
        r0.D(String.valueOf(r4.a() + 1));
    L5:
        r0.O("1");
        r0.P(b);
        return r0;
    }

    @NotNull
    public final j1 c(@NotNull l0 r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        return a(r4.a(), r4.c(), null, r4.b());
    }

    @NotNull
    public final j1 d(@NotNull p0 r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        j1 r0 = new j1();
        r0.L("2");
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r1 = r4.c();
        if (r1 == null) goto L5;
        r0.Q(String.valueOf(r1.b() + 1));
        r0.T(String.valueOf(r1.c() + 1));
        r0.D(String.valueOf(r1.a() + 1));
    L5:
        com.yy.appbase.recommend.bean.p r5 = r4.d();
        if (r5 == null) goto L8;
        r0.X(String.valueOf(r5.d()));
        r0.Y(String.valueOf(r5.q()));
        r0.H(String.valueOf(r5.p()));
        r0.U(String.valueOf(r5.k()));
        r0.N(r5.e());
    L8:
        r0.P(b);
        r0.O("1");
        return r0;
    }

    @NotNull
    public final j1 e(@NotNull r0 r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        return a(r4.a(), r4.d(), r4.b(), r4.c());
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a g(@NotNull o0 r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        return f(r8.a(), r8.c(), null, r8.b(), r8.d());
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a h(@NotNull q0 r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        r0.U("2");
        r0.e0(r4.b().b());
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r1 = r4.c();
        if (r1 == null) goto L5;
        r0.b0(String.valueOf(r1.b() + 1));
        r0.g0(String.valueOf(r1.c() + 1));
        r0.G(String.valueOf(r1.a() + 1));
    L5:
        com.yy.appbase.recommend.bean.p r5 = r4.d();
        if (r5 == null) goto L8;
        r0.k0(String.valueOf(r5.q()));
        r0.j0(String.valueOf(r5.d()));
        r0.K(String.valueOf(r5.p()));
        r0.h0(String.valueOf(r5.k()));
    L8:
        r0.Z("1");
        r0.a0(b);
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a i(@NotNull s0 r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        return f(r8.a(), r8.d(), r8.b(), r8.c(), r8.e());
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a j(@Nullable com.yy.appbase.recommend.bean.p r3, @Nullable Object r4, @Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r5, boolean r6) {
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        r0.W(b0.a.e(r4));
        r0.V(r6);
        if (r5 == null) goto L5;
        r0.b0(String.valueOf(r5.b() + 1));
        r0.g0(String.valueOf(r5.c() + 1));
        r0.G(String.valueOf(r5.a() + 1));
    L5:
        if (r3 == null) goto L7;
        r0.k0(String.valueOf(r3.q()));
        r0.j0(String.valueOf(r3.d()));
        r0.K(String.valueOf(r3.p()));
        r0.h0(String.valueOf(r3.k()));
    L7:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a k(@NotNull com.yy.hiyo.channel.module.recommend.v2.common.x r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        return f(null, r8.c(), r8.a(), r8.b(), r8.d());
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a l(@NotNull u0 r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        b0 r1 = b0.a;
        r0.U(r1.d(r5.b()));
        r0.W(r1.e(r5.b()));
        r0.V(true);
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r2 = r5.a();
        if (r2 == null) goto L5;
        r0.b0(String.valueOf(r2.b() + 1));
        r0.g0(String.valueOf(r2.c() + 1));
        r0.G(String.valueOf(r2.a() + 1));
    L5:
        com.yy.appbase.recommend.bean.p r3 = r5.c();
        if (r3 == null) goto L8;
        r0.k0(String.valueOf(r3.q()));
        r0.j0(String.valueOf(r3.d()));
        r0.K(String.valueOf(r3.p()));
        r0.h0(String.valueOf(r3.k()));
        r0.X(r3.e());
    L8:
        r0.Z("1");
        if ((r5.b() instanceof com.yy.hiyo.channel.module.recommend.base.bean.n) == false) goto L11;
        r0.i0(String.valueOf(((com.yy.hiyo.channel.module.recommend.base.bean.n) r5.b()).c()));
        r0.m0(((com.yy.hiyo.channel.module.recommend.base.bean.n) r5.b()).g());
    L11:
        com.yy.appbase.common.helper.i r6 = r5.d();
        if (r6 == null) goto L14;
        r0.Q(String.valueOf(r6.a()));
        r0.R(String.valueOf(r6.b()));
    L14:
        r0.a0(b);
        return r0;
    }
}
