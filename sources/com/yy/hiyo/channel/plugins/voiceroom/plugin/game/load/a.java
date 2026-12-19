package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private com.yy.hiyo.channel.plugins.voiceroom.common.game.a a;
    private GameInfo b;
    private ChannelPluginData c;
    private u d;
    private Runnable e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.game.load.a$a, reason: collision with other inner class name */
    class RunnableC1668a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1668a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.d("LoadRoomGame", "wait for game list, and timeout", new Object[0]);
            a.a(this.a, null, 5, "timeout");
            this.a.h();
        }
    }

    class b implements u {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(GameInfoSource r4, List<GameInfo> r5) {
            m.l("LoadRoomGame", "onGameInfoChanged type: %s, list: %s", new Object[]{r4, Integer.valueOf(r.t(r5))});
            if (r4 == GameInfoSource.IN_VOICE_ROOM) goto L5;
            return;
        L5:
            if (r.f(r5) == true) goto L9;
            com.yy.base.taskexecutor.u.Z(a.b(this.a));
            a.c(this.a);
            a r6 = this.a;
            a.e(r6, a.d(r6));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.game.a a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ a c;

        c(a r1, com.yy.hiyo.channel.plugins.voiceroom.common.game.a r2, GameInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.game.a a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;
        final /* synthetic */ a f;

        d(a r1, com.yy.hiyo.channel.plugins.voiceroom.common.game.a r2, GameInfo r3, long r4, long r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c, this.d);
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.plugins.voiceroom.common.game.a a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ a f;

        e(a r1, com.yy.hiyo.channel.plugins.voiceroom.common.game.a r2, GameInfo r3, int r4, String r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c(this.b, this.c, this.d);
        }
    }

    public a() {
        this.e = new RunnableC1668a(this);
    }

    static /* synthetic */ void a(a r0, GameInfo r1, int r2, String r3) {
        r0.p(r1, r2, r3);
    }

    static /* synthetic */ Runnable b(a r0) {
        return r0.e;
    }

    static /* synthetic */ void c(a r0) {
        r0.q();
    }

    static /* synthetic */ ChannelPluginData d(a r0) {
        return r0.c;
    }

    static /* synthetic */ void e(a r0, ChannelPluginData r1) {
        r0.j(r1);
    }

    private void f() {
        ((i) ServiceManagerProxy.d().U(i.class)).addGameInfoListener(k(), true);
    }

    public static boolean g(@NonNull ChannelPluginData r8, @NonNull GameInfo r9) {
        long r0 = r8.getVersion();
        long r2 = p1.X(r9.getModulerVer());
        if (r0 != r2) goto L10;
        if (r9.getGameMode() == 8) goto L16;
        return false;
    L16:
        return true;
    L10:
        if ((r0 / 10000) == (r2 / 10000)) goto L12;
    L14:
        return false;
    L12:
        if (r9.getGameMode() != 8) goto L14;
        return true;
    }

    private void i() {
        ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).Wf(this.b, GameDownloadInfo.DownloadType.no_pause);
        s();
    }

    private synchronized void j(ChannelPluginData r9) {
        monitor-enter(this);
        Object[] r4 = new Object[1];     // Catch: Throwable -> L37
        if (r9 != null) goto L7;
        boolean r6 = true;
    L8:
        r4[0] = Boolean.valueOf(r6);     // Catch: Throwable -> L37
        m.l("LoadRoomGame", "downloadInner info == null: %b", r4);     // Catch: Throwable -> L37
        r();     // Catch: Throwable -> L37
        if (r9 != null) goto L11;
    L34:
        m.d("LoadRoomGame", "loadGame illegal game info", new Object[0]);     // Catch: Throwable -> L37
        p(null, 100, "illegal game info");     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L11:
        if (TextUtils.isEmpty(r9.getPluginId()) == true) goto L34;
        GameInfo r2 = ((i) ServiceManagerProxy.d().U(i.class)).getVoiceRoomGameInfoByGid(r9.getPluginId());     // Catch: Throwable -> L37
        this.b = r2;     // Catch: Throwable -> L37
        if (r2 != null) goto L22;
        boolean r0 = ((i) ServiceManagerProxy.d().U(i.class)).hasLoadRoomGameList();     // Catch: Throwable -> L37
        String r10 = p1.p("can not found game info in list with gid: %s,loaded:%b", new Object[]{r9.getPluginId(), Boolean.valueOf(r0)});     // Catch: Throwable -> L37
        m.d("LoadRoomGame", r10, new Object[0]);     // Catch: Throwable -> L37
        if (r0 == false) goto L18;
        p(null, 3, r10);     // Catch: Throwable -> L37
    L19:
        monitor-exit(this);
        return;
    L18:
        p(null, 2, r10);     // Catch: Throwable -> L37
        goto L19
    L22:
        if (g(r9, r2) == true) goto L27;
        String r11 = p1.p("version(%s) and local version(%s) is not compatibility ", new Object[]{Long.valueOf(r9.getVersion()), this.b.getModulerVer()});     // Catch: Throwable -> L37
        m.d("LoadRoomGame", r11, new Object[0]);     // Catch: Throwable -> L37
        p(this.b, 3, r11);     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L27:
        if (((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(this.b) == false) goto L31;
        p(this.b, 1, "");     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L31:
        i();     // Catch: Throwable -> L37
        monitor-exit(this);
        return;
    L7:
        r6 = false;
    L37:
        th = move-exception;
        throw th;
    }

    private u k() {
        if (this.d != null) goto L6;
        this.d = new b(this);
    L6:
        return this.d;
    }

    private boolean l() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return false;
    L5:
        if (ServiceManagerProxy.d().U(i.class) != null) goto L8;
        return false;
    L8:
        return ((i) ServiceManagerProxy.d().U(i.class)).hasLoadRoomGameList();
    }

    private void n(GameInfo r3) {
        com.yy.hiyo.channel.plugins.voiceroom.common.game.a r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        r0.b(r3);
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new c(this, r0, r3));
    }

    private void o(GameInfo r10, long r11, long r13) {
        com.yy.hiyo.channel.plugins.voiceroom.common.game.a r2 = this.a;
        if (r2 != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        r2.a(r10, r11, r13);
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new d(this, r2, r10, r11, r13));
    }

    private void p(GameInfo r8, int r9, String r10) {
        com.yy.hiyo.channel.plugins.voiceroom.common.game.a r2 = this.a;
        if (r2 != null) goto L6;
        return;
    L6:
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        r2.c(r8, r9, r10);
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new e(this, r2, r8, r9, r10));
    }

    private void q() {
        if (this.d == null) goto L6;
        ((i) ServiceManagerProxy.d().U(i.class)).removeGameInfoListener(this.d);
        this.d = null;
        return;
    }

    private void r() {
        GameInfo r0 = this.b;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.e(r0.downloadInfo, this);
        return;
    }

    private void s() {
        com.yy.base.event.kvo.a.c(this.b.downloadInfo, this);
    }

    public synchronized void h() {
        monitor-enter(this);
        r();     // Catch: Throwable -> L6
        com.yy.base.taskexecutor.u.Z(this.e);     // Catch: Throwable -> L6
        p(this.b, 6, "destroy");     // Catch: Throwable -> L6
        this.a = null;     // Catch: Throwable -> L6
        this.b = null;     // Catch: Throwable -> L6
        q();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void m(ChannelPluginData r3, com.yy.hiyo.channel.plugins.voiceroom.common.game.a r4) {
        monitor-enter(this);
        this.a = r4;     // Catch: Throwable -> L11
        if (l() == true) goto L8;
        this.c = r3;     // Catch: Throwable -> L11
        f();     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.u.Z(this.e);     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.u.r(this.e, 10000);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L8:
        j(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class)
    public void onState(com.yy.base.event.kvo.b r4) {
        GameDownloadInfo r5 = (GameDownloadInfo) r4.t();
        m.o();
        if (r5.getState() != GameDownloadInfo.DownloadState.download_start) goto L6;
        n(this.b);
        return;
    L6:
        if (r5.getState() != GameDownloadInfo.DownloadState.download_fail) goto L10;
        String r6 = p1.p("download failed with error: %s", new Object[]{r5.downloadErrInfo});
        m.d("LoadRoomGame", r6, new Object[0]);
        p(this.b, 4, r6);
    L8:
        h();
        return;
    L10:
        if (r5.getState() != GameDownloadInfo.DownloadState.download_finish) goto L14;
        p(this.b, 1, "");
        goto L8
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class)
    public void onUpdateProgress(com.yy.base.event.kvo.b r9) {
        GameDownloadInfo r10 = (GameDownloadInfo) r9.t();
        m.o();
        if (r10.getState() == GameDownloadInfo.DownloadState.downloading) goto L5;
        return;
    L5:
        o(this.b, r10.getTotalBytes(), r10.getProgress());
    }
}
