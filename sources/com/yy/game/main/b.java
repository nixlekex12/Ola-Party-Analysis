package com.yy.game.main;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.o0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.bean.l;
import com.yy.hiyo.game.service.bean.n;
import com.yy.hiyo.game.service.callback.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k implements com.yy.hiyo.game.service.f {
    com.yy.game.main.f a;
    com.yy.game.main.filter.b b;
    private com.yy.hiyo.game.framework.g c;
    private CopyOnWriteArrayList<WeakReference<com.yy.hiyo.game.service.protocol.c>> d;
    private CopyOnWriteArrayList<WeakReference<com.yy.hiyo.game.service.protocol.d>> f;
    private List<WeakReference<com.yy.hiyo.game.service.protocol.g>> g;
    private GameReportV1.IReporter h;
    private com.yy.hiyo.game.service.protocol.c i;
    private com.yy.hiyo.game.service.protocol.d j;
    private com.yy.hiyo.game.service.protocol.g k;

    class a implements GameReportV1.IReporter {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.helper.GameReportV1.IReporter
        public void report(@NotNull Map<String, String> r5) {
            StatisContent r0 = new StatisContent();
            if (r5 == null) goto L11;
            Iterator<String> r1 = r5.keySet().iterator();
        L6:
            if (r1.hasNext() == false) goto L8;
            String r2 = r1.next();
            r0.h(r2, r5.get(r2));
            goto L6
        L8:
            com.yy.hiyo.game.framework.report.h.k(r0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.main.b$b, reason: collision with other inner class name */
    class C0964b implements com.yy.hiyo.game.service.protocol.c {
        final /* synthetic */ b a;

        C0964b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onEngineInitFinish(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onEngineInitFinish(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r3, int r4) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameExited(r3, r4);
            goto L4
        L9:
            if (b.vO(this.a) == null) goto L17;
            b.vO(this.a).e(r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameReady(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameReady(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewAttach(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameViewAttach(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewDetach(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameViewDetach(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewHide(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameViewHide(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewInit(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameViewInit(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewShow(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onGameViewShow(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onJoinGame(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onJoinGame(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(j r3, int r4, DefaultWindow r5) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onLoadGameFinish(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(j r3, int r4) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onPlayGameFinish(r3, r4);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onPlayGameStart(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPreGameExit(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onPreGameExit(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(j r3) {
            Iterator r0 = b.uO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.c r1 = (com.yy.hiyo.game.service.protocol.c) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onPreloadGame(r3);
            goto L4
        }
    }

    class c implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r3, @Nonnull com.yy.hiyo.game.service.bean.i r4, int r5) {
            Iterator r0 = b.wO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.d r1 = (com.yy.hiyo.game.service.protocol.d) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.e(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r3, @NonNull com.yy.hiyo.game.service.bean.i r4) {
            Iterator r0 = b.wO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.d r1 = (com.yy.hiyo.game.service.protocol.d) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.f(r3, r4);
            goto L4
        }
    }

    class d implements com.yy.hiyo.game.service.protocol.g {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void b(String r3) {
            Iterator r0 = b.xO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.g r1 = (com.yy.hiyo.game.service.protocol.g) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.b(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void c(l r3) {
            Iterator r0 = b.xO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.g r1 = (com.yy.hiyo.game.service.protocol.g) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.c(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void d(l r3) {
            Iterator r0 = b.xO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.g r1 = (com.yy.hiyo.game.service.protocol.g) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.d(r3);
            goto L4
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void onDestroy() {
            Iterator r0 = b.xO(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.game.service.protocol.g r1 = (com.yy.hiyo.game.service.protocol.g) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L4;
            r1.onDestroy();
            goto L4
        }
    }

    class e extends FilterRunnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ j b;
        final /* synthetic */ b c;

        e(b r1, GameInfo r2, com.yy.hiyo.game.service.bean.a r3, GameInfo r4, j r5) {
            this.c = r1;
            this.a = r4;
            this.b = r5;
            super(r2, r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.yO(this.c, this.a, this.b);
        }
    }

    class f extends FilterRunnable {
        final /* synthetic */ l a;
        final /* synthetic */ com.yy.hiyo.game.service.protocol.g b;
        final /* synthetic */ b c;

        f(b r1, GameInfo r2, com.yy.hiyo.game.service.bean.a r3, l r4, com.yy.hiyo.game.service.protocol.g r5) {
            this.c = r1;
            this.a = r4;
            this.b = r5;
            super(r2, r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.zO(this.c, this.gameInfo, this.a, this.b);
        }
    }

    class g extends FilterRunnable {
        final /* synthetic */ com.yy.hiyo.game.service.bean.i a;
        final /* synthetic */ o b;
        final /* synthetic */ b c;

        g(b r1, GameInfo r2, com.yy.hiyo.game.service.bean.a r3, com.yy.hiyo.game.service.bean.i r4, o r5) {
            this.c = r1;
            this.a = r4;
            this.b = r5;
            super(r2, r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            b.AO(this.c, this.gameInfo, this.a, this.b);
        }
    }

    class h implements com.yy.hiyo.game.framework.g.a {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.c a() {
            return b.BO(this.a);
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.g b() {
            return b.DO(this.a);
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.d c() {
            return b.CO(this.a);
        }
    }

    class i implements com.yy.hiyo.game.framework.g.a {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.c a() {
            return b.BO(this.a);
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.g b() {
            return b.DO(this.a);
        }

        @Override // com.yy.hiyo.game.framework.g.a
        public com.yy.hiyo.game.service.protocol.d c() {
            return b.CO(this.a);
        }
    }

    public b(m r2) {
        super(r2);
        this.b = new com.yy.game.main.filter.b();
        this.c = null;
        this.d = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        this.g = new ArrayList();
        this.h = new a(this);
        this.i = new C0964b(this);
        this.j = new c(this);
        this.k = new d(this);
        this.a = new com.yy.game.main.f(getEnvironment(), this);
        GameReportV1.Companion.setReport(this.h);
    }

    static /* synthetic */ void AO(b r0, GameInfo r1, com.yy.hiyo.game.service.bean.i r2, o r3) {
        r0.SO(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.game.service.protocol.c BO(b r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiyo.game.service.protocol.d CO(b r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.game.service.protocol.g DO(b r0) {
        return r0.k;
    }

    private void EO(com.yy.hiyo.game.service.bean.a r2, GameContextDef$JoinFrom r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getGameFrom() == null) goto L8;
        r2.addExtendValue("game_from", r3.getGameFrom().getId());
        return;
    }

    private boolean FO() {
        if (u.O() == false) goto L5;
        return true;
    L5:
        if (com.yy.base.g.f == true) goto L8;
        com.yy.base.logger.m.d("GameCenterService", "must invoke in main thread", new Object[0]);
        return false;
    L8:
        throw new RuntimeException("must invoke in main thread");
    }

    private CocoViewBean GO(com.yy.hiyo.game.framework.a r1, int[] r2, int r3, int r4) {
        if (r1 == null) goto L4;
        CocoViewBean r5 = r1.UC(r2, r3, r4);
        if (r5 == null) goto L8;
        return r5;
    L8:
        return new CocoViewBean();
    L4:
        return new CocoViewBean();
    }

    private com.yy.hiyo.game.framework.a HO() {
        com.yy.hiyo.game.framework.g r0 = this.c;
        if (r0 == null) goto L16;
        ArrayList<com.yy.hiyo.game.framework.a> r1 = r0.a();
        if (r1 != null) goto L7;
        return null;
    L7:
        if (r1.size() <= 0) goto L25;
        Iterator<com.yy.hiyo.game.framework.a> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L26;
        com.yy.hiyo.game.framework.a r3 = r2.next();
        if (r3 == null) goto L10;
        if (r3.HJ() == false) goto L10;
        return r3;
    L26:
        return null;
    L25:
        return null;
    L16:
        return null;
    }

    private com.yy.hiyo.game.framework.a IO() {
        com.yy.hiyo.game.framework.g r0 = this.c;
        if (r0 == null) goto L16;
        ArrayList<com.yy.hiyo.game.framework.a> r1 = r0.a();
        if (r1 != null) goto L7;
        return null;
    L7:
        if (r1.size() <= 0) goto L25;
        Iterator<com.yy.hiyo.game.framework.a> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L26;
        com.yy.hiyo.game.framework.a r3 = r2.next();
        if (r3 == null) goto L10;
        if (r3.isPlaying() == false) goto L10;
        return r3;
    L26:
        return null;
    L25:
        return null;
    L16:
        return null;
    }

    private com.yy.hiyo.game.framework.a JO() {
        com.yy.hiyo.game.framework.g r0 = this.c;
        if (r0 == null) goto L16;
        ArrayList<com.yy.hiyo.game.framework.a> r1 = r0.a();
        if (r1 != null) goto L7;
        return null;
    L7:
        if (r1.size() <= 0) goto L25;
        Iterator<com.yy.hiyo.game.framework.a> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L26;
        com.yy.hiyo.game.framework.a r3 = r2.next();
        if (r3 == null) goto L10;
        if (r3.vq() == false) goto L10;
        return r3;
    L26:
        return null;
    L25:
        return null;
    L16:
        return null;
    }

    private com.yy.hiyo.game.framework.a KO(int r3, int r4) {
        if (r3 > 0) goto L6;
        return null;
    L6:
        if (this.c != null) goto L9;
        this.c = new com.yy.hiyo.game.framework.g(new i(this));
    L9:
        if (r3 != 6) goto L15;
        if (r4 != 4) goto L15;
        return this.c.b(9, getEnvironment());
    L15:
        return this.c.b(r3, getEnvironment());
    }

    private com.yy.hiyo.game.framework.a LO(GameInfo r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return KO(r2.getGameMode(), r2.getGameType());
    }

    private com.yy.hiyo.game.framework.a MO(j r4) {
        GameInfo r0 = r4.getGameInfo();
        if (r0.getGameMode() == 10) goto L11;
        if (OO(r4) == true) goto L11;
        if (r0.is3DParty() == true) goto L11;
        return null;
    L11:
        if (this.c != null) goto L14;
        this.c = new com.yy.hiyo.game.framework.g(new h(this));
    L14:
        return this.c.d(r4, getEnvironment());
    }

    private boolean NO(GameInfo r5) {
        if (((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithType(r5.gid, GameInfoSource.FLOAT_PLAY) == null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO(com.yy.base.env.a.a() + "float/play?type=1&playId=" + r5.gid);
        return true;
    L9:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    private boolean OO(j r2) {
        if ((r2 instanceof n) == true) goto L5;
    L7:
        return false;
    L5:
        if (r2.getGameInfo().isPopupGame() == false) goto L7;
        return true;
    }

    private <T> boolean PO(List<WeakReference<T>> r2, T r3) {
        Iterator<WeakReference<T>> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        T r0 = r4.next().get();
        if (r0 == null) goto L4;
        if (r0 != r3) goto L4;
        return true;
    L10:
        return false;
    }

    private int QO(GameInfo r5, j r6) {
        if (isPlaying() == false) goto L17;
        if (r5.getGameMode() == 10) goto L17;
        if (OO(r6) == true) goto L17;
        if (r5.is3DParty() == true) goto L17;
        Object r7 = qw();
        Object[] r8 = new Object[1];
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r8[0] = r7;
        com.yy.hiyo.game.framework.k.f("baseGame", "有正在玩的游戏，重进入失败，正在玩的游戏：%s", r8);
        return 1;
    L17:
        if (r5.isBetaTest() == false) goto L20;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_beta_test_game), 1);
    L28:
        if (r5.getGameMode() != 10) goto L30;
    L38:
        com.yy.hiyo.game.framework.a r0 = MO(r6);
    L39:
        if (r0 != null) goto L41;
        return 1;
    L41:
        return r0.Yx(r5, r6);
    L30:
        if (OO(r6) == true) goto L38;
        if (r5.is3DParty() == true) goto L38;
        if (NO(r5) == false) goto L37;
        return 0;
    L37:
        r0 = LO(r5);
        goto L39
    L20:
        if (r5.isFull() == false) goto L24;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
        return 1;
    L24:
        if (r5.isFixing() == false) goto L28;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
        return 1;
    }

    private /* synthetic */ void RO(com.yy.hiyo.game.service.protocol.c r2) {
        TO(this.d, r2);
    }

    private void SO(GameInfo r4, com.yy.hiyo.game.service.bean.i r5, o r6) {
        if (HJ() == false) goto L7;
        com.yy.hiyo.game.framework.k.f("matchGame", "%s 已在匹配中，重复请求匹配 游戏信息：%s，游戏上下文：%s", new Object[]{"[游戏匹配]", r4, r5});
        return;
    L7:
        if (r4.isBetaTest() == false) goto L10;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_beta_test_game), 1);
    L17:
        com.yy.hiyo.game.framework.a r0 = LO(r4);
        if (r0 == null) goto L21;
        r0.R6(r4, r5, r6);
        return;
    L21:
        return;
    L10:
        if (r4.isFull() == false) goto L14;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
        return;
    L14:
        if (r4.isFixing() == false) goto L17;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
    }

    private <T> void TO(List<WeakReference<T>> r5, T r6) {
        Iterator<WeakReference<T>> r0 = r5.iterator();
        WeakReference<T> r1 = null;
    L4:
        if (r0.hasNext() == false) goto L9;
        WeakReference<T> r2 = r0.next();
        T r3 = r2.get();
        if (r3 == null) goto L4;
        if (r3 != r6) goto L4;
        r1 = r2;
        goto L4
    L9:
        if (r1 == null) goto L19;
        r5.remove(r1);
        return;
    }

    private void UO(GameInfo r3, l r4, com.yy.hiyo.game.service.protocol.g r5) {
        if (vq() == false) goto L6;
        com.yy.hiyo.game.framework.k.f("matchGame", "%s 已在组队匹配中，重复进入组队匹配 游戏信息：%s，游戏上下文：%s", new Object[]{"[游戏组队匹配]", r3, r4});
        return;
    L6:
        com.yy.hiyo.game.framework.a r6 = LO(r3);
        if (r6 == null) goto L10;
        r6.LO(r4);
        r6.KO(r5);
        return;
    }

    public static /* synthetic */ void tO(b r0, com.yy.hiyo.game.service.protocol.c r1) {
        r0.RO(r1);
    }

    static /* synthetic */ CopyOnWriteArrayList uO(b r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.g vO(b r0) {
        return r0.c;
    }

    static /* synthetic */ CopyOnWriteArrayList wO(b r0) {
        return r0.f;
    }

    static /* synthetic */ List xO(b r0) {
        return r0.g;
    }

    static /* synthetic */ int yO(b r0, GameInfo r1, j r2) {
        return r0.QO(r1, r2);
    }

    static /* synthetic */ void zO(b r0, GameInfo r1, l r2, com.yy.hiyo.game.service.protocol.g r3) {
        r0.UO(r1, r2, r3);
    }

    @Override // com.yy.hiyo.game.service.f
    public t<CocoViewBean> BG() {
        com.yy.hiyo.game.framework.a r0 = IO();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.xO();
    }

    @Override // com.yy.hiyo.game.service.f
    public void Bn(GameInfo r4, GameContextDef$JoinFrom r5) {
        if (r4 == null) goto L6;
        Object r0 = v.r().m(com.yy.appbase.growth.l.W, r4.gid);
        if ((r0 instanceof String) == false) goto L6;
        HashMap r1 = new HashMap();
        r1.put("extend_game_action", r0);
    L7:
        Qs(r4, r5, r1);
        return;
    L6:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.game.service.f
    public boolean HJ() {
        if (HO() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.game.service.f
    public void Hv(GameInfo r7, GameContextDef$JoinFrom r8, String r9, @Nullable Map<String, Object> r10) {
        if (r10 != null) goto L9;
        r10 = new HashMap();
        if (r7 == null) goto L9;
        Object r3 = v.r().m(com.yy.appbase.growth.l.W, r7.gid);
        if ((r3 instanceof String) == false) goto L9;
        r10.put("extend_game_action", r3);
    L9:
        r10.put("comment_field", r9);
        r10.put("first_ent_type", 7);
        Qs(r7, r8, r10);
    }

    @Override // com.yy.hiyo.game.service.f
    public void Ki(int r2, IGameFliterInterface r3) {
        this.b.a(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.f
    public void LD(GameInfo r9, l r10, com.yy.hiyo.game.service.protocol.g r11) {
        FO();
        if (r9 != null) goto L6;
        com.yy.hiyo.game.framework.k.f("baseGame", "%s 进入组队匹配info == null", new Object[]{"[游戏生命周期]"});
        return;
    L6:
        z.i().l(y.a(GameNotificationDef.GAME_MODLE_INIT));
        z.i().l(y.a(GameNotificationDef.MATCH_MODLE_INIT));
        if (this.b.c(16, new f(this, r9, r10, r10, r11)) == false) goto L9;
        return;
    L9:
        UO(r9, r10, r11);
    }

    @Override // com.yy.hiyo.game.service.f
    public boolean Nl(BasicGameInfo r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        com.yy.hiyo.game.framework.g r1 = this.c;
        if (r1 != null) goto L8;
        return false;
    L8:
        Iterator<com.yy.hiyo.game.framework.a> r2 = r1.c().iterator();
    L10:
        if (r2.hasNext() == false) goto L15;
        com.yy.hiyo.game.framework.a r3 = r2.next();
        if (r3.qw() == null) goto L10;
        return r3.qw().getGid().equals(r5.gid);
    L15:
        return false;
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public void Qp(com.yy.hiyo.game.service.protocol.g r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (PO(this.g, r3) == true) goto L8;
        this.g.add(new WeakReference(r3));
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    public void Qs(GameInfo r13, GameContextDef$JoinFrom r14, Map<String, Object> r15) {
        if (r13 != null) goto L7;
        com.yy.base.logger.m.d("GameCenterService", "startJoinGameFlow game info null!!!", new Object[0]);
        return;
    L7:
        if (((IGameService) getServiceManager().U(IGameService.class)).ry(r13) == true) goto L14;
        com.yy.base.logger.m.d("GameCenterService", "startJoinGameFlow game info not valid!!!,gameInfo:%s", new Object[]{r13});
        if (r15 != null) goto L11;
        return;
    L11:
        if (r15.get("ignoreValid") != null) goto L14;
        return;
    L14:
        if (r13.getGameMode() != 1) goto L20;
        com.yy.hiyo.game.service.bean.i r0 = new com.yy.hiyo.game.service.bean.i(r14);
        if (r15 == null) goto L18;
    L17:
        r0.addAllExtendValue(r15);
        r0.addExtendValue("first_ent_type", o0.b(r15, "first_ent_type", 0));
        r0.addExtendValue("second_ent_type", o0.b(r15, "second_ent_type", 0));
        r0.addExtendValue("third_ent_type", o0.b(r15, "third_ent_type", 0));
        r0.addExtendValue("comment_field", o0.b(r15, "comment_field", ""));
    L18:
        EO(r0, r14);
        R6(r13, r0, null);
        return;
    L20:
        if (r13.getGameMode() != 2) goto L26;
        j r1 = new com.yy.hiyo.game.service.bean.o(r14);
        if (r15 == null) goto L24;
    L23:
        r1.addAllExtendValue(r15);
        r1.addExtendValue("first_ent_type", o0.b(r15, "first_ent_type", 0));
        r1.addExtendValue("second_ent_type", o0.b(r15, "second_ent_type", 0));
        r1.addExtendValue("third_ent_type", o0.b(r15, "third_ent_type", 0));
        r1.addExtendValue("comment_field", o0.b(r15, "comment_field", ""));
    L24:
        r1.setGameInfo(r13);
        EO(r1, r14);
        Yx(r13, r1);
        return;
    L26:
        if (r13.getGameMode() != 3) goto L31;
        r1 = new com.yy.hiyo.game.service.bean.singlegame.a.b(r14).d();
        if (r15 == null) goto L24;
    L31:
        if (r13.getGameMode() != 4) goto L37;
        int r2 = GameModeSP.getGameSelectedMode(r13.gid);
        l r3 = new l(r14);
        if (r15 == null) goto L35;
        r3.addAllExtendValue(r15);
        r3.addExtendValue("first_ent_type", o0.b(r15, "first_ent_type", 0));
        r3.addExtendValue("second_ent_type", o0.b(r15, "second_ent_type", 0));
        r3.addExtendValue("third_ent_type", o0.b(r15, "third_ent_type", 0));
        r3.addExtendValue("comment_field", o0.b(r15, "comment_field", ""));
    L35:
        r3.setGameInfo(r13);
        r3.x(r2);
        r3.p(true);
        EO(r3, r14);
        jf(r13, r3);
        return;
    L37:
        if (r13.getGameMode() != 5) goto L42;
        r0 = new com.yy.hiyo.game.service.bean.i(r14);
        if (r15 == null) goto L18;
    L42:
        if (r13.getGameMode() != 6) goto L47;
        r1 = new IndieGamePlayContext.Builder(r14).build();
        if (r15 == null) goto L24;
    L47:
        if (r13.getGameMode() != 7) goto L52;
        r0 = new com.yy.hiyo.game.service.bean.i(r14);
        if (r15 == null) goto L18;
    L52:
        if (r13.getGameMode() != 9) goto L56;
        r1 = new j(r14);
        if (r15 == null) goto L24;
    L56:
        com.yy.base.logger.m.d("GameCenterService", "startJoinGameFlow not support opporation!!!,gameInfo:%s", new Object[]{r13});
    }

    @Override // com.yy.hiyo.game.service.f
    public void R6(GameInfo r9, com.yy.hiyo.game.service.bean.i r10, o r11) {
        FO();
        if (r9 != null) goto L6;
        com.yy.hiyo.game.framework.k.f("baseGame", "%s 进入匹配info == null", new Object[]{"[游戏生命周期]"});
        return;
    L6:
        z.i().l(y.a(GameNotificationDef.GAME_MODLE_INIT));
        z.i().l(y.a(GameNotificationDef.MATCH_MODLE_INIT));
        if (this.b.c(8, new g(this, r9, r10, r10, r11)) == false) goto L9;
        return;
    L9:
        SO(r9, r10, r11);
    }

    @Override // com.yy.hiyo.game.service.f
    public void SC() {
        this.a.SC();
    }

    @Override // com.yy.hiyo.game.service.f
    public CocoViewBean UC(int[] r2, int r3, int r4) {
        return GO(IO(), r2, r3, r4);
    }

    @Override // com.yy.hiyo.game.service.f
    public j Xj() {
        com.yy.hiyo.game.framework.g r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        ArrayList<com.yy.hiyo.game.framework.a> r1 = r0.a();
        if (r1 != null) goto L8;
    L16:
        return null;
    L8:
        if (r1.size() <= 0) goto L16;
        Iterator<com.yy.hiyo.game.framework.a> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L16;
        com.yy.hiyo.game.framework.a r3 = r2.next();
        if (r3.isPlaying() == false) goto L11;
        return r3.Xj();
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public int Yx(GameInfo r10, j r11) {
        FO();
        if (r10 != null) goto L6;
        com.yy.hiyo.game.framework.k.f("baseGame", "%s 进入游戏info == null", new Object[]{"[游戏生命周期]"});
        return 1;
    L6:
        z.i().l(y.a(GameNotificationDef.GAME_MODLE_INIT));
        if (this.b.c(4, new e(this, r10, r11, r10, r11)) == false) goto L10;
        return 0;
    L10:
        return QO(r10, r11);
    }

    @Override // com.yy.hiyo.game.service.f
    public boolean ab(String r3) {
        return ((com.yy.hiyo.game.service.t) getServiceManager().U(com.yy.hiyo.game.service.t.class)).dj(r3);
    }

    @Override // com.yy.hiyo.game.service.f
    public void eM(com.yy.hiyo.game.service.callback.m r6) {
        if (isPlaying() == false) goto L7;
        com.yy.hiyo.game.framework.a r0 = IO();
        if (r0 == null) goto L7;
        r0.AO(r6);
        boolean r1 = true;
        com.yy.base.logger.m.l("GameCenterService", "leaving game...", new Object[0]);
    L8:
        if (r1 == true) goto L13;
        if (r6 == null) goto L11;
        r6.a(null, null);
    L11:
        com.yy.base.logger.m.d("GameCenterService", "not match game controller,leave immediately!!!!", new Object[0]);
        return;
    L13:
        return;
    L7:
        r1 = false;
        goto L8
    }

    @Override // com.yy.hiyo.game.service.f
    public boolean isPlaying() {
        if (IO() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.game.service.f
    public void jf(GameInfo r2, l r3) {
        LD(r2, r3, null);
    }

    @Override // com.yy.hiyo.game.service.f
    public int kL(GameInfo r3, j r4) {
        FO();
        z.i().l(y.a(GameNotificationDef.GAME_MODLE_INIT));
        if (r3 == null) goto L11;
        if (r3.getGameMode() != 3) goto L11;
        com.yy.hiyo.game.framework.a r0 = LO(r3);
        if (r0 == null) goto L11;
        return r0.kL(r3, r4);
    L11:
        if (com.yy.base.g.f == true) goto L15;
        return 1;
    L15:
        throw new IllegalStateException("only single game can call this method.");
    }

    @Override // com.yy.hiyo.game.service.f
    public void l6(com.yy.hiyo.game.service.bean.k r3, int r4) {
        FO();
        z.i().l(y.a(GameNotificationDef.MATCH_MODLE_INIT));
        com.yy.hiyo.game.framework.a r5 = KO(r4, -1);
        if (r5 == null) goto L6;
        r5.MO(r3);
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    public void p9(int r2, IGameFliterInterface r3) {
        this.b.g(r2, r3);
    }

    @Override // com.yy.hiyo.game.service.f
    public void pA(Object r2) {
        if ((r2 instanceof GameMessageModel) == false) goto L8;
        com.yy.hiyo.game.framework.a r0 = IO();
        if (r0 == null) goto L9;
        r0.BO((GameMessageModel) r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    public GameInfo qw() {
        com.yy.hiyo.game.framework.a r0 = IO();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.qw();
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public void registerGameLifecycle(com.yy.hiyo.game.service.protocol.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (PO(this.d, r3) == true) goto L8;
        this.d.add(new WeakReference(r3));
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public void rm(com.yy.hiyo.game.service.protocol.d r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (PO(this.f, r2) == false) goto L8;
        TO(this.f, r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    public void rq(GameInfo r8, GameContextDef$JoinFrom r9) {
        HashMap r0 = new HashMap();
        if (r8 == null) goto L7;
        Object r1 = v.r().m(com.yy.appbase.growth.l.W, r8.gid);
        if ((r1 instanceof String) == false) goto L7;
        r0.put("extend_game_action", r1);
    L7:
        r0.put("first_ent_type", 4);
        AbstractWindow r2 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN().k2().f();
        if (r2 != null) goto L10;
    L23:
        int r3 = 7;
    L24:
        r0.put("second_ent_type", r3);
    L25:
        Qs(r8, r9, r0);
        return;
    L10:
        if (p1.k("MessagePage", r2.getName()) == false) goto L14;
        int r4 = 6;
    L12:
        r3 = Integer.valueOf(r4);
        goto L24
    L14:
        if (p1.k("HomePageNew", r2.getName()) == false) goto L22;
        com.yy.hiyo.newhome.v5.d r5 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r5 != null) goto L18;
        com.yy.base.logger.m.d("GameCenterService", "startJoinGameFlowFromNotifyPushToast service is null ", new Object[0]);
        goto L23
    L18:
        if (r5.M().getSelectedItem() == null) goto L20;
        r4 = r5.M().getSelectedItem().getType().ordinal() + 1;
        goto L12
    L20:
        com.yy.base.logger.m.d("GameCenterService", "startJoinGameFlowFromNotifyPushToast getSelectedItem is null ", new Object[0]);
        goto L23
    L22:
        r0.put("second_ent_type", 7);
        r0.put("comment_field", r2.getName());
        goto L25
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public void sx(com.yy.hiyo.game.service.protocol.d r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (PO(this.f, r3) == true) goto L8;
        this.f.add(new WeakReference(r3));
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    @MainThread
    public void unRegisterGameLifecycle(final com.yy.hiyo.game.service.protocol.c r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (PO(this.d, r2) == false) goto L8;
        u.W(new com.yy.game.main.a(this, r2));
        return;
    }

    @Override // com.yy.hiyo.game.service.f
    public boolean vq() {
        if (JO() == null) goto L5;
        return true;
    L5:
        return false;
    }
}
