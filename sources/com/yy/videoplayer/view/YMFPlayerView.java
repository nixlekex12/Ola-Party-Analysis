package com.yy.videoplayer.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.SurfaceHolder;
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
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes10.dex */
public class YMFPlayerView extends GLSurfaceView implements GLSurfaceView.Renderer, SurfaceHolder.Callback, Choreographer.FrameCallback {
    private Choreographer A;
    private boolean B;
    private long C;
    private long D;
    private long E;
    private String a;
    private int b;
    private IRender c;
    private IRender d;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private AtomicBoolean k;
    private AtomicBoolean l;
    private AtomicBoolean m;
    private WeakReference<com.yy.videoplayer.view.b.d> n;
    private Bitmap o;
    private boolean p;
    private int q;
    private HashMap<Long, Boolean> r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private long w;
    private HashMap<Long, Boolean> x;
    private HashMap<Long, Long> y;
    private int z;

    class a implements Runnable {
        final /* synthetic */ YMFPlayerView a;

        a(YMFPlayerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            YMFPlayerView.a(this.a);
        }
    }

    private static class b implements GLSurfaceView.EGLConfigChooser {
        private int a;
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int[] g;
        private int[] h;

        private b(int r2, int r3, int r4, int r5, int r6, int r7) {
            this.g = new int[1];
            this.h = new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        /* synthetic */ b(int r1, int r2, int r3, int r4, int r5, int r6, a r7) {
            this(r1, r2, r3, r4, r5, r6);
        }

        private EGLConfig a(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
            int r0 = r15.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L18;
            EGLConfig r8 = r15[r1];
            int r9 = b(r13, r14, r8, 12325, 0);
            int r2 = b(r13, r14, r8, 12326, 0);
            if (r9 < this.e) goto L17;
            if (r2 < this.f) goto L17;
            int r10 = b(r13, r14, r8, 12324, 0);
            int r11 = b(r13, r14, r8, 12323, 0);
            int r12 = b(r13, r14, r8, 12322, 0);
            int r3 = b(r13, r14, r8, 12321, 0);
            if (r10 != this.a) goto L17;
            if (r11 != this.b) goto L17;
            if (r12 != this.c) goto L17;
            if (r3 != this.d) goto L17;
            return r8;
        L17:
            r1 = r1 + 1;
            goto L3
        L18:
            return null;
        }

        private int b(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
            if (r2.eglGetConfigAttrib(r3, r4, r5, this.g) == true) goto L5;
            return r6;
        L5:
            return this.g[0];
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 r9, EGLDisplay r10) {
            int[] r0 = new int[1];
            r9.eglChooseConfig(r10, this.h, null, 0, r0);
            int r5 = r0[0];
            if (r5 <= 0) goto L6;
            EGLConfig[] r7 = new EGLConfig[r5];
            r9.eglChooseConfig(r10, this.h, r7, r5, r0);
            return a(r9, r10, r7);
        L6:
            return null;
        }
    }

    public YMFPlayerView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.a = Integer.toHexString(System.identityHashCode(this));
        this.b = 66;
        this.c = null;
        this.d = null;
        this.f = false;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = null;
        this.o = null;
        this.p = false;
        this.q = 0;
        this.r = new HashMap();
        this.s = true;
        this.t = 0;
        this.u = 0;
        this.v = 1;
        this.w = 0;
        this.x = new HashMap();
        this.y = new HashMap();
        this.z = 0;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        g();
    }

    public YMFPlayerView(Context r3, AttributeSet r4, com.yy.videoplayer.view.b.d r5) {
        super(r3);
        this.a = Integer.toHexString(System.identityHashCode(this));
        this.b = 66;
        this.c = null;
        this.d = null;
        this.f = false;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = null;
        this.o = null;
        this.p = false;
        this.q = 0;
        this.r = new HashMap();
        this.s = true;
        this.t = 0;
        this.u = 0;
        this.v = 1;
        this.w = 0;
        this.x = new HashMap();
        this.y = new HashMap();
        this.z = 0;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        g();
        this.n = new WeakReference(r5);
    }

    static /* synthetic */ void a(YMFPlayerView r0) {
        r0.o();
    }

    private void b(d r5) {
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L25;
        if (r5 != null) goto L8;
        return;
    L8:
        if (this.n.get().a() == this.o) goto L19;
        IRender r1 = this.d;
        if (r1 == null) goto L12;
        r1.release();
        this.d = null;
    L12:
        Bitmap r2 = this.n.get().a();
        this.o = r2;
        if (r2 == null) goto L19;
        if (this.d != null) goto L17;
        this.d = new YMFRender(0);
    L17:
        IRender r3 = this.d;
        Bitmap r4 = this.o;
        e r6 = r5.b;
        r3.prepareInputBackgroundTexture(r4, r6.d, r6.e);
    L19:
        if (this.o != null) goto L21;
        return;
    L21:
        if (this.d == null) goto L28;
        e r7 = r5.b;
        GLES20.glViewport(r7.b, r7.c, r7.d, r7.e);
        this.d.render();
        return;
    L28:
        return;
    }

    private void c(GL10 r21, d r22) {
        if (this.k.get() == true) goto L5;
    L41:
        h(r22);
        return;
    L5:
        if (r22.a == null) goto L41;
        if (this.c == null) goto L41;
        VideoSizeUtils.Size r2 = r22.e;
        int r3 = r2.width;
        if (r3 <= 0) goto L13;
        int r4 = r2.height;
        if (r4 <= 0) goto L13;
        r21.glViewport(r2.x, r2.y, r3, r4);
    L13:
        long r5 = System.currentTimeMillis();
        if (this.c.prepareInputImageData(r22.a) == false) goto L40;
        YMFImageBuffer r6 = r22.a;
        int r7 = r6.mWidth;
        int r9 = r6.mCropRight;
        int r8 = r6.mCropLeft;
        if (r7 == ((r9 - r8) + 1)) goto L18;
    L21:
        this.c.clip(r7, r6.mHeight, r8, r9, r6.mCropBottom, r6.mCropTop, r6.mClipWindow);
    L22:
        YMFImageBuffer r10 = r22.a;
        int r11 = r10.mCropRight;
        int r12 = r10.mCropLeft;
        int r13 = (r11 - r12) + 1;
        e r14 = r22.c;
        int r15 = r14.d;
        boolean r16 = false;
        if (r13 != r15) goto L32;
        int r17 = r10.mCropBottom;
        int r18 = r10.mCropTop;
        if (((r17 - r18) + 1) != r14.e) goto L32;
        if (r22.o == true) goto L32;
        if (this.i != ((r11 - r12) + 1)) goto L32;
        if (this.j != ((r17 - r18) + 1)) goto L32;
    L34:
        if (r22.h.compareTo(VideoConstant.MirrorMode.Enabled) != 0) goto L37;
        r16 = true;
    L37:
        if (this.c.checkUpdateMirrorMode(r16) == false) goto L39;
        this.c.flipHorizontal();
    L39:
        this.c.render();
        this.q++;
        YMFImageBuffer r19 = r22.a;
        this.i = (r19.mCropRight - r19.mCropLeft) + 1;
        this.j = (r19.mCropBottom - r19.mCropTop) + 1;
    L32:
        this.c.clip((r11 - r12) + 1, (r10.mCropBottom - r10.mCropTop) + 1, r15, r14.e, r22.f);
        r22.o = false;
        n.a(this, "[PlayView]", "VideoRender.clipDecodeImage:" + r22.a.toCropInfoStr());
        n.a(this, "[PlayView]", "VideoRender.DrawPosition:" + r22.c.toString());
        n.a(this, "[PlayView]", "VideoRender.ScaleMode:" + r22.f);
        goto L34
    L18:
        if (r6.mHeight != ((r6.mCropBottom - r6.mCropTop) + 1)) goto L21;
        if (r6.mChangeRenderMode == false) goto L22;
    L40:
        k(r22, (int) (System.currentTimeMillis() - r5));
    }

    private void d(GL10 r14, d r15) {
        if (this.k.get() == true) goto L5;
    L47:
        h(r15);
        return;
    L5:
        if (r15.a == null) goto L47;
        if (this.c == null) goto L47;
        if (getDataArriveFlag().get() == false) goto L47;
        long r0 = System.currentTimeMillis();
        VideoSizeUtils.Size r2 = r15.e;
        int r3 = r2.width;
        if (r3 <= 0) goto L15;
        int r5 = r2.height;
        if (r5 <= 0) goto L15;
        r14.glViewport(r2.x, r2.y, r3, r5);
    L17:
        if (r15.f.compareTo(VideoConstant.ScaleMode.AspectFit) != 0) goto L19;
    L20:
        r14.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        r14.glClear(16384);
    L22:
        if (this.c.prepareInputImageData(r15.a) == false) goto L44;
        YMFImageBuffer r16 = r15.a;
        int r6 = r16.mWidth;
        int r9 = r16.mCropRight;
        int r8 = r16.mCropLeft;
        if (r6 != ((r9 - r8) + 1)) goto L35;
        int r7 = r16.mHeight;
        int r10 = r16.mCropBottom;
        int r11 = r16.mCropTop;
        if (r7 != ((r10 - r11) + 1)) goto L35;
        if (r16.mChangeRenderMode == true) goto L35;
        if (r15.o == true) goto L35;
        if (this.i != ((r9 - r8) + 1)) goto L35;
        if (this.j != ((r10 - r11) + 1)) goto L35;
    L37:
        if (r15.h.compareTo(VideoConstant.MirrorMode.Enabled) != 0) goto L39;
        boolean r17 = true;
    L41:
        if (this.c.checkUpdateMirrorMode(r17) == false) goto L43;
        this.c.flipHorizontal();
    L43:
        this.c.render();
        YMFImageBuffer r18 = r15.a;
        this.i = (r18.mCropRight - r18.mCropLeft) + 1;
        this.j = (r18.mCropBottom - r18.mCropTop) + 1;
        goto L44
    L39:
        r17 = false;
    L35:
        this.c.clip(r6, r16.mHeight, r8, r9, r16.mCropBottom, r16.mCropTop, r16.mClipWindow);
        r15.o = false;
        n.a(this, "[PlayView]", "VideoRender.clip:" + r15.a.toCropInfoStr());
        n.a(this, "[PlayView]", "VideoRender.DrawPosition:" + r15.c.toString());
        n.a(this, "[PlayView]", "VideoRender.ClipWindow:" + r15.a.mClipWindow);
    L44:
        k(r15, (int) (System.currentTimeMillis() - r0));
        getDataArriveFlag().set(false);
        this.p = true;
        int r19 = this.q;
        this.q = r19 + 1;
        if (r19 > 1) goto L49;
        s();
        return;
    L49:
        return;
    L19:
        if (r15.f.compareTo(VideoConstant.ScaleMode.Original) != 0) goto L22;
    L15:
        n.c(this, "[PlayView]", " glViewport error, width:" + r15.e.width + " height:" + r15.e.height);
        goto L17
    }

    private void e(GL10 r3, d r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.a != null) goto L7;
        return;
    L7:
        if (r4.g != VideoConstant.VideoViewMode.SingeMode) goto L9;
        d(r3, r4);
    L10:
        this.s = false;
        this.t = 0;
        this.u = 0;
        h.a(this + " onDrawFrame out ");
        return;
    L9:
        c(r3, r4);
        u(r4);
        goto L10
    }

    @TargetApi(16)
    private void g() {
        f.a().i(0, true);
        setEGLContextClientVersion(2);
        setEGLConfigChooser(new b(5, 6, 5, 0, 0, 0, null));
        setDebugFlags(1);
        setRenderer(this);
        setRenderMode(0);
        getHolder().addCallback(this);
        this.l.set(true);
        this.m.set(false);
        this.A = Choreographer.getInstance();
        f.a().d(0, true);
    }

    private void h(d r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = this.u;
        this.u = r0 + 1;
        if ((r0 % 100) != 0) goto L12;
        StringBuilder r1 = new StringBuilder();
        r1.append(r4.i);
        r1.append(",");
        r1.append(this.k.get());
        r1.append(",");
        r1.append(getDataArriveFlag().get());
        r1.append(",");
        r1.append(this.f);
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

    private void i(String r3) {
        n.c(this, "[PlayView]", "onDrawFrame Error ! " + r3);
    }

    private void j(long r15, long r17, long r19, int r21, int r22, int r23, boolean r24) {
        com.yy.videoplayer.e.d().f(r15, r17, r19, r21, r22, k.b(), r23, getVisibility(), r24);
    }

    private void k(d r16, int r17) {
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
        this.x.put(Long.valueOf(r0.mStreamId), Boolean.TRUE);
    L14:
        if (this.x.containsKey(Long.valueOf(r16.a.mStreamId)) == false) goto L17;
        boolean r1 = this.x.get(Long.valueOf(r16.a.mStreamId)).booleanValue();
        this.y.put(Long.valueOf(r16.a.mStreamId), Long.valueOf(r16.a.mPts));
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
        j(r3, r4, r6, r8, r9, r17, r10);
        YMFImageBuffer r5 = r16.a;
        r5.mLastNotifyRenderInfoPts = r5.mPts;
        r5.mMultiIgnoreState = false;
        if (r14 == false) goto L35;
        n.e(this, "[Decoder ]", "IgnoreStat mStreamId:" + r16.a.mStreamId + " pts:" + r16.a.mPts);
        this.x.put(Long.valueOf(r16.a.mStreamId), Boolean.FALSE);
        return;
    L35:
        return;
    L26:
        r10 = r14;
        goto L27
    L17:
        if (this.y.containsKey(Long.valueOf(r16.a.mStreamId)) == false) goto L22;
        long r7 = this.y.get(Long.valueOf(r16.a.mStreamId)).longValue();
        YMFImageBuffer r11 = r16.a;
        if (r7 != r11.mPts) goto L21;
        r14 = true;
        goto L23
    L21:
        this.y.remove(Long.valueOf(r11.mStreamId));
    L22:
        r14 = false;
        goto L23
    }

    private void l(int r7) {
        if (this.v != r7) goto L5;
        return;
    L5:
        this.v = r7;
        p();
        WeakReference<com.yy.videoplayer.view.b.d> r8 = this.n;
        if (r8 != null) goto L8;
    L22:
        q();
        return;
    L8:
        if (r8.get() == null) goto L22;
        Iterator<d> r9 = this.n.get().c().values().iterator();
    L11:
        if (r9.hasNext() == false) goto L22;
        d r0 = r9.next();
        if (r0 == null) goto L11;
        long r1 = r0.i;
        if (r1 == 0) goto L11;
        if (this.v != 0) goto L19;
        this.x.put(Long.valueOf(r1), Boolean.TRUE);
    L19:
        YYVideoLibMgr.instance().onViewStateNotify(r0.i, this.v);
        HardDecodeWayBuffer r2 = YMFStreamManager.g().f(r0.i);
        if (r2 == null) goto L11;
        r2.setVideoPlayRender(true);
        goto L11
    }

    private void o() {
        IRender r0 = this.c;
        if (r0 == null) goto L5;
        r0.release();
        this.c = null;
    L5:
        IRender r1 = this.d;
        if (r1 == null) goto L8;
        r1.release();
        this.d = null;
    L8:
        this.o = null;
        this.k.set(false);
        n.e(this, "[PlayView]", "releaseRender .");
    }

    private void u(d r6) {
        if (r6 == null) goto L14;
        YMFImageBuffer r0 = r6.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.g == VideoConstant.VideoViewMode.MultiMode) goto L8;
        return;
    L8:
        if (this.w != 0) goto L10;
        this.w = r0.mDeltaPts;
    L10:
        long r1 = r0.mDeltaPts;
        if (r1 >= this.w) goto L17;
        this.w = r1;
        return;
    L17:
        return;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r8) {
        p();
        if (this.B == true) goto L6;
        q();
        return;
    L6:
        this.A.removeFrameCallback(this);
        this.A.postFrameCallback(this);
        this.B = true;
        if ((r8 - this.C) > 24000000) goto L9;
    L14:
        q();
        return;
    L9:
        if (this.f == false) goto L14;
        this.E++;
        long r0 = System.currentTimeMillis();
        if ((r0 - this.D) <= 6000) goto L13;
        this.D = r0;
        n.e(this, "[Render  ]", "  in 6 seconds " + this.E);
        this.E = 0;
    L13:
        requestRender();
        this.C = r8;
        goto L14
    }

    public void f() {
        if (this.p == false) goto L5;
        this.q = 0;
        s();
    L5:
        requestRender();
    }

    public AtomicBoolean getDataArriveFlag() {
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 == null) goto L9;
        if (r0.get() == null) goto L9;
        return this.n.get().b();
    L9:
        return new AtomicBoolean(false);
    }

    public void m(Runnable r2) {
        if (this.l.get() == false) goto L6;
        queueEvent(r2);
        return;
    }

    public void n() {
        f.a().i(0, false);
        f.a().d(0, false);
        n.e(this, "[PlayView]", "release finish.");
        this.x.clear();
        this.y.clear();
        if (this.o == null) goto L6;
        this.o = null;
        return;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 r4) {
        h.a("onDrawFrame enter ");
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L52;
        ConcurrentHashMap<Integer, d> r1 = this.n.get().c();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.size() <= 0) goto L54;
        p();     // Catch: Throwable -> L35
        if (this.k.get() == false) goto L13;
    L17:
        r4.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L35
        r4.glClear(16384);     // Catch: Throwable -> L35
        b(r1.get(0));     // Catch: Throwable -> L35
        if (this.k.get() == true) goto L20;
    L33:
        q();     // Catch: Throwable -> L35
        return;
    L20:
        if (this.f == false) goto L33;
        Iterator<Map.Entry<Integer, d>> r2 = r1.entrySet().iterator();     // Catch: Throwable -> L35
    L23:
        if (r2.hasNext() == false) goto L33;
        d r3 = r2.next().getValue();     // Catch: Throwable -> L35
        if (r3 == null) goto L23;
        if (r3.n == false) goto L23;
        YMFImageBuffer r5 = r3.a;     // Catch: Throwable -> L35
        if (r5 == null) goto L23;
        if (r5.mData == null) goto L23;
        e(r4, r3);     // Catch: Throwable -> L35
        goto L23
    L13:
        if (this.f == false) goto L17;
        if (this.c != null) goto L17;
        this.c = new YMFRender(2);     // Catch: Throwable -> L35
        this.k.set(true);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        q();
        i(th.getMessage() + " " + th.toString());
        return;
    L54:
        return;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 r3, int r4, int r5) {
        l(0);
        p();
        this.f = true;
        if (this.B == false) goto L5;
        this.A.removeFrameCallback(this);
        this.A.postFrameCallback(this);
    L5:
        q();
        if (this.g == r4) goto L8;
    L9:
        this.g = r4;
        this.h = r5;
    L10:
        WeakReference<com.yy.videoplayer.view.b.d> r6 = this.n;
        if (r6 != null) goto L13;
    L15:
        f();
        requestRender();
        n.e(this, "[PlayView]", "onSurfaceChanged width:" + r4 + " height:" + r5 + " now:" + k.b());
        return;
    L13:
        if (r6.get() == null) goto L15;
        this.n.get().f(this.g, this.h);
        goto L15
    L8:
        if (this.h == r5) goto L10;
        goto L9
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 r3, EGLConfig r4) {
        n.e(this, "[PlayView]", "onSurfaceCreated .");
        f.a().g(0, true);
        Thread.currentThread().setName(com.yy.base.taskexecutor.hook.f.f("YMFPlView_GLThread", "\u200bcom.yy.videoplayer.view.YMFPlayerView"));
        l(0);
    }

    public void p() {
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.n.get().d().lock();
        return;
    }

    public void q() {
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.n.get().d().unlock();
        return;
    }

    public void r() {
        if (this.B == false) goto L5;
        this.A.removeFrameCallback(this);
    L5:
        this.B = false;
        requestRender();
    }

    public void s() {
        WeakReference<com.yy.videoplayer.view.b.d> r0 = this.n;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L9;
        this.n.get().e();
        return;
    }

    public void setIgnoreStatistic(long r2) {
        this.x.put(Long.valueOf(r2), Boolean.TRUE);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r4) {
        n.e(this, "[PlayView]", "surfaceDestroyed start.");
        f.a().g(0, false);
        com.yy.videoplayer.stat.e.c().g();
        l(1);
        p();
        this.f = false;
        this.A.removeFrameCallback(this);
        q();
        m(new a(this));
        super.surfaceDestroyed(r4);
        n.e(this, "[PlayView]", "surfaceDestroyed end. not detach");
    }

    public void t() {
        if (this.B == true) goto L6;
        this.A.removeFrameCallback(this);
        this.A.postFrameCallback(this);
        this.B = true;
        return;
    }
}
