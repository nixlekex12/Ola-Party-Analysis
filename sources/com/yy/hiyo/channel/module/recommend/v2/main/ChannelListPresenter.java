package com.yy.hiyo.channel.module.recommend.v2.main;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.kb;
import com.yy.hiyo.channel.ChannelListLocalStatHelper;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.module.recommend.base.bean.o0;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.recommend.v2.common.f0;
import com.yy.hiyo.channel.module.recommend.v2.common.g0;
import com.yy.hiyo.channel.module.recommend.v2.common.j0;
import com.yy.hiyo.channel.module.recommend.v2.common.k0;
import com.yy.hiyo.channel.module.recommend.v2.common.l0;
import com.yy.hiyo.channel.module.recommend.v2.common.m0;
import com.yy.hiyo.channel.module.recommend.v2.common.n0;
import com.yy.hiyo.channel.module.recommend.v2.common.p0;
import com.yy.hiyo.channel.module.recommend.v2.common.q0;
import com.yy.hiyo.channel.module.recommend.v2.common.r0;
import com.yy.hiyo.channel.module.recommend.v2.common.s0;
import com.yy.hiyo.channel.module.recommend.v2.common.u0;
import com.yy.hiyo.channel.module.recommend.v2.common.v0;
import com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository;
import com.yy.hiyo.channel.module.recommend.v3.ui.PartyTabView;
import com.yy.hiyo.channel.recommend.ChannelInviteMgr;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.webservice.WebEnvSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.RoomTabItemExtra;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@SourceDebugExtension
public final class ChannelListPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements com.yy.appbase.common.event.b {

    @NotNull
    private static final a i = null;

    @NotNull
    private final com.yy.appbase.common.event.b a;

    @NotNull
    private final androidx.lifecycle.t<DeepLinkChannelParam> b;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.channel.module.recommend.v6.b> c;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.channel.module.recommend.v6.a> d;

    @Nullable
    private PartyTabView.f f;

    @NotNull
    private com.yy.hiyo.channel.module.recommend.v2.data.n g;

    @NotNull
    private final e h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements androidx.lifecycle.u<com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>>> {
        final /* synthetic */ ChannelListPresenter a;
        final /* synthetic */ String b;

        b(ChannelListPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(ChannelListPresenter r0, String r1) {
            c(r0, r1);
        }

        private static final void c(ChannelListPresenter r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$gid");
            ChannelListPresenter.Xe(r1, r2);
        }

        public void b(@Nullable com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>> r5) {
            if ((r5 instanceof com.yy.appbase.common.n) == true) goto L5;
        L7:
            com.yy.hiyo.channel.module.recommend.v6.f.a.a().o(this);
            return;
        L5:
            if ((!((Collection) ((com.yy.appbase.common.n) r5).a()).isEmpty()) == false) goto L7;
            final ChannelListPresenter r6 = this.a;
            final String r0 = this.b;
            com.yy.base.taskexecutor.u.X(new com.yy.hiyo.channel.module.recommend.v2.main.a(r6, r0), 500);
            goto L7
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>> r1) {
            b(r1);
        }
    }

    @SourceDebugExtension
    public static final class c implements androidx.lifecycle.u<com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>>> {
        final /* synthetic */ LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> a;
        final /* synthetic */ long b;
        final /* synthetic */ ChannelListPresenter c;

        c(LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> r1, long r2, ChannelListPresenter r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        public void a(@Nullable com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>> r9) {
            long r3 = this.b;
            ChannelListPresenter r0 = this.c;
            if ((r9 instanceof com.yy.appbase.common.n) == false) goto L5;
            com.yy.appbase.common.n r10 = (com.yy.appbase.common.n) r9;
        L6:
            if (r10 == null) goto L18;
            List r11 = (List) r10.a();
            if (r11 == null) goto L18;
            Iterator r12 = r11.iterator();
        L11:
            if (r12.hasNext() == false) goto L18;
            Iterator<T> r1 = ((com.yy.appbase.recommend.bean.r) r12.next()).c().iterator();
        L14:
            if (r1.hasNext() == false) goto L11;
            com.yy.appbase.recommend.bean.p r2 = (com.yy.appbase.recommend.bean.p) r1.next();
            if (r2.k() != r3) goto L14;
            ChannelListPresenter.jf(r0, r2.p(), r2.q(), r3, 0, 8, null);
        L18:
            this.a.o(this);
            return;
        L5:
            r10 = null;
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>> r1) {
            a(r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements androidx.lifecycle.u<com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>>> {
        final /* synthetic */ LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> a;
        final /* synthetic */ int b;
        final /* synthetic */ ChannelListPresenter c;

        d(LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> r1, int r2, ChannelListPresenter r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>> r12) {
            if ((r12 instanceof com.yy.appbase.common.n) == false) goto L5;
            com.yy.appbase.common.n r13 = (com.yy.appbase.common.n) r12;
        L6:
            if (r13 == null) goto L18;
            List r14 = (List) r13.a();
            if (r14 == null) goto L18;
            int r0 = this.b;
            ChannelListPresenter r9 = this.c;
            Iterator r15 = r14.iterator();
        L11:
            if (r15.hasNext() == false) goto L18;
            Iterator<T> r10 = ((com.yy.appbase.recommend.bean.r) r15.next()).c().iterator();
        L14:
            if (r10.hasNext() == false) goto L11;
            com.yy.appbase.recommend.bean.p r1 = (com.yy.appbase.recommend.bean.p) r10.next();
            if (r1.q() != r0) goto L14;
            ChannelListPresenter.jf(r9, r1.p(), r1.q(), 0, 0, 12, null);
        L18:
            this.a.o(this);
            return;
        L5:
            r13 = null;
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>> r1) {
            a(r1);
        }
    }

    public static final class e implements com.yy.appbase.unifyconfig.e<kb> {
        final /* synthetic */ ChannelListPresenter a;

        e(ChannelListPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable kb r4) {
            if (r4 == null) goto L8;
            com.yy.base.logger.m.l("FTChannelNewListChannelListPresenter", "SocialMatchConfig onUpdateConfig: " + r4.b(), new Object[0]);
            this.a.pf().b(r4.b());
            PartyTabView.f r5 = ChannelListPresenter.Ye(this.a);
            if (r5 == null) goto L6;
            r5.a();
        L6:
            UnifyConfig.INSTANCE.unregisterListener(BssCode.SOCIAL_MATCH, this);
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((kb) r1);
        }
    }

    public static final class f implements androidx.lifecycle.u<com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>>> {
        final /* synthetic */ ChannelListPresenter a;
        final /* synthetic */ DeepLinkChannelParam b;

        f(ChannelListPresenter r1, DeepLinkChannelParam r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>> r2) {
            if ((r2 instanceof com.yy.appbase.common.n) == true) goto L5;
            return;
        L5:
            if ((!((Collection) ((com.yy.appbase.common.n) r2).a()).isEmpty()) == false) goto L9;
            this.a.kf().q(this.b);
            com.yy.hiyo.channel.module.recommend.v6.f.a.a().o(this);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.common.m<List<? extends com.yy.appbase.recommend.bean.r>> r1) {
            a(r1);
        }
    }

    static {
        i = new a(null);
    }

    public ChannelListPresenter() {
        this.a = this;
        this.b = new androidx.lifecycle.t();
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.g = new com.yy.hiyo.channel.module.recommend.v2.data.n();
        this.h = new e(this);
    }

    public static final /* synthetic */ void Xe(ChannelListPresenter r0, String r1) {
        r0.bf(r1);
    }

    public static final /* synthetic */ PartyTabView.f Ye(ChannelListPresenter r0) {
        return r0.f;
    }

    private final void Ze(int r13, long r14, int r16, int r17) {
        this.d.q(new com.yy.hiyo.channel.module.recommend.v6.a(r13, r14, null, r16, r17, 4, null));
    }

    static /* synthetic */ void af(ChannelListPresenter r6, int r7, long r8, int r10, int r11, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = -1;
    L5:
        long r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        int r4 = -1;
    L10:
        if ((r12 & 8) == 0) goto L12;
        int r5 = -1;
    L13:
        r6.Ze(r7, r2, r4, r5);
        return;
    L12:
        r5 = r11;
        goto L13
    L8:
        r4 = r10;
        goto L10
    }

    private final void bf(String r9) {
        com.yy.appbase.recommend.bean.p r10 = com.yy.hiyo.channel.module.recommend.v6.f.a.t(r9);
        if (r10 == null) goto L6;
        af(this, r10.q(), 0, 0, 0, 14, null);
        return;
    }

    private final void df(EnterParam r3, com.yy.appbase.recommend.bean.c r4, com.yy.appbase.recommend.bean.p r5, String r6) {
        if (r4 == null) goto L4;
        ChannelListLocalStatHelper.a.l(r4.getPluginType());
    L4:
        if (r5 == null) goto L6;
        ChannelListLocalStatHelper.a.m(r5.q());
    L6:
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.d(r3, r4, r6);
        sf(r5);
    }

    static /* synthetic */ void ef(ChannelListPresenter r1, EnterParam r2, com.yy.appbase.recommend.bean.c r3, com.yy.appbase.recommend.bean.p r4, String r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = null;
    L8:
        r1.df(r2, r3, r4, r5);
    }

    public static /* synthetic */ void jf(ChannelListPresenter r6, int r7, int r8, long r9, int r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = -1;
    L5:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        int r5 = -1;
    L9:
        r6.m767if(r7, r8, r3, r5);
        return;
    L8:
        r5 = r11;
        goto L9
    }

    private final void qf(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        com.yy.base.logger.m.d("FTChannelNewListChannelListPresenter", "jumpToWebPage url isEmpty!", new Object[0]);
        return;
    L6:
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = true;
        r0.usePageTitle = true;
        r0.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.getService(h0.class)).loadUrl(r0);
    }

    private static final void rf(ChannelListPresenter r6, String r7) {
        if (com.yy.base.env.a.b(r7) == false) goto L8;
        Intrinsics.e(r7);
        String r8 = com.yy.hiyo.amongus.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r8, "URI");
        if (kotlin.text.h.U(r7, r8, false, 2, null) == false) goto L7;
        com.yy.hiyo.amongus.base.b.d(com.yy.hiyo.amongus.base.b.a, "gang_up_card_click", 0, 2, null);
    L7:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r7);
        return;
    L8:
        if (r7 != null) goto L10;
        r7 = "";
    L10:
        r6.qf(r7);
    }

    private final void sf(com.yy.appbase.recommend.bean.p r5) {
        if (r5 == null) goto L5;
        TabDataRepository r0 = TabDataRepository.a.c(TabDataRepository.p, r5, null, 2, null);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Is(Long.valueOf(r5.k()), r0.x());
        return;
    }

    public final void cf(int r3) {
        com.yy.hiyo.channel.module.recommend.v6.a r0 = this.d.f();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L10;
        this.c.q(new com.yy.hiyo.channel.module.recommend.v6.b(r3));
        return;
    L10:
        return;
    L5:
        if (r3 != r0.c()) goto L7;
        r1 = true;
        goto L7
    }

    public final void ff(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        cf(0);
        com.yy.hiyo.channel.module.recommend.v6.f.a.a().k(new b(this, r3));
    }

    public final void gf(long r3) {
        LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> r0 = com.yy.hiyo.channel.module.recommend.v6.f.a.a();
        r0.k(new c(r0, r3, this));
    }

    public final void hf(int r3) {
        LiveData<com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>>> r0 = com.yy.hiyo.channel.module.recommend.v6.f.a.a();
        r0.k(new d(r0, r3, this));
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m767if(int r7, int r8, long r9, int r11) {
        cf(r7);
        Ze(r8, r9, r7, r11);
    }

    @NotNull
    public final androidx.lifecycle.t<DeepLinkChannelParam> kf() {
        return this.b;
    }

    @NotNull
    public final com.yy.appbase.common.event.b lf() {
        return this.a;
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.channel.module.recommend.v6.a> mf() {
        return this.d;
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r19, @Nullable Map<String, ? extends Object> r20) {
        Intrinsics.checkNotNullParameter(r19, "event");
        if (isDestroyed() == false) goto L6;
        com.yy.base.logger.m.d("FTChannelNewListChannelListPresenter", "receive " + r19 + ", but isDestroyed", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTChannelNewListChannelListPresenter", "onEvent " + r19, new Object[0]);
        String r11 = "-1";
        String r13 = "1";
        if ((r19 instanceof l0) == false) goto L109;
        StringBuilder r1 = new StringBuilder();
        r1.append("OnTabChannelClick");
        l0 r9 = (l0) r19;
        r1.append(r9.a().getId());
        com.yy.appbase.useractionstat.b.k(r1.toString(), "", "", "");
        EnterParam.b r2 = EnterParam.of(r9.a().getId());
        r2.o0("ROOM_LIST_EVENT", d0.a.c(r9));
        com.yy.appbase.recommend.bean.p r7 = r9.c();
        if (r7 == null) goto L11;
        Long r8 = Long.valueOf(r7.k());
    L12:
        r2.o0("tab_id", r8);
        com.yy.appbase.recommend.bean.p r5 = r9.c();
        if (r5 == null) goto L15;
        Integer r6 = Integer.valueOf(r5.q());
    L16:
        r2.o0("tab_type", r6);
        h1 r4 = new h1();
        String r10 = r9.a().getToken();
        String r12 = "";
        if (r10 == null) goto L20;
        r12 = r10;
    L20:
        r4.b(r12);
        Unit r14 = Unit.a;
        r2.o0("from_recommend_info", r4);
        if (r20 == null) goto L23;
        r2.p0(r20);
    L23:
        com.yy.appbase.recommend.bean.p r0 = r9.c();
        if (r0 == null) goto L26;
        Integer r3 = Integer.valueOf(r0.q());
    L27:
        if (r3 != null) goto L30;
    L32:
        if (r3 == null) goto L39;
        if (r3.intValue() != 2) goto L39;
        int r15 = 34;
    L37:
        r2.Z(r15);
    L83:
        r2.o0("enter_room_push", com.yy.framework.core.v.r().i(com.yy.appbase.growth.l.f877J));
        if ((r9.a() instanceof y0) == false) goto L86;
        r2.o0("is_live", Boolean.TRUE);
    L86:
        r2.o0("middle_ware_info", r9.a().getMiddlewareInfo());
        r2.o0("key_radio_rtc", Integer.valueOf(r9.a().getRadioRtc()));
        r2.o0("pluginType", Integer.valueOf(r9.a().getPluginType()));
        r2.r0(r9.a().isSameState() ? 1 : 0);
        com.yy.appbase.recommend.bean.p r16 = r9.c();
        if (r16 == null) goto L89;
        Integer r17 = Integer.valueOf(r16.p());
    L90:
        if (r17 != null) goto L93;
    L95:
        if (r17 != null) goto L98;
    L100:
        FirstEntType r18 = FirstEntType.UNKNOWN;
    L101:
        com.yy.appbase.recommend.bean.p r21 = r9.c();
        if (r21 == null) goto L107;
        String r22 = Long.valueOf(r21.k()).toString();
        if (r22 == null) goto L107;
        r11 = r22;
    L107:
        r2.a0(new EntryInfo(r18, r11, "1"));
        r2.o0("key_if_screen", Boolean.valueOf(r9.a().isScreenLiving()));
        EnterParam r23 = r2.V();
        Intrinsics.checkNotNullExpressionValue(r23, "enterParamBuilder.build()");
        ef(this, r23, r9.a(), r9.c(), null, 8, null);
        y.f(r9.a());
        ChannelInviteMgr.e();
        return;
    L98:
        if (r17.intValue() != 1) goto L100;
        r18 = FirstEntType.LIVE_TAB;
        goto L101
    L93:
        if (r17.intValue() != 0) goto L95;
        r18 = FirstEntType.PARTY_TAB;
        goto L101
    L89:
        r17 = null;
    L39:
        if (r3 == null) goto L47;
        if (r3.intValue() != 5) goto L47;
        r2.Z(38);
        r2.o0("key_radio_owner_uid", Long.valueOf(r9.a().getOwnerUid()));
        r2.o0("key_radio_owner_nick", r9.a().getOwnerNick());
        r2.o0("key_radio_owner_avatar", r9.a().getOwnerAvatar());
        if ((r9.a() instanceof y0) == false) goto L83;
        r2.o0("from_radio_video", Boolean.TRUE);
    L47:
        if (r3 == null) goto L53;
        if (r3.intValue() != 6) goto L53;
        r2.Z(15);
    L53:
        if (r3 == null) goto L60;
        if (r3.intValue() != 8) goto L60;
        SourceEntry r24 = SourceEntry.SE_CHAT_LIST;
    L58:
        r15 = r24.getValue();
    L60:
        if (r3 == null) goto L66;
        if (r3.intValue() != 9) goto L66;
        r24 = SourceEntry.SE_DATE_LIST;
    L66:
        if (r3 != null) goto L69;
    L71:
        if (r3 != null) goto L74;
    L82:
        r15 = 42;
        goto L37
    L74:
        if (r3.intValue() != 14) goto L82;
        EnterParam.b r25 = r2.Z(148);
        com.yy.appbase.recommend.bean.i r26 = r9.a().getFamilyUserInfo();
        if (r26 == null) goto L80;
        Long r27 = r26.f();
        if (r27 == null) goto L80;
        long r28 = r27.longValue();
    L81:
        r25.x0(r28);
    L80:
        r28 = 0;
        goto L81
    L69:
        if (r3.intValue() != 10) goto L71;
        r24 = SourceEntry.SE_KTV_LIST;
        goto L58
    L30:
        if (r3.intValue() != 1) goto L32;
        r2.Z(33);
        r2.z0(true);
        goto L83
    L26:
        r3 = null;
        goto L27
    L15:
        r6 = null;
        goto L16
    L11:
        r8 = null;
        goto L12
    L109:
        if ((r19 instanceof r0) == false) goto L254;
        StringBuilder r29 = new StringBuilder();
        r29.append("OnTabGroupChannelClick");
        r0 r30 = (r0) r19;
        r29.append(r30.a().getId());
        com.yy.appbase.useractionstat.b.k(r29.toString(), "", "", "");
        EnterParam.b r31 = EnterParam.of(r30.a().getId());
        r31.o0("ROOM_LIST_EVENT", d0.a.e(r30));
        com.yy.appbase.recommend.bean.p r32 = r30.d();
        if (r32 == null) goto L113;
        Long r33 = Long.valueOf(r32.k());
    L114:
        r31.o0("tab_id", r33);
        com.yy.appbase.recommend.bean.p r34 = r30.d();
        if (r34 == null) goto L117;
        Integer r35 = Integer.valueOf(r34.q());
    L118:
        r31.o0("tab_type", r35);
        h1 r36 = new h1();
        String r37 = r30.a().getToken();
        String r110 = "";
        if (r37 == null) goto L122;
        r110 = r37;
    L122:
        r36.b(r110);
        Unit r38 = Unit.a;
        r31.o0("from_recommend_info", r36);
        if (r20 == null) goto L126;
        r31.p0(r20);
    L126:
        if ((r30.b() instanceof com.yy.hiyo.channel.module.recommend.base.bean.k) == false) goto L130;
        int r39 = 36;
    L128:
        r31.Z(r39);
    L229:
        if ((r30.a() instanceof y0) == false) goto L231;
        r31.o0("is_live", Boolean.TRUE);
    L231:
        r31.o0("pluginType", Integer.valueOf(r30.a().getPluginType()));
        com.yy.appbase.recommend.bean.p r40 = r30.d();
        if (r40 == null) goto L234;
        Integer r41 = Integer.valueOf(r40.p());
    L235:
        if (r41 != null) goto L238;
    L240:
        if (r41 != null) goto L243;
    L245:
        FirstEntType r42 = FirstEntType.UNKNOWN;
    L246:
        com.yy.appbase.recommend.bean.p r43 = r30.d();
        if (r43 == null) goto L252;
        String r44 = Long.valueOf(r43.k()).toString();
        if (r44 == null) goto L252;
        r11 = r44;
    L252:
        r31.a0(new EntryInfo(r42, r11, b0.a.e(r30.b())));
        EnterParam r45 = r31.V();
        Intrinsics.checkNotNullExpressionValue(r45, "enterParamBuilder.build()");
        com.yy.appbase.recommend.bean.c r46 = r30.a();
        com.yy.appbase.recommend.bean.p r47 = r30.d();
        String r48 = null;
        int r49 = 8;
    L256:
        Object r50 = null;
    L257:
        ef(this, r45, r46, r47, r48, r49, r50);
        return;
    L243:
        if (r41.intValue() != 1) goto L245;
        r42 = FirstEntType.LIVE_TAB;
        goto L246
    L238:
        if (r41.intValue() != 0) goto L240;
        r42 = FirstEntType.PARTY_TAB;
        goto L246
    L234:
        r41 = null;
        goto L235
    L130:
        if ((r30.b() instanceof com.yy.hiyo.channel.module.recommend.base.bean.t) == false) goto L137;
        r31.Z(33);
        r31.k0(true);
        com.yy.hiyo.channel.module.recommend.base.bean.n r51 = r30.b();
        if (r51 == null) goto L134;
        Object r52 = Long.valueOf(r51.c());
    L135:
        String r53 = "group_style4_module_id";
    L142:
        r31.o0(r53, r52);
        goto L229
    L134:
        r52 = null;
        goto L135
    L137:
        if ((r30.b() instanceof o0) == false) goto L140;
        r39 = 48;
        goto L128
    L140:
        if ((r30.b() instanceof t0) == false) goto L144;
        r31.Z(52);
        r52 = Long.valueOf(r30.a().getOwnerUid());
        r53 = "party_master_uid";
        goto L142
    L144:
        if ((r30.b() instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L148;
        SourceEntry r54 = SourceEntry.SE_FRIEND_SQUARE;
    L146:
        r39 = r54.getValue();
        goto L128
    L148:
        if ((r30.b() instanceof com.yy.hiyo.channel.module.recommend.base.bean.f) == false) goto L155;
        i0 r55 = (i0) ServiceManagerProxy.getService(i0.class);
        RoomTabItemExtra r56 = r30.a().getRoomTabItemExtra();
        if (r56 == null) goto L152;
        String r111 = r56.cp_h5_price_jump_url;
    L153:
        r55.nO(r111);
        return;
    L152:
        r111 = null;
        goto L153
    L155:
        com.yy.appbase.recommend.bean.p r57 = r30.d();
        if (r57 != null) goto L158;
    L160:
        boolean r58 = false;
    L161:
        if (r58 == false) goto L163;
        r39 = 33;
        goto L128
    L163:
        com.yy.appbase.recommend.bean.p r59 = r30.d();
        if (r59 != null) goto L166;
    L168:
        boolean r60 = false;
    L169:
        if (r60 == false) goto L171;
        r39 = 34;
        goto L128
    L171:
        com.yy.appbase.recommend.bean.p r61 = r30.d();
        if (r61 != null) goto L174;
    L176:
        boolean r62 = false;
    L177:
        if (r62 == false) goto L181;
        r31.Z(38);
        r31.o0("key_radio_owner_uid", Long.valueOf(r30.a().getOwnerUid()));
        r31.o0("key_radio_owner_nick", r30.a().getOwnerNick());
        r31.o0("key_radio_owner_avatar", r30.a().getOwnerAvatar());
        if ((r30.a() instanceof y0) == false) goto L229;
        r52 = Boolean.TRUE;
        r53 = "from_radio_video";
        goto L142
    L181:
        com.yy.appbase.recommend.bean.p r63 = r30.d();
        if (r63 != null) goto L184;
    L186:
        boolean r64 = false;
    L187:
        if (r64 == false) goto L189;
        r54 = SourceEntry.SE_CHAT_LIST;
        goto L146
    L189:
        com.yy.appbase.recommend.bean.p r65 = r30.d();
        if (r65 != null) goto L192;
    L194:
        boolean r66 = false;
    L195:
        if (r66 == false) goto L197;
        r54 = SourceEntry.SE_DATE_LIST;
        goto L146
    L197:
        com.yy.appbase.recommend.bean.p r67 = r30.d();
        if (r67 != null) goto L200;
    L202:
        boolean r68 = false;
    L203:
        if (r68 == false) goto L205;
        r54 = SourceEntry.SE_KTV_LIST;
        goto L146
    L205:
        com.yy.appbase.recommend.bean.p r69 = r30.d();
        if (r69 != null) goto L208;
    L210:
        boolean r70 = false;
    L211:
        if (r70 == false) goto L213;
        r39 = 15;
        goto L128
    L213:
        com.yy.appbase.recommend.bean.p r71 = r30.d();
        if (r71 != null) goto L216;
    L218:
        boolean r112 = false;
    L219:
        if (r112 == false) goto L227;
        EnterParam.b r72 = r31.Z(148);
        com.yy.appbase.recommend.bean.i r73 = r30.a().getFamilyUserInfo();
        if (r73 == null) goto L225;
        Long r74 = r73.f();
        if (r74 == null) goto L225;
        long r75 = r74.longValue();
    L226:
        r72.x0(r75);
    L225:
        r75 = 0;
        goto L226
    L227:
        r39 = 42;
        goto L128
    L216:
        if (r71.q() != 14) goto L218;
        r112 = true;
        goto L219
    L208:
        if (r69.q() != 6) goto L210;
        r70 = true;
        goto L211
    L200:
        if (r67.q() != 10) goto L202;
        r68 = true;
        goto L203
    L192:
        if (r65.q() != 9) goto L194;
        r66 = true;
        goto L195
    L184:
        if (r63.q() != 8) goto L186;
        r64 = true;
        goto L187
    L174:
        if (r61.q() != 5) goto L176;
        r62 = true;
        goto L177
    L166:
        if (r59.q() != 2) goto L168;
        r60 = true;
        goto L169
    L158:
        if (r57.q() != 1) goto L160;
        r58 = true;
        goto L161
    L117:
        r35 = null;
        goto L118
    L113:
        r33 = null;
        goto L114
    L254:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.e0) == false) goto L259;
        com.yy.appbase.useractionstat.b.k("OnPartyCardModuleItemClick", "", "", "");
        com.yy.hiyo.channel.module.recommend.v2.common.e0 r76 = (com.yy.hiyo.channel.module.recommend.v2.common.e0) r19;
        EnterParam.b r77 = EnterParam.of(r76.a().a());
        r76.a();
        r77.Z(44);
        r77.o0("ROOM_LIST_EVENT", d0.a.b(r76));
        r45 = r77.V();
        Intrinsics.checkNotNullExpressionValue(r45, "enterParamBuilder.build()");
        r46 = null;
        r47 = null;
        r48 = null;
        r49 = 12;
        goto L256
    L259:
        if ((r19 instanceof k0) == false) goto L263;
        RoomTrack r78 = RoomTrack.INSTANCE;
        k0 r79 = (k0) r19;
        r78.reportContentClick(d0.a.j(r79.d(), r79.a(), r79.c(), true));
        r78.reportBannerClick(r79.b().a(), r79.b().b());
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.k(r79.b().b());
        String r80 = r79.b().b();
    L261:
        com.yy.appbase.useractionstat.b.k(r80, "", "", "");
        return;
    L263:
        if ((r19 instanceof com.yy.appbase.recommend.common.b) == false) goto L266;
        com.yy.appbase.recommend.common.b r81 = (com.yy.appbase.recommend.common.b) r19;
        RoomTrack.INSTANCE.reportBannerShow(r81.a().a(), r81.a().b());
        return;
    L266:
        if ((r19 instanceof j0) == false) goto L269;
        com.yy.appbase.useractionstat.b.k("OnRankingClick", "", "", "");
        com.yy.hiyo.channel.module.recommend.v2.common.b.h(com.yy.hiyo.channel.module.recommend.v2.common.b.a, Boolean.valueOf(((j0) r19).a()), null, 2, null);
        return;
    L269:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.g) == false) goto L278;
        int r82 = ((com.yy.hiyo.channel.module.recommend.v2.common.g) r19).a();
        if (r82 != 1) goto L273;
    L276:
        RoomTrack.INSTANCE.onFamilyBannerShow(r13);
        return;
    L273:
        if (r82 == 14) goto L275;
        r13 = "0";
        goto L276
    L275:
        r13 = "2";
        goto L276
    L278:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.f) == false) goto L296;
        RoomTrack r83 = RoomTrack.INSTANCE;
        com.yy.hiyo.channel.module.recommend.v2.common.f r84 = (com.yy.hiyo.channel.module.recommend.v2.common.f) r19;
        r83.reportContentClick(d0.a.j(r84.c(), r84.a(), r84.b(), true));
        com.yy.appbase.recommend.bean.p r85 = r84.c();
        if (r85 == null) goto L282;
        Integer r86 = Integer.valueOf(r85.q());
    L283:
        if (r86 != null) goto L286;
    L288:
        if (r86 != null) goto L291;
    L293:
        r13 = "0";
    L294:
        com.yy.appbase.useractionstat.b.k("OnFamilyEntrance" + r84.a().q(), "", "", "");
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.k(r84.a().q());
        r83.onFamilyBannerClick(r13);
        return;
    L291:
        if (r86.intValue() != 14) goto L293;
        r13 = "2";
        goto L294
    L286:
        if (r86.intValue() != 1) goto L288;
    L282:
        r86 = null;
        goto L283
    L296:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.t0) == false) goto L329;
        com.yy.hiyo.channel.module.recommend.v2.common.t0 r87 = (com.yy.hiyo.channel.module.recommend.v2.common.t0) r19;
        RoomTrack.INSTANCE.reportContentClick(d0.a.j(r87.c(), r87.a(), r87.b(), true));
        if ((r87.a() instanceof x0) == false) goto L311;
        com.yy.appbase.recommend.bean.p r88 = r87.c();
        if (r88 == null) goto L311;
        List<com.yy.appbase.recommend.bean.p> r89 = com.yy.hiyo.channel.module.recommend.v6.f.a.u(r88.p());
        if (r89 == null) goto L311;
        Iterator<T> r90 = r89.iterator();
        com.yy.appbase.recommend.bean.p r113 = null;
    L305:
        if (r90.hasNext() == false) goto L310;
        com.yy.appbase.recommend.bean.p r91 = (com.yy.appbase.recommend.bean.p) r90.next();
        if (r91.d() != ECategory.EShowGlobalLive.getValue()) goto L305;
        if (r113 != null) goto L305;
        r113 = r91;
        goto L305
    L310:
        Unit r92 = Unit.a;
    L312:
        if (r113 == null) goto L314;
        af(this, r113.q(), r113.k(), 0, 0, 12, null);
    L315:
        RoomTrack r93 = RoomTrack.INSTANCE;
        com.yy.appbase.recommend.bean.p r94 = r87.c();
        if (r94 == null) goto L318;
        int r95 = r94.q();
    L319:
        b0 r96 = b0.a;
        r93.reportGroupMoreClick(r95, r96.d(r87.a()));
        String r97 = r96.d(r87.a());
        String r98 = String.valueOf(r87.a().c());
        com.yy.appbase.recommend.bean.p r99 = r87.c();
        if (r99 == null) goto L322;
        Object r100 = Integer.valueOf(r99.p());
    L323:
        String r101 = String.valueOf(r100);
        com.yy.appbase.recommend.bean.p r102 = r87.c();
        if (r102 == null) goto L326;
        Object r103 = Long.valueOf(r102.k());
    L327:
        r93.reportChannelPgMoreClick(r97, r98, r101, String.valueOf(r103));
        StringBuilder r104 = new StringBuilder();
        r104.append("OnTabGroupMoreClick");
        r104.append(r96.d(r87.a()));
    L346:
        r80 = r104.toString();
        goto L261
    L326:
        r103 = "";
        goto L327
    L322:
        r100 = "";
        goto L323
    L318:
        r95 = 0;
        goto L319
    L314:
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.j(r87.a());
    L311:
        r113 = null;
        goto L312
    L329:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.h0) == false) goto L348;
        com.yy.hiyo.channel.module.recommend.v2.common.h0 r105 = (com.yy.hiyo.channel.module.recommend.v2.common.h0) r19;
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.l(r105.b(), r105.c(), r105.a());
        if (r105.b().d() != 0) goto L339;
        RoomTrack r106 = RoomTrack.INSTANCE;
        GameInfo r107 = r105.b().a();
        if (r107 == null) goto L335;
        String r108 = r107.gid;
    L336:
        if (r108 != null) goto L338;
        r108 = "";
    L338:
        r106.reportQuickJoinFixentranceClick(r108);
        goto L339
    L335:
        r108 = null;
    L339:
        r104 = new StringBuilder();
        r104.append("OnQuickJoinGameClick");
        GameInfo r109 = r105.b().a();
        if (r109 == null) goto L342;
        String r114 = r109.gid;
    L343:
        if (r114 != null) goto L345;
        r114 = "";
    L345:
        r104.append(r114);
        goto L346
    L342:
        r114 = null;
        goto L343
    L348:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.i0) == false) goto L351;
        com.yy.hiyo.channel.module.recommend.v2.common.i0 r115 = (com.yy.hiyo.channel.module.recommend.v2.common.i0) r19;
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.m(r115.b(), r115.c(), r115.a());
        r80 = "OnQuickJoinV2Click";
        goto L261
    L351:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.k) == false) goto L354;
        com.yy.hiyo.channel.module.recommend.v2.common.b.a.i();
        RoomTrack.INSTANCE.reportFollowRemindClick("");
        r80 = "OnFollowReminderMoreClick";
        goto L261
    L354:
        if ((r19 instanceof p0) == false) goto L360;
        p0 r116 = (p0) r19;
        EnterParam.b r117 = EnterParam.of(r116.b().b());
        r117.Z(11);
        r117.o0("ROOM_LIST_EVENT", d0.a.d(r116));
        r117.o0("follow_uid", Long.valueOf(r116.b().i()));
        if (r20 == null) goto L358;
        r117.p0(r20);
    L358:
        r117.o0("pluginType", Integer.valueOf(r116.b().h()));
        EnterParam r118 = r117.V();
        Intrinsics.checkNotNullExpressionValue(r118, "enterParamBuilder.build()");
        df(r118, null, null, r116.b().a());
        RoomTrack.INSTANCE.reportFollowRemindClick(b0.a.c(r116.b()));
        r80 = "OnTabFollowReminderItemClick";
        goto L261
    L360:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.o0) == false) goto L364;
        RoomTrack r119 = RoomTrack.INSTANCE;
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r120 = d0.a.g((com.yy.hiyo.channel.module.recommend.v2.common.o0) r19);
    L362:
        r119.reportContentShowRoom(r120);
        return;
    L364:
        if ((r19 instanceof s0) == false) goto L367;
        r119 = RoomTrack.INSTANCE;
        r120 = d0.a.i((s0) r19);
        goto L362
    L367:
        if ((r19 instanceof q0) == false) goto L370;
        r119 = RoomTrack.INSTANCE;
        r120 = d0.a.h((q0) r19);
        goto L362
    L370:
        if ((r19 instanceof g0) == false) goto L373;
        RoomTrack.INSTANCE.reportPartyMasterModuleShow();
        return;
    L373:
        if ((r19 instanceof u0) == false) goto L380;
        RoomTrack r121 = RoomTrack.INSTANCE;
        u0 r122 = (u0) r19;
        r121.reportContentShowRoom(d0.a.l(r122));
        com.yy.appbase.recommend.bean.p r123 = r122.c();
        if (r123 == null) goto L377;
        int r124 = r123.q();
    L378:
        r121.reportAggEnterShow(r124, b0.a.d(r122.b()));
        return;
    L377:
        r124 = 0;
        goto L378
    L380:
        if ((r19 instanceof n0) == false) goto L390;
        RoomTrack r125 = RoomTrack.INSTANCE;
        n0 r126 = (n0) r19;
        String r127 = b0.a.g(r126.a().a());
        com.yy.appbase.recommend.bean.p r128 = r126.b();
        if (r128 == null) goto L384;
        Object r129 = Integer.valueOf(r128.p());
    L385:
        String r130 = String.valueOf(r129);
        com.yy.appbase.recommend.bean.p r131 = r126.b();
        Object r132 = "";
        if (r131 == null) goto L388;
        r132 = Long.valueOf(r131.k());
    L388:
        r125.reportChannelGuidanceShow(r127, r130, String.valueOf(r132));
        return;
    L384:
        r129 = "";
        goto L385
    L390:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.h) == false) goto L393;
        RoomTrack.INSTANCE.reportFollowRemindShow(b0.a.b(((com.yy.hiyo.channel.module.recommend.v2.common.h) r19).a().a()));
        return;
    L393:
        if ((r19 instanceof f0) == false) goto L396;
        com.yy.framework.core.v.r().a(com.yy.hiyo.channel.module.recommend.base.b.a);
        r80 = "OnPartyMasterHelpClick";
        goto L261
    L396:
        if ((r19 instanceof v0) == false) goto L406;
        v0 r133 = (v0) r19;
        EnterParam r134 = EnterParam.obtain(r133.a(), EnterParam.e.e);
        HashMap<String, Object> r135 = r134.extra;
        Intrinsics.checkNotNullExpressionValue(r135, "enterParam.extra");
        r135.put("pluginType", 15);
        com.yy.appbase.recommend.bean.p r136 = r133.b();
        if (r136 != null) goto L400;
    L404:
        Intrinsics.checkNotNullExpressionValue(r134, "enterParam");
        r45 = r134;
        r46 = null;
        r47 = null;
        r48 = null;
        r49 = 12;
        r50 = null;
        goto L257
    L400:
        if (r136.p() != 1) goto L402;
        FirstEntType r137 = FirstEntType.LIVE_TAB;
    L403:
        r134.entryInfo = new EntryInfo(r137, String.valueOf(r136.k()), "4");
        Unit r138 = Unit.a;
        goto L404
    L402:
        r137 = FirstEntType.PARTY_TAB;
        goto L403
    L406:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.z) == false) goto L409;
        EnterParam r139 = EnterParam.of(new com.yy.hiyo.channel.base.c("multivideo", 0, "")).Z(EnterParam.e.f).o0("pluginType", 15).V();
        Intrinsics.checkNotNullExpressionValue(r139, "enterParam");
        ef(this, r139, null, null, null, 12, null);
        RoomTrack.INSTANCE.reportVideoMatchClick(0);
        r80 = "OnMatchQuickJoinClick";
        goto L261
    L409:
        if ((r19 instanceof m0) == false) goto L444;
        com.yy.appbase.common.m<List<com.yy.appbase.recommend.bean.r>> r140 = com.yy.hiyo.channel.module.recommend.v6.f.a.a().f();
        if ((r140 instanceof com.yy.appbase.common.n) == false) goto L413;
        com.yy.appbase.common.n r141 = (com.yy.appbase.common.n) r140;
    L414:
        if (r141 == null) goto L442;
        List r142 = (List) r141.a();
        if (r142 == null) goto L442;
        Iterator r143 = r142.iterator();
    L419:
        if (r143.hasNext() == false) goto L441;
        com.yy.appbase.recommend.bean.r r144 = (com.yy.appbase.recommend.bean.r) r143.next();
        Iterator<T> r145 = r144.c().iterator();
    L422:
        if (r145.hasNext() == false) goto L429;
        Object r146 = r145.next();
        if (((com.yy.appbase.recommend.bean.p) r146).q() != ((m0) r19).a().a()) goto L426;
        boolean r147 = true;
    L427:
        if (r147 == false) goto L422;
    L431:
        if (((com.yy.appbase.recommend.bean.p) r146) == null) goto L419;
        m0 r148 = (m0) r19;
        jf(this, r144.d(), r148.a().a(), 0, 0, 12, null);
        RoomTrack r149 = RoomTrack.INSTANCE;
        String r150 = b0.a.g(r148.a().a());
        com.yy.appbase.recommend.bean.p r151 = r148.b();
        if (r151 == null) goto L435;
        Object r152 = Integer.valueOf(r151.p());
    L436:
        String r153 = String.valueOf(r152);
        com.yy.appbase.recommend.bean.p r154 = r148.b();
        if (r154 == null) goto L439;
        Object r155 = Long.valueOf(r154.k());
    L440:
        r149.reportChannelGuidanceClick(r150, r153, String.valueOf(r155));
        Unit r156 = Unit.a;
        goto L419
    L439:
        r155 = "";
        goto L440
    L435:
        r152 = "";
        goto L436
    L426:
        r147 = false;
        goto L427
    L429:
        r146 = null;
        goto L431
    L441:
        Unit r157 = Unit.a;
    L442:
        r80 = "OnTabChannelGuidanceClick";
        goto L261
    L413:
        r141 = null;
        goto L414
    L444:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.t) == false) goto L449;
        PartyTabView.f r158 = this.f;
        if (r158 == null) goto L536;
        com.yy.hiyo.channel.module.recommend.v2.common.t r159 = (com.yy.hiyo.channel.module.recommend.v2.common.t) r19;
        r158.b(r159.a(), r159.b());
        Unit r160 = Unit.a;
        return;
    L536:
        return;
    L449:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.y0) == false) goto L452;
        RoomTrack r161 = RoomTrack.INSTANCE;
        com.yy.hiyo.channel.module.recommend.v2.common.y0 r162 = (com.yy.hiyo.channel.module.recommend.v2.common.y0) r19;
        r161.reportContentClick(d0.a.j(r162.c(), r162.a(), r162.b(), true));
        Message r163 = Message.obtain();
        r163.what = com.yy.appbase.a.d.x0;
        r163.obj = r162.c();
        Bundle r164 = new Bundle();
        r164.putLong("module_id", r162.a().c());
        r163.setData(r164);
        com.yy.framework.core.v.r().v(r163);
        r161.reportPartyMasterModuleClick();
        r80 = "onPartyMasterGroupClick";
        goto L261
    L452:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.x0) == false) goto L455;
        com.yy.hiyo.channel.module.recommend.v2.common.x0 r165 = (com.yy.hiyo.channel.module.recommend.v2.common.x0) r19;
        RoomTrack.INSTANCE.reportContentClick(d0.a.j(r165.c(), r165.a(), r165.b(), true));
        Message r166 = Message.obtain();
        r166.what = com.yy.hiyo.channel.b.s;
        r166.setData(new Bundle());
        com.yy.framework.core.v.r().v(r166);
        com.yy.hiyo.channel.base.hiido.a.a.p(2);
        r80 = "onListenTogetherClick";
        goto L261
    L455:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.s) == false) goto L477;
        RoomTrack r167 = RoomTrack.INSTANCE;
        com.yy.hiyo.channel.module.recommend.v2.common.s r168 = (com.yy.hiyo.channel.module.recommend.v2.common.s) r19;
        r167.reportContentClick(d0.a.j(r168.c(), r168.a(), r168.b(), true));
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.c) == false) goto L475;
        String r169 = r168.a().t();
        if (r169 != null) goto L461;
    L464:
        boolean r170 = true;
    L465:
        if (r170 == false) goto L473;
        Message r171 = Message.obtain();
        r171.what = com.yy.appbase.a.r.a;
        FirstEntType r172 = FirstEntType.PARTY_TAB;
        com.yy.appbase.recommend.bean.p r173 = r168.c();
        if (r173 == null) goto L472;
        String r174 = Long.valueOf(r173.k()).toString();
        if (r174 == null) goto L472;
        r11 = r174;
    L472:
        r171.obj = new EntryInfo(r172, r11, b0.a.d(r168.a()));
        com.yy.framework.core.v.r().v(r171);
    L474:
        r167.reportMlbbGangupClick(((com.yy.hiyo.channel.module.recommend.v2.common.c) r19).f());
        return;
    L473:
        rf(this, r168.a().t());
        goto L474
    L461:
        if (r169.length() == 0) goto L464;
        r170 = false;
        goto L465
    L475:
        rf(this, r168.a().t());
        r80 = "OnH5DetailGroupClick";
        goto L261
    L477:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.d) == false) goto L480;
        RoomTrack.INSTANCE.reportMlbbGangupShow(((com.yy.hiyo.channel.module.recommend.v2.common.d) r19).a());
        return;
    L480:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.o) == false) goto L502;
        com.yy.appbase.useractionstat.b.k("OnGroupFriendBroadcastClick", "", "", "");
        com.yy.hiyo.channel.module.recommend.v2.common.o r175 = (com.yy.hiyo.channel.module.recommend.v2.common.o) r19;
        EnterParam r176 = EnterParam.obtain(r175.b().cid, SourceEntry.SE_FRIEND_BROADCAST.getValue());
        com.yy.appbase.recommend.bean.p r177 = r175.c();
        if (r177 == null) goto L484;
        Integer r178 = Integer.valueOf(r177.p());
    L485:
        if (r178 != null) goto L488;
    L490:
        if (r178 != null) goto L493;
    L495:
        FirstEntType r179 = FirstEntType.UNKNOWN;
    L496:
        com.yy.appbase.recommend.bean.p r180 = r175.c();
        if (r180 == null) goto L499;
        String r181 = Long.valueOf(r180.k()).toString();
    L500:
        r176.entryInfo = new EntryInfo(r179, r181, b0.a.e(r175.a()));
        r176.brctPublishId = r175.b().publish_id;
        Intrinsics.checkNotNullExpressionValue(r176, "enterParam");
        ef(this, r176, null, null, null, 12, null);
        com.yy.hiyo.channel.module.recommend.friendbroadcast.c0 r182 = com.yy.hiyo.channel.module.recommend.friendbroadcast.c0.a;
        Long r183 = r175.b().uinfo.uid;
        Intrinsics.checkNotNullExpressionValue(r183, "event.publishedItem.uinfo.uid");
        r182.c("reco_page_tracing_broadcast_click", r183.longValue());
        return;
    L499:
        r181 = null;
        goto L500
    L493:
        if (r178.intValue() != 1) goto L495;
        r179 = FirstEntType.LIVE_TAB;
        goto L496
    L488:
        if (r178.intValue() != 0) goto L490;
        r179 = FirstEntType.PARTY_TAB;
        goto L496
    L484:
        r178 = null;
        goto L485
    L502:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.w) == false) goto L505;
        com.yy.hiyo.channel.module.recommend.v2.common.w r184 = (com.yy.hiyo.channel.module.recommend.v2.common.w) r19;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r184.c());
        RoomTrack.INSTANCE.reportContentClick(d0.a.j(r184.d(), r184.a(), r184.b(), true));
        return;
    L505:
        if ((r19 instanceof com.yy.hiyo.channel.module.recommend.v2.common.x) == false) goto L542;
        r119 = RoomTrack.INSTANCE;
        r120 = d0.a.k((com.yy.hiyo.channel.module.recommend.v2.common.x) r19);
        goto L362
    }

    @NotNull
    public final androidx.lifecycle.t<com.yy.hiyo.channel.module.recommend.v6.b> nf() {
        return this.c;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        UnifyConfig.INSTANCE.unregisterListener(BssCode.SOCIAL_MATCH, this.h);
        this.f = null;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onInit(@NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.hiyo.channel.module.recommend.v2.data.l.a.c();
        UnifyConfig.INSTANCE.registerListener(BssCode.SOCIAL_MATCH, this.h);
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.v2.data.n pf() {
        return this.g;
    }

    public final void tf(@NotNull DeepLinkChannelParam r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        cf(r3.getTargetChannelTopBar());
        com.yy.hiyo.channel.module.recommend.v6.f.a.a().k(new f(this, r3));
    }

    public final void uf(@Nullable PartyTabView.f r1) {
        this.f = r1;
    }
}
