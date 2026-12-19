package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetOriginRespStringCallback;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ s a;
        final /* synthetic */ List<String> b;
        final /* synthetic */ GameScreenShotReportBean c;
        final /* synthetic */ IComGameCallAppCallBack d;

        b(s r1, List<String> r2, GameScreenShotReportBean r3, IComGameCallAppCallBack r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            com.yy.base.logger.m.l("GameScreenShotReportHandler", "upload File fail", new Object[0]);
            this.d.callGame(new ReportResult(2));
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            com.yy.base.logger.m.l("GameScreenShotReportHandler", "upload File success", new Object[0]);
            StringBuilder r0 = new StringBuilder();
            r0.append("");
            if (r5 == null) goto L5;
            String r6 = r5.mUrl;
        L6:
            r0.append(r6);
            String r7 = r0.toString();
            s r1 = this.a;
            List<String> r2 = this.b;
            Intrinsics.checkNotNullExpressionValue(r2, "reportTexts");
            s.b(r1, r2, r7, this.c, this.d);
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    public static final class c implements com.yy.appbase.service.callback.t {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ GameScreenShotReportBean c;
        final /* synthetic */ String d;
        final /* synthetic */ List<String> e;

        public static final class a implements INetOriginRespStringCallback {
            final /* synthetic */ IComGameCallAppCallBack a;

            a(IComGameCallAppCallBack r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ long getCacheEffectiveTime() {
                return com.yy.appbase.http.f.a(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ com.hiyo.grace.v1 getRetryStrategy() {
                return com.yy.appbase.http.f.b(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public /* synthetic */ boolean needToken() {
                return com.yy.appbase.http.f.c(this);
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
                com.yy.base.logger.m.d("GameScreenShotReportHandler", "report fail", new Object[0]);
                this.a.callGame(new ReportResult(3));
            }

            @Override // com.yy.appbase.http.INetRespCallback
            public void onResponse(@Nullable String r2, @Nullable BaseResponseBean<String> r3, int r4) {
                com.yy.base.logger.m.l("GameScreenShotReportHandler", "report success, res:" + r3, new Object[0]);
                this.a.callGame(new ReportResult(0));
                com.yy.base.utils.d1.x("key_last_game_screen_shot_report_time", System.currentTimeMillis());
            }
        }

        c(IComGameCallAppCallBack r1, UserInfoKS r2, GameScreenShotReportBean r3, String r4, List<String> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        public static /* synthetic */ void c(GameReportParam r0, IComGameCallAppCallBack r1) {
            d(r0, r1);
        }

        private static final void d(GameReportParam r2, IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r2, "$reportParam");
            Intrinsics.checkNotNullParameter(r3, "$callback");
            HttpUtil.httpReqPostString(UriProvider.s0() + "/inform_against/submit", com.yy.base.utils.json.a.o(r2), null, new a(r3));
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.l("GameScreenShotReportHandler", "getUserInfo failed " + r3 + ", " + r4, new Object[0]);
            this.a.callGame(new ReportResult(4));
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            if (r4.isEmpty() == false) goto L5;
            return;
        L5:
            if (this.b == null) goto L10;
            UserInfoKS r5 = r4.get(0);
            final GameReportParam r0 = new GameReportParam();
            r0.setType(23);
            r0.setReportUserName(this.b.nick);
            r0.setReportedUid(r5.uid);
            r0.setReportedUserName(r5.nick);
            r0.setReportedAvatarUrl(r5.avatar);
            r0.setGameId(this.c.getGameId());
            r0.setReportPictures(kotlin.collections.r.e(this.d));
            r0.setReportTexts(this.e);
            r0.setMac(com.yy.base.utils.network.g.w(com.yy.base.g.b));
            r0.setIp(com.yy.base.utils.network.g.u());
            r0.setMemo(this.c.getMemo());
            r0.makeSign();
            final IComGameCallAppCallBack r6 = this.a;
            com.yy.base.taskexecutor.u.q(new t(r0, r6));
            return;
        }
    }

    static {
        a = new a(null);
    }

    public s() {
    }

    public static /* synthetic */ void a(Object r0, s r1, IComGameCallAppCallBack r2) {
        c(r0, r1, r2);
    }

    public static final /* synthetic */ void b(s r0, List r1, String r2, GameScreenShotReportBean r3, IComGameCallAppCallBack r4) {
        r0.d(r1, r2, r3, r4);
    }

    private static final void c(Object r5, s r6, IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        Object r8 = com.yy.base.utils.json.a.j((String) r5, GameScreenShotReportBean.class);
        Intrinsics.checkNotNullExpressionValue(r8, "parseJsonObject(\n       …  .java\n                )");
        GameScreenShotReportBean r9 = (GameScreenShotReportBean) r8;
        List r0 = com.yy.base.utils.json.a.i(r9.getReportText(), String.class);
        String r1 = com.yy.base.utils.p1.p("report_img/%d/%d/%s", new Object[]{Long.valueOf(com.yy.appbase.account.b.n()), Long.valueOf(System.currentTimeMillis()), com.yy.base.utils.w1.O(r9.getImagePath())});
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L8;
        com.yy.appbase.service.y r3 = (com.yy.appbase.service.y) r2.U(com.yy.appbase.service.y.class);
        if (r3 == null) goto L9;
        r3.bf(r1, r9.getImagePath(), new b(r6, r0, r9, r7));
        return;
    L9:
        return;
    }

    private final void d(List<String> r11, String r12, GameScreenShotReportBean r13, IComGameCallAppCallBack r14) {
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) r1.U(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L7;
        UserInfoKS r3 = r2.u3(com.yy.appbase.account.b.n());
    L8:
        UserInfoKS r4 = r3;
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L14;
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) r5.U(com.yy.appbase.service.g0.class);
        if (r0 == null) goto L15;
        r0.EB(r13.getTargetUid(), new c(r14, r4, r13, r12, r11));
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r9, @NotNull final IComGameCallAppCallBack r10) {
        Intrinsics.checkNotNullParameter(r10, "callback");
        long r0 = com.yy.base.utils.d1.m("key_last_game_screen_shot_report_time");
        com.yy.base.logger.m.l("GameScreenShotReportHandler", "lastTime:" + r0, new Object[0]);
        if ((System.currentTimeMillis() - r0) > 10000) goto L7;
        r10.callGame(new ReportResult(1));
        com.yy.base.logger.m.l("GameScreenShotReportHandler", "call too busy", new Object[0]);
        return;
    L7:
        if ((r9 instanceof String) == false) goto L10;
        com.yy.base.taskexecutor.u.q(new r(r9, this, r10));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.gameScreenShotReport;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.gameScreenShotReportCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
