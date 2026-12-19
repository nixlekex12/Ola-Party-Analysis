package com.duowan.hiyo.soloshow;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.duowan.hiyo.soloshow.base.AvatarPoint;
import com.duowan.hiyo.soloshow.base.ProfileSetData;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import com.duowan.hiyo.soloshow.base.SoloSceneType;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.duowan.hiyo.soloshow.page.SoloShowMainPage;
import com.duowan.hiyo.soloshow.report.SoloShowReport;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.soloshow.EnterShowType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.AabDfmConfig;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.appbase.unifyconfig.config.u2;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.v;
import com.yy.hiyo.aab.DFM;
import com.yy.hiyo.aab.IDFMService;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.switchs.SetUserSwitchReq;
import net.ihago.base.srv.switchs.SetUserSwitchRsp;
import net.ihago.money.api.dressup.GetSuitRecListReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowService implements com.duowan.hiyo.soloshow.base.e {

    @NotNull
    public static final a p = null;

    @NotNull
    private final List<com.duowan.hiyo.soloshow.base.f> a;

    @Nullable
    private com.duowan.hiyo.soloshow.bean.a b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final Object h;

    @NotNull
    private final i i;

    @NotNull
    private final d j;

    @Nullable
    private Boolean k;

    @Nullable
    private Boolean l;

    @Nullable
    private Boolean m;

    @Nullable
    private Boolean n;

    @Nullable
    private Boolean o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[SoloShowType.values().length];
            r0[SoloShowType.OnlyEnterShow.ordinal()] = 1;     // Catch: NoSuchFieldError -> L24
        L54:
            r0[SoloShowType.EnterShowAndFashionShowIM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L25
        L62:
            r0[SoloShowType.EnterShowAndFashionShowProfile.ordinal()] = 3;     // Catch: NoSuchFieldError -> L26
        L42:
            r0[SoloShowType.OpenFashionShow.ordinal()] = 4;     // Catch: NoSuchFieldError -> L27
        L44:
            r0[SoloShowType.OpenAssetsShow.ordinal()] = 5;     // Catch: NoSuchFieldError -> L28
        L52:
            r0[SoloShowType.OpenDressUp.ordinal()] = 6;     // Catch: NoSuchFieldError -> L29
        L60:
            r0[SoloShowType.OpenMeTabShow.ordinal()] = 7;     // Catch: NoSuchFieldError -> L30
        L46:
            r0[SoloShowType.OpenDiyPage.ordinal()] = 8;     // Catch: NoSuchFieldError -> L31
        L56:
            r0[SoloShowType.OpenDressPvp.ordinal()] = 9;     // Catch: NoSuchFieldError -> L32
        L16:
            a = r0;
            int[] r1 = new int[SoloSceneType.values().length];
            r1[SoloSceneType.PARTY_3D.ordinal()] = 1;     // Catch: NoSuchFieldError -> L33
        L50:
            r1[SoloSceneType.PARTY_2D.ordinal()] = 2;     // Catch: NoSuchFieldError -> L34
        L58:
            r1[SoloSceneType.IM_1V1.ordinal()] = 3;     // Catch: NoSuchFieldError -> L35
        L64:
            r1[SoloSceneType.PARTY_2D_VOICE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L36
        L38:
            r1[SoloSceneType.PARTY_2D_VIBRATE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L37
        L22:
            b = r1;
        }
    }

    public static final class c implements com.yy.appbase.service.userguide.a.InterfaceC0769a {
        final /* synthetic */ IComGameCallAppCallBack a;

        c(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.userguide.a.InterfaceC0769a
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "res");
            this.a.callGame(r2);
        }
    }

    public static final class d implements com.duowan.hiyo.virtualscene.d {
        final /* synthetic */ SoloShowService a;

        d(SoloShowService r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "sessionId");
            com.duowan.hiyo.virtualscene.d.a.c(this, r4);
            m.l("SoloShowService", "onVirtualSceneLoadComplete sessionId:" + r4, new Object[0]);
            SoloPageData r5 = (SoloPageData) SoloShowService.h(this.a).get(r4);
            if (r5 == null) goto L7;
            r5.setLoadGameCompleted(true);
            return;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void b(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "sessionId");
            com.duowan.hiyo.virtualscene.d.a.b(this, r4, r5);
            m.l("SoloShowService", "onVirtualSceneLeaved:" + r4 + " sessionId:" + r5, new Object[0]);
            this.a.E(r5);
            if (SoloShowService.i(this.a).containsKey(r5) == true) goto L5;
            m.d("SoloShowService", "onVirtualSceneLeaved error, not contain:" + r5, new Object[0]);
        L5:
            this.a.A(r5);
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void c(@NotNull String r1) {
            com.duowan.hiyo.virtualscene.d.a.a(this, r1);
        }
    }

    public static final class e implements t {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.base.callback.a<Boolean> b;

        e(long r1, com.yy.base.callback.a<Boolean> r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r2, long r3) {
            m.l("SoloShowService", "getHasSyncSoloShow onError:" + r3, new Object[0]);
            this.b.onResponse(Boolean.FALSE);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "mUserInfos");
            if ((!r6.isEmpty()) == false) goto L5;
            m.l("SoloShowService", "uid: " + this.a + " , getHasSyncSoloShow remote sync switch:" + com.yy.appbase.extensions.f.j(r6.get(0)), new Object[0]);
            this.b.onResponse(Boolean.valueOf(com.yy.appbase.extensions.f.j(r6.get(0))));
            return;
        L5:
            m.l("SoloShowService", "getHasSyncSoloShow remote empty", new Object[0]);
            this.b.onResponse(Boolean.FALSE);
        }
    }

    public static final class f implements IRoomGameListCallback {
        final /* synthetic */ SoloShowService a;
        final /* synthetic */ com.duowan.hiyo.soloshow.base.g b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ e0 d;
        final /* synthetic */ com.duowan.hiyo.soloshow.base.d e;

        f(SoloShowService r1, com.duowan.hiyo.soloshow.base.g r2, ViewGroup r3, e0 r4, com.duowan.hiyo.soloshow.base.d r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r7) {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L7;
            com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
            if (r1 == null) goto L7;
            GameInfo r2 = r1.get3DSceneGameInfoByGid(SoloShowService.f(this.a));
        L8:
            m.l("SoloShowService", "requestInVoiceRoomGameList code:" + r7 + " gameInfo:" + r2, new Object[0]);
            if (r2 != null) goto L16;
            m.d("SoloShowService", "requestInVoiceRoomGameList gameInfo is null gid:" + SoloShowService.f(this.a), new Object[0]);
        L16:
            SoloShowService.p(this.a, this.b, this.c, this.d, this.e);     // Catch: Exception -> L13
            return;
        L13:
            e = move-exception;
            m.d("SoloShowService", "onSuccess openSoloShow error: " + kotlin.e.b(e), new Object[0]);
            return;
        L7:
            r2 = null;
            goto L8
        }
    }

    public static final class g extends k<SetUserSwitchRsp> {
        final /* synthetic */ SoloShowService g;
        final /* synthetic */ long h;
        final /* synthetic */ boolean i;

        g(SoloShowService r1, long r2, boolean r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
            super("SoloShowService setProfileSettingSwitch");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetUserSwitchRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.l("SoloShowService", "setProfileSettingSwitch onError reason: " + r3 + " code:" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetUserSwitchRsp) r1, r2, r4);
        }

        public void x(@NotNull SetUserSwitchRsp r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            m.l("SoloShowService", "setProfileSettingSwitch message: " + r2 + " code:" + r3, new Object[0]);
            if (r.u(r3) == false) goto L6;
            this.g.Y1(this.h).setMSwitch(this.i);
            return;
        }
    }

    public static final class h implements com.duowan.hiyo.virtualscene.base.c {
        final /* synthetic */ e0 a;
        final /* synthetic */ com.duowan.hiyo.soloshow.base.g b;

        h(e0 r1, com.duowan.hiyo.soloshow.base.g r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        @NotNull
        public e0 a() {
            return this.a;
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        public void b() {
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        public void c() {
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        @Nullable
        public Map<String, Object> d(boolean r1) {
            return this.b.g();
        }
    }

    public static final class i implements com.duowan.hiyo.virtualscene.base.a {
        final /* synthetic */ SoloShowService a;

        i(SoloShowService r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.base.a
        public void a(int r3, @NotNull String r4, @NotNull String r5, @Nullable com.duowan.hiyo.virtualscene.c r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r4, "sceneId");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r7, "sessionId");
            m.l("SoloShowService", "onStartResult code:" + r3 + " sceneId:" + r4 + " sessionId:" + r7 + " msg:" + r5, new Object[0]);
            if (r3 != 0) goto L10;
            com.duowan.hiyo.soloshow.data.c r8 = (com.duowan.hiyo.soloshow.data.c) SoloShowService.i(this.a).get(r7);
            if (r8 == null) goto L10;
            SoloShowMainPage r9 = r8.b();
            if (r9 == null) goto L10;
            r9.setBehavior(r6);
        L10:
            if (SoloShowService.n(this.a, r3) == false) goto L13;
            SoloShowService.l(this.a).Gd(r7, SoloShowService.e(this.a));
        L13:
            if (r3 != 2) goto L16;
            this.a.A(r7);
            return;
        }
    }

    static {
        p = new a(null);
    }

    public SoloShowService() {
        this.a = new ArrayList();
        this.c = kotlin.k.b(SoloShowService$virtualService$2.INSTANCE);
        this.d = kotlin.k.b(SoloShowService$enterShowService$2.INSTANCE);
        this.f = kotlin.k.b(SoloShowService$soloDataService$2.INSTANCE);
        this.g = kotlin.k.b(SoloShowService$gid$2.INSTANCE);
        this.h = new Object();
        this.i = new i(this);
        this.j = new d(this);
    }

    private final void C(final com.duowan.hiyo.soloshow.base.g r10, final ViewGroup r11, final e0 r12, final com.duowan.hiyo.soloshow.base.d r13) {
        final String r3 = r10.i();
        Object r0 = this.h;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (f8().containsKey(r3) == false) goto L12;
        com.duowan.hiyo.soloshow.data.c r1 = f8().get(r3);     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        SoloShowMainPage r2 = r1.b();     // Catch: Throwable -> L16
        if (r2 == null) goto L11;
        r2.onDestroy();     // Catch: Throwable -> L16
    L11:
        f8().remove(r3);     // Catch: Throwable -> L16
        m.d("SoloShowService", "not exit last game. sessionId:" + r3, new Object[0]);     // Catch: Throwable -> L16
    L12:
        Unit r4 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        com.yy.base.thread.c.b(1, new com.duowan.hiyo.soloshow.i(r11, this, r3, r10, r13, r12));
    }

    private static final void D(ViewGroup r7, SoloShowService r8, String r9, com.duowan.hiyo.soloshow.base.g r10, com.duowan.hiyo.soloshow.base.d r11, e0 r12) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$sessionId");
        Intrinsics.checkNotNullParameter(r10, "$soloParam");
        Intrinsics.checkNotNullParameter(r12, "$panelLayer");
        if (r7 == null) goto L17;
        r8.l1(r9).initPageData(r10);
        Context r1 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "this.context");
        SoloShowMainPage r0 = new SoloShowMainPage(r1, r10, r9, r11);
        com.duowan.hiyo.soloshow.data.c r13 = new com.duowan.hiyo.soloshow.data.c();
        r13.d(r0);
        r13.c(r10.c());
        r7.addView(r0, -1, -1);
        Object r14 = r8.h;
        monitor-enter(r14);
        r8.f8().put(r9, r13);     // Catch: Throwable -> L14
        Unit r15 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r14);
        if (r8.y().SM() == false) goto L11;
    L13:
        com.duowan.hiyo.virtualscene.base.bean.b r2 = new com.duowan.hiyo.virtualscene.base.bean.b("soloshow", r8.t(), r9);
        r2.q(r0.getGameContainer());
        r2.s("");
        r2.A(new h(r12, r10));
        r2.v(0);
        r2.r(System.currentTimeMillis());
        r2.x(r10.f());
        r2.z(r10.o());
        r2.t(r10.p());
        r2.w(r10.q());
        r2.c().put("enter_params", r8.zg(r10));
        r2.u(r10.l());
        r2.s(r10.d());
        r2.y(true);
        r8.q(r10);
        com.duowan.hiyo.virtualscene.base.d.a.a(r8.y(), r2, r8.i, null, 4, null);
        return;
    L11:
        if (r10.q() == true) goto L13;
        r0.getGameContainer().setBackground(x0.e(R.drawable.bg_solo_show_pure_color));
    L14:
        th = move-exception;
        throw th;
    }

    private final Map<String, SoloPageData> Lb() {
        return ((com.duowan.hiyo.soloshow.data.a) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.data.a.class)).Lb();
    }

    public static /* synthetic */ void b(com.yy.base.callback.a r0, Long r1, Boolean r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void c(com.yy.base.callback.a r0, SoloShowService r1, long r2, Long r4) {
        u(r0, r1, r2, r4);
    }

    public static /* synthetic */ void d(ViewGroup r0, SoloShowService r1, String r2, com.duowan.hiyo.soloshow.base.g r3, com.duowan.hiyo.soloshow.base.d r4, e0 r5) {
        D(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ d e(SoloShowService r0) {
        return r0.j;
    }

    public static final /* synthetic */ String f(SoloShowService r0) {
        return r0.t();
    }

    private final Map<String, com.duowan.hiyo.soloshow.data.c> f8() {
        return ((com.duowan.hiyo.soloshow.data.a) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.data.a.class)).f8();
    }

    public static final /* synthetic */ Map h(SoloShowService r0) {
        return r0.Lb();
    }

    public static final /* synthetic */ Map i(SoloShowService r0) {
        return r0.f8();
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualscene.base.d l(SoloShowService r0) {
        return r0.y();
    }

    public static final /* synthetic */ boolean n(SoloShowService r0, int r1) {
        return r0.z(r1);
    }

    public static final /* synthetic */ void p(SoloShowService r0, com.duowan.hiyo.soloshow.base.g r1, ViewGroup r2, e0 r3, com.duowan.hiyo.soloshow.base.d r4) {
        r0.C(r1, r2, r3, r4);
    }

    private final void q(com.duowan.hiyo.soloshow.base.g r5) {
        if (r5.a() == null) goto L27;
        Map<String, Object> r0 = r5.a();
        Long r1 = null;
        if (r0 == null) goto L7;
        Object r2 = r0.get("commodity_type");
    L9:
        if ((r2 instanceof Integer) == false) goto L11;
        Integer r3 = (Integer) r2;
    L12:
        if (r3 == null) goto L14;
        int r4 = r3.intValue();
    L15:
        Map<String, Object> r6 = r5.a();
        if (r6 == null) goto L18;
        Object r7 = r6.get("commodity_id");
    L20:
        if ((r7 instanceof Long) == false) goto L22;
        r1 = (Long) r7;
    L22:
        if (r1 == null) goto L24;
        long r8 = r1.longValue();
    L25:
        ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).VJ(new com.duowan.hiyo.virtualmall.resource.a(r8, r4));
        return;
    L24:
        r8 = 0;
        goto L25
    L18:
        r7 = null;
        goto L20
    L14:
        r4 = 0;
        goto L15
    L11:
        r3 = null;
        goto L12
    L7:
        r2 = null;
        goto L9
    }

    private final com.duowan.hiyo.soloshow.entershow.a s() {
        return (com.duowan.hiyo.soloshow.entershow.a) this.d.getValue();
    }

    private final String t() {
        return (String) this.g.getValue();
    }

    private static final void u(final com.yy.base.callback.a r5, SoloShowService r6, long r7, final Long r9) {
        Intrinsics.checkNotNullParameter(r5, "$callback");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r9 != null) goto L6;
    L8:
        r6.Rf(r7, new j(r5, r9));
        return;
    L6:
        if (r9.longValue() != 0) goto L8;
        m.l("SoloShowService", "getHasSyncSoloShow not mount", new Object[0]);
        r5.onResponse(0L);
    }

    private static final void v(com.yy.base.callback.a r1, Long r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.booleanValue() == true) goto L6;
        r2 = 0L;
    L6:
        r1.onResponse(r2);
    }

    private final com.duowan.hiyo.soloshow.data.a x() {
        return (com.duowan.hiyo.soloshow.data.a) this.f.getValue();
    }

    private final com.duowan.hiyo.virtualscene.base.d y() {
        return (com.duowan.hiyo.virtualscene.base.d) this.c.getValue();
    }

    private final boolean z(int r2) {
        if (r2 == 0) goto L8;
        if (r2 == 1) goto L9;
        return false;
    L9:
        return true;
    L8:
        return true;
    }

    public final void A(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        Object r0 = this.h;
        monitor-enter(r0);
        com.duowan.hiyo.soloshow.data.c r1 = f8().get(r4);     // Catch: Throwable -> L29
        if (r1 == null) goto L9;
        com.duowan.hiyo.soloshow.base.c r2 = r1.a();     // Catch: Throwable -> L29
        if (r2 == null) goto L9;
        r2.a();     // Catch: Throwable -> L29
    L9:
        com.duowan.hiyo.soloshow.data.c r3 = f8().get(r4);     // Catch: Throwable -> L29
        if (r3 == null) goto L14;
        SoloShowMainPage r5 = r3.b();     // Catch: Throwable -> L29
        if (r5 == null) goto L14;
        r5.onDestroy();     // Catch: Throwable -> L29
    L14:
        com.duowan.hiyo.soloshow.data.c r6 = f8().get(r4);     // Catch: Throwable -> L29
        if (r6 == null) goto L18;
        r6.d(null);     // Catch: Throwable -> L29
    L18:
        com.duowan.hiyo.soloshow.data.c r7 = f8().get(r4);     // Catch: Throwable -> L29
        if (r7 == null) goto L22;
        r7.c(null);     // Catch: Throwable -> L29
    L22:
        f8().remove(r4);     // Catch: Throwable -> L29
        SoloPageData r8 = Lb().get(r4);     // Catch: Throwable -> L29
        if (r8 == null) goto L26;
        r8.setLoadGameCompleted(false);     // Catch: Throwable -> L29
    L26:
        SoloPageData r9 = Lb().remove(r4);     // Catch: Throwable -> L29
        monitor-exit(r0);
        return;
    L29:
        th = move-exception;
        throw th;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void DG(@NotNull final Function1<? super List<com.duowan.hiyo.soloshow.bean.b>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetSuitRecListReq r0 = new GetSuitRecListReq.Builder().build();
        r.o().M(r0, new SoloShowService$reqDressRecommendList$1(r4));
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void Dg(@NotNull SoloShowType r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        com.duowan.hiyo.soloshow.data.c r4 = f8().get(r3);
        if (r4 == null) goto L8;
        SoloShowMainPage r5 = r4.b();
        if (r5 == null) goto L9;
        r5.setPageType(r2);
        return;
    L9:
        return;
    }

    public final void E(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        y().uL(r3, this.j);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void EJ(@NotNull com.duowan.hiyo.soloshow.base.f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.a.contains(r2) == false) goto L6;
        this.a.remove(r2);
        return;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void Q1(int r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "token");
        s().Q1(r2, r3, r5);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public boolean QL(@NotNull SoloSceneType r5) {
        Intrinsics.checkNotNullParameter(r5, "sceneType");
        lb.a r0 = lb.b;
        if (r0.g() == false) goto L5;
        return false;
    L5:
        int r6 = b.b[r5.ordinal()];
        if (r6 == 1) goto L48;
        if (r6 == 2) goto L41;
        if (r6 == 3) goto L34;
        if (r6 == 4) goto L27;
        if (r6 != 5) goto L25;
        if (r0.d() == false) goto L19;
        return false;
    L19:
        if (this.o != null) goto L21;
        this.o = Boolean.valueOf(d1.g("key_solo_show_switch_vibrate_party_2d" + com.yy.appbase.account.b.n(), true));
    L21:
        Boolean r7 = this.o;
    L22:
        Intrinsics.e(r7);
        return r7.booleanValue();
    L25:
        throw new NoWhenBranchMatchedException();
    L27:
        if (r0.d() == false) goto L30;
        return false;
    L30:
        if (this.n != null) goto L32;
        this.n = Boolean.valueOf(d1.g("key_solo_show_switch_voice_party_2d" + com.yy.appbase.account.b.n(), true));
    L32:
        r7 = this.n;
        goto L22
    L34:
        if (r0.d() == false) goto L37;
        return false;
    L37:
        if (this.m != null) goto L39;
        this.m = Boolean.valueOf(d1.g("key_solo_show_switch_im_1v1" + com.yy.appbase.account.b.n(), true));
    L39:
        r7 = this.m;
        goto L22
    L41:
        if (r0.f() == false) goto L44;
        return false;
    L44:
        if (this.l != null) goto L46;
        this.l = Boolean.valueOf(d1.g("key_solo_show_switch_party_2d" + com.yy.appbase.account.b.n(), true));
    L46:
        r7 = this.l;
        goto L22
    L48:
        if (r0.e() == false) goto L51;
        return false;
    L51:
        if (this.k != null) goto L53;
        this.k = Boolean.valueOf(d1.g("key_solo_show_switch_party_3d" + com.yy.appbase.account.b.n(), true));
    L53:
        r7 = this.k;
        goto L22
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void Rf(long r3, @NotNull com.yy.base.callback.a<Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new e(r3, r5));
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void Rm(@NotNull com.duowan.hiyo.soloshow.base.g r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.q.a;
        r0.obj = r3;
        v.r().v(r0);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public boolean TG() {
        com.duowan.hiyo.soloshow.bean.a r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.a());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void U0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        s().U0(r2);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void UN(final long r3, @NotNull final com.yy.base.callback.a<Long> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Fx(r3, new com.duowan.hiyo.soloshow.h(r5, this, r3));
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    @NotNull
    public ProfileSetData Y1(long r2) {
        return ((com.duowan.hiyo.soloshow.data.a) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.data.a.class)).Y1(r2);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void ZH(@NotNull com.duowan.hiyo.dress.base.dresspage.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        m.l("SoloShowService", "closeDressUp, param: " + r6, new Object[0]);
        Object r0 = this.h;
        monitor-enter(r0);
        Iterator<Map.Entry<String, com.duowan.hiyo.soloshow.data.c>> r1 = f8().entrySet().iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L12;
        Map.Entry<String, com.duowan.hiyo.soloshow.data.c> r2 = r1.next();     // Catch: Throwable -> L15
        if (Intrinsics.c(r2.getKey(), r6.b()) == false) goto L6;
        SoloShowMainPage r3 = r2.getValue().b();     // Catch: Throwable -> L15
        if (r3 == null) goto L6;
        r3.Sc();     // Catch: Throwable -> L15
        goto L6
    L12:
        Unit r7 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r0);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void bh(@NotNull com.duowan.hiyo.soloshow.base.f r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void hc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        y().U7(r2);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void j0(@NotNull String r2, @NotNull com.duowan.hiyo.soloshow.base.a r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "listener");
        s().j0(r2, r3);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void jt(@NotNull com.duowan.hiyo.soloshow.base.g r9, @Nullable ViewGroup r10, @NotNull e0 r11, @Nullable com.duowan.hiyo.soloshow.base.d r12) {
        Intrinsics.checkNotNullParameter(r9, "soloParam");
        Intrinsics.checkNotNullParameter(r11, "panelLayer");
        m.l("SoloShowService", "openSoloShow soloParam:" + r9, new Object[0]);
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        ((com.duowan.hiyo.soloshow.base.f) r0.next()).a();
        goto L4
    L7:
        if (r9.b() != SoloShowEntrance.VoiceRoom) goto L9;
        r9.A(true);
    L9:
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L12;
        GameInfo r2 = r1.get3DSceneGameInfoByGid(t());
    L13:
        if (r2 != null) goto L15;
        m.d("SoloShowService", "openShow gameInfo is null gid:" + t(), new Object[0]);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new f(this, r9, r10, r11, r12));
        return;
    L15:
        m.l("SoloShowService", "openShow gameInfo start game gid:" + t(), new Object[0]);
        C(r9, r10, r11, r12);     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        m.d("SoloShowService", "onSuccess openSoloShow error: " + kotlin.e.b(e), new Object[0]);
        return;
    L12:
        r2 = null;
        goto L13
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    @NotNull
    public String kO() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CREATE_CHANNEL_CONFIG);
        if ((r0 instanceof u2) == false) goto L8;
        u2 r1 = (u2) r0;
        if (TextUtils.isEmpty(r1.a()) == false) goto L7;
        return "soloshow_unity";
    L7:
        return r1.a();
    L8:
        return "soloshow_unity";
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void kz(@NotNull String r8, @Nullable com.duowan.hiyo.soloshow.base.c r9) {
        Intrinsics.checkNotNullParameter(r8, "sessionId");
        m.l("SoloShowService", "exitSoloShowGame leaveSceneId:" + t() + " sessionId:" + r8, new Object[0]);
        if (r9 == null) goto L9;
        com.duowan.hiyo.soloshow.data.c r0 = f8().get(r8);
        if (r0 == null) goto L9;
        r0.c(r9);
    L9:
        if (AabDfmConfig.a.a() == false) goto L13;
        IDFMService r10 = (IDFMService) ServiceManagerProxy.getService(IDFMService.class);
        if (r10 == null) goto L13;
        r10.zo(DFM.LIBIL2CPP);
    L13:
        com.duowan.hiyo.virtualscene.base.d.a.b(y(), r8, 0, null, 4, null);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    @NotNull
    public SoloPageData l1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        return ((com.duowan.hiyo.soloshow.data.a) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.data.a.class)).l1(r2);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public long m4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        m.l("SoloShowService", "getSoloShowUid sessionId:" + r4, new Object[0]);
        SoloPageData r5 = Lb().get(r4);
        if (r5 != null) goto L7;
        return 0;
    L7:
        return r5.getUid();
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void mi(@NotNull String r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.service.userguide.a r0 = (com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class);
        if (r0 == null) goto L6;
        r0.V6(r3, new c(r4));
        return;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void qD(long r4, boolean r6) {
        m.l("SoloShowService", "setProfileSettingSwitch uid:" + r4 + " switch:" + r6, new Object[0]);
        long r1 = 1L;
        SetUserSwitchReq.Builder r0 = new SetUserSwitchReq.Builder().uid(Long.valueOf(r4)).biz_id(1L).switch_("k1");
        if (r6 == true) goto L6;
        r1 = 2L;
    L6:
        r.o().M(r0.state(r1).build(), new g(this, r4, r6));
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void sA(@Nullable com.duowan.hiyo.soloshow.bean.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (p1.k(r3.b(), "openFashionShow") == true) goto L8;
        if (p1.k(r3.b(), "openAssetsShow") == true) goto L8;
        return;
    L8:
        if (r3.a() == true) goto L11;
        r3 = null;
    L11:
        this.b = r3;
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void vd(@NotNull SoloSceneType r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "sceneType");
        int r0 = b.b[r4.ordinal()];
        if (r0 != 1) goto L5;
        d1.u("key_solo_show_switch_party_3d" + com.yy.appbase.account.b.n(), r5);
        this.k = Boolean.valueOf(r5);
    L18:
        String r1 = "2";
        if (SoloSceneType.IM_1V1 != r4) goto L21;
        String r6 = "2";
    L22:
        if (r5 == false) goto L24;
        r1 = "1";
    L24:
        SoloShowReport.a.v(r6, r1);
        return;
    L21:
        r6 = "1";
        goto L22
    L5:
        if (r0 != 2) goto L7;
        d1.u("key_solo_show_switch_party_2d" + com.yy.appbase.account.b.n(), r5);
        this.l = Boolean.valueOf(r5);
        goto L18
    L7:
        if (r0 != 3) goto L9;
        d1.u("key_solo_show_switch_im_1v1" + com.yy.appbase.account.b.n(), r5);
        this.m = Boolean.valueOf(r5);
        goto L18
    L9:
        if (r0 != 4) goto L11;
        d1.u("key_solo_show_switch_voice_party_2d" + com.yy.appbase.account.b.n(), r5);
        this.n = Boolean.valueOf(r5);
        goto L18
    L11:
        if (r0 != 5) goto L18;
        d1.u("key_solo_show_switch_vibrate_party_2d" + com.yy.appbase.account.b.n(), r5);
        this.o = Boolean.valueOf(r5);
        goto L18
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void y2(@NotNull String r8, @NotNull EnterShowType r9, long r10, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r8, "sessionId");
        Intrinsics.checkNotNullParameter(r9, "enterShowType");
        Intrinsics.checkNotNullParameter(r12, "token");
        s().y2(r8, r9, r10, r12);
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    @NotNull
    public String zg(@NotNull com.duowan.hiyo.soloshow.base.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        SoloShowType r3 = r2.m();
        switch(b.a[r3.ordinal()]) {
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L4;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return "openFashionShow";
    L6:
        return "openDressPvp";
    L8:
        return "openDiyPage";
    L10:
        return "OpenMeTabShow";
    L12:
        return "openDressUp";
    L14:
        return "openAssetsShow";
    L16:
        return "enterShowAndFashionShowProfile";
    L18:
        return "enterShowAndFashionShowIM";
    L20:
        return "onlyEnterShow";
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    @Nullable
    public AvatarPoint zl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        SoloPageData r3 = x().Lb().get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getPoint();
    }

    @Override // com.duowan.hiyo.soloshow.base.e
    public void zp(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        y().Zn(r2);
    }
}
