package com.yy.hiyo.game.framework.core.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.SurfaceView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameLifeBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.base.protocol.IGameLifeCallBack;
import com.yy.hiyo.game.framework.bean.GamePlayInfo;
import com.yy.hiyo.game.framework.bean.GameResultWebBean;
import com.yy.hiyo.game.framework.container.ad.MatchGameNativeAdServiceWrapper;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.framework.loader.BaseGameLoader;
import com.yy.hiyo.game.framework.loader.WebGameLoader;
import com.yy.hiyo.game.framework.report.GameReport;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.yylite.commonbase.hiido.HiidoGroupReporter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment"})
public abstract class s extends com.yy.framework.core.k implements com.yy.hiyo.game.framework.core.gameview.d {
    protected com.yy.hiyo.game.framework.core.gameview.f.a A;
    protected com.yy.hiyo.game.service.bean.j a;
    private com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> b;
    private com.yy.hiyo.game.service.protocol.c c;
    protected GameResultWebBean d;
    com.yy.hiyo.game.service.c f;
    private int g;
    private int h;
    private boolean i;
    private boolean j;
    androidx.lifecycle.t<Boolean> k;
    private boolean l;
    private List<Runnable> m;
    private com.yy.hiyo.game.framework.msg.gamemsgproxy.b n;
    GamePlayInfo o;
    GameReport p;
    protected com.yy.hiyo.game.framework.core.base.b q;
    private com.yy.hiyo.game.framework.video.arloader.i r;
    private h s;
    private BaseGameLoader t;

    @NonNull
    private MatchGameNativeAdServiceWrapper u;
    private com.yy.appbase.service.cocosproxy.b v;
    private Runnable w;
    private g x;
    private final BaseGameLoader.b y;
    private IGameLifeCallBack z;

    class a implements com.yy.hiyo.game.framework.video.arloader.i.a {
        final /* synthetic */ s a;

        a(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.video.arloader.i.a
        @Nullable
        public DefaultWindow a() {
            if (this.a.iP() != null) goto L7;
            return null;
        L7:
            return this.a.iP().h();
        }

        @Override // com.yy.hiyo.game.framework.video.arloader.i.a
        public void b(@NotNull String r2, boolean r3) {
            this.a.UO(r2, r3);
        }

        @Override // com.yy.hiyo.game.framework.video.arloader.i.a
        @NotNull
        public com.yy.hiyo.game.service.bean.j s() {
            return this.a.a;
        }
    }

    class b implements Runnable {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(b r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            s r0 = this.a;
            r0.gQ(r0.a, 3);
        }

        @Override // java.lang.Runnable
        public void run() {
            Boolean r0 = this.a.k.f();
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.booleanValue() == false) goto L9;
            com.yy.base.taskexecutor.u.W(new t(this));
            return;
        }
    }

    class c implements BaseGameLoader.b {
        final /* synthetic */ s a;

        c(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        @NonNull
        public com.yy.hiyo.game.framework.core.base.b a() {
            return this.a.q;
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        @NotNull
        public com.yy.hiyo.game.service.c b() {
            return this.a.jP().d();
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        public void c(int r2) {
            if (r2 != 1) goto L6;
            this.a.a.gameHasDownload = true;
            return;
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        @Nullable
        public com.yy.hiyo.game.service.bean.j d() {
            return this.a.Xj();
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        @NotNull
        public GameReport e() {
            return this.a.p;
        }

        @Override // com.yy.hiyo.game.framework.loader.BaseGameLoader.b
        @NotNull
        public Activity getActivity() {
            return s.MO(this.a);
        }
    }

    class d implements com.yy.hiyo.game.framework.core.gameview.f.a {
        final /* synthetic */ s a;

        d(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.core.gameview.f.a
        public void a(@NotNull AbstractWindow r3) {
            s.OO(this.a).r(r3, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.hiyo.game.framework.core.gameview.f.a
        public void b(@NotNull AbstractWindow r3) {
            s.NO(this.a).p(false, r3);
            if ((r3 instanceof AbsGameWindow) == false) goto L6;
            this.a.ZO((com.yy.hiyo.game.framework.core.gameview.b) r3);
            return;
        }
    }

    class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ Runnable a;
        final /* synthetic */ Runnable b;
        final /* synthetic */ s c;

        e(s r1, Runnable r2, Runnable r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NonNull String[] r1) {
            this.b.run();
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r1) {
            this.a.run();
        }
    }

    class f implements Runnable {
        final /* synthetic */ s a;

        f(s r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.cP(8);
        }
    }

    class g implements Runnable {
        final /* synthetic */ s a;

        g(s r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            s r0 = this.a;
            s.LO(r0, s.KO(r0));
        }
    }

    static class h implements com.yy.hiyo.mvp.base.i {
        private androidx.lifecycle.o a;

        h() {
            this.a = new com.yy.hiyo.mvp.base.q(this);
        }

        @Override // com.yy.hiyo.mvp.base.i
        public void E0(Lifecycle.Event r2) {
            this.a.h(r2);
        }

        @Override // androidx.lifecycle.n
        @NonNull
        public Lifecycle getLifecycle() {
            return this.a;
        }
    }

    class i implements Runnable {
        com.yy.appbase.common.c a;
        final /* synthetic */ s b;

        i(s r1, com.yy.appbase.common.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.a.getGameInfo().isARGame() == true) goto L5;
            return;
        L5:
            if (s.PO(this.b) != null) goto L7;
        L9:
            com.yy.appbase.common.c r0 = this.a;
            if (r0 == null) goto L14;
            r0.onFinish();
            return;
        L14:
            return;
        L7:
            if (s.PO(this.b).h() == null) goto L9;
            s.QO(this.b).s(s.PO(this.b).h().getBaseLayer(), this.b.jP().d(), this.b.a.getGameInfo());
            goto L9
        }
    }

    private static class j implements androidx.lifecycle.u<Integer> {
        private final WeakReference<s> a;

        public j(s r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Integer r5) {
            s r6 = this.a.get();
            if (r6 == null) goto L5;
            com.yy.base.logger.m.l("AbsGamePlayer", "bindInitData getLoaderState:" + s.RO(r6).DO().f(), new Object[0]);
            s.SO(r6);
            return;
        L5:
            com.yy.base.logger.m.d("AbsGamePlayer", "onChanged ObserverFive player is recycled", new Object[0]);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Integer r1) {
            a(r1);
        }
    }

    private static class k implements androidx.lifecycle.u<Boolean> {
        private final WeakReference<s> a;

        public k(s r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Boolean r5) {
            com.yy.base.logger.m.l("AbsGamePlayer", "bindInitData getPlayerInited:" + r5, new Object[0]);
            if (r5.booleanValue() == false) goto L9;
            s r6 = this.a.get();
            if (r6 == null) goto L7;
            s.SO(r6);
            return;
        L7:
            com.yy.base.logger.m.d("AbsGamePlayer", "onChanged ObserverOne player is recycled", new Object[0]);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    private static class l implements androidx.lifecycle.u<Boolean> {
        private final WeakReference<s> a;

        public l(s r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Boolean r5) {
            com.yy.base.logger.m.l("AbsGamePlayer", "bindInitData isEngineInit aBoolean:" + r5, new Object[0]);
            if (r5.booleanValue() == false) goto L9;
            s r6 = this.a.get();
            if (r6 == null) goto L7;
            s.SO(r6);
            return;
        L7:
            com.yy.base.logger.m.d("AbsGamePlayer", "onChanged ObserverFour player is recycled", new Object[0]);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    private static class m implements androidx.lifecycle.u<Integer> {
        private final WeakReference<s> a;

        public m(s r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Integer r3) {
            s r0 = this.a.get();
            if (r0 == null) goto L5;
            s.TO(r0, r3.intValue());
            return;
        L5:
            com.yy.base.logger.m.d("AbsGamePlayer", "onChanged ObserverThree player is recycled", new Object[0]);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Integer r1) {
            a(r1);
        }
    }

    private static class n implements androidx.lifecycle.u<Boolean> {
        private final WeakReference<s> a;

        public n(s r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Boolean r5) {
            com.yy.base.logger.m.l("AbsGamePlayer", "bindInitData isAdFinishedLiveData:" + r5, new Object[0]);
            if (r5.booleanValue() == false) goto L9;
            s r6 = this.a.get();
            if (r6 == null) goto L7;
            s.SO(r6);
            return;
        L7:
            com.yy.base.logger.m.d("AbsGamePlayer", "onChanged ObserverTwo player is recycled", new Object[0]);
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    public s(com.yy.framework.core.m r3, com.yy.hiyo.game.service.protocol.c r4) {
        super(r3);
        this.k = new androidx.lifecycle.t();
        this.l = false;
        this.m = new CopyOnWriteArrayList();
        this.n = new com.yy.hiyo.game.framework.msg.gamemsgproxy.b(getEnvironment());
        this.o = new GamePlayInfo();
        this.p = new GameReport();
        this.q = new com.yy.hiyo.game.framework.core.base.b();
        this.r = new com.yy.hiyo.game.framework.video.arloader.i(this.mEnvironment, new a(this));
        this.s = new h();
        this.v = new com.yy.hiyo.game.framework.core.player.m(this);
        this.w = new b(this);
        this.x = new g(this);
        this.y = new c(this);
        this.z = new com.yy.hiyo.game.framework.core.player.n(this);
        this.A = new d(this);
        this.c = r4;
    }

    public static /* synthetic */ void AO(s r0, String r1, GameLifeBean r2) {
        r0.CP(r1, r2);
    }

    private /* synthetic */ void AP(String r2, long r3, int r5, Vector r6) {
        if (sQ(r2, r3, r5, r6) == true) goto L6;
        rQ(r2, r3, r5, r6);
        return;
    }

    private void AQ() {
        String r0 = GameVersion.a.H(this.a.getGameInfo().gid);
        com.yy.base.logger.m.d("baseGame", "loadGame gid= %s,当前使用版本号为%s", new Object[]{this.a.getGameInfo().gid, r0});
        kP().HO();
        if (com.yy.base.g.f == false) goto L5;
    L8:
        com.yy.appbase.ui.toast.h.g(p1.o("Unity engine 版本号%s", new Object[]{com.yy.base.utils.g.a()}), 1);
        com.yy.appbase.ui.toast.h.g(p1.o("游戏%s版本号为%s", new Object[]{this.a.getGameInfo().gid, r0}), 1);
    L10:
        if (this.a.getGameInfo().getComDependGids() == null) goto L22;
        Iterator<String> r1 = this.a.getGameInfo().getComDependGids().iterator();
    L13:
        if (r1.hasNext() == false) goto L26;
        String r2 = r1.next();
        String r7 = GameVersion.a.H(r2);
        if (com.yy.base.g.f == false) goto L17;
    L20:
        com.yy.appbase.ui.toast.h.g(p1.o("游戏%s版本号为%s", new Object[]{r2, r7}), 0);
    L21:
        com.yy.base.logger.m.d("baseGame", "loadGame denGid= %s, 当前使用版本号为%s", new Object[]{r2, r7});
        goto L13
    L17:
        if (com.yy.base.utils.g.d() == true) goto L20;
        if (com.yy.base.env.l.H == false) goto L21;
    L26:
        return;
    L22:
        return;
    L5:
        if (com.yy.base.utils.g.d() == true) goto L8;
        if (com.yy.base.env.l.H == false) goto L10;
        goto L8
    }

    public static /* synthetic */ void BO(s r0) {
        r0.NP();
    }

    private /* synthetic */ String BP(final String r9, final long r10, final int r12, final Vector r13) {
        aP(new q(this, r9, r10, r12, r13));
        return null;
    }

    private void BQ() {
        this.k.q(Boolean.FALSE);
        BaseGameLoader r0 = this.t;
        if (r0 == null) goto L6;
        r0.DO().p(this.t.BO());
        return;
    }

    public static /* synthetic */ void CO(s r0) {
        r0.JP();
    }

    private /* synthetic */ void CP(String r1, GameLifeBean r2) {
        sP(r2);
    }

    private void CQ() {
        CocosProxyType[] r0 = qP();
        int r2 = 0;
        if (this.f == null) goto L10;
        if (r0 == null) goto L10;
        if (r0.length <= 0) goto L10;
        int r1 = r0.length;
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L10;
        CocosProxyType r4 = r0[r3];
        this.f.Lm(r4);
        r3 = r3 + 1;
    L10:
        this.n.l(this.z);
        CocosProxyType[] r5 = rP();
        if (this.f == null) goto L18;
        if (r5 == null) goto L18;
        if (r5.length <= 0) goto L18;
        int r6 = r5.length;
    L16:
        if (r2 >= r6) goto L18;
        CocosProxyType r7 = r5[r2];
        this.f.Lm(r7);
        r2 = r2 + 1;
    L18:
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().yO(Xj().getPlayerSessionId());
    }

    public static /* synthetic */ void DO(s r0) {
        r0.EP();
    }

    private /* synthetic */ void DP(int r11, String r12) {
        this.o.k();
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        this.l = true;
        if (com.yy.base.g.f == false) goto L5;
        ToastUtils.q(this.mContext, "引擎加载失败", 0);
    L5:
        if (r0 == null) goto L7;
        int r2 = r0.getEngineProcessType();
    L8:
        this.p.k(r11, System.currentTimeMillis() - this.o.d(), r0.getGameInfo().isUnityGame(), Integer.valueOf(r2));
        String r4 = "";
        if (r0.getGameInfo() != null) goto L14;
        Object[] r1 = new Object[2];
        r1[0] = Integer.valueOf(r11);
        if (r12 != null) goto L13;
        r12 = "";
    L13:
        r1[1] = r12;
        com.yy.base.logger.m.d("baseGame", "[引擎加载]引擎加载失败！错误码=%s 错误信息：%s,游戏上下文为null", r1);
    L19:
        Iterator<Runnable> r13 = this.m.iterator();
    L21:
        if (r13.hasNext() == false) goto L23;
        r13.next().run();
        goto L21
    L23:
        return;
    L14:
        Object[] r3 = new Object[3];
        r3[0] = Integer.valueOf(r11);
        if (r12 == null) goto L18;
        r4 = r12;
    L18:
        r3[1] = r4;
        r3[2] = r0.getGameInfo().toString();
        com.yy.base.logger.m.d("baseGame", "[引擎加载]引擎加载失败！错误码=%s 错误信息：%s,当前游戏信息：%s", r3);
        RemoteGameDebugService.k.g("ERROR: game engine load code:" + r11 + ", message :" + r12);
        r0.addExtendValue("cocos_error_code", Integer.valueOf(r11));
        gQ(r0, 1);
        goto L19
    L7:
        r2 = 1;
        goto L8
    }

    public static /* synthetic */ void EO(s r0) {
        r0.GP();
    }

    private /* synthetic */ void EP() {
        com.yy.base.logger.m.d("baseGame", "GameLogDef.GameLogKeyDef.COCOS_INIT: %s , gId:%s", new Object[]{"引擎加载成功！", oP()});
        this.l = true;
        this.k.q(Boolean.TRUE);
        this.o.k();
        this.p.k(0, System.currentTimeMillis() - this.o.d(), Xj().getGameInfo().isUnityGame(), Integer.valueOf(Xj().getEngineProcessType()));
        com.yy.base.taskexecutor.u.Z(this.w);
        Iterator<Runnable> r0 = this.m.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().run();
        goto L4
    L6:
        this.c.onEngineInitFinish(Xj());
    }

    public static /* synthetic */ String FO(s r0, String r1, long r2, int r4, Vector r5) {
        return r0.BP(r1, r2, r4, r5);
    }

    private /* synthetic */ void FP(com.yy.hiyo.game.service.bean.j r2) {
        r2.setEngineExitType(1);
        VP(r2, this.g);
    }

    public static /* synthetic */ void GO(s r0, com.yy.hiyo.game.service.bean.j r1) {
        r0.HP(r1);
    }

    private /* synthetic */ void GP() {
        VP(this.a, 18);
    }

    public static /* synthetic */ void HO(s r0, String r1, long r2, int r4, Vector r5) {
        r0.AP(r1, r2, r4, r5);
    }

    private /* synthetic */ void HP(com.yy.hiyo.game.service.bean.j r2) {
        VP(r2, this.g);
    }

    public static /* synthetic */ void IO(s r0, int r1, String r2) {
        r0.MP(r1, r2);
    }

    private /* synthetic */ void IP(com.yy.hiyo.game.service.bean.j r3, int r4) {
        CQ();
        this.r.i();
        this.p.a();
        vQ();
        YO();
        this.h = 9;
        if (this.a.getPlayerSessionId() == null) goto L5;
        HiidoGroupReporter.a.c(this.a.getPlayerSessionId());
    L5:
        kP().vO();
        WP(r3, r4);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L9;
        r0.onGameExited(r3, r4);
        return;
    }

    public static /* synthetic */ void JO(s r0) {
        r0.OP();
    }

    private /* synthetic */ void JP() {
        this.r.t();
        eQ();
    }

    static /* synthetic */ int KO(s r0) {
        return r0.g;
    }

    private /* synthetic */ void KP() {
        this.r.u();
        fQ();
    }

    static /* synthetic */ void LO(s r0, int r1) {
        r0.bP(r1);
    }

    private /* synthetic */ void LP(com.yy.appbase.common.c r1) {
        uQ(r1);
    }

    static /* synthetic */ FragmentActivity MO(s r0) {
        return super.getActivity();
    }

    private /* synthetic */ void MP(int r9, String r10) {
        Xs().f(r9);
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        if (com.yy.base.g.f == false) goto L5;
        ToastUtils.q(this.mContext, "游戏加载失败", 0);
    L5:
        this.p.j(r9, Xj().getGameInfo().isUnityGame(), Integer.valueOf(Xj().getEngineProcessType()));
        String r3 = "";
        if (r0.getGameInfo() != null) goto L11;
        Object[] r1 = new Object[2];
        r1[0] = Integer.valueOf(r9);
        if (r10 != null) goto L10;
        r10 = "";
    L10:
        r1[1] = r10;
        com.yy.base.logger.m.d("baseGame", "[游戏生命周期]游戏加载失败！错误码=%s 错误信息：%s,游戏上下文为null", r1);
        return;
    L11:
        Object[] r2 = new Object[3];
        r2[0] = Integer.valueOf(r9);
        if (r10 == null) goto L15;
        r3 = r10;
    L15:
        r2[1] = r3;
        r2[2] = r0.getGameInfo().toString();
        com.yy.base.logger.m.d("baseGame", "[游戏生命周期]游戏加载失败！错误码=%s 错误信息：%s,当前游戏信息：%s", r2);
        RemoteGameDebugService.k.g("ERROR: game load fail code:" + r9 + ", message :" + r10);
        gQ(r0, 6);
    }

    static /* synthetic */ com.yy.framework.core.ui.f NO(s r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ void NP() {
        com.yy.base.logger.m.d("baseGame", "[引擎加载]游戏开始成功！" + oP(), new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.w);
        this.o.q();
        this.o.m();
        jP().e().tO().wO(this.a.getPlayerSessionId());
        gQ(this.a, 0);
        this.p.j(0, Xj().getGameInfo().isUnityGame(), Integer.valueOf(Xj().getEngineProcessType()));
    }

    static /* synthetic */ com.yy.framework.core.ui.f OO(s r0) {
        return r0.mWindowMgr;
    }

    private /* synthetic */ void OP() {
        cP(8);
    }

    static /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e PO(s r0) {
        return r0.b;
    }

    private /* synthetic */ void PP(String r9, String r10, String r11, String r12) {
        if (com.yy.base.g.f == false) goto L5;
    L6:
        this.mDialogLinkManager.x(new com.yy.appbase.ui.dialog.r("game load warning", "location:" + r9 + "\nmessage:" + r10 + "\ncontent:" + r11 + "\nextJson:" + r12 + "\n", "OK", 0, true));
        return;
    L5:
        if (com.yy.base.utils.g.d() == true) goto L6;
    }

    static /* synthetic */ com.yy.hiyo.game.framework.video.arloader.i QO(s r0) {
        return r0.r;
    }

    static /* synthetic */ BaseGameLoader RO(s r0) {
        return r0.t;
    }

    private void RP() {
        if (kP() == null) goto L6;
        kP().MO(this.a.getGameUrl(), this.a.getPlayerSessionId(), this.a.getGameInfo());
        return;
    }

    static /* synthetic */ void SO(s r0) {
        r0.XO();
    }

    static /* synthetic */ void TO(s r0, int r1) {
        r0.dQ(r1);
    }

    private void VO() {
        com.yy.base.logger.m.l("AbsGamePlayer", "bindInitData", new Object[0]);
        BaseGameLoader r0 = this.t;
        if (r0 == null) goto L5;
        this.k.j(r0.BO(), new l(this));
        this.t.DO().j(this.t.BO(), new j(this));
        pP().j(this.s, new k(this));
        this.u.d().j(this.s, new n(this));
    L5:
        this.o.e().j(this.s, new m(this));
    }

    private void VP(final com.yy.hiyo.game.service.bean.j r4, final int r5) {
        com.yy.base.logger.m.l("baseGame", "游戏退出完成 gameId=%s, gameExitType=%s", new Object[]{oP(), Integer.valueOf(r5)});
        aP(new com.yy.hiyo.game.framework.core.player.k(this, r4, r5));
    }

    private void WO(Runnable r3, Runnable r4) {
        if (com.yy.appbase.permission.helper.e.q(getActivity()) == true) goto L5;
        com.yy.appbase.permission.helper.e.D(getActivity(), new e(this, r3, r4));
        return;
    L5:
        r3.run();
    }

    private void XO() {
        com.yy.base.logger.m.l("AbsGamePlayer", "checkPreLoader", new Object[0]);
        if (this.t != null) goto L6;
        com.yy.base.logger.m.l("AbsGamePlayer", "checkPreLoader mIGameLoader == null", new Object[0]);
        return;
    L6:
        Boolean r1 = this.k.f();
        Integer r3 = this.t.DO().f();
        Boolean r4 = pP().f();
        boolean r5 = Boolean.TRUE.equals(this.u.d().f());
        if (r1 == null) goto L40;
        if (r3 == null) goto L40;
        if (r4 == null) goto L40;
        if (r5 == false) goto L40;
        com.yy.base.logger.m.l("AbsGamePlayer", "checkPreLoader isCocoInitInner:" + r1 + ", isCocosInitCallBack:" + this.l + ",loaderState:" + r3, new Object[0]);
        if (r1.booleanValue() == false) goto L20;
        if (r3.intValue() != 1) goto L20;
        if (r4.booleanValue() == false) goto L20;
        this.o.n(0);
        this.o.r();
        aQ();
        return;
    L20:
        if (this.l == true) goto L22;
        return;
    L22:
        if (r1.booleanValue() == false) goto L28;
        if (r3.intValue() == (-1)) goto L28;
        if (r4.booleanValue() == false) goto L28;
        return;
    L28:
        if (r1.booleanValue() == true) goto L31;
        int r0 = 1004;
    L30:
        ZP(r0);
        return;
    L31:
        r0 = 1003;
        if (this.t.CO().f() == null) goto L30;
        switch(this.t.CO().f().intValue()) {
            case 1001: goto L38;
            case 1002: goto L37;
            case 1003: goto L36;
            default: goto L30;
        };
    L36:
        r0 = 1009;
        goto L30
    L37:
        r0 = 1007;
        goto L30
    L38:
        r0 = 1008;
    L40:
        com.yy.base.logger.m.l("AbsGamePlayer", "checkPreLoader 1:" + r1 + "2:" + r3 + "3:" + r4 + ",isAdFinished:" + r5, new Object[0]);
    }

    private void aQ() {
        GameReport r0 = this.p;
        if (this.a.getPlayerSessionId() != null) goto L5;
        String r1 = "";
    L6:
        r0.s(r1);
        bQ();
        if (this.a.getGameInfo().isCloudGame() == false) goto L9;
    L14:
        String r2 = kP().yO();
        String[] r3 = kP().HO();
        if (iP() == null) goto L17;
        AQ();
        iP().c(r2, r3);
    L17:
        this.u.c();
        return;
    L9:
        if (GameVersion.a.N(this.a.getGameInfo(), true) == true) goto L14;
        if (RemoteGameDebugService.k.f(this.a.getGameInfo().gid) == true) goto L14;
        com.yy.base.logger.m.d("AbsGamePlayer", "onGamePreInitSuccess onGamePreInitFail GAME_PKG_NOT_VALID", new Object[0]);
        ZP(1006);
        gQ(this.a, 4);
        goto L17
    L5:
        r1 = this.a.getPlayerSessionId();
        goto L6
    }

    private void bP(int r3) {
        if (iP() == null) goto L6;
        iP().t(0);
        com.yy.hiyo.game.framework.k.h("baseGame", "game exiting, type:%d", new Object[]{Integer.valueOf(r3)});
        return;
    }

    private void dQ(int r2) {
        if (r2 != 1) goto L5;
    L8:
        this.p.g(this.o);
        return;
    L5:
        if (r2 == 3) goto L8;
        if (r2 == 5) goto L8;
    }

    private void iQ(IGameDownloadInterface r2) {
        kP().UO(r2);
    }

    private void jQ(com.yy.hiyo.game.service.bean.j r4, int r5) {
        com.yy.base.logger.m.l("AbsGamePlayer", "onPlayGameFinish:->finishType:%d", new Object[]{Integer.valueOf(r5)});
        kQ(r4, r5);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onPlayGameFinish(r4, r5);
        return;
    }

    private void lQ(com.yy.hiyo.game.service.bean.j r4) {
        com.yy.base.logger.m.l("AbsGamePlayer", "onPlayGameStart" + oP(), new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.w);
        mQ(r4);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onPlayGameStart(r4);
        return;
    }

    private void nQ(com.yy.hiyo.game.service.bean.j r4) {
        com.yy.base.logger.m.l("AbsGamePlayer", "onPreGameExit" + oP(), new Object[0]);
        oQ(r4);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onPreGameExit(r4);
        return;
    }

    private String oP() {
        com.yy.hiyo.game.service.bean.j r0 = Xj();
        if (r0 == null) goto L8;
        GameInfo r1 = r0.getGameInfo();
        if (r1 != null) goto L7;
        return "";
    L7:
        return "_gid:" + r1.gid;
    L8:
        return "";
    }

    private void sP(GameLifeBean r10) {
        com.yy.hiyo.game.service.bean.j r0 = this.a;
        if (r0 != null) goto L5;
    L23:
        com.yy.hiyo.game.framework.k.b("baseGame", "[游戏生命周期]handleGameLife 上下文异常");
        return;
    L5:
        if (r0.getGameInfo() == null) goto L23;
        this.h = r10.getStage();
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]Stage=%s,result=%s", new Object[]{Integer.valueOf(r10.getStage()), r10.getResult()});
        if (r10.getStage() != 6) goto L11;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏开始,gameId=%s", new Object[]{this.a.getGameInfo().getGid()});
        r10.getResult();
        lQ(this.a);
        GameReportV1.Companion.reportGameStartPlayedTime(this.a.getGameInfo().getGid(), 0, "0", "");
        return;
    L11:
        if (r10.getStage() != 3) goto L14;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏加载成功,gameId=%s", new Object[]{this.a.getGameInfo().getGid()});
        com.yy.base.taskexecutor.u.Z(this.w);
        YP();
        return;
    L14:
        if (r10.getStage() != 4) goto L17;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏加载失败,gameId=%s", new Object[]{this.a.getGameInfo().getGid()});
        GameReportV1.Companion.reportGameStartPlayedTime(this.a.getGameInfo().getGid(), 0, "1", "");
        gQ(this.a, 2);
        return;
    L17:
        if (r10.getStage() != 8) goto L20;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏异常退出,gameId=%s", new Object[]{this.a.getGameInfo().getGid()});
        this.a.setGameResult(r10.getResult());
        this.a.setExceptionFinish(true);
        jQ(this.a, 2);
        GameReportV1.Companion.reportGameStartPlayedTime(this.a.getGameInfo().getGid(), 0, "2", "");
        return;
    L20:
        if (r10.getStage() != 7) goto L29;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏正常退出,gameId=%s", new Object[]{this.a.getGameInfo().getGid()});
        this.a.setGameResult(r10.getResult());
        this.a.setExceptionFinish(false);
        jQ(this.a, 1);
        return;
    }

    public static /* synthetic */ void tO(s r0) {
        r0.KP();
    }

    private void tP() {
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r0 = vP();
        this.b = r0;
        this.q.a = r0;
        r0.g(this.a);
        this.b.d(this.c);
        this.b.e(this);
        AbsGameWindow r1 = this.b.h();
        this.u.e(Collections.singletonList("" + this.a.getGameInfo().getIconUrl()), this.a.getGameInfo().isPkGame(), r1);
    }

    private void tQ(String r2, int r3) {
        kP().PO(r2, r3);
    }

    public static /* synthetic */ void uO(s r0) {
        r0.zP();
    }

    private void uP() {
        this.f = jP().d();
        CocosProxyType[] r0 = qP();
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.xO(getEnvironment());
        int r2 = 0;
        if (this.a.getGameInfo().getGameType() != 2) goto L5;
    L12:
        this.n.i(this.z);
        CocosProxyType[] r1 = rP();
        if (this.f == null) goto L20;
        if (r1 != null) goto L16;
        return;
    L16:
        if (r1.length <= 0) goto L24;
        int r3 = r1.length;
    L18:
        if (r2 >= r3) goto L25;
        CocosProxyType r4 = r1[r2];
        this.f.Py(r4, this.v);
        r2 = r2 + 1;
        goto L18
    L25:
        return;
    L24:
        return;
    L20:
        return;
    L5:
        if (this.f == null) goto L12;
        if (r0 == null) goto L12;
        if (r0.length <= 0) goto L12;
        int r5 = r0.length;
        int r6 = 0;
    L10:
        if (r6 >= r5) goto L12;
        CocosProxyType r7 = r0[r6];
        this.f.Py(r7, this.v);
        r6 = r6 + 1;
        goto L10
    }

    private void uQ(com.yy.appbase.common.c r6) {
        if (this.a.getGameInfo().isWebGame() == false) goto L10;
        com.yy.base.logger.m.d("AbsGamePlayer", "preCreateCocos %s", new Object[]{Boolean.valueOf(com.yy.hiyo.game.framework.download.j.a())});
        if (com.yy.hiyo.game.framework.download.j.a() == true) goto L10;
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.storage_free_up_msg), 1);
        if (d1.g("key_game_exit_no_mem_switch", false) == false) goto L10;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.game.framework.core.player.g(this));
        return;
    L10:
        this.o.l();
        Objects.requireNonNull(r6);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.game.framework.core.player.l(r6));
    }

    public static /* synthetic */ void vO(s r0, String r1, String r2, String r3, String r4) {
        r0.PP(r1, r2, r3, r4);
    }

    public static /* synthetic */ void wO(s r0, com.yy.hiyo.game.service.bean.j r1) {
        r0.FP(r1);
    }

    public static /* synthetic */ void xO(s r0, com.yy.hiyo.game.service.bean.j r1, int r2) {
        r0.IP(r1, r2);
    }

    public static /* synthetic */ void yO(s r0, int r1, String r2) {
        r0.DP(r1, r2);
    }

    public static /* synthetic */ void zO(s r0, com.yy.appbase.common.c r1) {
        r0.LP(r1);
    }

    private /* synthetic */ void zP() {
        int r0 = Xs().d();
        if (r0 == 14) goto L12;
        if (r0 == 15) goto L12;
        if (r0 == 1007) goto L12;
        if (r0 == 1008) goto L12;
        return;
    L12:
        if (this.a.getGameInfo().isUnityGame() == true) goto L15;
        com.yy.hiyo.game.framework.utils.d.b(this.a);
        return;
    L15:
        if (this.a.getGameInfo().isSupportComden() == false) goto L20;
        Iterator<String> r1 = this.a.getGameInfo().getComDependGids().iterator();
    L18:
        if (r1.hasNext() == false) goto L20;
        String r4 = r1.next();
        com.yy.base.logger.m.d("baseGame", "[游戏生命周期]游戏加载失败！删除游戏公共包 gid=%s", new Object[]{r4});
        GameVersion.a.x(r4, true, false);
    L20:
        com.yy.base.logger.m.d("baseGame", "[游戏生命周期]游戏加载失败！删除游戏包 gid=%s", new Object[]{this.a.getGameInfo().gid});
        GameVersion.a.x(this.a.getGameInfo().gid, true, false);
    }

    public abstract androidx.lifecycle.t<CocoViewBean> BG();

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void D2() {
        aP(new com.yy.hiyo.game.framework.core.player.j(this));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public SurfaceView F0() {
        return this.r.n();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void H1(final int r2, final String r3) {
        aP(new com.yy.hiyo.game.framework.core.player.h(this, r2, r3));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void J2(final int r2, @androidx.annotation.Nullable final String r3) {
        aP(new com.yy.hiyo.game.framework.core.player.i(this, r2, r3));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void M0() {
        com.yy.base.logger.m.d("baseGame", "[引擎加载]引擎强制退出" + oP(), new Object[0]);
        final com.yy.hiyo.game.service.bean.j r0 = this.a;
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.game.framework.core.player.c(this, r0));
    }

    public abstract void QP(com.yy.hiyo.game.service.callback.m r1);

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void R0(int r8, String r9, String r10, String r11, String r12) {
        zQ(r9, r10, r11, r12);
        String r6 = this.a.getGameInfo().getGid();
        if (this.a.getGameInfo().isUnityGame() == false) goto L5;
        com.yy.hiyo.game.framework.report.h.o(r8, r9, r10, r11, r12, r6);
        return;
    L5:
        com.yy.hiyo.game.framework.report.h.i(r8, r9, r10, r11, r12, r6);
    }

    public h SP() {
        h r0 = new h();
        this.s = r0;
        return r0;
    }

    public void TP(GameMessageModel r1) {
    }

    public void UO(@NotNull String r1, boolean r2) {
    }

    public void UP(CocoViewBean r1) {
    }

    @MainThread
    public abstract void WP(com.yy.hiyo.game.service.bean.j r1, int r2);

    void XP() {
        this.i = false;
        this.m.clear();
        this.k.q(Boolean.FALSE);
    }

    public com.yy.hiyo.game.service.bean.j Xj() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public com.yy.hiyo.game.framework.core.base.b Xs() {
        return this.q;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void YH(IGameDownloadInterface r1) {
        iQ(r1);
    }

    void YO() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.game.framework.core.player.d(this));
    }

    public abstract void YP();

    public abstract int Yx(GameInfo r1, com.yy.hiyo.game.service.bean.j r2);

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void Z1(CocoViewBean r1) {
        UP(r1);
    }

    void ZO(com.yy.hiyo.game.framework.core.gameview.b r2) {
        com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2.equals(r0.q()) == false) goto L9;
        this.b = null;
        return;
    }

    void ZP(int r4) {
        com.yy.base.logger.m.d("AbsGamePlayer", "onGamePreInitFail failCode=%s", new Object[]{Integer.valueOf(r4)});
        this.o.n(r4);
        gQ(this.a, 4);
    }

    protected void aP(Runnable r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (com.yy.base.taskexecutor.u.O() == false) goto L6;
        r2.run();
        return;
    L6:
        com.yy.base.taskexecutor.u.W(r2);
    }

    public abstract void bQ();

    public synchronized void cP(int r2) {
        monitor-enter(this);
        dP(1003, r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void cQ() {
        com.yy.base.logger.m.l("baseGame", "onGameReady" + oP(), new Object[0]);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onGameReady(Xj());
        return;
    }

    protected void d() {
    }

    public synchronized void dP(int r2, int r3) {
        monitor-enter(this);
        if (r2 != 1002) goto L6;
        eP(r2, 1002, r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        eP(r2, 1003, r3);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void eP(int r2, int r3, int r4) {
        monitor-enter(this);
        fP(r2, r3, r4, false);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void eQ() {
        com.yy.base.logger.m.l("baseGame", "onGameViewHide", new Object[0]);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onGameViewHide(Xj());
        return;
    }

    public synchronized void fP(int r19, int r20, int r21, boolean r22) {
        monitor-enter(this);
        boolean r7 = false;
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏生命周期]游戏退出，退出类型：%d, %d", new Object[]{Integer.valueOf(r20), Integer.valueOf(r21)});     // Catch: Throwable -> L35
        com.yy.hiyo.game.service.bean.j r2 = this.a;     // Catch: Throwable -> L35
        if (r2 == null) goto L9;
        if (r21 != 2) goto L9;
        GameReportV1.Companion.reportUserCancel(r2.getGameInfo().gid, "1");     // Catch: Throwable -> L35
    L9:
        if (this.i == false) goto L12;
        monitor-exit(this);
        return;
    L12:
        long r3 = 0;
        com.yy.hiyo.game.service.bean.j r5 = this.a;     // Catch: Throwable -> L35
        if (r5 == null) goto L22;
        GameInfo r6 = r5.getGameInfo();     // Catch: Throwable -> L35
        if (r6 == null) goto L22;
        GameDownloadInfo.DownloadState r8 = r6.downloadInfo.getState();     // Catch: Throwable -> L35
        if (r8.getValue() >= GameDownloadInfo.DownloadState.download_complete.getValue()) goto L20;
    L21:
        r3 = r6.downloadInfo.getTotalBytes();     // Catch: Throwable -> L35
        r7 = r22;
        goto L22
    L20:
        if (r8.getValue() > GameDownloadInfo.DownloadState.download_finish.getValue()) goto L21;
    L22:
        long r16 = r3;
        GameReport r9 = this.p;     // Catch: Throwable -> L35
        long r12 = System.currentTimeMillis() - this.o.f();     // Catch: Throwable -> L35
        GamePlayInfo r14 = this.o;     // Catch: Throwable -> L35
        if (r7 == false) goto L25;
        int r15 = 1;
    L26:
        r9.f(r19, r20, r12, r14, r15, r16);     // Catch: Throwable -> L35
        this.g = r21;     // Catch: Throwable -> L35
        this.i = true;     // Catch: Throwable -> L35
        com.yy.base.taskexecutor.u.Z(this.w);     // Catch: Throwable -> L35
        nQ(this.a);     // Catch: Throwable -> L35
        if (r21 != 8) goto L30;
        VP(this.a, r21);     // Catch: Throwable -> L35
    L33:
        monitor-exit(this);
        return;
    L30:
        if (this.l == false) goto L32;
        bP(r21);     // Catch: Throwable -> L35
        goto L33
    L32:
        this.m.add(this.x);     // Catch: Throwable -> L35
        goto L33
    L25:
        r15 = 2;
    L35:
        th = move-exception;
        throw th;
    }

    void fQ() {
        com.yy.base.logger.m.l("baseGame", "onGameViewShow" + oP(), new Object[0]);
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onGameViewShow(Xj());
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void g1(final com.yy.appbase.common.c r4) {
        com.yy.hiyo.game.framework.msg.gamemsgproxy.a.wO().tO(Xj().getPlayerSessionId(), this.n.e());
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.game.framework.core.player.e(this, r4));
    }

    public synchronized void gP(int r2, GameContextDef$JoinFrom r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r3 != GameContextDef$JoinFrom.FROM_HAGO_GROUP) goto L6;
        cP(14);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        cP(r2);     // Catch: Throwable -> L9
        goto L7
    }

    void gQ(com.yy.hiyo.game.service.bean.j r4, int r5) {
        com.yy.base.logger.m.d("baseGame", "onLoadGameFinish:finishType-->%s", new Object[]{Integer.valueOf(r5)});
        if (iP() == null) goto L5;
        iP().A0();
    L5:
        hQ(r4, r5);
        if (this.c == null) goto L14;
        AbsGameWindow r0 = null;
        if (iP() != null) goto L10;
    L12:
        this.c.onLoadGameFinish(r4, r5, r0);
        return;
    L10:
        if (iP().h() == null) goto L12;
        r0 = iP().h();
        goto L12
    }

    public synchronized void hP() {
        monitor-enter(this);
        fP(1002, 1002, 2, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract void hQ(com.yy.hiyo.game.service.bean.j r1, int r2);

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void hn(com.yy.appbase.common.c r2) {
        if (this.a.getGameInfo().isARGame() == false) goto L5;
        WO(new i(this, r2), new f(this));
        return;
    L5:
        Objects.requireNonNull(r2);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.game.framework.core.player.l(r2));
    }

    @Nullable
    public com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> iP() {
        return this.b;
    }

    public boolean isPlaying() {
        return this.j;
    }

    public com.yy.hiyo.game.framework.msg.gamemsgproxy.b jP() {
        return this.n;
    }

    public abstract int kL(GameInfo r1, com.yy.hiyo.game.service.bean.j r2);

    public BaseGameLoader kP() {
        if (this.t != null) goto L16;
        if (this.a.getGameInfo().isWebGame() == false) goto L7;
    L13:
        BaseGameLoader r0 = new WebGameLoader(getEnvironment(), this.y);
    L14:
        this.t = r0;
        goto L16
    L7:
        if (this.a.getGameInfo().isUnityGame() == true) goto L13;
        if (this.a.getGameInfo().isCloudGame() == false) goto L12;
        r0 = new com.yy.hiyo.game.framework.loader.b(getEnvironment(), this.y);
        goto L14
    L12:
        r0 = new com.yy.hiyo.game.framework.loader.g(getEnvironment(), this.y);
    L16:
        return this.t;
    }

    public abstract void kQ(com.yy.hiyo.game.service.bean.j r1, int r2);

    public int lP() {
        return this.h;
    }

    public int mP() {
        return this.g;
    }

    public abstract void mQ(com.yy.hiyo.game.service.bean.j r1);

    public h nP() {
        return this.s;
    }

    public abstract void oQ(com.yy.hiyo.game.service.bean.j r1);

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void onExitGameFailure(int r4, String r5) {
        com.yy.base.logger.m.d("baseGame", "%s 引擎退出失败，直接退出,errcode=%s,message=%s,gid=%s", new Object[]{"[引擎加载]", Integer.valueOf(r4), r5, oP()});
        aP(new o(this));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void onExitGameSuccess() {
        com.yy.base.logger.m.d("baseGame", "[引擎加载]引擎退出成功" + oP(), new Object[0]);
        final com.yy.hiyo.game.service.bean.j r0 = this.a;
        com.yy.base.taskexecutor.u.W(new p(this, r0));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void onGameReady() {
        cQ();
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void onStartGameSuccess() {
        aP(new r(this));
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void onTryDownloadFile(@Nullable String r1, int r2) {
        tQ(r1, r2);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        com.yy.hiyo.game.service.protocol.c r3 = this.c;
        if (r3 == null) goto L6;
        r3.onGameViewAttach(this.a);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        com.yy.hiyo.game.service.protocol.c r3 = this.c;
        if (r3 == null) goto L6;
        r3.onGameViewDetach(this.a);
        return;
    }

    abstract androidx.lifecycle.t<Boolean> pP();

    void pQ(com.yy.hiyo.game.service.bean.j r4) {
        com.yy.base.logger.m.l("AbsGamePlayer", "onPreloadGame" + oP(), new Object[0]);
        r4.setEngineProcessType(com.yy.hiyo.game.framework.engine.d.h(r4.getGameInfo().gid));
        com.yy.hiyo.game.service.protocol.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onJoinGame(r4);
    L6:
        if (r4.getGameInfo().isWebGame() == false) goto L8;
    L14:
        BaseGameLoader r1 = new WebGameLoader(getEnvironment(), this.y);
    L15:
        this.t = r1;
        this.u = new MatchGameNativeAdServiceWrapper();
        tP();
        this.o.t();
        RP();
        XP();
        VO();
        wP();
        uP();
        com.yy.base.taskexecutor.u.r(this.w, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        qQ(r4);
        com.yy.hiyo.game.service.protocol.c r2 = this.c;
        if (r2 == null) goto L19;
        r2.onPreloadGame(r4);
        return;
    L19:
        return;
    L8:
        if (r4.getGameInfo().isUnityGame() == true) goto L14;
        if (r4.getGameInfo().isCloudGame() == false) goto L13;
        r1 = new com.yy.hiyo.game.framework.loader.b(getEnvironment(), this.y);
        goto L15
    L13:
        r1 = new com.yy.hiyo.game.framework.loader.g(getEnvironment(), this.y);
        goto L15
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void pn() {
        aP(new com.yy.hiyo.game.framework.core.player.f(this));
    }

    public abstract CocosProxyType[] qP();

    public abstract void qQ(com.yy.hiyo.game.service.bean.j r1);

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void qr(@Nullable IGameMessageInterface r2) {
        this.n.m(r2);
    }

    public abstract GameInfo qw();

    protected CocosProxyType[] rP() {
        return null;
    }

    @MainThread
    @Deprecated
    public abstract void rQ(String r1, long r2, int r4, Vector<String> r5);

    @Deprecated
    protected boolean sQ(String r1, long r2, int r4, Vector<String> r5) {
        return false;
    }

    @Override // com.yy.hiyo.game.framework.core.gameview.d
    public void t0() {
        aP(new com.yy.hiyo.game.framework.core.player.a(this));
    }

    public abstract com.yy.hiyo.game.framework.core.gameview.e<? extends com.yy.hiyo.game.framework.core.gameview.b> vP();

    protected void vQ() {
        com.yy.base.logger.m.l("hqq", "resetLocal", new Object[0]);
        this.k.q(Boolean.FALSE);
        this.j = false;
        this.i = false;
        this.h = 0;
        this.l = false;
        this.q.a();
        this.s.E0(Lifecycle.Event.ON_PAUSE);
        this.s.E0(Lifecycle.Event.ON_DESTROY);
        com.yy.base.taskexecutor.u.Z(this.w);
        if (kP() == null) goto L5;
        kP().wO();
    L5:
        BQ();
    }

    public void wP() {
        yQ(true);
    }

    public void wQ(int r1) {
        this.g = r1;
    }

    public boolean xP() {
        return this.i;
    }

    public void xQ(com.yy.hiyo.game.service.bean.j r1) {
        this.a = r1;
    }

    public boolean yP() {
        if (this.h < 6) goto L5;
        return true;
    L5:
        return false;
    }

    public void yQ(boolean r1) {
        this.j = r1;
    }

    public void zQ(final String r8, final String r9, final String r10, final String r11) {
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.game.framework.core.player.b(this, r8, r9, r10, r11));
    }
}
