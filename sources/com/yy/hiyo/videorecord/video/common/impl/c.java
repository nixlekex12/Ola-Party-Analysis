package com.yy.hiyo.videorecord.video.common.impl;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.TextureView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.hiyo.videorecord.VideoConstant;
import com.yy.hiyo.videorecord.video.preload.h;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.OnPlayerCachePositionUpdateListener;
import com.yy.transvod.player.OnPlayerErrorListener;
import com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener;
import com.yy.transvod.player.OnPlayerLoadingUpdateListener;
import com.yy.transvod.player.OnPlayerPlayCompletionListener;
import com.yy.transvod.player.OnPlayerPlayPositionUpdateListener;
import com.yy.transvod.player.OnPlayerStateUpdateListener;
import com.yy.transvod.player.OnPlayerStatisticsListener;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.VodPlayer;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public class c implements OnPlayerPlayCompletionListener, OnPlayerLoadingUpdateListener, OnPlayerErrorListener, OnPlayerFirstVideoFrameShowListener, OnPlayerPlayPositionUpdateListener, OnPlayerStateUpdateListener, OnPlayerStatisticsListener, OnPlayerCachePositionUpdateListener, com.yy.hiyo.videorecord.video.common.b {
    private int a;
    private VideoConstant.Volume b;
    private Map<String, Long> c;
    private com.yy.hiyo.videorecord.video.common.a d;
    private com.yy.hiyo.videorecord.video.common.c e;
    private WeakReference<com.yy.hiyo.video.base.player.e> f;
    private WeakReference<IPlayerStateUpdateListener> g;
    private WeakReference<com.yy.hiyo.video.base.player.d> h;
    private Queue<WeakReference<com.yy.hiyo.video.base.player.c>> i;
    private int j;
    private int k;
    private boolean l;
    private long m;
    private String n;
    private String o;
    private int p;
    private long q;
    private int r;
    private int s;
    private boolean t;
    private com.yy.hiyo.videorecord.video.preload.b u;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final c a = null;

        static {
            a = new c(null);
        }

        static /* synthetic */ c a() {
            return a;
        }
    }

    static {
    }

    private c() {
        this.a = VideoConstant.PlayState.IDLE.getPlayState();
        this.b = null;
        this.j = 2;
        this.k = -1;
        this.l = false;
        this.t = false;
        this.c = new LinkedHashMap(8, 0.75f, true);
        this.i = new LinkedList();
        s();
    }

    /* synthetic */ c(a r1) {
        this();
    }

    private com.yy.hiyo.video.base.player.d B() {
        WeakReference<com.yy.hiyo.video.base.player.d> r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    private void D() {
        Q(VideoConstant.PlayState.PLAYING.getPlayState());
        com.yy.hiyo.video.base.player.e r0 = g();
        if (r0 == null) goto L5;
        r0.rb();
    L5:
        com.yy.hiyo.videorecord.video.common.a r1 = this.d;
        com.yy.hiyo.video.base.player.d r2 = B();
        if (r2 == null) goto L10;
        if (r1 == null) goto L11;
        this.q = r1.getDuration();
        r2.Ca(r1.getDuration());
        return;
    L11:
        return;
    }

    private static /* synthetic */ void E(Function0 r0) {
        if (r0 == null) goto L5;
        r0.invoke();
        return;
    }

    private /* synthetic */ void F(String r1, int r2, boolean r3, Context r4, int r5, final Function0 r6, boolean r7) {
        s();
        t(r1, r2, r3, r4, r5);
        u.W(new com.yy.hiyo.videorecord.video.common.impl.b(r6));
    }

    private void H() {
        if (this.i.size() <= 1) goto L15;
        WeakReference<com.yy.hiyo.video.base.player.c> r0 = this.i.poll();
        com.yy.hiyo.video.base.player.c r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.video.base.player.c r2 = r0.get();
    L8:
        WeakReference<com.yy.hiyo.video.base.player.c> r3 = this.i.peek();
        if (r3 == null) goto L11;
        r1 = r3.get();
    L11:
        if (r2 == null) goto L16;
        if (r2 == r1) goto L17;
        r2.release();
        return;
    L17:
        return;
    L16:
        return;
    L7:
        r2 = null;
        goto L8
    }

    private void J(final String r10, final int r11, final boolean r12, final Context r13, final int r14, final Function0 r15) {
        if (g.j() == true) goto L5;
        g.d(new com.yy.hiyo.videorecord.video.common.impl.a(this, r10, r11, r12, r13, r14, r15));
        return;
    L5:
        t(r10, r11, r12, r13, r14);
        if (r15 == null) goto L10;
        r15.invoke();
        return;
    }

    private void K(long r2) {
        com.yy.hiyo.video.base.player.d r0 = B();
        if (r0 == null) goto L5;
        r0.p8(r2);
    L5:
        this.m = r2;
    }

    private void Q(int r1) {
        this.a = r1;
    }

    private void T(String r2) {
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.videorecord.video.stat.a.c(r2, this.t);
    }

    public static /* synthetic */ void q(Function0 r0) {
        E(r0);
    }

    public static /* synthetic */ void r(c r0, String r1, int r2, boolean r3, Context r4, int r5, Function0 r6, boolean r7) {
        r0.F(r1, r2, r3, r4, r5, r6, r7);
    }

    private void s() {
        if (g.j() == false) goto L6;
        PlayerOptions r0 = new PlayerOptions();
        r0.cacheDirectory = com.yy.hiyo.videorecord.utils.d.c(com.yy.base.g.b);
        r0.videoCodec = 1;
        r0.audioCodec = 0;
        r0.videoSeekMode = 1;
        com.yy.hiyo.videorecord.video.common.a r3 = new com.yy.hiyo.videorecord.video.common.a(com.yy.base.g.b, r0);
        this.d = r3;
        m.l("VideoPlayerManager", " createVodPlayer %s", new Object[]{r3});
        return;
    }

    private void t(String r7, int r8, boolean r9, Context r10, int r11) {
        com.yy.hiyo.video.base.player.e r0 = g();     // Catch: Exception -> L34
        if (this.e == null) goto L32;
        if (r0 == null) goto L32;
        if (g.j() == true) goto L12;
        ToastUtils.m(com.yy.base.g.b, R.string.tips_loading_fail, 0);     // Catch: Exception -> L34
        com.yy.hiyo.videorecord.video.stat.a.b(SystemClock.uptimeMillis() - com.yy.base.g.k);     // Catch: Exception -> L34
        m.w("VideoPlayerManager", "play Failed! Video SDK Init Failed! URL %s", new Object[]{r7});     // Catch: Exception -> L34
        return;
    L12:
        if (this.a != VideoConstant.PlayState.IDLE.getPlayState()) goto L14;
    L18:
        H();     // Catch: Exception -> L34
        this.n = r7;     // Catch: Exception -> L34
        this.o = r7;     // Catch: Exception -> L34
        String r1 = h.c(r7);     // Catch: Exception -> L34
        if (TextUtils.isEmpty(r1) == false) goto L21;
    L23:
        Q(VideoConstant.PlayState.LOADING.getPlayState());     // Catch: Exception -> L34
        u();     // Catch: Exception -> L34
        this.d.setOnPlayerLoadingUpdateListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerPlayPositionUpdateListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerPlayCompletionListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerFirstVideoFrameShowListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerStateUpdateListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerStatisticsListener(this);     // Catch: Exception -> L34
        this.d.setOnPlayerCachePositionUpdateListener(this);     // Catch: Exception -> L34
        if (this.n.contains(".mpd") == false) goto L26;
        int r12 = 3;
    L27:
        this.d.setDataSource(new DataSource(this.n, r8, r12, 1));     // Catch: Exception -> L34
        this.d.setDisplayMode(this.j);     // Catch: Exception -> L34
        this.d.setNumberOfLoops(r11);     // Catch: Exception -> L34
        this.d.start();     // Catch: Exception -> L34
        com.yy.hiyo.videorecord.video.common.a r13 = this.d;     // Catch: Exception -> L34
        if (this.l == false) goto L30;
        int r14 = 0;
    L31:
        r13.setVolume(r14);     // Catch: Exception -> L34
        this.t = r9;     // Catch: Exception -> L34
        this.k = 0;     // Catch: Exception -> L34
        m.l("VideoPlayerManager", "realPlay URL = %s Player: %s, isMute:%s", new Object[]{this.n, this.d, Boolean.valueOf(this.l)});     // Catch: Exception -> L34
        return;
    L30:
        r14 = 1000;
        goto L31
    L26:
        r12 = 1;
        goto L27
    L21:
        if (TextUtils.equals(r7, r1) == true) goto L23;
        m.l("VideoPlayerManager", r7 + ": have optimalUrl = " + r1, new Object[0]);     // Catch: Exception -> L34
        this.n = r1;     // Catch: Exception -> L34
        goto L23
    L14:
        if (this.d == null) goto L18;
        if (isPlaying() == false) goto L18;
        this.d.stop();     // Catch: Exception -> L34
    L32:
        m.w("VideoPlayerManager", "play Failed! Had Recycle? URL %s", new Object[]{r7});     // Catch: Exception -> L34
        return;
    L34:
        e = move-exception;
        m.e("VideoPlayerManager", e);
    }

    private void u() {
        if (this.d != null) goto L6;
        s();
    L6:
        if (this.d.a() == false) goto L9;
        s();
        return;
    }

    public static c x() {
        return b.a();
    }

    private IPlayerStateUpdateListener y() {
        WeakReference<IPlayerStateUpdateListener> r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public int A() {
        return this.p;
    }

    public boolean C() {
        if (this.b != null) goto L6;
        this.b = VideoConstant.Volume.MUTE;
    L6:
        return this.b.getState();
    }

    public void G() {
        com.yy.hiyo.video.base.player.e r0 = g();
        if (r0 == null) goto L6;
        r0.O6();
        return;
    }

    public void I(String r8, int r9, boolean r10, Context r11) {
        J(r8, r9, r10, r11, -1, null);
    }

    public void L(boolean r6) {
        m.l("VideoPlayerManager", "removeAllVideo isNotify = %s", new Object[]{Boolean.valueOf(r6)});
        if (isPlaying() == false) goto L9;
        this.d.stop();
        IPlayerStateUpdateListener r0 = y();
        if (r0 == null) goto L7;
        r0.G7(5);
    L7:
        m.l("VideoPlayerManager", "removeAllVideo mPlayerProt stop", new Object[0]);
    L9:
        if (r6 == false) goto L13;
        com.yy.hiyo.videorecord.video.common.a r3 = this.d;
        if (r3 == null) goto L13;
        r3.release();
        this.d = null;
        m.l("VideoPlayerManager", "removeAllVideo mPlayerProtocol.release()", new Object[0]);
    L13:
        com.yy.hiyo.video.base.player.e r1 = g();
        if (r6 == true) goto L16;
    L18:
        this.p = 0;
        this.k = -1;
        Q(VideoConstant.PlayState.IDLE.getPlayState());
        this.f = null;
        this.h = null;
        return;
    L16:
        if ((r1 instanceof com.yy.hiyo.videorecord.video.view.e) == false) goto L18;
        ((com.yy.hiyo.videorecord.video.view.e) r1).release();
        goto L18
    }

    public c M(com.yy.hiyo.videorecord.video.common.c r1) {
        this.e = r1;
        return this;
    }

    public c N(com.yy.hiyo.video.base.player.c r3) {
        this.i.offer(new WeakReference(r3));
        return this;
    }

    public c O(com.yy.hiyo.video.base.player.d r2) {
        this.h = new WeakReference(r2);
        return this;
    }

    public c P(@NonNull com.yy.hiyo.video.base.player.e r3) {
        this.f = new WeakReference(r3);
        m.l("VideoPlayerManager", " setIVideoPlayerView %s", new Object[]{r3});
        return this;
    }

    public c R(int r1) {
        this.p = r1;
        return this;
    }

    public void S(com.yy.hiyo.videorecord.video.preload.b r1) {
        this.u = r1;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void a() {
        this.h = null;
        this.f = null;
        Q(VideoConstant.PlayState.IDLE.getPlayState());
        this.i.poll();
        m.l("VideoPlayerManager", "detach View", new Object[0]);
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public int b() {
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return (int) r0.getDuration();
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public int c() {
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L10;
        int r1 = this.k;
        if (r1 < 0) goto L8;
        return r1;
    L8:
        return (int) r0.getCurrentPosition();
    L10:
        return this.k;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public int d() {
        return this.a;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void e(boolean r2) {
        this.l = r2;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.a() == true) goto L13;
        com.yy.hiyo.videorecord.video.common.a r1 = this.d;
        if (r2 == false) goto L9;
        int r3 = 0;
    L10:
        r1.setVolume(r3);
        return;
    L9:
        r3 = 1000;
        goto L10
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void f(IPlayerStateUpdateListener r2) {
        this.g = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public com.yy.hiyo.video.base.player.e g() {
        WeakReference<com.yy.hiyo.video.base.player.e> r0 = this.f;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void h(String r8, int r9, int r10, Context r11, Function0 r12) {
        J(r8, r9, false, r11, r10, r12);
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void i(long r4) {
        if (this.a != VideoConstant.PlayState.ERROR.getPlayState()) goto L5;
        return;
    L5:
        if (this.a != VideoConstant.PlayState.LOADING.getPlayState()) goto L7;
        return;
    L7:
        if (this.d == null) goto L13;
        m.d("VideoPlayerManager", "position:" + r4, new Object[0]);
        this.d.seekTo(r4);
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public boolean isPlaying() {
        if (this.d != null) goto L5;
    L9:
        return false;
    L5:
        if (this.a != VideoConstant.PlayState.LOADING.getPlayState()) goto L7;
    L8:
        return true;
    L7:
        if (this.a != VideoConstant.PlayState.PLAYING.getPlayState()) goto L9;
        goto L8
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public TextureView j() {
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 != null) goto L5;
        return null;
    L5:
        return (TextureView) r0.getPlayerView();
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public int k() {
        return this.r;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public String l() {
        return this.o;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public int m() {
        return this.s;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void n(String r8, int r9, boolean r10, Context r11, Function0 r12) {
        J(r8, r9, r10, r11, -1, r12);
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public boolean o() {
        return this.l;
    }

    @Override // com.yy.transvod.player.OnPlayerLoadingUpdateListener
    public void onLoadingUpdate(VodPlayer r1, int r2) {
    }

    @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
    public void onPlayerCachePositionUpdate(VodPlayer r1, long r2) {
        this.s = (int) (((r2 * 1.0f) / this.q) * 100.0f);
    }

    @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
    public void onPlayerCacheWriteToDiskCompleted(VodPlayer r1, String r2) {
    }

    @Override // com.yy.transvod.player.OnPlayerErrorListener
    public void onPlayerError(VodPlayer r2, String r3, int r4, int r5) {
        v();
        m.l("VideoPlayerManager", " Play error Player: %s Code %d %d ", new Object[]{r2, Integer.valueOf(r4), Integer.valueOf(r5)});
    }

    @Override // com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener
    public void onPlayerFirstVideoFrameShow(VodPlayer r1, int r2, int r3, int r4) {
        w();
    }

    @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
    public void onPlayerPlayCompletion(VodPlayer r1) {
        com.yy.hiyo.video.base.player.e r2 = g();
        if (r2 == null) goto L6;
        r2.m7();
        return;
    }

    @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
    public void onPlayerPlayCompletionOneLoop(VodPlayer r2) {
        com.yy.hiyo.video.base.player.e r3 = g();
        if (r3 == null) goto L5;
        r3.S6();
    L5:
        IPlayerStateUpdateListener r4 = y();
        if (r4 == null) goto L9;
        r4.G7(6);
        this.k = 0;
        return;
    }

    @Override // com.yy.transvod.player.OnPlayerPlayPositionUpdateListener
    public void onPlayerPlayPositionUpdate(VodPlayer r2, long r3) {
        K(r3);
        this.k = (int) r3;
        int r4 = (int) (((r3 * 1.0f) / this.q) * 100.0f);
        this.r = r4;
        com.yy.hiyo.videorecord.video.preload.b r5 = this.u;
        if (r5 == null) goto L6;
        r5.a(this.n, r4, this.s);
        return;
    }

    @Override // com.yy.transvod.player.OnPlayerStateUpdateListener
    public void onPlayerStateUpdate(VodPlayer r3, int r4, int r5) {
        if (g() != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L27;
        IPlayerStateUpdateListener r6 = y();
        if (r6 == null) goto L11;
        r6.G7(r4);
    L11:
        if (r4 != 3) goto L14;
        G();
    L19:
        if (r3 == null) goto L25;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == r3) goto L26;
        m.w("VideoPlayerManager", "onPlayerStateUpdate: VodPlay %s is NOT CUR Play %s State:%s", new Object[]{r3, r0, Integer.valueOf(r4)});
        return;
    L26:
        return;
    L25:
        return;
    L14:
        if (r4 != 4) goto L17;
        D();
        goto L19
    L17:
        if (r4 != 5) goto L19;
        Q(VideoConstant.PlayState.PAUSING.getPlayState());
        goto L19
    }

    @Override // com.yy.transvod.player.OnPlayerStatisticsListener
    public void onPlayerStatistics(VodPlayer r1, int r2, String r3) {
        T(r3);
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void p(boolean r1) {
        if (r1 == false) goto L4;
        VideoConstant.Volume r2 = VideoConstant.Volume.MUTE;
    L5:
        this.b = r2;
        return;
    L4:
        r2 = VideoConstant.Volume.VOICE;
        goto L5
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void pause() {
    L12:
        e = move-exception;
        m.e("VideoPlayerManager", e);
        return;
    L4:
        if (this.d != null) goto L6;
    L15:
        return;
    L6:
        if (isPlaying() == false) goto L15;
        Q(VideoConstant.PlayState.PAUSING.getPlayState());     // Catch: Exception -> L12
        this.d.pause();     // Catch: Exception -> L12
        com.yy.hiyo.video.base.player.e r1 = g();     // Catch: Exception -> L12
        if (r1 == null) goto L10;
        r1.g6();     // Catch: Exception -> L12
        m.l("VideoPlayerManager", "pause URL = %s View: %s", new Object[]{this.n, r1});     // Catch: Exception -> L12
        goto L15
    L10:
        m.l("VideoPlayerManager", "pause URL = %s null!", new Object[]{this.n});     // Catch: Exception -> L12
        goto L15
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void resume() {
    L12:
        e = move-exception;
        m.c("VideoPlayerManager", "resume Error", e, new Object[0]);
        return;
    L4:
        if (isPlaying() == false) goto L6;
    L15:
        return;
    L6:
        if (this.d == null) goto L15;
        Q(VideoConstant.PlayState.PLAYING.getPlayState());     // Catch: Exception -> L12
        this.d.resume();     // Catch: Exception -> L12
        com.yy.hiyo.video.base.player.e r2 = g();     // Catch: Exception -> L12
        if (r2 == null) goto L10;
        r2.resume();     // Catch: Exception -> L12
        m.l("VideoPlayerManager", "resume! View = %s View: %s", new Object[]{this.n, r2});     // Catch: Exception -> L12
        goto L15
    L10:
        m.l("VideoPlayerManager", "resume! View = %s View null!", new Object[]{this.n});     // Catch: Exception -> L12
        goto L15
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void setDisplayMode(int r2) {
        this.j = r2;
        com.yy.hiyo.videorecord.video.common.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.setDisplayMode(r2);
        return;
    }

    @Override // com.yy.hiyo.videorecord.video.common.b
    public void stop() {
    L12:
        e = move-exception;
        m.c("VideoPlayerManager", "stop Error", e, new Object[0]);
        return;
    L4:
        if (this.d != null) goto L6;
    L15:
        return;
    L6:
        if (isPlaying() == false) goto L15;
        Q(VideoConstant.PlayState.PAUSING.getPlayState());     // Catch: Exception -> L12
        this.d.stop();     // Catch: Exception -> L12
        com.yy.hiyo.video.base.player.e r2 = g();     // Catch: Exception -> L12
        if (r2 == null) goto L10;
        r2.g6();     // Catch: Exception -> L12
        m.l("VideoPlayerManager", "stop URL = %s View: %s", new Object[]{this.n, r2});     // Catch: Exception -> L12
        goto L15
    L10:
        m.l("VideoPlayerManager", "stop URL = %s null!", new Object[]{this.n});     // Catch: Exception -> L12
        goto L15
    }

    public void v() {
        com.yy.hiyo.video.base.player.e r0 = g();
        if (r0 == null) goto L6;
        r0.l5();
        Q(VideoConstant.PlayState.ERROR.getPlayState());
        return;
    }

    public void w() {
        com.yy.hiyo.video.base.player.e r0 = g();
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    public String z() {
        return this.n;
    }
}
