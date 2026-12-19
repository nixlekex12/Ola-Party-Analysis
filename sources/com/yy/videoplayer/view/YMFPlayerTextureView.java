package com.yy.videoplayer.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.Choreographer;
import com.yy.videoplayer.YMFStreamManager;
import com.yy.videoplayer.decoder.HardDecodeWayBuffer;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.decoder.VideoSizeUtils;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.render.IRender;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.render.YMFRender;
import com.yy.videoplayer.stat.f;
import com.yy.videoplayer.utils.h;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes10.dex */
public class YMFPlayerTextureView extends GLTextureView implements GLTextureView.n, Choreographer.FrameCallback {
    private Bitmap A;
    private boolean B;
    private int C;
    private HashMap<Long, Boolean> D;
    private boolean E;
    private int F;
    private int G;
    private int H;
    private long I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private HashMap<Long, Boolean> f1016J;
    private HashMap<Long, Long> K;
    private int L;
    private Choreographer M;
    private boolean N;
    private long O;
    private long P;
    private long Q;
    private String n;
    private int o;
    private IRender p;
    private IRender q;
    private boolean r;
    private int s;
    private int t;
    private int u;
    private int v;
    private AtomicBoolean w;
    private AtomicBoolean x;
    private AtomicBoolean y;
    private WeakReference<b.d> z;

    public YMFPlayerTextureView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.n = Integer.toHexString(System.identityHashCode(this));
        this.o = 66;
        this.p = null;
        this.q = null;
        this.r = false;
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.z = null;
        this.A = null;
        this.B = false;
        this.C = 0;
        this.D = new HashMap();
        this.E = true;
        this.F = 0;
        this.G = 0;
        this.H = 1;
        this.I = 0;
        this.f1016J = new HashMap();
        this.K = new HashMap();
        this.L = 0;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        w();
    }

    public YMFPlayerTextureView(Context r3, AttributeSet r4, b.d r5) {
        super(r3);
        this.n = Integer.toHexString(System.identityHashCode(this));
        this.o = 66;
        this.p = null;
        this.q = null;
        this.r = false;
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.y = new AtomicBoolean(false);
        this.z = null;
        this.A = null;
        this.B = false;
        this.C = 0;
        this.D = new HashMap();
        this.E = true;
        this.F = 0;
        this.G = 0;
        this.H = 1;
        this.I = 0;
        this.f1016J = new HashMap();
        this.K = new HashMap();
        this.L = 0;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = 0;
        w();
        this.z = new WeakReference(r5);
    }

    private void A(d r16, int r17) {
        if (r16 == null) goto L31;
        YMFImageBuffer r0 = r16.a;
        if (r0.mNotifyRenderInfo == true) goto L7;
        return;
    L7:
        if (r0.mLastNotifyRenderInfoPts != r0.mPts) goto L9;
        return;
    L9:
        if (r0.mNeedRendered == true) goto L11;
        return;
    L11:
        if (r0.mMultiIgnoreState == false) goto L14;
        this.f1016J.put(Long.valueOf(r0.mStreamId), Boolean.TRUE);
    L14:
        if (this.f1016J.containsKey(Long.valueOf(r16.a.mStreamId)) == false) goto L17;
        boolean r1 = this.f1016J.get(Long.valueOf(r16.a.mStreamId)).booleanValue();
        this.K.put(Long.valueOf(r16.a.mStreamId), Long.valueOf(r16.a.mPts));
        boolean r14 = r1;
    L23:
        YMFImageBuffer r2 = r16.a;
        long r3 = r2.mStreamId;
        long r4 = r2.mPts;
        long r6 = r2.mDts;
        int r8 = (r2.mCropRight - r2.mCropLeft) + 1;
        int r9 = (r2.mCropBottom - r2.mCropTop) + 1;
        if (r14 == true) goto L26;
        boolean r10 = r2.mIgnore;
    L27:
        z(r3, r4, r6, r8, r9, r17, r10);
        YMFImageBuffer r5 = r16.a;
        r5.mLastNotifyRenderInfoPts = r5.mPts;
        r5.mMultiIgnoreState = false;
        if (r14 == false) goto L35;
        n.e(this, "[Decoder ]", "IgnoreStat mStreamId:" + r16.a.mStreamId + " pts:" + r16.a.mPts);
        this.f1016J.put(Long.valueOf(r16.a.mStreamId), Boolean.FALSE);
        return;
    L35:
        return;
    L26:
        r10 = r14;
        goto L27
    L17:
        if (this.K.containsKey(Long.valueOf(r16.a.mStreamId)) == false) goto L22;
        long r7 = this.K.get(Long.valueOf(r16.a.mStreamId)).longValue();
        YMFImageBuffer r11 = r16.a;
        if (r7 != r11.mPts) goto L21;
        r14 = true;
        goto L23
    L21:
        this.K.remove(Long.valueOf(r11.mStreamId));
    L22:
        r14 = false;
        goto L23
    }

    private void B(int r7) {
        if (this.H != r7) goto L5;
        return;
    L5:
        this.H = r7;
        E();
        WeakReference<b.d> r8 = this.z;
        if (r8 != null) goto L8;
    L22:
        F();
        return;
    L8:
        if (r8.get() == null) goto L22;
        Iterator<d> r9 = this.z.get().c().values().iterator();
    L11:
        if (r9.hasNext() == false) goto L22;
        d r0 = r9.next();
        if (r0 == null) goto L11;
        long r1 = r0.i;
        if (r1 == 0) goto L11;
        if (this.H != 0) goto L19;
        this.f1016J.put(Long.valueOf(r1), Boolean.TRUE);
    L19:
        YYVideoLibMgr.instance().onViewStateNotify(r0.i, this.H);
        HardDecodeWayBuffer r2 = YMFStreamManager.g().f(r0.i);
        if (r2 == null) goto L11;
        r2.setVideoPlayRender(true);
        goto L11
    }

    private void D() {
        IRender r0 = this.p;
        if (r0 == null) goto L5;
        r0.release();
        this.p = null;
    L5:
        IRender r1 = this.q;
        if (r1 == null) goto L8;
        r1.release();
        this.q = null;
    L8:
        this.A = null;
        this.w.set(false);
        n.e(this, "[PlayView]", "releaseRender .");
    }

    private void J(d r6) {
        if (r6 == null) goto L14;
        YMFImageBuffer r0 = r6.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.g == VideoConstant.VideoViewMode.MultiMode) goto L8;
        return;
    L8:
        if (this.I != 0) goto L10;
        this.I = r0.mDeltaPts;
    L10:
        long r1 = r0.mDeltaPts;
        if (r1 >= this.I) goto L17;
        this.I = r1;
        return;
    L17:
        return;
    }

    private void r(d r5) {
        WeakReference<b.d> r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L25;
        if (r5 != null) goto L8;
        return;
    L8:
        if (this.z.get().a() == this.A) goto L19;
        IRender r1 = this.q;
        if (r1 == null) goto L12;
        r1.release();
        this.q = null;
    L12:
        Bitmap r2 = this.z.get().a();
        this.A = r2;
        if (r2 == null) goto L19;
        if (this.q != null) goto L17;
        this.q = new YMFRender(0);
    L17:
        IRender r3 = this.q;
        Bitmap r4 = this.A;
        e r6 = r5.b;
        r3.prepareInputBackgroundTexture(r4, r6.d, r6.e);
    L19:
        if (this.A != null) goto L21;
        return;
    L21:
        if (this.q == null) goto L28;
        e r7 = r5.b;
        GLES20.glViewport(r7.b, r7.c, r7.d, r7.e);
        this.q.render();
        return;
    L28:
        return;
    }

    private void s(GL10 r21, d r22) {
        if (this.w.get() == false) goto L43;
        YMFImageBuffer r2 = r22.a;
        if (r2 == null) goto L43;
        if (this.p == null) goto L43;
        if (r2.mStreamStart == false) goto L43;
        VideoSizeUtils.Size r3 = r22.e;
        int r4 = r3.width;
        if (r4 <= 0) goto L15;
        int r5 = r3.height;
        if (r5 <= 0) goto L15;
        r21.glViewport(r3.x, r3.y, r4, r5);
    L15:
        long r6 = System.currentTimeMillis();
        if (this.p.prepareInputImageData(r22.a) == false) goto L42;
        YMFImageBuffer r7 = r22.a;
        int r8 = r7.mWidth;
        int r9 = r7.mCropRight;
        int r10 = r7.mCropLeft;
        if (r8 == ((r9 - r10) + 1)) goto L20;
    L23:
        this.p.clip(r8, r7.mHeight, r10, r9, r7.mCropBottom, r7.mCropTop, r7.mClipWindow);
    L24:
        YMFImageBuffer r11 = r22.a;
        int r12 = r11.mCropRight;
        int r13 = r11.mCropLeft;
        int r14 = (r12 - r13) + 1;
        e r15 = r22.c;
        int r16 = r15.d;
        boolean r17 = false;
        if (r14 != r16) goto L34;
        int r18 = r11.mCropBottom;
        int r19 = r11.mCropTop;
        if (((r18 - r19) + 1) != r15.e) goto L34;
        if (r22.o == true) goto L34;
        if (this.u != ((r12 - r13) + 1)) goto L34;
        if (this.v != ((r18 - r19) + 1)) goto L34;
    L36:
        if (r22.h.compareTo(VideoConstant.MirrorMode.Enabled) != 0) goto L39;
        r17 = true;
    L39:
        if (this.p.checkUpdateMirrorMode(r17) == false) goto L41;
        this.p.flipHorizontal();
    L41:
        this.p.render();
        this.C++;
        YMFImageBuffer r20 = r22.a;
        this.u = (r20.mCropRight - r20.mCropLeft) + 1;
        this.v = (r20.mCropBottom - r20.mCropTop) + 1;
    L34:
        this.p.clip((r12 - r13) + 1, (r11.mCropBottom - r11.mCropTop) + 1, r16, r15.e, r22.f);
        r22.o = false;
        goto L36
    L20:
        if (r7.mHeight != ((r7.mCropBottom - r7.mCropTop) + 1)) goto L23;
        if (r7.mChangeRenderMode == false) goto L24;
    L42:
        A(r22, (int) (System.currentTimeMillis() - r6));
        return;
    L43:
        x(r22);
    }

    private void t(GL10 r13, d r14) {
        if (this.w.get() == true) goto L5;
    L47:
        x(r14);
        return;
    L5:
        if (r14.a == null) goto L47;
        if (this.p == null) goto L47;
        if (getDataArriveFlag().get() == false) goto L47;
        long r0 = System.currentTimeMillis();
        VideoSizeUtils.Size r2 = r14.e;
        int r3 = r2.width;
        if (r3 <= 0) goto L15;
        int r4 = r2.height;
        if (r4 <= 0) goto L15;
        r13.glViewport(r2.x, r2.y, r3, r4);
    L17:
        if (r14.f.compareTo(VideoConstant.ScaleMode.AspectFit) != 0) goto L19;
    L20:
        r13.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        r13.glClear(16384);
    L22:
        if (this.p.prepareInputImageData(r14.a) == false) goto L44;
        YMFImageBuffer r15 = r14.a;
        int r5 = r15.mWidth;
        int r8 = r15.mCropRight;
        int r7 = r15.mCropLeft;
        if (r5 != ((r8 - r7) + 1)) goto L35;
        int r6 = r15.mHeight;
        int r9 = r15.mCropBottom;
        int r10 = r15.mCropTop;
        if (r6 != ((r9 - r10) + 1)) goto L35;
        if (r15.mChangeRenderMode == true) goto L35;
        if (r14.o == true) goto L35;
        if (this.u != ((r8 - r7) + 1)) goto L35;
        if (this.v != ((r9 - r10) + 1)) goto L35;
    L37:
        if (r14.h.compareTo(VideoConstant.MirrorMode.Enabled) != 0) goto L39;
        boolean r16 = true;
    L41:
        if (this.p.checkUpdateMirrorMode(r16) == false) goto L43;
        this.p.flipHorizontal();
    L43:
        this.p.render();
        YMFImageBuffer r17 = r14.a;
        this.u = (r17.mCropRight - r17.mCropLeft) + 1;
        this.v = (r17.mCropBottom - r17.mCropTop) + 1;
        goto L44
    L39:
        r16 = false;
    L35:
        this.p.clip(r5, r15.mHeight, r7, r8, r15.mCropBottom, r15.mCropTop, r15.mClipWindow);
        r14.o = false;
    L44:
        A(r14, (int) (System.currentTimeMillis() - r0));
        getDataArriveFlag().set(false);
        this.B = true;
        int r18 = this.C;
        this.C = r18 + 1;
        if (r18 > 1) goto L49;
        H();
        return;
    L49:
        return;
    L19:
        if (r14.f.compareTo(VideoConstant.ScaleMode.Original) != 0) goto L22;
    L15:
        n.c(this, "[PlayView]", " glViewport error, width:" + r14.e.width + " height:" + r14.e.height);
        goto L17
    }

    private void u(GL10 r3, d r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.a != null) goto L7;
        return;
    L7:
        if (r4.g != VideoConstant.VideoViewMode.SingeMode) goto L9;
        t(r3, r4);
    L10:
        this.E = false;
        this.F = 0;
        this.G = 0;
        h.a(this + " onDrawFrame out ");
        return;
    L9:
        s(r3, r4);
        J(r4);
        goto L10
    }

    @TargetApi(16)
    private void w() {
        f.a().i(0, true);
        setEGLContextClientVersion(2);
        n(5, 6, 5, 0, 0, 0);
        setDebugFlags(1);
        setRenderer(this);
        setRenderMode(0);
        this.x.set(true);
        this.y.set(false);
        this.M = Choreographer.getInstance();
        n.e(this, "[Render  ]", "initEgl");
        f.a().d(0, true);
    }

    private void x(d r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = this.G;
        this.G = r0 + 1;
        if ((r0 % 100) != 0) goto L12;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4.i);
        r1.append(",");
        r1.append(this.w.get());
        r1.append(",");
        r1.append(getDataArriveFlag().get());
        r1.append(",");
        r1.append(this.r);
        r1.append(",");
        r1.append(r4.a.mStreamStart);
        r1.append(",,pts:");
        YMFImageBuffer r5 = r4.a;
        if (r5 != null) goto L9;
        long r2 = 0;
    L10:
        r1.append(r2);
        r1.append(",  now:");
        r1.append(k.b());
        n.p(this, "onDrawFrame ", r1.toString());
        return;
    L9:
        r2 = r5.mPts;
        goto L10
    }

    private void y(String r3) {
        n.c(this, "[PlayView]", "onDrawFrame Error ! " + r3);
    }

    private void z(long r15, long r17, long r19, int r21, int r22, int r23, boolean r24) {
        com.yy.videoplayer.e.d().f(r15, r17, r19, r21, r22, k.b(), r23, getVisibility(), r24);
    }

    public void C() {
        f.a().i(0, false);
        f.a().d(0, false);
        n.e(this, "[PlayView]", "release finish.");
        this.f1016J.clear();
        this.K.clear();
        if (this.A == null) goto L6;
        this.A = null;
        return;
    }

    public void E() {
        WeakReference<b.d> r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.z.get().d().lock();
        return;
    }

    public void F() {
        WeakReference<b.d> r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.z.get().d().unlock();
        return;
    }

    public void G() {
        if (this.N == false) goto L5;
        this.M.removeFrameCallback(this);
    L5:
        this.N = false;
        m();
    }

    public void H() {
        WeakReference<b.d> r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.z.get().e();
        return;
    }

    public void I() {
        if (this.N == true) goto L6;
        this.M.removeFrameCallback(this);
        this.M.postFrameCallback(this);
        this.N = true;
        return;
    }

    @Override // com.yy.videoplayer.view.GLTextureView.n
    public void a() {
        D();
        this.x.set(false);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r8) {
        E();
        if (this.N == true) goto L6;
        F();
        return;
    L6:
        this.M.removeFrameCallback(this);
        this.M.postFrameCallback(this);
        this.N = true;
        if ((r8 - this.O) > 24000000) goto L9;
    L14:
        F();
        return;
    L9:
        if (this.r == false) goto L14;
        this.Q++;
        long r0 = System.currentTimeMillis();
        if ((r0 - this.P) <= 6000) goto L13;
        this.P = r0;
        n.e(this, "[Render  ]", "  in 6 seconds " + this.Q);
        this.Q = 0;
    L13:
        m();
        this.O = r8;
        goto L14
    }

    public AtomicBoolean getDataArriveFlag() {
        WeakReference<b.d> r0 = this.z;
        if (r0 == null) goto L9;
        if (r0.get() == null) goto L9;
        return this.z.get().b();
    L9:
        return new AtomicBoolean(false);
    }

    @Override // com.yy.videoplayer.view.GLTextureView.n
    public void onDrawFrame(GL10 r4) {
        h.a("onDrawFrame enter ");
        WeakReference<b.d> r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L44;
        ConcurrentHashMap<Integer, d> r1 = this.z.get().c();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.size() <= 0) goto L46;
        E();     // Catch: Throwable -> L31
        if (this.r == true) goto L13;
    L29:
        F();     // Catch: Throwable -> L31
        return;
    L13:
        if (this.w.get() == false) goto L15;
    L17:
        r4.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L31
        r4.glClear(16384);     // Catch: Throwable -> L31
        r(r1.get(0));     // Catch: Throwable -> L31
        if (this.w.get() == false) goto L29;
        if (this.r == false) goto L29;
        Iterator<Map.Entry<Integer, d>> r2 = r1.entrySet().iterator();     // Catch: Throwable -> L31
    L23:
        if (r2.hasNext() == false) goto L29;
        d r3 = r2.next().getValue();     // Catch: Throwable -> L31
        if (r3 == null) goto L23;
        if (r3.n == false) goto L23;
        u(r4, r3);     // Catch: Throwable -> L31
        goto L23
    L15:
        if (this.p != null) goto L17;
        this.p = new YMFRender(2);     // Catch: Throwable -> L31
        this.w.set(true);     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        F();
        y(th.getMessage() + " " + th.toString());
        return;
    L46:
        return;
    }

    @Override // com.yy.videoplayer.view.GLTextureView.n
    public void onSurfaceChanged(GL10 r3, int r4, int r5) {
        B(0);
        E();
        this.x.set(true);
        this.r = true;
        if (this.N == false) goto L5;
        this.M.removeFrameCallback(this);
        this.M.postFrameCallback(this);
    L5:
        F();
        if (this.s == r4) goto L8;
    L9:
        this.s = r4;
        this.t = r5;
    L10:
        WeakReference<b.d> r6 = this.z;
        if (r6 != null) goto L13;
    L15:
        v();
        m();
        n.e(this, "[PlayView]", "onSurfaceChanged width:" + r4 + " height:" + r5 + " now:" + k.b());
        return;
    L13:
        if (r6.get() == null) goto L15;
        this.z.get().f(this.s, this.t);
        goto L15
    L8:
        if (this.t == r5) goto L10;
        goto L9
    }

    @Override // com.yy.videoplayer.view.GLTextureView.n
    public void onSurfaceCreated(GL10 r4, EGLConfig r5) {
        n.e(this, "[PlayView]", "onSurfaceCreated .");
        f.a().g(0, true);
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f("YMFTxView_GLThread", "\u200bcom.yy.videoplayer.view.YMFPlayerTextureView"));
        this.x.set(true);
        B(0);
    }

    @Override // com.yy.videoplayer.view.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r4) {
        n.e(this, "[PlayView]", "surfaceDestroyed start.");
        f.a().g(0, false);
        com.yy.videoplayer.stat.e.c().g();
        B(1);
        E();
        this.r = false;
        F();
        super.q(r4);
        n.e(this, "[PlayView]", "surfaceDestroyed end. not detach");
        return true;
    }

    public void setIgnoreStatistic(long r2) {
        this.f1016J.put(Long.valueOf(r2), Boolean.TRUE);
    }

    public void v() {
        if (this.B == false) goto L5;
        this.C = 0;
        H();
    L5:
        m();
    }
}
