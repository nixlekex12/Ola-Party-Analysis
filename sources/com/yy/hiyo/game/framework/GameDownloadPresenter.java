package com.yy.hiyo.game.framework;

import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GameLoadingTipsConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.IGameService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameDownloadPresenter {

    @NotNull
    public static final a h = null;

    @NotNull
    private final GameInfo a;

    @NotNull
    private final t<Integer> b;

    @NotNull
    private final t<Integer> c;

    @NotNull
    private final t<Long> d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface DownloadState {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends t<Integer> {
        final /* synthetic */ GameDownloadPresenter l;

        b(GameDownloadPresenter r1) {
            this.l = r1;
        }

        @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
        public /* bridge */ /* synthetic */ void n(Object r1) {
            r((Integer) r1);
        }

        public void r(@Nullable Integer r4) {
            m.l("GameDownloadPresenter", "hasDownloadPkg: postValue " + r4 + ", hasDownloadPkg " + this + ", GameDownloadPresenter " + this.l, new Object[0]);
            super.n(r4);
        }
    }

    static {
        h = new a(null);
    }

    public GameDownloadPresenter(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a = r2;
        this.b = new b(this);
        this.c = new t();
        this.d = new t();
        this.e = kotlin.k.b(GameDownloadPresenter$mWaitTime$2.INSTANCE);
        this.f = kotlin.k.b(new GameDownloadPresenter$mCountdownTask$2(this));
        this.g = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void a(GameInfo r0, GameDownloadPresenter r1, boolean r2, boolean r3) {
        f(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void b(GameDownloadPresenter r0) {
        r0.r();
    }

    private final void c(GameInfo r2) {
        this.g.d(r2.downloadInfo);
    }

    private static final void f(GameInfo r8, GameDownloadPresenter r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "$gInfo");
        Intrinsics.checkNotNullParameter(r9, "this$0");
        monitor-enter(GameDownloadPresenter.class);
        boolean r1 = r8.isPkGame();     // Catch: Throwable -> L28
        boolean r2 = GameInfo.isNewGameLoadSupport(r8);     // Catch: Throwable -> L28
        boolean r3 = r9.p(r8, r10);     // Catch: Throwable -> L28
        boolean r6 = false;
        m.l("GameDownloadPresenter", "checkDownloadGame isReady=" + r3 + ", autoDownload: " + r11 + ", download state=" + r8.downloadInfo.getState() + ", newGameLoad: " + r2, new Object[0]);     // Catch: Throwable -> L28
        if (r3 == false) goto L8;
        t<Integer> r4 = r9.b;     // Catch: Throwable -> L28
        int r5 = 2;     // Catch: Throwable -> L28
    L7:
        r4.n(r5);     // Catch: Throwable -> L28
        if (r11 == false) goto L25;
        if (r3 == true) goto L25;
        List<String> r12 = r9.a.getComDependGids();     // Catch: Throwable -> L28
        if (r12 != null) goto L14;
    L15:
        r6 = true;
    L16:
        if (r6 == false) goto L18;
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).rB("download_game_window", r8.gid);     // Catch: Throwable -> L28
    L18:
        r9.h(r8);     // Catch: Throwable -> L28
        if (r10 == true) goto L25;
        if (r1 == false) goto L25;
        if (r2 == false) goto L25;
        if (GameVersion.a.P(r8) == false) goto L25;
        r9.q();     // Catch: Throwable -> L28
        goto L25
    L14:
        if (r12.isEmpty() == false) goto L16;
    L25:
        Unit r13 = Unit.a;     // Catch: Throwable -> L28
        monitor-exit(GameDownloadPresenter.class);
        return;
    L8:
        r4 = r9.b;     // Catch: Throwable -> L28
        r5 = 0;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    private final void h(GameInfo r4) {
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).hf(r4, GameDownloadInfo.DownloadType.no_pause, 150);
        r();
        c(r4);
        this.c.n(1);
    }

    private final Runnable m() {
        return (Runnable) this.f.getValue();
    }

    private final long n() {
        return ((Number) this.e.getValue()).longValue();
    }

    private final void q() {
        m.l("GameDownloadPresenter", "startNonForceUpdateCountdown,gameInfo=" + this.a, new Object[0]);
        u.X(m(), n());
    }

    private final void r() {
        this.g.a();
    }

    public final void d(@NotNull GameInfo r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "gInfo");
        e(r2, r3, false);
    }

    public final void e(@NotNull final GameInfo r2, final boolean r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "gInfo");
        u.q(new h(r2, this, r4, r3));
    }

    public final void g() {
        r();
        u.Y(m());
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Ou("download_game_window");
    }

    @NotNull
    public final t<Long> i() {
        return this.d;
    }

    @NotNull
    public final List<String> j(@NotNull GameInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        GameLoadingTipsConfig r0 = (GameLoadingTipsConfig) UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_LOADING_TIPS);
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).GL(r3) != 1) goto L8;
        if (r0 == null) goto L12;
        List<String> r4 = r0.a();
        if (r4 == null) goto L12;
        return r4;
    L12:
        return r.m();
    L8:
        if (r0 == null) goto L12;
        List<String> r5 = r0.b();
        if (r5 == null) goto L12;
        return r5;
    }

    @NotNull
    public final GameInfo k() {
        return this.a;
    }

    @NotNull
    public final t<Integer> l() {
        return this.b;
    }

    @NotNull
    public final t<Integer> o() {
        return this.c;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class)
    public final void onDownloadProgress(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r10 = (GameDownloadInfo) r9;
        float r0 = r10.getProgress();
        float r1 = r10.getTotalBytes();
        if (r10.getTotalBytes() > 0) goto L5;
        return;
    L5:
        if (r10.getProgress() <= 0) goto L9;
        this.d.n(Long.valueOf((long) ((r0 / r1) * 100)));
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        com.yy.base.event.kvo.e r1 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r1, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r2 = (GameDownloadInfo) r1;
        GameDownloadInfo.DownloadState r7 = (GameDownloadInfo.DownloadState) r6.o();
        boolean r3 = false;
        if (r7 != GameDownloadInfo.DownloadState.download_finish) goto L12;
        u.Y(m());
        this.b.n(2);
        List<String> r8 = this.a.getComDependGids();
        if (r8 != null) goto L7;
    L8:
        r3 = true;
    L9:
        if (r3 == false) goto L20;
    L10:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).rB("download_game_window", this.a.gid);
        return;
    L20:
        return;
    L7:
        if (r8.isEmpty() == false) goto L9;
    L12:
        if (r7 != GameDownloadInfo.DownloadState.download_fail) goto L22;
        this.b.n(3);
        List<String> r9 = this.a.getComDependGids();
        if (r9 != null) goto L16;
    L17:
        r3 = true;
    L18:
        if (r3 == true) goto L10;
        return;
    L16:
        if (r9.isEmpty() == false) goto L18;
    }

    public final boolean p(@NotNull GameInfo r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "gInfo");
        IGameService r0 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r3.isPkGame() == false) goto L11;
        if (r4 == true) goto L13;
        if (GameInfo.isNewGameLoadSupport(r3) == true) goto L13;
        return true;
    L13:
        return r0.ak(r3);
    L11:
        return r0.ry(r3);
    }
}
