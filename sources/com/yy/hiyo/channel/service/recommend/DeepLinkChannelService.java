package com.yy.hiyo.channel.service.recommend;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.appbase.recommend.bean.p;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.y1;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.RecommendChannel;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.base.service.d0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.amongus.GetTeamUpAutoEnterChannelReq;
import net.ihago.channel.srv.mgr.ChannelStatus;
import net.ihago.room.api.rrec.DeepLinkParam;
import net.ihago.room.api.rrec.DeepLinkParamRoomType;
import net.ihago.room.api.rrec.DeepLinkParamSexType;
import net.ihago.room.api.rrec.DeepLinkParamType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DeepLinkChannelService implements c0 {

    @NotNull
    public static final a d = null;

    @Nullable
    private DeepLinkParam a;
    private boolean b;

    @NotNull
    private final t<String> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<RecommendChannel> {
        final /* synthetic */ Function1<String, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super String, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(RecommendChannel r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("DeepLinkChannelService", "getRecommendCampRoom request fail. errorCode:%d,msg:%s", new Object[]{Integer.valueOf(r2), r3});
            this.a.invoke(null);
        }

        public void a(@Nullable RecommendChannel r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            Object[] r6 = new Object[1];
            String r0 = null;
            if (r4 == null) goto L5;
            String r1 = r4.getChannelId();
        L6:
            r6[0] = r1;
            m.l("DeepLinkChannelService", "getRecommendCampRoom request success, channel:%s", r6);
            Function1<String, Unit> r7 = this.a;
            if (r4 == null) goto L9;
            r0 = r4.getChannelId();
        L9:
            r7.invoke(r0);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public c(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class e implements d0 {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.appbase.deeplink.data.c b;
        final /* synthetic */ Ref$LongRef c;

        e(String r1, com.yy.appbase.deeplink.data.c r2, Ref$LongRef r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d0
        public void onFinish() {
            String r1 = this.a;
            if (Intrinsics.c(r1, "room") == false) goto L7;
            DeepLinkChannelParam r2 = new DeepLinkChannelParam(false, Long.valueOf(this.b.d()), this.a, 1, 5, true, this.c.element, false, this.b.b(), this.b.a(), this.b.e(), 0, 0, null, null, false, 0, 0, 260225, null);
        L5:
            DeepLinkChannelParam r5 = r2;
            ((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.f.class)).Lo().setFocusTabEvent(new com.yy.hiyo.channel.module.recommend.base.d(1, 0, r5, null, 10, null));
            return;
        L7:
            if (Intrinsics.c(r1, "guide") == false) goto L9;
            r2 = new DeepLinkChannelParam(true, null, this.a, 1, 5, true, this.c.element, false, this.b.b(), this.b.a(), this.b.e(), 0, 0, null, null, false, 0, 0, 260226, null);
            goto L5
        L9:
            r2 = new DeepLinkChannelParam(false, null, this.a, 1, 5, true, this.c.element, false, this.b.b(), this.b.a(), this.b.e(), 0, 0, null, null, false, 0, 0, 260227, null);
            goto L5
        }
    }

    public static final class f implements com.yy.appbase.common.f<List<? extends p>> {
        final /* synthetic */ d0 a;

        f(d0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.d("DeepLinkChannelService", "toSortedChannelList requestSorted fail.code:%s,msg:%s", new Object[]{Long.valueOf(r2), r4});
            this.a.onFinish();
        }

        public void b(@Nullable List<p> r1) {
            this.a.onFinish();
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends p> r1) {
            b(r1);
        }
    }

    @SourceDebugExtension
    public static final class g<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public g(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class h<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public h(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.d.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    static {
        d = new a(null);
    }

    public DeepLinkChannelService() {
        this.c = new t();
        this.b = d1.g("key_from_radio_deep_link", false);
    }

    public static final /* synthetic */ t b(DeepLinkChannelService r0) {
        return r0.c;
    }

    public static final /* synthetic */ void c(DeepLinkChannelService r0, String r1, Uri r2) {
        r0.n(r1, r2);
    }

    public static final /* synthetic */ void d(DeepLinkChannelService r0) {
        r0.p();
    }

    private final void e(int r8, Function1<? super String, Unit> r9) {
        f(r8, false, SourceEntry.SE_SPECIFIC_TYPE_CHANNEL_DDL.getValue(), "camp_unity_3d", new b(r9));
    }

    private final void f(int r7, boolean r8, int r9, String r10, com.yy.appbase.callback.b<RecommendChannel> r11) {
        DeepLinkRecommendChannelModel.a.b(r7, r8, r9, r10, r11);
    }

    private final void h(final Uri r2, boolean r3, final int r4, String r5) {
        m.l("DeepLinkChannelService", "jumpToVoiceRoomList from :%s,showFingerGuide:%s, id:%s", new Object[]{r2, Boolean.valueOf(r3), Integer.valueOf(r4)});
        ServiceManagerProxy.b(new c(new DeepLinkChannelService$jumpToChannelList$1(this, r2, r4)));
    }

    static /* synthetic */ void i(DeepLinkChannelService r0, Uri r1, boolean r2, int r3, String r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = -1;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = null;
    L11:
        r0.h(r1, r2, r3, r4);
    }

    private final void l(d0 r9, com.yy.hiyo.channel.module.recommend.base.bean.d r10) {
        com.yy.hiyo.channel.module.recommend.base.m.a.a(((com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.getService(com.yy.hiyo.channel.module.recommend.base.f.class)).ri(), new f(r9), false, false, r10, 6, null);
    }

    private final void n(String r4, Uri r5) {
        EntryInfo r0 = new EntryInfo(FirstEntType.DDL, "-1", r5.toString());
        EnterParam r6 = EnterParam.of(r4).Z(SourceEntry.SE_SPECIFIC_TYPE_CHANNEL_DDL.getValue()).o0("pluginType", 19).o0("team_up_gid", "camp_unity_3d").o0("key_enter_football", Boolean.TRUE).a0(r0).V();
        com.yy.appbase.service.c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L8;
        com.yy.hiyo.channel.base.t r8 = (com.yy.hiyo.channel.base.t) r7.U(com.yy.hiyo.channel.base.t.class);
        if (r8 == null) goto L9;
        r8.zd(r6);
        return;
    L9:
        return;
    }

    private final void p() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.M0;
        Bundle r1 = new Bundle();
        r1.putString("gid", "camp_unity_3d");
        r1.putBoolean("sceneUpgrade", false);
        r1.putBoolean("skipConfirm", true);
        r1.putBoolean("key_enter_football", true);
        r0.setData(r1);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    @Nullable
    public synchronized String CM() {
        monitor-enter(this);
        String r0 = this.c.f();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void F8() {
        ServiceManagerProxy.b(new d(DeepLinkChannelService$jumpToDefaultChannelList$1.INSTANCE));
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void H3() {
        Message r0 = new Message();
        r0.what = com.yy.appbase.a.g.a;
        r0.setData(new Bundle());
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void MM(@NotNull final Uri r4) {
        Intrinsics.checkNotNullParameter(r4, "uri");
        m.l("DeepLinkChannelService", "toCampRoom, uri:%s", new Object[]{r4});
        int r0 = p1.V(r4.getQueryParameter("catId"));
        if (r0 <= 0) goto L5;
        e(r0, new DeepLinkChannelService$toCampRoom$1(this, r4));
        return;
    L5:
        p();
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void Ny(@NotNull final Uri r3) {
        Intrinsics.checkNotNullParameter(r3, "uri");
        this.c.q(r3.toString());
        ServiceManagerProxy.b(new g(new DeepLinkChannelService$toChannelList$1(r3)));
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void Ti(@Nullable Uri r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        t<String> r0 = this.c;
        String r1 = r13.toString();
        if (r1 != null) goto L7;
        r1 = "";
    L7:
        r0.q(r1);
        d1.u("key_from_radio_deep_link", true);
        this.b = true;
        String r2 = r13.getQueryParameter("type");
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return;
    L10:
        com.yy.appbase.deeplink.data.c r3 = new com.yy.appbase.deeplink.data.c(p1.S(r13.getQueryParameter("useGoodAnchor")), p1.W(r13.getQueryParameter("roomType"), -1), p1.W(r13.getQueryParameter("sex"), -1), p1.X(r13.getQueryParameter("tagId")), p1.X(r13.getQueryParameter("uid")));
        Ref$LongRef r4 = new Ref$LongRef();
        long r5 = p1.X(r13.getQueryParameter("tabId"));
        r4.element = r5;
        if (r5 > 0) goto L14;
        r4.element = -1;
    L14:
        if (Intrinsics.c(r2, "room") == false) goto L16;
        DeepLinkParamType r14 = DeepLinkParamType.DEEP_LINK_ENTER_ROOM;
    L17:
        int r15 = r14.getValue();
        DeepLinkParam.Builder r16 = new DeepLinkParam.Builder().type(Integer.valueOf(r15)).uid(Long.valueOf(r3.d())).content_tag_id(Long.valueOf(r3.c())).use_good_anchor(Boolean.valueOf(r3.e()));
        if (r3.b() != DeepLinkParamSexType.DEEP_LINK_SEX_TYPE_FEMALE.getValue()) goto L20;
    L21:
        r16.sex_type(Integer.valueOf(r3.b()));
    L23:
        if (r3.a() != DeepLinkParamRoomType.DEEP_LINK_ROOM_TYPE_JOINMIC.getValue()) goto L25;
    L26:
        r16.room_type(Integer.valueOf(r3.a()));
    L27:
        this.a = r16.build();
        this.b = false;
        e r17 = new e(r2, r3, r4);
        com.yy.hiyo.channel.module.recommend.base.bean.d r6 = new com.yy.hiyo.channel.module.recommend.base.bean.d();
        r6.m(true);
        r6.p(this.a);
        Unit r7 = Unit.a;
        l(r17, r6);
        return;
    L25:
        if (r3.a() != DeepLinkParamRoomType.DEEP_LINK_ROOM_TYPE_PK.getValue()) goto L27;
    L20:
        if (r3.b() != DeepLinkParamSexType.DEEP_LINK_SEX_TYPE_MALE.getValue()) goto L23;
    L16:
        r14 = DeepLinkParamType.DEEP_LINK_TAB_LIST;
        goto L17
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void UG(@NotNull u<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "observer");
        this.c.k(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void Uc(@NotNull final Uri r4) {
        Intrinsics.checkNotNullParameter(r4, "uri");
        m.l("DeepLinkChannelService", "toPartyGameList, uri:%s", new Object[]{r4});
        ServiceManagerProxy.b(new h(new DeepLinkChannelService$toGuideQuickJoin$1(this, r4)));
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void Y9(@NotNull final String r4, final boolean r5, @Nullable final EntryInfo r6, @Nullable final com.yy.appbase.callback.b<String> r7) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        GetTeamUpAutoEnterChannelReq r0 = new GetTeamUpAutoEnterChannelReq.Builder().gid(r4).not_join_apply(Boolean.valueOf(r5)).build();
        r.o().H(r0, new DeepLinkChannelService$jumpToTeamUpChannel$1(r4, r6, r5, r7));
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void cK(@Nullable Uri r2, @Nullable Object r3) {
        if (r2 == null) goto L5;
        new StrategyChannel().e(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public synchronized void e6(@Nullable String r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (Intrinsics.c(this.c.f(), r2) == true) goto L6;
        this.c.n(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void e8(@NotNull Uri r8, @Nullable com.yy.appbase.callback.b<String> r9) {
        Intrinsics.checkNotNullParameter(r8, "uri");
        String r0 = r8.getQueryParameter("gid");
        r8.getQueryParameter("ddl_source");
        if (p1.E(r0) == true) goto L5;
        boolean r1 = p1.S(r8.getQueryParameter("directToChannel"));
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.l.C().getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L15;
        if (r1 == true) goto L15;
        y1.b.b();
        return;
    L15:
        FirstEntType r4 = FirstEntType.DDL;
        EntryInfo r3 = new EntryInfo(r4, "-1", r8.toString());
        if (r8.getBooleanQueryParameter("fromH5", false) == false) goto L20;
        FirstEntType r10 = FirstEntType.H5;
    L18:
        r3.setFirstEntType(r10);
    L29:
        Intrinsics.e(r0);
        Y9(r0, r1, r3, r9);
        return;
    L20:
        if (r8.getBooleanQueryParameter("fromPush", false) == false) goto L23;
        r10 = FirstEntType.PUSH;
        goto L18
    L23:
        if (r8.getBooleanQueryParameter("fromBuy", false) == false) goto L26;
        r10 = FirstEntType.BUY;
        goto L18
    L26:
        if (TextUtils.isEmpty(r8.toString()) == false) goto L28;
        r10 = FirstEntType.UNKNOWN;
        goto L18
    L28:
        r3.setFirstEntType(r4);
        goto L29
    L5:
        if (com.yy.base.utils.g.e() == true) goto L9;
        m.w("DeepLinkChannelService", "toTeamUpChannel gid is empty", new Object[0]);
        return;
    L9:
        throw new IllegalArgumentException("toTeamUpChannel gid is empty");
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void f6() {
        this.a = null;
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void j3(@NotNull Uri r4) {
        Intrinsics.checkNotNullParameter(r4, "uri");
        j r0 = ((l) ServiceManagerProxy.c().U(l.class)).T0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.R2().yf().mode != 10) goto L7;
        int r1 = p1.N(r4.getQueryParameter("theme_id"));
        int r5 = p1.N(r4.getQueryParameter(RemoteMessageConst.FROM));
        ((com.yy.hiyo.channel.service.themeroom.e) r0.c3(com.yy.hiyo.channel.service.themeroom.e.class)).Ri(r1, r5);
        return;
    L7:
        ToastUtils.l(com.yy.base.g.b, R.string.plugin_act_current_modeunsupport);
        m.d("DeepLinkChannelService", "openThemeRoomActPanel, no chat room", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void mG(@Nullable final Uri r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        m.l("DeepLinkChannelService", "toSpecificTypeChannel,uri:%s", new Object[]{r13});
        final int r0 = p1.V(r13.getQueryParameter("type"));
        boolean r1 = r13.getBooleanQueryParameter("useRandomMatch", false);
        final int r9 = p1.V(r13.getQueryParameter("channel_entry"));
        String r2 = r13.getQueryParameter("gid");
        if (r2 != null) goto L7;
        r2 = "";
    L7:
        final int r7 = p1.V(r13.getQueryParameter("back_channel_list_while_interact"));
        final int r8 = p1.V(r13.getQueryParameter("fallback"));
        f(r0, r1, r9, r2, new DeepLinkChannelService$toSpecificTypeChannel$1(r0, r9, this, r13, r7, r8));
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void nv(@Nullable Integer r4, @NotNull com.yy.appbase.callback.b<RecommendChannel> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        DeepLinkRecommendChannelModel r0 = DeepLinkRecommendChannelModel.a;
        if (r4 != null) goto L6;
    L8:
        r0.a(r4, r5);
        return;
    L6:
        if (r4.intValue() != (-1)) goto L8;
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void oz(long r2, @NotNull com.yy.appbase.callback.b<ChannelStatus> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        DeepLinkRecommendChannelModel.a.c(r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public boolean qI() {
        if (this.b == false) goto L6;
        this.b = false;
        return true;
    L6:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void qK(@Nullable Uri r8) {
        if (r8 == null) goto L5;
        i(this, r8, false, 0, null, 14, null);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    public void v5(@Nullable Uri r11, @NotNull RecommendChannel r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r12, "channel");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_VOICE_ROOM_BY_DEEPLINK;
        Bundle r1 = new Bundle();
        if (TextUtils.isEmpty(r12.getChannelId()) == true) goto L5;
        r1.putString("roomId", r12.getChannelId());
    L5:
        if (r11 == null) goto L7;
        String r2 = r11.getQueryParameter("ddl_source");
        String r4 = r11.getQueryParameter("in_ddl_source");
        String r6 = r11.getQueryParameter("dl_param_1");
        r1.putParcelable("uri", r11);
        r1.putBoolean("isBackToList", r11.getBooleanQueryParameter("isBackToList", false));
        r1.putString("ddl_source", r2);
        r1.putString("in_ddl_source", r4);
        r1.putString("dl_param_1", r6);
        r1.putString("prop_id", r11.getQueryParameter("prop_id"));
        r1.putBoolean("priority_packet", r11.getBooleanQueryParameter("priority_packet", false));
        r1.putBoolean("openInputDialog", r11.getBooleanQueryParameter("openInputDialog", false));
        r1.putBoolean("openActPanel", r11.getBooleanQueryParameter("openActPanel", false));
        r1.putBoolean("openGiftPanel", r11.getBooleanQueryParameter("openGiftPanel", false));
        r1.putString("expandParam", r11.getQueryParameter("expandParam"));
        r1.putLong("selectedUid", p1.Q(r11.getQueryParameter("selectedUid"), 0));
        r1.putString("back_handle_uri", r11.getQueryParameter("back_handle_uri"));
    L7:
        r1.putInt("back_channel_list_while_interact", r14);
        if (r13 == (-1)) goto L10;
        r1.putInt("channel_entry", r13);
    L10:
        r0.setData(r1);
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.c0
    @Nullable
    public DeepLinkParam vA() {
        return this.a;
    }
}
