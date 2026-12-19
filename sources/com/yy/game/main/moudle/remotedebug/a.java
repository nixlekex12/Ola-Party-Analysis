package com.yy.game.main.moudle.remotedebug;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.DownloadGameErrorInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.callback.IGameDownloadCallback;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.framework.loader.WebGameLoader;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a extends l implements IGameDownloadCallback, com.yy.hago.gamesdk.remotedebug.b {
    private static final String l = "a";
    static final IGameDownloadCallback m = null;
    private RemoteDebugWindow a;
    private RemoteGameDebugService b;
    private Map<String, IGameDownloadCallback> c;
    private GameInfo d;
    private boolean f;
    private String g;
    private boolean h;
    private String i;
    private String j;
    private boolean k;

    /* JADX INFO: renamed from: com.yy.game.main.moudle.remotedebug.a$a, reason: collision with other inner class name */
    public static class C0974a implements IGameDownloadCallback {
        static final IGameDownloadCallback a = null;

        static {
            a = new C0974a();
        }

        public C0974a() {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadBegin(BasicGameInfo r1) {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadError(BasicGameInfo r1, int r2, String r3) {
        }

        @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
        public void onDownloadSucceed(BasicGameInfo r1) {
        }
    }

    static {
        m = new C0974a();
    }

    public a(m r2) {
        super(r2);
        z.i().p(com.yy.appbase.notify.a.j, this);
        z.i().p(com.yy.appbase.notify.a.k, this);
    }

    private void AO(GameInfo r5, GameExtraInfo r6) {
        if (r6 == null) goto L4;
        String r0 = r6.getRoomId();
        boolean r1 = r6.isCreateNewIfNoRoom();
    L5:
        IndieGamePlayContext r2 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_HOME).roomId(r0).build();
        if (r6 == null) goto L11;
        String r7 = r6.getExtend();
        if (p1.G(r7) == false) goto L10;
        r2.addExtendValue("extend_from_h5", r7);
    L10:
        r2.addExtendValue("createNewIfNoRoom", Boolean.valueOf(r1));
    L11:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r5, r2);
        return;
    L4:
        r0 = "";
        r1 = false;
        goto L5
    }

    private void CO(GameInfo r4, GameExtraInfo r5) {
        i r0 = new i(GameContextDef$JoinFrom.FROM_HOME);
        if (r4.getExt() == null) goto L5;
        r0.addAllKV(r4.getExt());
    L5:
        if (r5 == null) goto L7;
        r0.addExtendValue("isMatchAi", Boolean.valueOf(r5.isMatchAi()));
        r0.addExtendValue("matchAiSex", Integer.valueOf(r5.getMatchAiSex()));
        r0.addExtendValue("matchTargetUid", Long.valueOf(r5.getTargetUid()));
    L7:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).R6(r4, r0, null);
    }

    private void DO() {
        com.yy.base.logger.m.l(l, "updateDebugAble mMd5:" + this.j + " mDownloaded:" + this.k, new Object[0]);
        RemoteDebugWindow r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.j != null) goto L7;
        return;
    L7:
        if (this.k == false) goto L15;
        boolean r1 = this.h;
        f r2 = r0.getEnvSettingPager();
        if (r1 == false) goto L11;
        r2.Ic();
        return;
    L11:
        r2.qc();
        return;
    }

    private void tO(String r3, IGameDownloadCallback r4) {
        if (this.c != null) goto L5;
        this.c = new HashMap(4);
    L5:
        this.c.put(r3, r4);
    }

    private void uO(GameInfo r2, IGameDownloadCallback r3) {
        tO(r2.getGid(), r3);
        wO(r2);
    }

    private void vO(String r12, String r13) {
        GameInfo r0 = this.d;
        if (r0 != null) goto L5;
    L8:
        GameInfo r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(this.g);
        GameInfo.Builder r2 = GameInfo.newBuilder(GameInfoSource.DEBUG);
        r2.gid(this.g);
        r2.defLang("en-us");
        r2.gname("RemoteDebug");
        r2.desc("RemoteDebug");
        r2.iconUrl("https://o-id.ihago.net/lianyundemo_yn1544612635.png");
        r2.screenDire(1);
        r2.rootTemplate(1);
        r2.modulerUrl(r13);
        r2.modulerMd5(r12);
        r2.modulerVerName("");
        r2.modulerVer("" + (System.currentTimeMillis() / 1000));
        r2.voiceType(1);
        if (this.f == false) goto L11;
        int r14 = 2;
    L12:
        r2.screenDire(r14);
        r2.gameType(2);
        r2.gameMode(9);
        r2.socketType(2);
        r2.langList(Arrays.asList(new String[]{"id", "en-us", "hi", "th", "vi", "pt-br", "ar", "ja"}));
        if (r1 == null) goto L19;
        r2.gameMode(r1.getGameMode());
        r2.gameType(r1.getGameType());
        r2.defLang(r1.getDefLang());
        if (r1.getLangList() != null) goto L17;
    L22:
        if (r1 != null) goto L24;
    L27:
        r2.socketType(2);
    L28:
        this.d = r2.build();
        if (this.a == null) goto L31;
        RemoteGameDebugService.k.g("download begin " + this.d.getModulerUrl());
        this.a.getEnvSettingPager().onDownloadBegin(this.d);
    L31:
        uO(this.d, this);
        return;
    L24:
        if (r1.getGameMode() == 9) goto L27;
        r2.socketType(1);
        goto L28
    L17:
        if (r1.getLangList().size() <= 0) goto L22;
        r2.langList(r1.getLangList());
        goto L22
    L19:
        RemoteDebugWindow r3 = this.a;
        if (r3 == null) goto L22;
        r3.uc("error : Can't get game info from server, try use test environment");
        goto L22
    L11:
        r14 = 1;
        goto L12
    L5:
        if (r13.equals(r0.getModulerUrl()) == false) goto L8;
        DO();
    }

    private void wO(GameInfo r4) {
        xO(r4.getGid()).onDownloadBegin(r4);
        r4.downloadInfo.setFrom(GameDownloadInfo.DownloadFrom.home);
        if (((IGameService) getServiceManager().U(IGameService.class)).ak(r4) == false) goto L5;
        this.k = true;
        DO();
        return;
    L5:
        ((IGameService) getServiceManager().U(IGameService.class)).Wf(r4, GameDownloadInfo.DownloadType.no_pause);
        ((IGameService) getServiceManager().U(IGameService.class)).SD(r4.getGid());
    }

    @Nonnull
    private IGameDownloadCallback xO(String r2) {
        if (r.e(r2) == true) goto L15;
        Map<String, IGameDownloadCallback> r0 = this.c;
        if (r0 == null) goto L15;
        if (r0.get(r2) == null) goto L15;
        IGameDownloadCallback r3 = this.c.get(r2);
        if (r3 == null) goto L13;
        return r3;
    L13:
        return m;
    L15:
        return m;
    }

    private void yO(@Nonnull GameInfo r5) {
        int r0 = r5.getGameMode();
        if (r0 != 1) goto L5;
        CO(r5, null);
        return;
    L5:
        if (r0 != 6) goto L7;
        AO(r5, null);
        return;
    L7:
        if (r0 == 9) goto L9;
        com.yy.base.logger.m.d(l, "unknown game mode %d", new Object[]{Integer.valueOf(r5.getGameMode())});
        return;
    L9:
        j r1 = new j(GameContextDef$JoinFrom.FROM_DEFAULT);
        r1.setGameInfo(r5);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r5, r1);
    }

    private void zO(String r2) {
        if (this.c != null) goto L5;
        return;
    L5:
        if (r.e(r2) == true) goto L9;
        this.c.remove(r2);
        return;
    }

    public void BO(boolean r1, IGameDownloadCallback r2) {
        yO(this.d);
    }

    public void EO(boolean r2) {
        this.f = r2;
        GameInfo r0 = this.d;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 2;
    L7:
        r0.setScreenDir(r3);
        return;
    L6:
        r3 = 1;
        goto L7
    }

    public void FO(String r2) {
        this.b.v(r2);
    }

    @Override // com.yy.hago.gamesdk.remotedebug.b
    public void bb(@NotNull String r3, @NotNull String r4, @NotNull String r5, int r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.equals(this.j) == true) goto L23;
        RemoteDebugWindow r7 = this.a;
        if (r7 == null) goto L8;
        r7.uc("newer version detected");
    L8:
        this.g = r3;
        this.j = r4;
        boolean r0 = true;
        if (r6 == 1) goto L12;
        r0 = false;
    L12:
        this.h = r0;
        com.yy.base.logger.m.l(l, "remote gameId onReady: " + this.g + " " + this.j, new Object[0]);
        GameInfo r8 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3);
        if (r8 != null) goto L15;
    L17:
        if (r8 != null) goto L19;
        this.a.uc("error game has no server info check if your app env is Test");
    L19:
        RemoteGameDebugService.a r9 = RemoteGameDebugService.k;
        String r10 = ".zip";
    L20:
        this.i = r9.e(r10, r3);
        vO(r4, this.i);
        return;
    L15:
        if (r8.getGameType() != 3) goto L17;
        r9 = RemoteGameDebugService.k;
        r10 = ".pkg";
        goto L20
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.what == com.yy.hiyo.game.a.a) goto L7;
        return;
    L7:
        if (this.a != null) goto L9;
        com.yy.base.logger.m.l(l, "RemoteDebugController SHOW_REMOTE_DEBUG_WINDOW", new Object[0]);
        this.b = new RemoteGameDebugService(this);
        this.a = new RemoteDebugWindow(this.mContext, this);
        WebGameLoader.y.d();
        DO();
    L9:
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3.what != com.yy.hiyo.game.a.b) goto L7;
        return this.d;
    L7:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        super.notify(r4);
        int r0 = r4.a;
        if (r0 != com.yy.appbase.notify.a.j) goto L10;
        Object r5 = r4.b;
        if ((r5 instanceof GameInfo) == true) goto L7;
        return;
    L7:
        if (((GameInfo) r5).gid.equals(this.g) == false) goto L18;
        this.k = true;
        DO();
        return;
    L18:
        return;
    L10:
        if (r0 != com.yy.appbase.notify.a.k) goto L20;
        Object r6 = r4.b;
        if ((r6 instanceof DownloadGameErrorInfo) == false) goto L21;
        DownloadGameErrorInfo r7 = (DownloadGameErrorInfo) r6;
        onDownloadError(r7.gameInfo, r7.code, r7.msg);
        if (r7.gameInfo.gid.equals(this.g) == false) goto L22;
        this.k = false;
        this.a.getEnvSettingPager().onDownloadError(r7.gameInfo, r7.code, r7.msg);
        return;
    L22:
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadBegin(BasicGameInfo r1) {
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadError(BasicGameInfo r2, int r3, String r4) {
        IGameDownloadCallback r0 = xO(r2.getGid());
        if (r0 == this) goto L5;
        r0.onDownloadError(r2, r3, r4);
    L5:
        zO(r2.getGid());
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadSucceed(BasicGameInfo r1) {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        if (r2 != this.a) goto L5;
        this.a = null;
    L5:
        t();
    }

    public void t() {
        com.yy.base.logger.m.l(l, "RemoteDebugController finish", new Object[0]);
        RemoteDebugWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
        this.a = null;
    L5:
        RemoteGameDebugService r1 = this.b;
        if (r1 == null) goto L8;
        r1.r();
    L8:
        WebGameLoader.y.a();
        z.i().t(com.yy.appbase.notify.a.j, this);
        z.i().t(com.yy.appbase.notify.a.k, this);
    }
}
