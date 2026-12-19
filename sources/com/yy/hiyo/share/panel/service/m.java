package com.yy.hiyo.share.panel.service;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.util.w;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.ShortUrlUtil;
import com.yy.hiyo.share.base.q;
import com.yy.hiyo.share.panel.SharePanelPageId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m implements n {
    static final /* synthetic */ kotlin.reflect.l<Object>[] j = null;

    @NotNull
    private final q.a a;

    @NotNull
    private final n b;

    @NotNull
    private final w c;

    @NotNull
    private final w d;

    @NotNull
    private final w e;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private boolean g;
    private boolean h;

    @NotNull
    private final SharePanelData i;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ m a;

        public a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (m.E(this.a) == false) goto L6;
            m.C(this.a).a();
            return;
        L6:
            if (m.G(this.a) == false) goto L9;
            this.a.l(SharePanelPageId.FRIEND);
        L9:
            if (this.a.i().getRecentRequestStatus() != RequestStatus.LOADING) goto L11;
        L12:
            m.H(this.a, true);
            return;
        L11:
            if (this.a.i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L12;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ m a;

        public b(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if ((!this.a.c().getPanelPageIdList().isEmpty()) == true) goto L9;
            com.yy.base.event.kvo.list.a<SharePanelPageId> r0 = this.a.c().getPanelPageIdList();
            SharePanelPageId r4 = SharePanelPageId.RECENT;
            SharePanelPageId r3 = SharePanelPageId.FRIEND;
            r0.addAll(r.p(new SharePanelPageId[]{r4, r3, SharePanelPageId.GROUP}));
            SharePanelData r1 = this.a.c();
            if (m.G(this.a) == false) goto L7;
            r4 = r3;
        L7:
            r1.setPanelCurrentPageId(r4);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ m a;

        public c(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.share.base.c r0 = m.D(this.a);
            if (r0 == null) goto L22;
            List<com.yy.hiyo.share.base.a> r1 = r0.r0(d.a);
            if (r1 == null) goto L23;
            ArrayList r2 = new ArrayList();
            Iterator<T> r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L15;
            com.yy.hiyo.share.base.a r4 = (com.yy.hiyo.share.base.a) r3.next();
            if (m.F(this.a, r4.b()) == false) goto L12;
            Integer r5 = Integer.valueOf(r4.b());
        L13:
            if (r5 == null) goto L8;
            r2.add(r5);
            goto L8
        L12:
            r5 = null;
            goto L13
        L15:
            this.a.c().getPanelSharePlatformList().d(r2);
            return;
        L23:
            return;
        }
    }

    static final class d implements com.yy.hiyo.share.base.f {
        public static final d a = null;

        static {
            a = new d();
        }

        d() {
        }

        @Override // com.yy.hiyo.share.base.f
        public final String cE() {
            return "home_game_share";
        }
    }

    public static final class e implements com.yy.hiyo.share.base.g {
        final /* synthetic */ com.yy.base.taskexecutor.job.e<Unit> a;

        e(com.yy.base.taskexecutor.job.e<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull com.yy.hiyo.share.base.g.a r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            if (r5.a() != 1) goto L5;
            this.a.onResult(Unit.a);
            return;
        L5:
            this.a.onError(new Throwable("share to other platform error " + r5.a() + ' ' + r5.b()));
        }
    }

    public static final class f implements t {
        final /* synthetic */ com.yy.base.taskexecutor.job.e<StringBuilder> a;
        final /* synthetic */ StringBuilder b;

        f(com.yy.base.taskexecutor.job.e<StringBuilder> r1, StringBuilder r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r5, long r6) {
            this.a.onError(new Throwable("get user info error code:" + r6 + ' ' + r5));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfos");
            if (r6.isEmpty() == false) goto L6;
            this.a.onError(new Throwable("get user info error, user info is empty"));
            return;
        L6:
            UserInfoKS r7 = (UserInfoKS) r.h0(r6);
            com.yy.base.taskexecutor.job.e<StringBuilder> r0 = this.a;
            StringBuilder r1 = this.b;
            r1.append("&senderUid=" + com.yy.appbase.account.b.n());
            r1.append("&nick=" + r7.nick);
            r1.append("&avatar=" + r7.avatar);
            r0.onResult(r1);
        }
    }

    public static final class g implements ShortUrlUtil.IGetShortUrl {
        final /* synthetic */ com.yy.base.taskexecutor.job.e<String> a;

        g(com.yy.base.taskexecutor.job.e<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onError(@Nullable String r4, int r5, @Nullable String r6) {
            this.a.onError(new Throwable("get short url error, code: " + r5 + " msg: " + r6));
        }

        @Override // com.yy.hiyo.game.base.helper.ShortUrlUtil.IGetShortUrl
        public void onSuccess(@Nullable String r1, @Nullable String r2) {
            com.yy.base.taskexecutor.job.e<String> r3 = this.a;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r3.onResult(r2);
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ SharePanelPageId b;

        public h(m r1, SharePanelPageId r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c().setPanelCurrentPageId(this.b);
            m.I(this.a, true);
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ m a;

        public i(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.C(this.a).d(m.B(this.a).i());
        }
    }

    static {
        j = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(m.class, "userInfoService", "getUserInfoService()Lcom/yy/appbase/service/IUserInfoService;", 0)), z.i(new PropertyReference1Impl(m.class, "shareService", "getShareService()Lcom/yy/hiyo/share/base/IIntlShareService;", 0)), z.i(new PropertyReference1Impl(m.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
    }

    public m(@NotNull q.a r3, @NotNull n r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r4, "defaultService");
        this.a = r3;
        this.b = r4;
        this.c = new w(g0.class);
        this.d = new w(com.yy.hiyo.share.base.c.class);
        this.e = new w(com.yy.hiyo.game.service.i.class);
        this.f = new com.yy.base.event.kvo.helper.a(this);
        u.X(new i(this), 0);
        this.i = new SharePanelData();
    }

    public static /* synthetic */ com.yy.hiyo.share.base.dataprovider.e A(GameInfo r0, com.yy.hiyo.share.base.dataprovider.e r1) {
        return Q(r0, r1);
    }

    public static final /* synthetic */ n B(m r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a C(m r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.share.base.c D(m r0) {
        return r0.M();
    }

    public static final /* synthetic */ boolean E(m r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean F(m r0, int r1) {
        return r0.O(r1);
    }

    public static final /* synthetic */ boolean G(m r0) {
        return r0.P();
    }

    public static final /* synthetic */ void H(m r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void I(m r0, boolean r1) {
        r0.g = r1;
    }

    private final void J(String r8) {
        if (kotlin.text.h.C(r8) == false) goto L5;
        return;
    L5:
        EnterParam r9 = EnterParam.of(r8).Z(190).a0(new EntryInfo(FirstEntType.GAME_TAB, null, null, 6, null)).e0(false).o0("home_game_tab_gid", this.a.a()).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9;
        v.r().v(r0);
        c().setClosePanelSignal(new Object());
    }

    private final void K(long r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        Bundle r0 = new Bundle();
        r0.putLong("target_uid", r4);
        r0.putString("im_game_id", this.a.a());
        r0.putInt("im_page_source", 19);
        Message r5 = Message.obtain();
        r5.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r5.setData(r0);
        v.r().n(r5);
        c().setClosePanelSignal(new Object());
    }

    private final com.yy.hiyo.game.service.i L() {
        return (com.yy.hiyo.game.service.i) this.e.a(this, j[2]);
    }

    private final com.yy.hiyo.share.base.c M() {
        return (com.yy.hiyo.share.base.c) this.d.a(this, j[1]);
    }

    private final g0 N() {
        return (g0) this.c.a(this, j[0]);
    }

    private final boolean O(int r3) {
        if (r3 == 0) goto L21;
        if (r3 != 1) goto L6;
        return true;
    L6:
        if (r3 != 2) goto L8;
        return true;
    L8:
        if (r3 != 3) goto L10;
        return true;
    L10:
        if (r3 != 5) goto L12;
        return true;
    L12:
        if (r3 != 6) goto L14;
        return true;
    L14:
        if (r3 != 7) goto L16;
        return true;
    L16:
        if (r3 != 9) goto L18;
        return true;
    L18:
        if (r3 == 11) goto L29;
        return false;
    L29:
        return true;
    L21:
        return true;
    }

    private final boolean P() {
        if (i().getRecentRequestStatus() != RequestStatus.ERROR) goto L5;
    L12:
        return true;
    L5:
        if (i().getRecentRequestStatus() == RequestStatus.IDLE) goto L7;
    L11:
        return false;
    L7:
        if (this.h == false) goto L11;
        if (i().getRecentList().isEmpty() == false) goto L11;
        goto L11
    }

    private static final com.yy.hiyo.share.base.dataprovider.e Q(GameInfo r3, com.yy.hiyo.share.base.dataprovider.e r4) {
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        r4.l(x0.l(R.string.title_share_home_game_to_other_platform, new Object[]{r3.getGname()}));
        r4.j(r3.getIconUrl());
        return r4;
    }

    private static final com.yy.hiyo.share.base.n R(com.yy.hiyo.share.base.dataprovider.e r2, String r3) {
        r2.m(r3);
        r2.k(r2.e() + ' ' + r3);
        return r2;
    }

    private static final com.yy.base.taskexecutor.job.f S(final com.yy.hiyo.share.base.c r1, final int r2, final com.yy.hiyo.share.base.n r3) {
        Intrinsics.checkNotNullParameter(r1, "$shareServiceNotNull");
        return new l(r1, r2, r3);
    }

    private static final void T(com.yy.hiyo.share.base.c r1, int r2, com.yy.hiyo.share.base.n r3, com.yy.base.taskexecutor.job.e r4) {
        Intrinsics.checkNotNullParameter(r1, "$shareServiceNotNull");
        r1.LB(r2, r3, new e(r4));
    }

    private static final void U(m r2, Unit r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("HomeGameSharePanelInner", "send invitation success!", new Object[0]);
        r2.c().setClosePanelSignal(new Object());
    }

    private static final void V(Throwable r2) {
        com.yy.base.logger.m.d("HomeGameSharePanelInner", r2.getMessage(), new Object[0]);
    }

    private static final StringBuilder W(GameInfo r3, StringBuilder r4) {
        Intrinsics.checkNotNullParameter(r3, "$gameInfo");
        String r0 = x0.l(R.string.title_share_home_game_to_other_platform, new Object[]{r3.getGname()});
        r4.append("?");
        r4.append("gameId=" + r3.gid);
        r4.append("&gameName=" + r3.getGname());
        r4.append("&title=" + r0);
        r4.append("&image=" + r3.getIconUrl());
        r4.append("&headerImg=" + r3.getImIconUrl());
        r4.append("&payload=xxx");
        r4.append(ContainerUtils.FIELD_DELIMITER);
        r4.append("first_ent_type");
        r4.append("=2");
        r4.append(ContainerUtils.FIELD_DELIMITER);
        r4.append("second_ent_type");
        r4.append("=2");
        r4.append(ContainerUtils.FIELD_DELIMITER);
        r4.append("third_ent_type");
        r4.append("=1");
        return r4;
    }

    private static final com.yy.base.taskexecutor.job.f X(final g0 r1, final StringBuilder r2) {
        Intrinsics.checkNotNullParameter(r1, "$userInfoServiceNotNull");
        return new k(r1, r2);
    }

    private static final void Y(g0 r3, StringBuilder r4, com.yy.base.taskexecutor.job.e r5) {
        Intrinsics.checkNotNullParameter(r3, "$userInfoServiceNotNull");
        r3.EB(com.yy.appbase.account.b.n(), new f(r5, r4));
    }

    private static final com.yy.base.taskexecutor.job.f Z(final StringBuilder r1) {
        return new com.yy.hiyo.share.panel.service.c(r1);
    }

    private static final void a0(StringBuilder r1, com.yy.base.taskexecutor.job.e r2) {
        ShortUrlUtil.getShortUrl(r1.toString(), new g(r2));
    }

    public static /* synthetic */ void q(StringBuilder r0, com.yy.base.taskexecutor.job.e r1) {
        a0(r0, r1);
    }

    public static /* synthetic */ void r(Throwable r0) {
        V(r0);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f s(g0 r0, StringBuilder r1) {
        return X(r0, r1);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f t(com.yy.hiyo.share.base.c r0, int r1, com.yy.hiyo.share.base.n r2) {
        return S(r0, r1, r2);
    }

    public static /* synthetic */ com.yy.base.taskexecutor.job.f u(StringBuilder r0) {
        return Z(r0);
    }

    public static /* synthetic */ void v(com.yy.hiyo.share.base.c r0, int r1, com.yy.hiyo.share.base.n r2, com.yy.base.taskexecutor.job.e r3) {
        T(r0, r1, r2, r3);
    }

    public static /* synthetic */ void w(g0 r0, StringBuilder r1, com.yy.base.taskexecutor.job.e r2) {
        Y(r0, r1, r2);
    }

    public static /* synthetic */ void x(m r0, Unit r1) {
        U(r0, r1);
    }

    public static /* synthetic */ StringBuilder y(GameInfo r0, StringBuilder r1) {
        return W(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.share.base.n z(com.yy.hiyo.share.base.dataprovider.e r0, String r1) {
        return R(r0, r1);
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "groupId");
        this.b.a(r4);
        J(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "13").p("share_channel", "14").p("cid", r4).p("gid", this.a.a()));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void b() {
        if (u.O() == false) goto L18;
        com.yy.hiyo.share.base.c r0 = D(this);
        if (r0 == null) goto L25;
        List<com.yy.hiyo.share.base.a> r1 = r0.r0(d.a);
        if (r1 == null) goto L26;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L17;
        com.yy.hiyo.share.base.a r4 = (com.yy.hiyo.share.base.a) r3.next();
        if (F(this, r4.b()) == false) goto L14;
        Integer r5 = Integer.valueOf(r4.b());
    L15:
        if (r5 == null) goto L10;
        r2.add(r5);
        goto L10
    L14:
        r5 = null;
        goto L15
    L17:
        c().getPanelSharePlatformList().d(r2);
        return;
    L26:
        return;
    L25:
        return;
    L18:
        u.W(new c(this));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelData c() {
        return this.i;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void d() {
        this.b.d();
        this.f.a();
        c().setPanelCurrentPageId(SharePanelPageId.RECENT);
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void e() {
        this.b.e();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void f() {
        this.b.f();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelFriendPageData g() {
        return this.b.g();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void h(long r4) {
        this.b.h(r4);
        K(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "13").p("share_channel", "15").p("other_uid", String.valueOf(r4)).p("gid", this.a.a()));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelRecentPageData i() {
        return this.b.i();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void j(final int r6) {
        final com.yy.hiyo.share.base.c r0 = M();
        if (r0 != null) goto L5;
        return;
    L5:
        final g0 r1 = N();
        if (r1 != null) goto L8;
        return;
    L8:
        com.yy.hiyo.game.service.i r2 = L();
        if (r2 == null) goto L30;
        final GameInfo r3 = r2.getGameInfoByGid(this.a.a());
        if (r3 != null) goto L14;
        return;
    L14:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L16;
        StringBuilder r4 = new StringBuilder();
        String r5 = "https://www.olaparty.com/a/game-share/index.html";
    L17:
        r4.append(r5);
        com.yy.base.taskexecutor.job.a r7 = com.yy.base.taskexecutor.job.a.e(r4).f(new com.yy.hiyo.share.panel.service.b(r3)).d(new com.yy.hiyo.share.panel.service.d(r1)).d(new com.yy.hiyo.share.panel.service.e());
        Intrinsics.checkNotNullExpressionValue(r7, "just(\n            if (ty…)\n            }\n        }");
        com.yy.base.taskexecutor.job.a.e(new com.yy.hiyo.share.base.dataprovider.e()).f(new com.yy.hiyo.share.panel.service.f(r3)).m(r7, new com.yy.hiyo.share.panel.service.g()).d(new com.yy.hiyo.share.panel.service.h(r0, r6)).h(new com.yy.hiyo.share.panel.service.i(this), new j());
        String r8 = "1";
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "13");
        switch(r6) {
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L25;
            case 4: goto L19;
            case 5: goto L28;
            case 6: goto L24;
            case 7: goto L23;
            case 8: goto L19;
            case 9: goto L22;
            case 10: goto L19;
            case 11: goto L21;
            case 12: goto L20;
            default: goto L19;
        };
    L19:
        r8 = "5";
        goto L28
    L20:
        r8 = "12";
        goto L28
    L21:
        r8 = "10";
        goto L28
    L22:
        r8 = "6";
        goto L28
    L23:
        r8 = "13";
        goto L28
    L24:
        r8 = "7";
        goto L28
    L25:
        r8 = "4";
        goto L28
    L26:
        r8 = "3";
        goto L28
    L27:
        r8 = "2";
    L28:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("share_channel", r8).p("gid", this.a.a()));
        return;
    L16:
        r4 = new StringBuilder();
        r5 = "https://test.olaparty.com/a/game-share/index.html";
        goto L17
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void k() {
        this.b.k();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void l(@NotNull SharePanelPageId r2) {
        Intrinsics.checkNotNullParameter(r2, "pageId");
        if (u.O() == false) goto L5;
        c().setPanelCurrentPageId(r2);
        I(this, true);
        return;
    L5:
        u.W(new h(this, r2));
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void m() {
        if (u.O() == true) goto L5;
        u.W(new b(this));
        return;
    L5:
        if ((!c().getPanelPageIdList().isEmpty()) == true) goto L12;
        com.yy.base.event.kvo.list.a<SharePanelPageId> r0 = c().getPanelPageIdList();
        SharePanelPageId r4 = SharePanelPageId.RECENT;
        SharePanelPageId r3 = SharePanelPageId.FRIEND;
        r0.addAll(r.p(new SharePanelPageId[]{r4, r3, SharePanelPageId.GROUP}));
        SharePanelData r1 = c();
        if (G(this) == false) goto L9;
        r4 = r3;
    L9:
        r1.setPanelCurrentPageId(r4);
        return;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void n() {
        this.b.n();
    }

    @Override // com.yy.hiyo.share.panel.service.n
    public void o(long r4) {
        this.b.o(r4);
        K(r4);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "13").p("share_channel", "16").p("other_uid", String.valueOf(r4)).p("gid", this.a.a()));
    }

    @KvoMethodAnnotation(name = "recentRequestStatus", sourceClass = SharePanelRecentPageData.class)
    public final void onRecentDataChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (u.O() == true) goto L5;
        u.W(new a(this));
        return;
    L5:
        if (E(this) == false) goto L8;
        C(this).a();
        return;
    L8:
        if (G(this) == false) goto L11;
        l(SharePanelPageId.FRIEND);
    L11:
        if (i().getRecentRequestStatus() != RequestStatus.LOADING) goto L13;
    L14:
        H(this, true);
        return;
    L13:
        if (i().getRecentRequestStatus() == RequestStatus.LOADING_MORE) goto L14;
    }

    @Override // com.yy.hiyo.share.panel.service.n
    @NotNull
    public SharePanelGroupPageData p() {
        return this.b.p();
    }
}
