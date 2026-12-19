package com.yy.hiyo.video.player;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.video.base.player.PlayState;
import com.yy.hiyo.video.base.player.VideoPlayerParam;
import com.yy.hiyo.video.base.player.f;
import com.yy.hiyo.videorecord.b1;
import com.yy.hiyo.videorecord.video.common.impl.g;
import com.yy.transvod.downloader.MediaDownloader;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.OnPlayerCachePositionUpdateListener;
import com.yy.transvod.player.OnPlayerErrorListener;
import com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener;
import com.yy.transvod.player.OnPlayerInfoListener;
import com.yy.transvod.player.OnPlayerLoadingUpdateListener;
import com.yy.transvod.player.OnPlayerPlayCompletionListener;
import com.yy.transvod.player.OnPlayerPlayPositionUpdateListener;
import com.yy.transvod.player.OnPlayerStateUpdateListener;
import com.yy.transvod.player.OnPlayerStatisticsListener;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.VodPlayer;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VideoPlayer implements com.yy.hiyo.video.base.player.b {

    @NotNull
    private final VideoPlayerParam a;

    @NotNull
    private final com.yy.hiyo.video.player.a b;

    @Nullable
    private MediaDownloader c;

    @Nullable
    private com.yy.hiyo.videorecord.video.common.a d;

    @Nullable
    private WeakReference<ViewGroup> e;

    @NotNull
    private DataSource f;

    @NotNull
    private final j g;

    @NotNull
    private volatile PlayState h;

    @NotNull
    private final j i;

    private static final class VodPlayerListener implements OnPlayerPlayCompletionListener, OnPlayerLoadingUpdateListener, OnPlayerErrorListener, OnPlayerFirstVideoFrameShowListener, OnPlayerPlayPositionUpdateListener, OnPlayerStateUpdateListener, OnPlayerStatisticsListener, OnPlayerCachePositionUpdateListener, OnPlayerInfoListener {

        @NotNull
        private final VideoPlayer a;

        @NotNull
        private final j b;

        public VodPlayerListener(@NotNull VideoPlayer r2) {
            Intrinsics.checkNotNullParameter(r2, "player");
            this.a = r2;
            this.b = k.b(VideoPlayer$VodPlayerListener$listeners$2.INSTANCE);
        }

        public static final /* synthetic */ CopyOnWriteArrayList a(VodPlayerListener r0) {
            return r0.d();
        }

        private final CopyOnWriteArrayList<com.yy.hiyo.video.base.player.a> d() {
            return (CopyOnWriteArrayList) this.b.getValue();
        }

        public final void b(@Nullable com.yy.hiyo.video.base.player.a r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (d().contains(r2) == true) goto L8;
            d().add(r2);
            return;
        }

        public final void c() {
            d().clear();
        }

        @NotNull
        public final VideoPlayer e() {
            return this.a;
        }

        @Override // com.yy.transvod.player.OnPlayerLoadingUpdateListener
        public void onLoadingUpdate(@Nullable VodPlayer r1, final int r2) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onLoadingUpdate$1(this, r2));
        }

        @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
        public void onPlayerCachePositionUpdate(@Nullable VodPlayer r1, final long r2) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerCachePositionUpdate$1(this, r2));
        }

        @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
        public void onPlayerCacheWriteToDiskCompleted(@Nullable VodPlayer r1, @Nullable String r2) {
        }

        @Override // com.yy.transvod.player.OnPlayerErrorListener
        public void onPlayerError(@Nullable VodPlayer r1, @NotNull String r2, final int r3, final int r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerError$1(this, r3, r4));
        }

        @Override // com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener
        public void onPlayerFirstVideoFrameShow(@Nullable VodPlayer r1, final int r2, final int r3, final int r4) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerFirstVideoFrameShow$1(this, r2, r3, r4));
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerInfo(@Nullable VodPlayer r1, final int r2, final long r3) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerInfo$1(this, r2, r3));
        }

        @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
        public void onPlayerPlayCompletion(@Nullable VodPlayer r1) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerPlayCompletion$1(this));
        }

        @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
        public void onPlayerPlayCompletionOneLoop(@Nullable VodPlayer r1) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerPlayCompletionOneLoop$1(this));
        }

        @Override // com.yy.transvod.player.OnPlayerPlayPositionUpdateListener
        public void onPlayerPlayPositionUpdate(@Nullable VodPlayer r1, final long r2) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerPlayPositionUpdate$1(this, r2));
        }

        @Override // com.yy.transvod.player.OnPlayerStateUpdateListener
        public void onPlayerStateUpdate(@Nullable VodPlayer r2, final int r3, final int r4) {
            if (r3 != 4) goto L5;
            VideoPlayer r5 = this.a;
            PlayState r0 = PlayState.PLAYING;
        L9:
            VideoPlayer.j(r5, r0);
        L10:
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerStateUpdate$1(this, r3, r4));
            return;
        L5:
            if (r3 != 6) goto L10;
            r5 = this.a;
            r0 = PlayState.ENDED;
            goto L9
        }

        @Override // com.yy.transvod.player.OnPlayerStatisticsListener
        public void onPlayerStatistics(@Nullable VodPlayer r1, int r2, @Nullable String r3) {
            if (p1.E(r3) == false) goto L5;
            return;
        L5:
            com.yy.hiyo.videorecord.video.stat.a.c(r3, this.a.r().f());
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerVideoQualityChange(@Nullable String r1) {
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerVideoSizeUpdate(@Nullable VodPlayer r1, final int r2, final int r3) {
            com.yy.weight.extensions.k.w(this, new VideoPlayer$VodPlayerListener$onPlayerVideoSizeUpdate$1(this, r2, r3));
        }
    }

    public static final class a implements b1 {
        final /* synthetic */ VideoPlayer a;

        a(VideoPlayer r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(VideoPlayer r0) {
            c(r0);
        }

        private static final void c(VideoPlayer r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            VideoPlayer.i(r1);
        }

        @Override // com.yy.hiyo.videorecord.b1
        public void a(boolean r4) {
            m.l(e.a(), "initSdk %b", new Object[]{Boolean.valueOf(r4)});
            final VideoPlayer r5 = this.a;
            u.W(new d(r5));
        }
    }

    public VideoPlayer(@NotNull VideoPlayerParam r2, @NotNull com.yy.hiyo.video.player.a r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "playerCallback");
        this.a = r2;
        this.b = r3;
        this.f = new DataSource(r2.e(), r2.d());
        this.g = k.b(new VideoPlayer$vodPlayListener$2(this));
        this.h = PlayState.NONE;
        this.i = k.b(VideoPlayer$pendingTask$2.INSTANCE);
    }

    public static /* synthetic */ void g(VideoPlayer r0, ViewGroup r1, com.yy.hiyo.video.base.player.a r2, f r3) {
        x(r0, r1, r2, r3);
    }

    public static /* synthetic */ void h(VideoPlayer r0) {
        q(r0);
    }

    public static final /* synthetic */ void i(VideoPlayer r0) {
        r0.u();
    }

    public static final /* synthetic */ void j(VideoPlayer r0, PlayState r1) {
        r0.h = r1;
    }

    private final void k(com.yy.hiyo.videorecord.video.common.a r5, f r6) {
        WeakReference<ViewGroup> r0 = this.e;
        if (r0 == null) goto L17;
        ViewGroup r1 = r0.get();
        if (r1 == null) goto L18;
        ViewGroup.LayoutParams r2 = new ViewGroup.LayoutParams(-1, -1);
        boolean r3 = r6.g();
        if (r3 == true) goto L10;
    L14:
        Object r7 = r5.getPlayerView();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.View");
        View r8 = (View) r7;
    L15:
        l(r1, r8, r2);
        return;
    L10:
        if (y() == false) goto L14;
        if (r6.c() == true) goto L14;
        Object r9 = r5.getPlayerView();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.SurfaceView");
        SurfaceView r10 = (SurfaceView) r9;
        r10.getHolder().setFormat(-3);
        r10.setZOrderOnTop(r3);
        r8 = r10;
        goto L15
    L18:
        return;
    }

    private final void l(ViewGroup r3, View r4, ViewGroup.LayoutParams r5) {
        if (r3.indexOfChild(r4) != (-1)) goto L9;
        ViewParent r0 = r4.getParent();
        if (r0 == null) goto L7;
        ((ViewGroup) r0).removeView(r4);
    L7:
        r3.addView(r4, r5);
        return;
    }

    private final void m(String r7) {
        if (this.h != PlayState.DESTROY) goto L5;
        m.d(e.a(), "已经destroy，不能再操作, msg: %s, %s", new Object[]{r7, this.a.e()});
        return;
    L5:
        m.l(e.a(), "checkDestroy state: %s, msg: %s, %s", new Object[]{this.h, r7, this.a.e()});
    }

    private final void n(Runnable r2) {
        if (g.j() == false) goto L5;
        r2.run();
        return;
    L5:
        s().add(r2);
        v();
    }

    private final boolean o(String r7, PlayState... r8) {
        int r0 = r8.length;
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L9;
        if (r8[r2] == this.h) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return true;
    L9:
        m.d(e.a(), "checkState last: %s, msg: %s, %s", new Object[]{this.h, r7, this.a.e()});
        return false;
    }

    private final com.yy.hiyo.videorecord.video.common.a p(f r5) {
        if (this.d != null) goto L11;
        PlayerOptions r0 = new PlayerOptions();
        r0.cacheDirectory = this.a.b();
        r0.videoCodec = 1;
        r0.audioCodec = 0;
        r0.videoSeekMode = 0;
        if (r5.g() == true) goto L7;
    L9:
        boolean r6 = false;
    L10:
        r0.usingSurfaceView = r6;
        r0.samplerFilter = this.a.c();
        this.d = new com.yy.hiyo.videorecord.video.common.a(com.yy.base.g.b, r0);
        m.l(e.a(), " createVodPlayer %s", new Object[]{this.d});
        goto L11
    L7:
        if (r5.c() == true) goto L9;
        r6 = y();
    L11:
        com.yy.hiyo.videorecord.video.common.a r7 = this.d;
        if (r7 == null) goto L14;
        r7.setOnPlayerLoadingUpdateListener(t());
        r7.setOnPlayerPlayPositionUpdateListener(t());
        r7.setOnPlayerPlayCompletionListener(t());
        r7.setOnPlayerFirstVideoFrameShowListener(t());
        r7.setOnPlayerStateUpdateListener(t());
        r7.setOnPlayerStatisticsListener(t());
        r7.setOnPlayerCachePositionUpdateListener(t());
        r7.setOnPlayerInfoListener(t());
        r7.setOnPlayerErrorListener(t());
    L14:
        com.yy.hiyo.videorecord.video.common.a r8 = this.d;
        Intrinsics.e(r8);
        return r8;
    }

    private static final void q(VideoPlayer r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.h = PlayState.DESTROY;
        r2.s().clear();
        MediaDownloader r0 = r2.c;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        r2.c = null;
        com.yy.hiyo.videorecord.video.common.a r1 = r2.d;
        if (r1 == null) goto L8;
        r1.release();
    L8:
        r2.d = null;
        r2.b.b(r2);
        r2.t().c();
    }

    private final CopyOnWriteArrayList<Runnable> s() {
        return (CopyOnWriteArrayList) this.i.getValue();
    }

    private final VodPlayerListener t() {
        return (VodPlayerListener) this.g.getValue();
    }

    private final void u() {
        Iterator<T> r0 = s().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Runnable) r0.next()).run();
        goto L4
    L6:
        s().clear();
    }

    private final void v() {
        g.d(new a(this));
    }

    private static final void x(VideoPlayer r1, ViewGroup r2, com.yy.hiyo.video.base.player.a r3, f r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$container");
        Intrinsics.checkNotNullParameter(r4, "$option");
        r1.h = PlayState.PLAYING;
        r1.e = new WeakReference(r2);
        r1.t().b(r3);
        com.yy.hiyo.videorecord.video.common.a r5 = r1.p(r4);
        r1.k(r5, r4);
        r5.setDataSource(r1.f);
        r5.setDisplayMode(r4.b());
        r5.setNumberOfLoops(r4.e());
        r5.start();
        if (r4.h() == false) goto L5;
        int r6 = 0;
    L6:
        r5.setVolume(r6);
        r5.setIsSpecialMp4WithAlpha(r4.d());
        return;
    L5:
        r6 = r4.f();
        goto L6
    }

    private final boolean y() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_ALPHA_VIDEO_CONFIG);
        if ((r0 instanceof com.yy.appbase.unifyconfig.config.b1) == false) goto L5;
        com.yy.appbase.unifyconfig.config.b1 r1 = (com.yy.appbase.unifyconfig.config.b1) r0;
    L6:
        if (r1 != null) goto L10;
        return true;
    L10:
        return r1.b();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void a() {
        m("stopPlay");
        if (o("stopPlay", new PlayState[]{PlayState.PLAYING, PlayState.PAUSE}) == false) goto L8;
        this.h = PlayState.STOP;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.stop();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void b() {
        m("pausePlay");
        if (o("pausePlay", new PlayState[]{PlayState.PLAYING}) == false) goto L8;
        this.h = PlayState.PAUSE;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.pause();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void c() {
        m("restartPlay");
        if (o("restartPlay", new PlayState[]{PlayState.PAUSE}) == false) goto L8;
        this.h = PlayState.PLAYING;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.resume();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void d(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        if (this.d != null) goto L7;
        m.d(e.a(), "resetUrlAndPlay vodPlayer is null", new Object[0]);
        return;
    L7:
        if (getState() != PlayState.PLAYING) goto L9;
    L10:
        a();
    L11:
        this.f = new DataSource(r3, r4);
        com.yy.hiyo.videorecord.video.common.a r5 = this.d;
        Intrinsics.e(r5);
        r5.setDataSource(this.f);
        w();
        return;
    L9:
        if (getState() != PlayState.PAUSE) goto L11;
        goto L10
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void destroy() {
        m("destroy");
        Runnable r0 = new c(this);
        if (this.h != PlayState.ENDED) goto L8;
        this.h = PlayState.STOP;
        com.yy.hiyo.videorecord.video.common.a r1 = this.d;
        if (r1 == null) goto L14;
        r1.stop();
    L14:
        u.X(r0, 20);
        return;
    L8:
        if (this.h != PlayState.PLAYING) goto L10;
    L13:
        a();
        goto L14
    L10:
        if (this.h == PlayState.PAUSE) goto L13;
        r0.run();
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void e(@NotNull final ViewGroup r2, @NotNull final f r3, @Nullable final com.yy.hiyo.video.base.player.a r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "option");
        m("startPlay");
        n(new b(this, r2, r4, r3));
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void f(int r2) {
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.setNumberOfLoops(r2);
        return;
    }

    @Override // com.yy.hiyo.video.base.player.b
    @NotNull
    public PlayState getState() {
        return this.h;
    }

    @NotNull
    public final VideoPlayerParam r() {
        return this.a;
    }

    @Override // com.yy.hiyo.video.base.player.b
    public void seekTo(long r2) {
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.seekTo(r2);
        return;
    }

    public void w() {
        m("startPlay()");
        this.h = PlayState.PLAYING;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
