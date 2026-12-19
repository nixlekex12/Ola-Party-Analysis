package com.yy.hiyo.newhome.homgdialog;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.live.party.R;
import com.yy.appbase.deeplink.data.DeepLinkParam;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.webservice.WebEnvSettings;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k {
    private com.yy.hiyo.home.base.b a;
    private DeepLinkParam b;
    private boolean c;

    class a implements com.yy.hiyo.newhome.yyuri.deeplink.a.d {
        final /* synthetic */ DeepLinkParam a;
        final /* synthetic */ b b;

        a(b r1, DeepLinkParam r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void b(DeepLinkParam r0, GameInfo r1, com.yy.hiyo.gamelist.base.service.a r2) {
            c(r0, r1, r2);
        }

        private static /* synthetic */ void c(DeepLinkParam r4, GameInfo r5, com.yy.hiyo.gamelist.base.service.a r6) {
            r6.TA(r4.gameId);
            GameExtraInfo r0 = new GameExtraInfo();
            Uri r1 = r4.uri;
            if (r1 != null) goto L5;
            r0.setFirstEntType(FirstEntType.UNKNOWN.getValue());
        L17:
            r0.setSecEntType("-1");
            r6.cl(r5, r0);
            return;
        L5:
            if (r1.getBooleanQueryParameter("fromH5", false) == false) goto L9;
            FirstEntType r2 = FirstEntType.H5;
        L7:
            r0.setFirstEntType(r2.getValue());
            r0.setThirdEntType(r4.uri.toString());
            goto L17
        L9:
            if (r4.uri.getBooleanQueryParameter("fromPush", false) == false) goto L12;
            r2 = FirstEntType.PUSH;
            goto L7
        L12:
            if (r4.uri.getBooleanQueryParameter("fromBuy", false) == false) goto L14;
            r2 = FirstEntType.BUY;
            goto L7
        L14:
            r2 = FirstEntType.DDL;
            goto L7
        }

        @Override // com.yy.hiyo.newhome.yyuri.deeplink.a.d
        public void a() {
            m.l("DeepLinkDialogController", "onCoverClick mLinkParams: %s", new Object[]{this.a});
            DeepLinkParam r1 = this.a;     // Catch: Exception -> L39
            if (r1 != null) goto L6;
            b.vO(this.b).W().a();     // Catch: Exception -> L39
            return;
        L6:
            if (p1.k(r1.type, "1") == false) goto L19;
            DeepLinkParam r2 = this.a;     // Catch: Exception -> L39
            int r4 = r2.gameType;     // Catch: Exception -> L39
            if (r4 != 5) goto L10;
            b.tO(this.b, r2.gameId);     // Catch: Exception -> L39
        L24:
            b.vO(this.b).W().a();     // Catch: Exception -> L39
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20026513").p("function_id", "click");     // Catch: Exception -> L39
            if (TextUtils.isEmpty(this.a.gameId) == true) goto L27;
            r0.p("game_id", this.a.gameId);     // Catch: Exception -> L39
        L27:
            long r5 = this.a.uid;     // Catch: Exception -> L39
            if (r5 == 0) goto L31;
            r0.p("user_uid", String.valueOf(r5));     // Catch: Exception -> L39
        L31:
            if (TextUtils.isEmpty(this.a.activityId) == true) goto L34;
            r0.p("activity_id", this.a.activityId);     // Catch: Exception -> L39
        L34:
            if (TextUtils.isEmpty(this.a.pageUrl) == true) goto L36;
            r0.p("page_url", this.a.pageUrl);     // Catch: Exception -> L39
        L36:
            i.O(r0);     // Catch: Exception -> L39
            return;
        L10:
            if (r4 != 1) goto L16;
            final GameInfo r3 = ((com.yy.hiyo.game.service.i) this.b.getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.a.gameId);     // Catch: Exception -> L39
            if (r3 != null) goto L14;
            ToastUtils.q(b.uO(this.b), x0.k(R.string.nogame_matchfail_tip), 0);     // Catch: Exception -> L39
            goto L24
        L14:
            c0 r6 = ServiceManagerProxy.c();     // Catch: Exception -> L39
            final DeepLinkParam r7 = this.a;     // Catch: Exception -> L39
            r6.d(com.yy.hiyo.gamelist.base.service.a.class, new com.yy.hiyo.newhome.homgdialog.a(r7, r3));     // Catch: Exception -> L39
            goto L24
        L16:
            if (r4 != 4) goto L24;
            com.yy.hiyo.game.service.bean.k r8 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_DEEP_LINK);     // Catch: Exception -> L39
            r8.e(this.a.gameId);     // Catch: Exception -> L39
            ((com.yy.hiyo.game.service.f) this.b.getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r8, 2);     // Catch: Exception -> L39
            goto L24
        L19:
            if (p1.k(this.a.type, "2") == false) goto L22;
            WebEnvSettings r9 = new WebEnvSettings();     // Catch: Exception -> L39
            r9.url = this.a.pageUrl;     // Catch: Exception -> L39
            r9.backBtnResId = R.drawable.nav_back_white;     // Catch: Exception -> L39
            r9.usePageTitle = false;     // Catch: Exception -> L39
            r9.isFullScreen = true;     // Catch: Exception -> L39
            r9.disablePullRefresh = true;     // Catch: Exception -> L39
            ((h0) this.b.getServiceManager().U(h0.class)).loadUrl(r9);     // Catch: Exception -> L39
            goto L24
        L22:
            if (p1.k(this.a.type, "3") == false) goto L24;
            m.l("DeepLinkDialogController", "open profile window:%s", new Object[]{String.valueOf(this.a.uid)});     // Catch: Exception -> L39
            ProfileReportBean r10 = new ProfileReportBean();     // Catch: Exception -> L39
            r10.setUid(Long.valueOf(this.a.uid));     // Catch: Exception -> L39
            r10.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.a()));     // Catch: Exception -> L39
            r10.setActId(this.a.activityId);     // Catch: Exception -> L39
            this.b.sendMessage(com.yy.hiyo.user.base.e.z, -1, -1, r10);     // Catch: Exception -> L39
        L39:
            e = move-exception;
            m.d("DeepLinkDialogController", "onCoverClick error: " + Log.getStackTraceString(e), new Object[0]);
        }

        @Override // com.yy.hiyo.newhome.yyuri.deeplink.a.d
        public void onClose() {
            b.vO(this.b).W().a();
            b.wO(this.b, null);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.homgdialog.b$b, reason: collision with other inner class name */
    class RunnableC2192b implements Runnable {
        final /* synthetic */ com.yy.hiyo.newhome.yyuri.deeplink.a a;
        final /* synthetic */ b b;

        RunnableC2192b(b r1, com.yy.hiyo.newhome.yyuri.deeplink.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.vO(this.b).W().x(this.a);
        }
    }

    public b(com.yy.framework.core.m r1, com.yy.hiyo.home.base.b r2) {
        super(r1);
        this.a = r2;
    }

    private void AO(DeepLinkParam r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r7.coverImg) == false) goto L7;
    L13:
        m.d("DeepLinkDialogController", "showDistributionDialog, coverImg is empty or not start with http: %s", new Object[]{r7.coverImg});
        return;
    L7:
        if (r7.coverImg.startsWith("http") == false) goto L13;
        com.yy.hiyo.newhome.yyuri.deeplink.a r0 = new com.yy.hiyo.newhome.yyuri.deeplink.a(r7.coverImg, new a(this, r7));
        m.l("DeepLinkDialogController", "showDeepLinkDialog isDialogShowing %b", new Object[]{Boolean.valueOf(this.a.W().m())});
        if (this.a.W().m() == true) goto L15;
        u.X(new RunnableC2192b(this, r0), 300);
        return;
    }

    private void BO(String r3) {
        com.yy.hiyo.game.service.bean.k r0 = new com.yy.hiyo.game.service.bean.k(GameContextDef$JoinFrom.FROM_DEEP_LINK);
        r0.e(r3);
        r0.f("default");
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).l6(r0, 3);
    }

    static /* synthetic */ void tO(b r0, String r1) {
        r0.BO(r1);
    }

    static /* synthetic */ Context uO(b r0) {
        return r0.mContext;
    }

    static /* synthetic */ com.yy.hiyo.home.base.b vO(b r0) {
        return r0.a;
    }

    static /* synthetic */ DeepLinkParam wO(b r0, DeepLinkParam r1) {
        r0.b = r1;
        return r1;
    }

    private void xO() {
        m.l("DeepLinkDialogController", "handleDistributionData, isAtHomePage: %b, mLinkParams: %s", new Object[]{Boolean.valueOf(this.c), this.b});
        DeepLinkParam r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.c == true) goto L8;
        return;
    L8:
        if (p1.k(r0.type, "1") == true) goto L12;
        if (p1.k(this.b.type, "2") == true) goto L12;
    L13:
        AO(this.b);
    L15:
        this.b = null;
        return;
    L12:
        if (l.K() == false) goto L13;
        m.d("DeepLinkDialogController", "handleDistributionData, 首次安装启动，不弹窗", new Object[0]);
        this.b = null;
        goto L15
    }

    public void onHomeMainHidden() {
        this.c = false;
    }

    public void yO(DeepLinkParam r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        this.b = r1;
        if (this.c == false) goto L8;
        xO();
        return;
    }

    public void zO() {
        this.c = true;
        if (this.b == null) goto L6;
        xO();
        return;
    }
}
