package com.yy.game.main;

import android.content.Context;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.GameResultDBBean;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.config.lb;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.x;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.main.model.j;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.GameWinLossResult;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IChannelGameListModel;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.p;
import com.yy.hiyo.game.framework.download.i;
import com.yy.hiyo.game.framework.download.k;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes5.dex */
public class c extends l implements IGameService, k {
    private boolean a;
    private boolean b;
    private i c;
    private C0965c d;
    private final com.yy.hiyo.game.framework.download.version.i f;
    private j g;

    class a implements h0 {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (x.h(c.tO(this.a)) == true) goto L11;
            x.d(c.uO(this.a), "market://details?id=com.live.party");     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            m.w("GameController", "open google play error %s", new Object[]{e});
            x.d(c.vO(this.a), "https://play.google.com/store/apps/details?id=com.live.party");
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = g.N(com.yy.base.g.b);
            c.yO(this.a).o0(c.wO(this.a), r0);
            c.xO(this.a, r0);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.main.c$c, reason: collision with other inner class name */
    class C0965c extends com.yy.hiyo.game.service.protocol.a implements com.yy.hiyo.game.service.protocol.d, com.yy.hiyo.game.service.protocol.g {
        final /* synthetic */ c a;

        C0965c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void b(String r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void c(com.yy.hiyo.game.service.bean.l r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void d(com.yy.hiyo.game.service.bean.l r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2, int r3) {
            if (r3 == 0) goto L5;
            this.a.Ou("match_game");
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r1, @Nonnull com.yy.hiyo.game.service.bean.i r2) {
            this.a.on("match_game");
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void onDestroy() {
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r1, int r2) {
            this.a.Ou("playing_game");
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameViewHide(com.yy.hiyo.game.service.bean.j r4) {
            boolean r5 = lb.b.a();
            m.l("GameController", "onGameViewHide:" + r5, new Object[0]);
            if (r5 == false) goto L6;
            this.a.Ou("playing_game");
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameViewShow(com.yy.hiyo.game.service.bean.j r4) {
            boolean r5 = lb.b.a();
            m.l("GameController", "onGameViewShow:" + r5, new Object[0]);
            if (r5 == false) goto L6;
            this.a.on("playing_game");
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onJoinGame(com.yy.hiyo.game.service.bean.j r2) {
            this.a.on("playing_game");
            this.a.Ou("match_game");
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(com.yy.hiyo.game.service.bean.j r1) {
        }
    }

    public c(com.yy.framework.core.m r2) {
        super(r2);
        GameDataModel r0 = GameDataModel.instance;
        r0.registerGameNotify();
        r0.registerGameResultNotify();
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.xO(r2);
        this.f = new com.yy.hiyo.game.framework.download.version.i();
        registerMessage(com.yy.hiyo.game.a.h);
    }

    private long AO(String r3) {
        Calendar r4 = Calendar.getInstance(Calendar.getInstance().getTimeZone());
        r4.setTimeInMillis(System.currentTimeMillis());
        r4.set(11, 0);
        r4.set(12, 0);
        r4.set(13, 0);
        r4.set(14, 0);
        return r4.getTimeInMillis();
    }

    private void CO() {
        if (this.d != null) goto L5;
        this.d = new C0965c(this);
    L5:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).sx(this.d);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.d);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Qp(this.d);
    }

    static /* synthetic */ Context tO(c r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context uO(c r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context vO(c r0) {
        return r0.mContext;
    }

    static /* synthetic */ boolean wO(c r0) {
        return r0.b;
    }

    static /* synthetic */ boolean xO(c r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ i yO(c r0) {
        return r0.zO();
    }

    @NonNull
    private i zO() {
        if (this.c != null) goto L15;
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.c != null) goto L9;
        this.c = new i();     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return this.c;
    }

    public boolean BO(@NonNull GameInfo r4, boolean r5) {
        m.l("GameController", "isGameValid checkByType: " + r5, new Object[0]);
        if (GameInfo.isLocalGamePlugin(r4) == false) goto L5;
        return true;
    L5:
        if (r5 == false) goto L12;
        if (r4.isWebIndineGame() == false) goto L9;
    L10:
        return true;
    L9:
        if (r4.isCloudGame() == true) goto L10;
    L12:
        return zO().i0(r4);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void GD(RecycleImageView r2, String r3) {
        com.yy.hiyo.game.framework.module.common.f.e().g(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public int GL(@NonNull GameInfo r2) {
        return GameVersion.a.C(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void JB(GameInfo r2) {
        zO().C(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean Jk(@NonNull GameInfo r2) {
        if (GameInfo.isLocalGamePlugin(r2) == false) goto L7;
        return true;
    L7:
        return zO().K(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public com.yy.hiyo.game.source.b L3(h r2) {
        return new com.yy.game.main.model.gamesource.f(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public IChannelGameListModel Lj() {
        if (this.g != null) goto L6;
        this.g = new j();
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void Ou(String r2) {
        zO().H0(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void Pr(long r2) {
        com.yy.game.main.invite.a.a.a(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void SD(String r2) {
        com.yy.hiyo.game.framework.module.common.f.e().i(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public List<String> SK() {
        ArrayList r0 = new ArrayList();
        List<com.yy.hiyo.game.framework.download.version.g> r1 = GameVersion.a.B();
        if (r.f(r1) == true) goto L10;
        Iterator<com.yy.hiyo.game.framework.download.version.g> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        com.yy.hiyo.game.framework.download.version.g r3 = r2.next();
        if (r3 == null) goto L6;
        r0.add(r3.e());
    L10:
        return r0;
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public com.yy.hiyo.game.service.a WL() {
        return com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO();
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean Wf(@NonNull GameInfo r2, GameDownloadInfo.DownloadType r3) {
        if (GameInfo.isLocalGamePlugin(r2) == false) goto L7;
        return true;
    L7:
        return zO().L(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void X6() {
        com.yy.hiyo.game.framework.engine.cocos.e.d0();
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean Zl(@NonNull GameInfo r2, GameDownloadInfo.DownloadType r3, int r4) {
        if (GameInfo.isLocalGamePlugin(r2) == false) goto L7;
        return true;
    L7:
        return zO().P(r2, r3, r4);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean ak(@NonNull GameInfo r2) {
        return lb(r2, false);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean ax(String r12) {
        GameInfo r13 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r12);
        if (r13 != null) goto L14;
        return true;
    L14:
        int r2 = VersionUtils.i();     // Catch: Exception -> L11
        if (r13.getMinSupportAppVersion() != 0) goto L8;
        return true;
    L8:
        if (r13.getMinSupportAppVersion() <= r2) goto L18;
        this.mDialogLinkManager.x(new f0(x0.l(R.string.short_summary_min_support_version, new Object[]{r13.getGname()}), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this)));     // Catch: Exception -> L11
        return false;
    L18:
        return true;
    L11:
        e = move-exception;
        m.c("GameController", "checkMinSupportVersion", e, new Object[0]);
        return true;
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void bK() {
        com.yy.appbase.data.j r0 = ((o) getServiceManager().U(o.class)).Pk(GameResultDBBean.class);
        if (r0 != null) goto L5;
        return;
    L5:
        GameResultBean r1 = GameResultBean.newBuilder().resultTime(Long.valueOf(AO(""))).build();
        p.f().e(r1, r0);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void dE() {
        this.f.b();
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.hiyo.game.a.h) goto L15;
        Object r4 = r3.obj;
        if ((r4 instanceof String) == false) goto L13;
        if (com.yy.hiyo.game.framework.engine.d.h((String) r4) != 2) goto L9;
        boolean r5 = true;
    L11:
        return Boolean.valueOf(r5);
    L9:
        r5 = false;
        goto L11
    L13:
        return Boolean.FALSE;
    L15:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean hf(@NonNull GameInfo r2, GameDownloadInfo.DownloadType r3, int r4) {
        if (GameInfo.isLocalGamePlugin(r2) == false) goto L7;
        return true;
    L7:
        return zO().M(r2, r3, r4);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void init() {
        m.l("GameController", "init", new Object[0]);
        com.yy.hiyo.game.framework.download.j.b();
        com.yy.hiyo.game.framework.download.d.g().d(this);
        if (this.a == true) goto L5;
        this.b = g.N(com.yy.base.g.b);
        this.a = true;
    L5:
        CO();
        this.f.d();
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void jj(@NonNull List<String> r3, @NonNull List<List<String>> r4, @NonNull com.yy.appbase.callback.b<List<Map<String, GameWinLossResult>>> r5) {
        com.yy.appbase.data.j r0 = ((o) getServiceManager().U(o.class)).Pk(GameResultDBBean.class);
        if (r0 != null) goto L6;
        r5.W8(-1, "gameresultdbbean is null", new Object[0]);
        return;
    L6:
        p.f().l(r0, r3, r4, r5);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void lO() {
        this.f.c();
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean lb(@NonNull GameInfo r2, boolean r3) {
        if (GameInfo.isLocalGamePlugin(r2) == false) goto L7;
        return true;
    L7:
        return GameVersion.a.N(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public String mq(@NonNull String r2) {
        return GameVersion.a.I(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean oC(String r2) {
        return zO().g0(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void on(String r2) {
        zO().w0(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void onLogout() {
        GameVersion.a.Q();
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void rB(String r2, String r3) {
        zO().x0(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public boolean ry(@NonNull GameInfo r2) {
        return BO(r2, false);
    }

    @Override // com.yy.hiyo.game.framework.download.k
    public void st(@Nullable GameInfo r6, int r7) {
        m.l("GameController", "built in game copy finish code: %s, gameId: %s", new Object[]{Integer.valueOf(r7), r6});
        if (r6 != null) goto L5;
        return;
    L5:
        if (r7 == 0) goto L7;
        return;
    L7:
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class);
        if (r8 != null) goto L11;
        m.d("GameController", "onFinished iGameInfoService is null", new Object[0]);
        return;
    L11:
        GameInfo r9 = r8.getGameInfoByGid(r6.getGid());
        if (r9 != null) goto L15;
        m.d("GameController", "built in game copy finish but not in game list, may had not request game list", new Object[0]);
        return;
    L15:
        int r10 = p1.V(r6.getModulerVer());
        int r0 = p1.V(r9.getModulerVer());
        m.l("GameController", "onFinished builtinVersion: " + r10 + ", version: " + r0, new Object[0]);
        if (r0 > r10) goto L19;
        zO().C(r9);
        y r11 = y.a(com.yy.appbase.notify.a.j);
        r11.b = r9;
        z.i().l(r11);
        return;
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void vK(GameInfo r2) {
        zO().H(r2);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void w() {
        this.f.e(true);
    }

    @Override // com.yy.hiyo.game.service.IGameService
    public void w7() {
        u.q(new b(this));
    }
}
