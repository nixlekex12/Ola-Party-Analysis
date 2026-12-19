package com.yy.videoplayer.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import com.yy.videoplayer.YMFStreamManager;
import com.yy.videoplayer.decoder.StateMonitor;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.decoder.VideoSizeUtils;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.stat.f;
import com.yy.videoplayer.utils.ImageUtil;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes10.dex */
public class b implements com.yy.videoplayer.c {
    private Context a;
    private Handler b;
    private ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> c;
    private View d;
    private VideoConstant.ScaleMode e;
    private VideoConstant.MirrorMode f;
    private com.yy.videoplayer.view.d g;
    private Bitmap h;
    private e i;
    private e j;
    private AtomicBoolean k;
    private ReentrantLock l;
    private com.yy.videoplayer.view.a m;
    private d n;
    private InterfaceC2713b o;
    private int p;
    private AtomicBoolean q;
    private HashMap<Long, Integer> r;
    private HashMap<Long, Long> s;
    private AtomicInteger t;
    private int u;
    private int v;
    private boolean w;
    private long x;

    class a implements Runnable {
        final /* synthetic */ CountDownLatch a;
        final /* synthetic */ b b;

        a(b r1, CountDownLatch r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.l();
            this.a.countDown();
        }
    }

    /* JADX INFO: renamed from: com.yy.videoplayer.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC2713b {
        void a(Object r1, View r2);
    }

    public class c implements InterfaceC2713b {
        final /* synthetic */ b a;

        class a implements Runnable {
            final /* synthetic */ FrameLayout a;
            final /* synthetic */ View b;
            final /* synthetic */ CountDownLatch c;
            final /* synthetic */ c d;

            a(c r1, FrameLayout r2, View r3, CountDownLatch r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.removeAllViews();
                this.a.addView(this.b);
                this.c.countDown();
            }
        }

        public c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.videoplayer.view.b.InterfaceC2713b
        public void a(Object r2, View r3) {
            if (b.h(this.a) == null) goto L8;
            if (r3 == null) goto L9;
            if (r2 == null) goto L10;
            b((FrameLayout) r2, r3);
            return;
        L10:
            return;
        L9:
            return;
        }

        void b(FrameLayout r6, View r7) {
            if (Thread.currentThread().getId() != b.h(this.a).getLooper().getThread().getId()) goto L5;
            r6.removeAllViews();
            r6.addView(r7);
            return;
        L5:
            CountDownLatch r0 = new CountDownLatch(1);
            if (b.h(this.a).post(new a(this, r6, r7, r0)) == false) goto L15;
            r0.await();     // Catch: InterruptedException -> L9
            return;
        L9:
            e = move-exception;
            n.c(this, "[Render  ]", "postToUiThread barrier.await" + e.toString());
            return;
        }
    }

    public class d {
        private b a;
        final /* synthetic */ b b;

        d(b r1, b r2) {
            this.b = r1;
            this.a = r2;
        }

        public Bitmap a() {
            return b.g(this.b);
        }

        public AtomicBoolean b() {
            return b.e(this.a);
        }

        public ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> c() {
            return b.f(this.a);
        }

        public ReentrantLock d() {
            return b.d(this.a);
        }

        public void e() {
            b.e(this.a).set(true);
        }

        public void f(int r2, int r3) {
            this.a.R(r2, r3);
        }
    }

    public b(Context r5) {
        this.b = new Handler(Looper.getMainLooper());
        this.c = new ConcurrentHashMap();
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = new e();
        this.j = new e();
        this.k = new AtomicBoolean(false);
        this.l = new ReentrantLock(true);
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = 0;
        this.q = new AtomicBoolean(false);
        this.r = new HashMap();
        this.s = new HashMap();
        this.t = new AtomicInteger(0);
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.a = r5;
        com.yy.videoplayer.view.d r6 = new com.yy.videoplayer.view.d();
        this.g = r6;
        r6.a = new YMFImageBuffer(32, 32, 2, false);
        com.yy.videoplayer.view.d r7 = this.g;
        r7.g = VideoConstant.VideoViewMode.SingeMode;
        this.c.put(0, this.g);
        this.n = new d(this, this);
        J(new c(this));
    }

    private boolean A() {
        this.l.lock();
        if (this.w == false) goto L7;
        this.d = new YMFPlayerTextureView(this.a, null, this.n);
        StringBuilder r0 = new StringBuilder();
        String r1 = "createView YMFPlayerTextureView:";
    L5:
        r0.append(r1);
        r0.append(this.d);
        n.e(this, "[Render  ]", r0.toString());
        this.l.unlock();
        return true;
    L7:
        if (this.q.get() == false) goto L9;
        this.d = new YMFSurfaceView(this.a);
        r0 = new StringBuilder();
        r1 = "createView YMFSurfaceView:";
        goto L5
    L9:
        this.d = new YMFPlayerView(this.a, null, this.n);
        r0 = new StringBuilder();
        r1 = "createView YMFPlayerView:";
        goto L5
    }

    private void C() {
        if (this.q.get() == false) goto L6;
        n.e(this, "[Render  ]", "recoverDirectRenderModeView start");
        ViewParent r1 = this.d.getParent();
        this.q.set(false);
        m();
        this.o.a(r1, this.d);
        n.e(this, "[Render  ]", "recoverDirectRenderModeView done");
        return;
    }

    private void D() {
        YMFStreamManager.g().j(this);
    }

    private void N() {
        YMFStreamManager.g().l(this);
    }

    private void O(int r3, int r4) {
        e r5 = this.i;
        e r0 = this.j;
        r5.b = r0.b;
        int r6 = r4 - r0.c;
        int r1 = r0.e;
        r5.c = r6 - r1;
        r5.e = r1;
        r5.d = r0.d;
    }

    private void P(com.yy.videoplayer.view.d r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        e r0 = r6.d;
        int r1 = r0.d;
        if (r1 == (-2)) goto L7;
    L9:
        e r2 = r6.c;
        r2.b = r0.b;
        int r3 = r6.m - r0.c;
        int r4 = r0.e;
        r2.c = r3 - r4;
        r2.d = r1;
        r2.e = r4;
    L10:
        e r5 = this.i;
        if (r5 == null) goto L14;
        com.yy.videoplayer.view.a.a(r5, r6.b);
        return;
    L14:
        return;
    L7:
        if (r0.e != (-2)) goto L9;
        e r7 = r6.c;
        r7.b = 0;
        r7.c = 0;
        r7.d = r6.l;
        r7.e = r6.m;
        goto L10
    }

    private void Q(long r5, YMFImageBuffer r7) {
        HashMap<Long, Long> r0 = this.s;
        if (r0 == null) goto L13;
        if (r7 != null) goto L6;
        return;
    L6:
        if (r0.containsKey(Long.valueOf(r5)) == true) goto L10;
        this.s.put(Long.valueOf(r5), Long.valueOf(r7.mPts));
        return;
    L10:
        if (this.s.containsKey(Long.valueOf(r5)) == false) goto L15;
        r7.mDeltaPts = r7.mPts - this.s.get(Long.valueOf(r5)).longValue();
        this.s.put(Long.valueOf(r5), Long.valueOf(r7.mPts));
        return;
    L15:
        return;
    }

    private void S(com.yy.videoplayer.view.d r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.g != VideoConstant.VideoViewMode.MultiMode) goto L6;
        e r0 = r6.c;
        VideoSizeUtils.Size r1 = VideoSizeUtils.calcVideoSize(r0.b, r0.c, r0.d, r0.e);
    L7:
        r6.e = r1;
        View r7 = this.d;
        if (r7 != null) goto L10;
    L12:
        View r8 = this.d;
        if (r8 != null) goto L15;
        return;
    L15:
        if ((r8 instanceof YMFPlayerTextureView) == false) goto L20;
        ((YMFPlayerTextureView) r8).v();
        return;
    L20:
        return;
    L10:
        if ((r7 instanceof YMFPlayerView) == false) goto L12;
        ((YMFPlayerView) r7).f();
        goto L12
    L6:
        r1 = VideoSizeUtils.CalcFitSize(r6.j, r6.k, r6.l, r6.m, r6.f);
        goto L7
    }

    private void T() {
        ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> r0 = this.c;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() != 1) goto L20;
        if (this.c.get(0).g != VideoConstant.VideoViewMode.SingeMode) goto L20;
        View r1 = this.d;
        if (r1 != null) goto L12;
    L14:
        View r2 = this.d;
        if (r2 == null) goto L20;
        if ((r2 instanceof YMFPlayerTextureView) == false) goto L20;
        ((YMFPlayerTextureView) r2).v();
        goto L20
    L12:
        if ((r1 instanceof YMFPlayerView) == false) goto L14;
        ((YMFPlayerView) r1).f();
    L20:
        if (this.c.size() <= 1) goto L25;
        Iterator<Map.Entry<Integer, com.yy.videoplayer.view.d>> r3 = this.c.entrySet().iterator();
    L23:
        if (r3.hasNext() == false) goto L27;
        com.yy.videoplayer.view.d r4 = r3.next().getValue();
        r4.g = VideoConstant.VideoViewMode.MultiMode;
        goto L23
    L27:
        return;
    }

    static /* synthetic */ ReentrantLock d(b r0) {
        return r0.l;
    }

    static /* synthetic */ AtomicBoolean e(b r0) {
        return r0.k;
    }

    static /* synthetic */ ConcurrentHashMap f(b r0) {
        return r0.c;
    }

    static /* synthetic */ Bitmap g(b r0) {
        return r0.h;
    }

    static /* synthetic */ Handler h(b r0) {
        return r0.b;
    }

    private void i(com.yy.videoplayer.view.d r5, int r6, int r7) {
        if (r5 == null) goto L15;
        VideoSizeUtils.Size r0 = r5.e;
        float r1 = (r0.width * 1.0f) / r0.height;
        float r2 = (r6 * 1.0f) / r7;
        if (r5.j == r6) goto L6;
    L9:
        r5.j = r6;
        r5.k = r7;
        if (r5.g != VideoConstant.VideoViewMode.MultiMode) goto L12;
        e r3 = r5.c;
        VideoSizeUtils.Size r4 = VideoSizeUtils.calcVideoSize(r3.b, r3.c, r3.d, r3.e);
    L13:
        r5.e = r4;
        n.a(this, "[PlayView]", "checkSizeUpdate video width:" + r6 + " height:" + r7 + "RenderImageSize:{" + r5.e.toString() + "} YMFRenderImage:{" + r5.toString() + "} YMFRenderDecodeImage:{" + r5.a.toCropInfoStr() + "}");
        return;
    L12:
        r4 = VideoSizeUtils.CalcFitSize(r6, r7, r5.l, r5.m, r5.f);
        goto L13
    L6:
        if (r5.k != r7) goto L9;
        if (Math.abs(r1 - r2) > 0.001f) goto L9;
        return;
    }

    private void j(long r4, YMFImageBuffer r6) {
        if (r6.mHardware == true) goto L5;
        return;
    L5:
        if (r6.mDirectHardRender == true) goto L7;
        return;
    L7:
        if (this.q.get() == false) goto L9;
        return;
    L9:
        if (this.o != null) goto L11;
        return;
    L11:
        n.e(this, "[Render  ]", "set hardDirectRenderMode:");
        if ((this.d instanceof YMFPlayerView) == false) goto L14;
        n.e(this, "[Render  ]", "rePrepare view, src:" + this.d);
        M(r4, true);
        ViewParent r7 = this.d.getParent();
        this.q.set(true);
        m();
        this.o.a(r7, this.d);
        v(r4);
        F(this.e);
    L14:
        this.q.set(true);
    }

    private void k(com.yy.videoplayer.view.d r6, YMFImageBuffer r7) {
        YMFImageBuffer r0 = r6.a;
        if (r0 != null) goto L5;
    L12:
        r6.a = new YMFImageBuffer(r7.mWidth, r7.mHeight, r7.mFormat, true);
    L14:
        if (r7.mData.hasArray() == true) goto L16;
    L18:
        ImageUtil.I420CopyTo(r7.mData, r6.a.mData.array(), r6.a.mData.arrayOffset(), r7.mBufSize);
    L19:
        YMFImageBuffer r8 = r6.a;
        r8.mHardware = r7.mHardware;
        r8.mStreamId = r7.mStreamId;
        r8.mDts = r7.mDts;
        r8.mPts = r7.mPts;
        r8.mDeltaPts = r7.mDeltaPts;
        r8.mCropRight = r7.mCropRight;
        r8.mCropBottom = r7.mCropBottom;
        r8.mCropTop = r7.mCropTop;
        r8.mCropLeft = r7.mCropLeft;
        r8.mStreamStart = r7.mStreamStart;
        r8.mNeedRendered = r7.mNeedRendered;
        r8.mSsrc = r7.mSsrc;
        r8.mNotifyRenderInfo = r7.mNotifyRenderInfo;
        r8.mIgnore = r7.mIgnore;
        r8.mClipWindow = r7.mClipWindow;
        r8.mChangeRenderMode = r7.mChangeRenderMode;
        return;
    L16:
        if (r6.a.mData.hasArray() == false) goto L18;
        System.arraycopy(r7.mData.array(), r7.mData.arrayOffset(), r6.a.mData.array(), r6.a.mData.arrayOffset(), r7.mBufSize);
        goto L19
    L5:
        if (r0.mWidth != r7.mWidth) goto L12;
        if (r0.mHeight != r7.mHeight) goto L12;
        if (r0.mFormat != r7.mFormat) goto L12;
        if (r0.mData != null) goto L14;
        goto L12
    }

    private void m() {
        if (Thread.currentThread().getId() != this.b.getLooper().getThread().getId()) goto L5;
        l();
        return;
    L5:
        CountDownLatch r0 = new CountDownLatch(1);
        if (this.b.post(new a(this, r0)) == false) goto L15;
        r0.await();     // Catch: InterruptedException -> L9
        return;
    L9:
        e = move-exception;
        n.c(this, "[Render  ]", "postToUiThread barrier.await" + e.toString());
        return;
    }

    private com.yy.videoplayer.view.d o(int r2) {
        ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> r0 = this.c;
        if (r0 == null) goto L7;
        com.yy.videoplayer.view.d r3 = r0.get(Integer.valueOf(r2));
        if (r3 == null) goto L9;
        return r3;
    L9:
        return null;
    L7:
        return null;
    }

    private Bitmap q(com.yy.videoplayer.view.d r9) {
        YMFImageBuffer r0 = r9.a;
        Bitmap r1 = null;
        if (r0 == null) goto L24;
        this.l.lock();     // Catch: Exception -> L19
        byte[] r2 = new byte[r0.mBufSize];     // Catch: Exception -> L19
        byte[] r3 = new byte[(r0.mWidth * r0.mHeight) * 4];     // Catch: Exception -> L19
        r0.mData.rewind();     // Catch: Exception -> L19
        r0.mData.get(r2, 0, r0.mBufSize);     // Catch: Exception -> L19
        n.e(this, "[PlayView]", "Format:" + r9.a.mFormat + "getBitmap renderImage.mVideoWidth:" + r9.j + " renderImage.mVideoWidth;" + r9.k + " imageBuffer.mWidth;" + r0.mWidth + " imageBuffer.mHeight:" + r0.mHeight);     // Catch: Exception -> L19
        int r4 = r9.a.mFormat;     // Catch: Exception -> L19
        if (r4 != 0) goto L7;
        ImageUtil.NV21ToARGB(r2, r0.mWidth, r0.mHeight, r3, false);     // Catch: Exception -> L19
    L17:
        r1 = Bitmap.createBitmap(r9.j, r9.k, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L19
        r1.copyPixelsFromBuffer(ByteBuffer.wrap(r3));     // Catch: Exception -> L19
        this.l.unlock();     // Catch: Exception -> L19
        return r1;
    L7:
        if (r4 != 1) goto L9;
        ImageUtil.NV12ToARGB(r2, r0.mWidth, r0.mHeight, r3, false);     // Catch: Exception -> L19
        goto L17
    L9:
        if (r4 != 2) goto L11;
        ImageUtil.I420ToARGB(r2, r0.mWidth, r0.mHeight, r3, false);     // Catch: Exception -> L19
        goto L17
    L11:
        if (r4 == 3) goto L13;
        return null;
    L13:
        ImageUtil.YV12ToARGB(r2, r0.mWidth, r0.mHeight, r3, false);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        this.l.unlock();
        n.c(this, "[Render  ]", " getBitmap failed,e:" + e.fillInStackTrace());
        return r1;
    L24:
        return null;
    }

    private void t(com.yy.videoplayer.view.a r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        this.m = r10;
        int r3 = 0;
        if (this.p != 0) goto L7;
    L37:
        int r0 = 0;
    L38:
        int r4 = r10.a;
        if (r0 >= r4) goto L41;
        com.yy.videoplayer.view.d r5 = new com.yy.videoplayer.view.d();
        r5.a = new YMFImageBuffer(32, 32, 2, false);
        r5.g = VideoConstant.VideoViewMode.MultiMode;
        n.e(this, "[Render  ]", "initParams MultiMode");
        com.yy.videoplayer.view.a.a(r10.b[r0], r5.c);
        com.yy.videoplayer.view.a.a(r10.b[r0], r5.d);
        r5.m = this.v;
        r5.l = this.u;
        this.c.put(Integer.valueOf(r0), r5);
        r0 = r0 + 1;
        goto L38
    L41:
        this.p = r4;
        n.e(this, "[Render  ]", "initParams " + this.p);
    L42:
        this.h = r10.c;
        this.i = new e();
        this.j = new e();
        if (this.h == null) goto L54;
        com.yy.videoplayer.view.a.a(r10.d, this.i);
        com.yy.videoplayer.view.a.a(r10.d, this.j);
        return;
    L54:
        return;
    L7:
        if (this.c.size() == 0) goto L37;
        int r1 = this.p;
        int r6 = r10.a;
        if (r1 >= r6) goto L18;
    L11:
        int r7 = r10.a;
        if (r1 >= r7) goto L14;
        com.yy.videoplayer.view.d r8 = new com.yy.videoplayer.view.d();
        r8.a = new YMFImageBuffer(32, 32, 2, false);
        r8.n = false;
        r8.i = 0;
        r8.m = this.v;
        r8.l = this.u;
        this.c.put(Integer.valueOf(r1), r8);
        r1 = r1 + 1;
        goto L11
    L14:
        this.p = r7;
    L16:
        if (r3 >= r10.a) goto L42;
        com.yy.videoplayer.view.d r2 = this.c.get(Integer.valueOf(r3));
        r2.g = VideoConstant.VideoViewMode.MultiMode;
        com.yy.videoplayer.view.a.a(r10.b[r3], r2.c);
        com.yy.videoplayer.view.a.a(r10.b[r3], r2.d);
        r3 = r3 + 1;
        goto L16
    L18:
        if (r1 > r6) goto L20;
        if (r6 == 0) goto L42;
        if (r1 != r6) goto L42;
    L35:
        if (r3 >= r10.a) goto L42;
        com.yy.videoplayer.view.d r9 = this.c.get(Integer.valueOf(r3));
        com.yy.videoplayer.view.a.a(r10.b[r3], r9.c);
        com.yy.videoplayer.view.a.a(r10.b[r3], r9.d);
        r3 = r3 + 1;
    L20:
        if (r6 >= this.p) goto L28;
        if (this.c.get(Integer.valueOf(r6)) == null) goto L27;
        if (this.c.get(Integer.valueOf(r6)).a == null) goto L26;
        this.c.get(Integer.valueOf(r6)).a.mData = null;
    L26:
        this.c.get(Integer.valueOf(r6)).a = null;
    L27:
        this.c.remove(Integer.valueOf(r6));
        r6 = r6 + 1;
        goto L20
    L28:
        this.p = r10.a;
        int r11 = 0;
    L30:
        if (r11 >= r10.a) goto L42;
        com.yy.videoplayer.view.d r12 = this.c.get(Integer.valueOf(r11));
        com.yy.videoplayer.view.a.a(r10.b[r11], r12.c);
        com.yy.videoplayer.view.a.a(r10.b[r11], r12.d);
        r12.i = 0;
        r12.n = false;
        r11 = r11 + 1;
        goto L30
    }

    private boolean u() {
        return YMFStreamManager.g().h(this);
    }

    private void x(long r8) {
        StateMonitor.NotifyCreateRender(r8, 4);
        StateMonitor.instance().NotifyAddView(r8, 0, VideoConstant.ViewType.GL_VIDEO_VIEW_GLSURFACE, "YMFPlayerController");
        f.a().f(0, r8, true);
    }

    private void y(long r3) {
        StateMonitor.NotifyClearPts(r3);
        StateMonitor.instance().NotifyRemoveView(r3);
        StateMonitor.NotifyReleaseRender(r3);
        f.a().f(0, r3, false);
    }

    private void z(long r4, int r6) {
        if (this.r.get(Long.valueOf(r4)) != null) goto L5;
    L7:
        this.r.put(Long.valueOf(r4), Integer.valueOf(r6));
        if (r6 != 0) goto L19;
        View r0 = this.d;
        if (r0 != null) goto L12;
    L14:
        View r1 = this.d;
        if (r1 == null) goto L19;
        if ((r1 instanceof YMFPlayerTextureView) == false) goto L19;
        ((YMFPlayerTextureView) r1).setIgnoreStatistic(r4);
        goto L19
    L12:
        if ((r0 instanceof YMFPlayerView) == false) goto L14;
        ((YMFPlayerView) r0).setIgnoreStatistic(r4);
    L19:
        YYVideoLibMgr.instance().onViewStateNotify(r4, r6);
        return;
    L5:
        if (this.r.get(Long.valueOf(r4)).intValue() != r6) goto L7;
    }

    @RequiresApi
    public boolean B(com.yy.videoplayer.view.d r4, YMFImageBuffer r5) {
        if (r4 != null) goto L45;
    L44:
        return true;
    L45:
        this.l.lock();     // Catch: Throwable -> L37 Exception -> L39
        k(r4, r5);     // Catch: Throwable -> L37 Exception -> L39
        i(r4, (r5.mCropRight - r5.mCropLeft) + 1, (r5.mCropBottom - r5.mCropTop) + 1);     // Catch: Throwable -> L37 Exception -> L39
        if (r4.g != VideoConstant.VideoViewMode.SingeMode) goto L20;
        this.k.set(true);     // Catch: Throwable -> L37 Exception -> L39
        View r6 = this.d;     // Catch: Throwable -> L37 Exception -> L39
        if (r6 != null) goto L9;
    L13:
        View r7 = this.d;     // Catch: Throwable -> L37 Exception -> L39
        if (r7 != null) goto L16;
    L41:
        this.l.unlock();
        goto L44
    L16:
        if ((r7 instanceof YMFPlayerTextureView) == false) goto L41;
        if (r4.a.mNeedRendered == false) goto L41;
        ((YMFPlayerTextureView) r7).G();     // Catch: Throwable -> L37 Exception -> L39
        goto L41
    L9:
        if ((r6 instanceof YMFPlayerView) == false) goto L13;
        if (r4.a.mNeedRendered == false) goto L13;
        ((YMFPlayerView) r6).r();     // Catch: Throwable -> L37 Exception -> L39
        goto L13
    L20:
        View r8 = this.d;     // Catch: Throwable -> L37 Exception -> L39
        if (r8 != null) goto L23;
    L28:
        View r9 = this.d;     // Catch: Throwable -> L37 Exception -> L39
        if (r9 == null) goto L41;
        if ((r9 instanceof YMFPlayerTextureView) == false) goto L41;
        if (this.c.size() <= 1) goto L35;
        ((YMFPlayerTextureView) this.d).I();     // Catch: Throwable -> L37 Exception -> L39
        goto L41
    L35:
        ((YMFPlayerTextureView) this.d).G();     // Catch: Throwable -> L37 Exception -> L39
        goto L41
    L23:
        if ((r8 instanceof YMFPlayerView) == false) goto L28;
        if (this.c.size() <= 1) goto L27;
        ((YMFPlayerView) this.d).t();     // Catch: Throwable -> L37 Exception -> L39
        goto L28
    L27:
        ((YMFPlayerView) this.d).r();     // Catch: Throwable -> L37 Exception -> L39
    L39:
        e = move-exception;
        n.c(this, "[PlayView]", e.getMessage() + " processMediaSample " + e.toString());     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        this.l.unlock();
        throw th;
    }

    public int E(VideoConstant.MirrorMode r3, int r4) {
        com.yy.videoplayer.view.d r0 = o(r4);
        if (r0 == null) goto L5;
        r0.h = r3;
    L5:
        this.f = r3;
        n.e(this, "[PlayView]", "setMirrorMode:" + r3 + " videoIndex:" + r4);
        return 0;
    }

    public int F(VideoConstant.ScaleMode r4) {
        if (this.q.get() == true) goto L9;
        com.yy.videoplayer.view.d r0 = o(0);
        if (r0 != null) goto L7;
    L12:
        this.e = r4;
        n.e(this, "[PlayView]", "setScaleMode:" + r4);
        return 0;
    L7:
        if (r0.f == r4) goto L12;
        r0.f = r4;
        this.l.lock();
        S(r0);
        this.l.unlock();
        T();
        goto L12
    L9:
        View r1 = this.d;
        if ((r1 instanceof YMFSurfaceView) == false) goto L12;
        ((YMFSurfaceView) r1).q(r4);
        goto L12
    }

    public int G(VideoConstant.ScaleMode r3, int r4) {
        com.yy.videoplayer.view.d r0 = o(r4);
        if (r0 == null) goto L5;
        r0.f = r3;
        this.l.lock();
        S(r0);
        this.l.unlock();
    L5:
        View r1 = this.d;
        if ((r1 instanceof YMFSurfaceView) == false) goto L8;
        ((YMFSurfaceView) r1).q(r3);
    L8:
        this.e = r3;
        n.e(this, "[PlayView]", "setScaleMode  videoIndex" + r4 + " scaleMode " + r3);
        return 0;
    }

    public void H(boolean r3) {
        n.e(this, "[Api     ]", "setUseTextureView," + r3);
        this.w = r3;
    }

    public int I(com.yy.videoplayer.view.a r4) {
        if (r4 != null) goto L4;
    L8:
        this.l.lock();
        if (r4 == null) goto L11;
        t(r4);
    L11:
        ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> r5 = this.c;
        if (r5 != null) goto L14;
    L16:
        int r6 = 0;
        int r1 = 0;
    L17:
        if (r6 == 0) goto L20;
        if (r1 == 0) goto L20;
        R(r6, r1);
    L20:
        View r7 = this.d;
        if (r7 != null) goto L23;
    L25:
        View r8 = this.d;
        if (r8 != null) goto L28;
    L30:
        this.l.unlock();
        return 0;
    L28:
        if ((r8 instanceof YMFPlayerTextureView) == false) goto L30;
        ((YMFPlayerTextureView) r8).v();
        ((YMFPlayerTextureView) this.d).I();
        goto L30
    L23:
        if ((r7 instanceof YMFPlayerView) == false) goto L25;
        ((YMFPlayerView) r7).f();
        ((YMFPlayerView) this.d).t();
        goto L25
    L14:
        if (r5.size() <= 0) goto L16;
        r6 = this.c.get(0).l;
        r1 = this.c.get(0).m;
        goto L17
    L4:
        if (r4.c == null) goto L8;
        if (u() == true) goto L8;
        C();
        goto L8
    }

    public void J(InterfaceC2713b r1) {
        this.o = r1;
    }

    public int K(long r8, long r10, int r12) {
        n.e(this, "[Render  ]", "switchDualVideoView unLinkStream, streamId" + r8 + ",cnt:" + this.t.get());
        this.l.lock();
        View r0 = this.d;
        if ((r0 instanceof YMFSurfaceView) == false) goto L5;
        ((YMFSurfaceView) r0).r(r8, false);
    L8:
        com.yy.videoplayer.view.d r13 = o(r12);
        if (r13 == null) goto L11;
        r13.i = r10;
        r13.n = true;
    L11:
        this.l.unlock();
        n.e(this, "[Render  ]", "switchDualVideoView LinkStream, streamId" + r10 + ",cnt:" + this.t.get());
        z(r8, 1);
        y(r8);
        z(r10, 0);
        x(r10);
        return 0;
    L5:
        com.yy.videoplayer.view.d r1 = p(r8);
        if (r1 == null) goto L8;
        r1.i = 0;
        r1.n = false;
        goto L8
    }

    public int L(long r5, int r7, boolean r8) {
        if (r5 != 0) goto L5;
        return -1;
    L5:
        if (r7 >= 0) goto L7;
        return -1;
    L7:
        this.t.getAndDecrement();
        n.e(this, "[Render  ]", "unLinkStream, streamId" + r5 + " videoIndex:" + r7 + ",cnt:" + this.t.get() + ", isKeepImage:" + r8);
        if (this.t.get() != 0) goto L11;
        N();
    L11:
        if (r8 == true) goto L18;
        this.l.lock();
        com.yy.videoplayer.view.d r9 = o(r7);
        if (r9 == null) goto L17;
        r9.i = 0;
        r9.n = false;
        YMFImageBuffer r10 = r9.a;
        r10.mData = null;
        if (r10 == null) goto L17;
        r10.mStreamStart = false;
    L17:
        this.l.unlock();
    L18:
        z(r5, 1);
        View r11 = this.d;
        if (r11 != null) goto L21;
    L23:
        View r12 = this.d;
        if (r12 != null) goto L26;
    L28:
        View r13 = this.d;
        if ((r13 instanceof YMFSurfaceView) == false) goto L31;
        ((YMFSurfaceView) r13).r(r5, r8);
    L31:
        y(r5);
        return 0;
    L26:
        if ((r12 instanceof YMFPlayerTextureView) == false) goto L28;
        ((YMFPlayerTextureView) r12).v();
        goto L28
    L21:
        if ((r11 instanceof YMFPlayerView) == false) goto L23;
        ((YMFPlayerView) r11).f();
        goto L23
    }

    public int M(long r5, boolean r7) {
        if (r5 != 0) goto L6;
        return -1;
    L6:
        this.t.getAndDecrement();
        N();
        n.e(this, "[Render  ]", "unLinkStream, streamId" + r5 + ",cnt:" + this.t.get() + ", isKeepImage:" + r7);
        if (this.t.get() != 0) goto L10;
        N();
    L10:
        if (r7 == true) goto L15;
        this.l.lock();
        com.yy.videoplayer.view.d r3 = p(r5);
        if (r3 == null) goto L14;
        r3.i = 0;
        r3.n = false;
        r3.a.mData = null;
    L14:
        this.l.unlock();
    L15:
        z(r5, 1);
        View r0 = this.d;
        if (r0 != null) goto L18;
    L20:
        View r1 = this.d;
        if (r1 != null) goto L23;
    L25:
        View r2 = this.d;
        if ((r2 instanceof YMFSurfaceView) == false) goto L28;
        ((YMFSurfaceView) r2).r(r5, r7);
    L28:
        y(r5);
        return 0;
    L23:
        if ((r1 instanceof YMFPlayerTextureView) == false) goto L25;
        ((YMFPlayerTextureView) r1).v();
        goto L25
    L18:
        if ((r0 instanceof YMFPlayerView) == false) goto L20;
        ((YMFPlayerView) r0).f();
        goto L20
    }

    public void R(int r5, int r6) {
        n.e(this, "YMFPlayerController", " updateMultiDrawLayout surface:" + r5 + "," + r6);
        this.l.lock();
        this.v = r6;
        this.u = r5;
        ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> r0 = this.c;
        if (r0 != null) goto L5;
    L18:
        this.l.unlock();
        return;
    L5:
        if (r0.size() <= 0) goto L18;
        if (this.c.get(0).g != VideoConstant.VideoViewMode.MultiMode) goto L9;
        O(r5, r6);
    L9:
        Iterator<Map.Entry<Integer, com.yy.videoplayer.view.d>> r1 = this.c.entrySet().iterator();
    L11:
        if (r1.hasNext() == false) goto L18;
        com.yy.videoplayer.view.d r2 = r1.next().getValue();
        if (r2 == null) goto L11;
        r2.l = r5;
        r2.m = r6;
        if (r2.g != VideoConstant.VideoViewMode.MultiMode) goto L17;
        P(r2);
    L17:
        r2.o = true;
        S(r2);
        n.p(this, "[PlayView]", "updateMultiDrawLayout width:" + r5 + " height:" + r6 + "RenderImageVideoSize:{" + r2.e.toString() + "} YMFRenderImage:{" + r2.toString() + "} YMFRenderDecodeImage:{" + r2.a.toCropInfoStr() + "}");
        goto L11
    }

    @Override // com.yy.videoplayer.c
    public void a(long r1, YMFImageBuffer r3) {
        com.yy.videoplayer.view.d r2 = p(r1);
        if (r2 != null) goto L5;
        return;
    L5:
        YMFImageBuffer r4 = r2.a;
        if (r4 == null) goto L9;
        r4.assignWithoutBuffer(r3);
        return;
    }

    @Override // com.yy.videoplayer.c
    public void b(long r1, YMFImageBuffer r3) {
    }

    @Override // com.yy.videoplayer.c
    public void c(long r4, YMFImageBuffer r6) {
        if (this.x != r4) goto L6;
        j(r4, r6);
    L6:
        if (r6.mDirectHardRender == false) goto L8;
        return;
    L8:
        com.yy.videoplayer.view.d r0 = p(r4);
        if (r0 != null) goto L11;
        return;
    L11:
        C();
        Q(r4, r6);
        B(r0, r6);
    }

    public View l() {
        n();
        A();
        return this.d;
    }

    @Deprecated
    public void n() {
        this.l.lock();
        n.e(this, "[Render  ]", "destroyVideoView." + this.d);
        View r0 = this.d;
        if (r0 != null) goto L5;
    L14:
        this.l.unlock();
        return;
    L5:
        if ((r0 instanceof YMFSurfaceView) == false) goto L8;
        ((YMFSurfaceView) r0).o();
    L13:
        this.d = null;
        goto L14
    L8:
        if ((r0 instanceof YMFPlayerView) == false) goto L11;
        ((YMFPlayerView) r0).n();
        goto L13
    L11:
        if ((r0 instanceof YMFPlayerTextureView) == false) goto L13;
        ((YMFPlayerTextureView) r0).C();
        goto L13
    }

    public com.yy.videoplayer.view.d p(long r6) {
        ConcurrentHashMap<Integer, com.yy.videoplayer.view.d> r0 = this.c;
        if (r0 == null) goto L10;
        Iterator<Map.Entry<Integer, com.yy.videoplayer.view.d>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L15;
        com.yy.videoplayer.view.d r2 = r1.next().getValue();
        if (r2.i != r6) goto L6;
        return r2;
    L15:
        return null;
    L10:
        return null;
    }

    public Bitmap r() {
        com.yy.videoplayer.view.d r0 = o(0);     // Catch: Exception -> L7
        if (r0 == null) goto L13;
        return q(r0);
    L13:
        return null;
    L7:
        e = move-exception;
        n.c(this, "[PlayView]", "getScrennShot exception:" + e.getMessage());
        return null;
    }

    public Bitmap s(int r3) {
        com.yy.videoplayer.view.d r4 = o(r3);     // Catch: Exception -> L6
        if (r4 == null) goto L12;
        return q(r4);
    L12:
        return null;
    L6:
        e = move-exception;
        n.c(this, "[PlayView]", "getScrennShot exception:" + e.getMessage());
        return null;
    }

    public int v(long r4) {
        if (r4 != 0) goto L6;
        return -1;
    L6:
        this.x = r4;
        this.t.getAndIncrement();
        D();
        n.e(this, "[Render  ]", "linkStream, streamId" + r4 + ",cnt:" + this.t.get());
        this.l.lock();
        View r0 = this.d;
        if ((r0 instanceof YMFSurfaceView) == false) goto L9;
        ((YMFSurfaceView) r0).h(r4);
    L12:
        z(r4, 0);
        this.l.unlock();
        x(r4);
        return 0;
    L9:
        com.yy.videoplayer.view.d r1 = o(0);
        if (r1 == null) goto L12;
        r1.i = r4;
        r1.n = true;
        goto L12
    }

    public int w(long r5, int r7) {
        if (r5 != 0) goto L5;
        return -1;
    L5:
        if (r7 >= 0) goto L7;
        return -1;
    L7:
        this.x = r5;
        this.t.getAndIncrement();
        D();
        n.e(this, "[Render  ]", "linkStream, streamId" + r5 + " videoIndex:" + r7 + ",cnt:" + this.t.get());
        this.l.lock();
        com.yy.videoplayer.view.d r0 = p(r5);
        if (r0 == null) goto L10;
        r0.i = 0;
        r0.n = false;
    L10:
        com.yy.videoplayer.view.d r8 = o(r7);
        if (r8 == null) goto L13;
        r8.i = r5;
        r8.n = true;
    L13:
        View r9 = this.d;
        if ((r9 instanceof YMFSurfaceView) == false) goto L16;
        ((YMFSurfaceView) r9).h(r5);
    L16:
        z(r5, 0);
        this.l.unlock();
        x(r5);
        return 0;
    }
}
