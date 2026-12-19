package com.yy.hiyo.channel.module.recommend.v2.common;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import biz.SourceEntry;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.s2;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.module.recommend.base.bean.c1;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements com.yy.hiyo.channel.module.recommend.base.k {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final void b(com.yy.hiyo.channel.base.bean.create.a r5, int r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.E0;
        Bundle r1 = new Bundle();
        r1.putInt(RemoteMessageConst.FROM, r5.j);
        r1.putInt("fromCreate", r5.t);
        r1.putInt("roomType", r6);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
    }

    public static /* synthetic */ void h(b r0, Boolean r1, Boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = Boolean.FALSE;
    L8:
        r0.g(r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.k
    public void a(int r5, @Nullable String r6, @Nullable String r7, boolean r8) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.E0;
        Bundle r1 = new Bundle();
        r1.putInt(RemoteMessageConst.FROM, com.yy.hiyo.channel.base.bean.create.a.b.b);
        r1.putInt("roomType", r5);
        r1.putString("expandParam", r6);
        r1.putString("groupCid", r7);
        r1.putBoolean("isFromGroup", r8);
        r0.setData(r1);
        com.yy.framework.core.v.r().v(r0);
        com.yy.hiyo.channel.base.hiido.a.a.q(1);
    }

    public final void c(@NotNull EnterParam r3) {
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r3;
        com.yy.framework.core.v.r().v(r0);
    }

    public final void d(@NotNull EnterParam r4, @Nullable com.yy.appbase.recommend.bean.c r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "enterParam");
        String r1 = (String) r4.getExtra("live_cover_url", "");
        if (p1.E(r1) == true) goto L5;
    L15:
        if (r5 != null) goto L17;
    L19:
        c(r4);
        return;
    L17:
        if (r5.getPluginType() <= 0) goto L19;
        r4.setExtra("pluginType", Integer.valueOf(r5.getPluginType()));
        goto L19
    L5:
        if (p1.G(r6) == true) goto L13;
        if (r5 != null) goto L9;
    L11:
        r6 = r1;
        goto L13
    L9:
        if (p1.G(r5.getChannelAvatar()) == false) goto L11;
        r6 = r5.getChannelAvatar();
    L13:
        if (p1.G(r6) == false) goto L15;
        r4.setExtra("live_cover_url", r6 + x1.t(75, true));
        goto L15
    }

    public final void e(@Nullable c1 r6) {
        if (r6 == null) goto L4;
        String r0 = r6.a();
    L5:
        int r1 = 1;
        if (r0 != null) goto L8;
    L14:
        boolean r2 = false;
        if (r6 == null) goto L17;
        boolean r3 = r6.c();
    L18:
        if (r3 == false) goto L28;
        com.yy.hiyo.channel.base.bean.create.a r4 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.b);
        Intrinsics.checkNotNullExpressionValue(r4, "obtain(\"\", CreateChannel…m.channel_recommand_page)");
        if (r6 != null) goto L22;
    L24:
        if (r2 == true) goto L27;
        r1 = -1;
    L27:
        b(r4, r1);
        com.yy.hiyo.channel.base.hiido.a.a.q(2);
        return;
    L22:
        if (r6.b() != true) goto L24;
        r2 = true;
        goto L24
    L28:
        com.yy.base.logger.m.d("FTChannelNewListCommonHandler", "createMyChannel but permit false", new Object[0]);
        return;
    L17:
        r3 = false;
        goto L18
    L8:
        if ((!kotlin.text.h.C(r0)) == false) goto L14;
        String r7 = d1.o("key_last_entry_room" + com.yy.appbase.account.b.n());
        if (com.yy.base.utils.r.e(r7) == true) goto L12;
        EnterParam r8 = EnterParam.of(r7).Z(10).V();
        r8.isRoom = true;
    L13:
        Intrinsics.checkNotNullExpressionValue(r8, "enterParam");
        c(r8);
        return;
    L12:
        r8 = EnterParam.of(r0).Z(10).V();
        goto L13
    L4:
        r0 = null;
        goto L5
    }

    public final void f(@Nullable c1 r4, long r5) {
        if (r4 == null) goto L4;
        String r0 = r4.a();
    L6:
        if (r0 == null) goto L11;
        if ((!kotlin.text.h.C(r0)) == false) goto L11;
        EnterParam r6 = EnterParam.of(r0).X(r5).Z(25).V();
        Intrinsics.checkNotNullExpressionValue(r6, "enterParam");
        c(r6);
        return;
    L11:
        if (r4 == null) goto L13;
        boolean r7 = r4.c();
    L14:
        if (r7 == false) goto L16;
        Message r8 = Message.obtain();
        r8.what = com.yy.appbase.a.d.G;
        com.yy.hiyo.channel.base.bean.create.a r9 = com.yy.hiyo.channel.base.bean.create.a.c("", com.yy.hiyo.channel.base.bean.create.a.b.d, r5);
        r9.t = 1;
        r8.obj = r9;
        com.yy.framework.core.v.r().v(r8);
        return;
    L16:
        com.yy.base.logger.m.d("FTChannelNewListCommonHandler", "createMyChannel but permit false", new Object[0]);
        return;
    L13:
        r7 = false;
        goto L14
    L4:
        r0 = null;
        goto L6
    }

    public final void g(@Nullable Boolean r8, @Nullable Boolean r9) {
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CONTRIBUTION_CHARSMA_JUMP);
        if ((r1 instanceof s2) == false) goto L5;
        s2 r2 = (s2) r1;
    L7:
        if (r2 != null) goto L9;
    L45:
        com.yy.base.logger.m.w("FTChannelNewListCommonHandler", "openCharmWeb fail, config or jumpData is null", new Object[0]);
        if (com.yy.base.g.f == false) goto L54;
        com.yy.base.logger.m.w("FTChannelNewListCommonHandler", "openCharmWeb fail, config: " + r2, new Object[0]);
        return;
    L54:
        return;
    L9:
        if (r2.a() == null) goto L45;
        if (Intrinsics.c(r9, Boolean.TRUE) == true) goto L13;
    L19:
        String r10 = r2.a().b();
        if (r10 != null) goto L22;
    L25:
        boolean r3 = true;
    L26:
        if (r3 == false) goto L29;
        com.yy.base.logger.m.w("FTChannelNewListCommonHandler", "openCharmWeb fail, jumpUrl is null", new Object[0]);
        return;
    L29:
        StringBuilder r4 = new StringBuilder();
        r4.append(r10);
        Intrinsics.checkNotNullExpressionValue(r10, "jumpUrl");
        if (kotlin.text.h.U(r10, "?", false, 2, null) == false) goto L32;
        r4.append(ContainerUtils.FIELD_DELIMITER);
    L33:
        r4.append(UriProvider.e());
        if (r8 == null) goto L40;
        Object[] r11 = new Object[1];
        if (r8.booleanValue() == false) goto L38;
        String r12 = "contribution";
    L39:
        r11[0] = r12;
        r4.append(p1.p("&type=%s", r11));
        goto L40
    L38:
        r12 = "charm";
    L40:
        WebEnvSettings r13 = new WebEnvSettings();
        r13.url = r4.toString();
        r13.enableTranslucent = true;
        r13.usePageTitle = false;
        r13.isFullScreen = true;
        com.yy.appbase.service.c0 r14 = ServiceManagerProxy.d();
        if (r14 == null) goto L52;
        com.yy.appbase.service.h0 r15 = (com.yy.appbase.service.h0) r14.U(com.yy.appbase.service.h0.class);
        if (r15 == null) goto L53;
    L18:
        r15.loadUrl(r13);
        return;
    L53:
        return;
    L52:
        return;
    L32:
        r4.append("?");
        goto L33
    L22:
        if (kotlin.text.h.C(r10) == true) goto L25;
        r3 = false;
        goto L26
    L13:
        if (TextUtils.isEmpty(r2.a().a()) == true) goto L19;
        r13 = new WebEnvSettings();
        r13.url = r2.a().a();
        r13.enableTranslucent = true;
        r13.isFullScreen = true;
        r13.usePageTitle = false;
        com.yy.appbase.service.c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L49;
        r15 = (com.yy.appbase.service.h0) r16.U(com.yy.appbase.service.h0.class);
        if (r15 != null) goto L18;
        return;
    L49:
        return;
    L5:
        r2 = null;
        goto L7
    }

    public final void i() {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(com.yy.base.utils.x0.k(R.string.network_error), 0);
        return;
    L6:
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.b.C);
    }

    public final void j(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r5) {
        Intrinsics.checkNotNullParameter(r5, "group");
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.t) == false) goto L5;
    L22:
        com.yy.framework.core.v.r().d(com.yy.appbase.a.d.c0, -1, -1, Long.valueOf(r5.c()));
        return;
    L5:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.x) == true) goto L22;
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.j) == false) goto L15;
        com.yy.hiyo.channel.module.recommend.friendbroadcast.c0.b(com.yy.hiyo.channel.module.recommend.friendbroadcast.c0.a, "reco_page_tracing_broadcast_more_click", null, 2, null);
        com.yy.appbase.service.c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L24;
        com.yy.appbase.service.i0 r7 = (com.yy.appbase.service.i0) r6.U(com.yy.appbase.service.i0.class);
        if (r7 == null) goto L25;
        r7.nO(com.yy.base.env.a.a() + "channel/broadFriendsList?source=2");
        return;
    L25:
        return;
    L24:
        return;
    L15:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.f) == false) goto L21;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L27;
        com.yy.appbase.service.i0 r0 = (com.yy.appbase.service.i0) r1.U(com.yy.appbase.service.i0.class);
        if (r0 == null) goto L28;
        r0.nO(((com.yy.hiyo.channel.module.recommend.base.bean.f) r5).q());
        return;
    L28:
        return;
    L27:
        return;
    L21:
        Message r2 = Message.obtain();
        r2.what = com.yy.hiyo.channel.module.recommend.v2.more.c.b;
        r2.obj = r5;
        com.yy.framework.core.v.r().v(r2);
    }

    public final void k(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "originUrl");
        String r4 = kotlin.text.h.f1(r3).toString();
        if ((!kotlin.text.h.C(r4)) == true) goto L5;
        return;
    L5:
        if (com.yy.base.env.a.b(r4) == false) goto L11;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        com.yy.appbase.service.i0 r1 = (com.yy.appbase.service.i0) r0.U(com.yy.appbase.service.i0.class);
        if (r1 == null) goto L19;
        r1.nO(r4);
        return;
    L19:
        return;
    L18:
        return;
    L11:
        WebEnvSettings r2 = new WebEnvSettings();
        r2.url = r4;
        r2.backBtnResId = R.drawable.nav_back_white;
        r2.usePageTitle = false;
        r2.isFullScreen = true;
        r2.disablePullRefresh = true;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L21;
        com.yy.appbase.service.h0 r6 = (com.yy.appbase.service.h0) r5.U(com.yy.appbase.service.h0.class);
        if (r6 == null) goto L22;
        r6.loadUrl(r2);
        return;
    L22:
        return;
    }

    public final void l(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.v0 r8, @Nullable com.yy.appbase.recommend.bean.p r9, @Nullable Object r10) {
        Intrinsics.checkNotNullParameter(r8, "item");
        int r0 = r8.d();
        if (r0 == 0) goto L12;
        if (r0 != 1) goto L31;
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L11;
        com.yy.hiyo.channel.base.t r12 = (com.yy.hiyo.channel.base.t) r11.U(com.yy.hiyo.channel.base.t.class);
        if (r12 == null) goto L11;
        r12.P();
    L11:
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_MINIRADIO_CHANNEL);
        return;
    L31:
        return;
    L12:
        Message r1 = new Message();
        r1.what = com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE;
        r1.obj = r8.a();
        Bundle r13 = new Bundle();
        if (r9 == null) goto L15;
        Integer r2 = Integer.valueOf(r9.p());
    L17:
        if (r2 != null) goto L20;
    L23:
        if (r2 != null) goto L26;
    L28:
        r1.setData(r13);
        com.yy.framework.core.v.r().v(r1);
        return;
    L26:
        if (r2.intValue() != 0) goto L28;
        FirstEntType r3 = FirstEntType.PARTY_TAB;
    L22:
        r13.putInt("key_first_ent_type", r3.getValue());
        r13.putString("key_sec_ent_type", String.valueOf(r9.k()));
        r13.putString("key_third_ent_type", com.yy.hiyo.channel.module.recommend.v2.main.b0.a.e(r10));
        goto L28
    L20:
        if (r2.intValue() != 1) goto L23;
        r3 = FirstEntType.LIVE_TAB;
        goto L22
    L15:
        r2 = null;
        goto L17
    }

    public final void m(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.w0 r13, @Nullable com.yy.appbase.recommend.bean.p r14, @Nullable Object r15) {
        Intrinsics.checkNotNullParameter(r13, "item");
        if (r14 != null) goto L5;
        EntryInfo r2 = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
    L10:
        int r3 = r13.s();
        Integer r6 = null;
        if (r3 != 1) goto L13;
        EnterParam.b r16 = EnterParam.of(r13.r(), -1, null);
        int r17 = 106;
    L51:
        r16.Z(r17).a0(r2);
        EnterParam r18 = r16.V();
        Intrinsics.checkNotNullExpressionValue(r18, "enterParamBuilder.build()");
        c(r18);
        return;
    L13:
        if (r3 != 2) goto L15;
        r16 = EnterParam.of(r13.r(), -1, null);
        SourceEntry r19 = SourceEntry.SE_DATE_MODULE;
    L49:
        r17 = r19.getValue();
        goto L51
    L15:
        if (r3 != 3) goto L17;
        r16 = EnterParam.of(r13.r(), -1, null);
        r19 = SourceEntry.SE_SING_MODULE;
        goto L49
    L17:
        if (r3 != 4) goto L19;
        com.yy.appbase.service.c0 r110 = ServiceManagerProxy.d();
        if (r110 == null) goto L46;
        com.yy.hiyo.channel.base.t r111 = (com.yy.hiyo.channel.base.t) r110.U(com.yy.hiyo.channel.base.t.class);
        if (r111 == null) goto L46;
        r111.P();
    L46:
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.OPEN_MINIRADIO_CHANNEL);
        return;
    L19:
        if (r3 == 5) goto L36;
        Message r0 = new Message();
        r0.what = com.yy.framework.core.d.SHOW_ROOM_GAME_MATCH_PAGE;
        r0.obj = r13.q();
        Bundle r112 = new Bundle();
        if (r14 == null) goto L24;
        r6 = Integer.valueOf(r14.p());
    L24:
        if (r6 != null) goto L27;
    L30:
        if (r6 != null) goto L33;
    L35:
        r0.setData(r112);
        com.yy.framework.core.v.r().v(r0);
        return;
    L33:
        if (r6.intValue() != 0) goto L35;
        FirstEntType r1 = FirstEntType.PARTY_TAB;
    L29:
        r112.putInt("key_first_ent_type", r1.getValue());
        r112.putString("key_sec_ent_type", String.valueOf(r14.k()));
        r112.putString("key_third_ent_type", com.yy.hiyo.channel.module.recommend.v2.main.b0.a.e(r15));
        goto L35
    L27:
        if (r6.intValue() != 1) goto L30;
        r1 = FirstEntType.LIVE_TAB;
        goto L29
    L36:
        EnterParam r113 = EnterParam.of("multivideo", -1, null).Z(SourceEntry.SE_MULTIVIDEO_MATCH.getValue()).a0(r2).V();
        com.yy.appbase.service.c0 r114 = ServiceManagerProxy.d();
        if (r114 == null) goto L54;
        com.yy.hiyo.channel.base.t r115 = (com.yy.hiyo.channel.base.t) r114.U(com.yy.hiyo.channel.base.t.class);
        if (r115 == null) goto L55;
        r115.zd(r113);
        return;
    L55:
        return;
    L54:
        return;
    L5:
        if (r14.p() != 1) goto L7;
        FirstEntType r4 = FirstEntType.LIVE_TAB;
    L8:
        r2 = new EntryInfo(r4, String.valueOf(r14.k()), com.yy.hiyo.channel.module.recommend.v2.main.b0.a.e(r15));
        goto L10
    L7:
        r4 = FirstEntType.PARTY_TAB;
        goto L8
    }
}
