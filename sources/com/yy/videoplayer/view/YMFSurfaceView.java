package com.yy.videoplayer.view;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.yy.videoplayer.decoder.HardDecodeWay;
import com.yy.videoplayer.decoder.StateMonitor;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.decoder.VideoDecoderCenterExt;
import com.yy.videoplayer.decoder.YLightweightVideoViewExt;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.utils.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class YMFSurfaceView extends SurfaceView implements SurfaceHolder.Callback2, YLightweightVideoViewExt {
    private boolean a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private long i;
    private final Object j;
    private VideoConstant.ScaleMode k;
    private VideoConstant.OrientationType l;
    private WeakReference<HardDecodeWay> m;
    private Surface n;
    private com.yy.videoplayer.a o;
    private final ViewTreeObserver.OnGlobalLayoutListener p;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ YMFSurfaceView a;

        /* JADX INFO: renamed from: com.yy.videoplayer.view.YMFSurfaceView$a$a, reason: collision with other inner class name */
        class RunnableC2712a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2712a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                YMFSurfaceView r0 = this.a.a;
                YMFSurfaceView.e(r0, YMFSurfaceView.a(r0), YMFSurfaceView.c(this.a.a));
            }
        }

        a(YMFSurfaceView r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            YMFSurfaceView r0 = this.a;
            View r1 = (View) r0.getParent();
            if (r1 != null) goto L5;
            return;
        L5:
            int r2 = r1.getWidth();
            int r3 = r1.getHeight();
            if (YMFSurfaceView.a(this.a) == r2) goto L8;
        L9:
            n.f("onGlobalLayout", "[Render  ]", "onGlobalLayout : SurfaceViewParent size changed, %dx%d %dx%d %s", new Object[]{Integer.valueOf(YMFSurfaceView.a(this.a)), Integer.valueOf(YMFSurfaceView.c(this.a)), Integer.valueOf(r2), Integer.valueOf(r3), r0.toString()});
            YMFSurfaceView.b(this.a, r2);
            YMFSurfaceView.d(this.a, r3);
            if (Build.MODEL.equals("IN2010") == false) goto L12;
            this.a.postDelayed(new RunnableC2712a(this), 100);
            return;
        L12:
            YMFSurfaceView r4 = this.a;
            YMFSurfaceView.e(r4, YMFSurfaceView.a(r4), YMFSurfaceView.c(this.a));
            return;
        L8:
            if (YMFSurfaceView.c(this.a) != r3) goto L9;
        }
    }

    public YMFSurfaceView(Context r2) {
        super(r2.getApplicationContext());
        this.a = false;
        this.b = 0;
        this.c = 0;
        this.d = 64;
        this.f = 64;
        this.g = 0;
        this.h = 1;
        this.j = new Object();
        this.k = VideoConstant.ScaleMode.AspectFit;
        this.l = VideoConstant.OrientationType.Normal;
        this.o = null;
        this.p = new a(this);
        g();
    }

    public YMFSurfaceView(Context r1, AttributeSet r2) {
        super(r1.getApplicationContext(), r2);
        this.a = false;
        this.b = 0;
        this.c = 0;
        this.d = 64;
        this.f = 64;
        this.g = 0;
        this.h = 1;
        this.j = new Object();
        this.k = VideoConstant.ScaleMode.AspectFit;
        this.l = VideoConstant.OrientationType.Normal;
        this.o = null;
        this.p = new a(this);
        g();
    }

    public YMFSurfaceView(Context r1, AttributeSet r2, int r3) {
        super(r1.getApplicationContext(), r2, r3);
        this.a = false;
        this.b = 0;
        this.c = 0;
        this.d = 64;
        this.f = 64;
        this.g = 0;
        this.h = 1;
        this.j = new Object();
        this.k = VideoConstant.ScaleMode.AspectFit;
        this.l = VideoConstant.OrientationType.Normal;
        this.o = null;
        this.p = new a(this);
        g();
    }

    static /* synthetic */ int a(YMFSurfaceView r0) {
        return r0.b;
    }

    static /* synthetic */ int b(YMFSurfaceView r0, int r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ int c(YMFSurfaceView r0) {
        return r0.c;
    }

    static /* synthetic */ int d(YMFSurfaceView r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void e(YMFSurfaceView r0, int r1, int r2) {
        r0.j(r1, r2);
    }

    private void f(View r3) {
        if (r3.getParent() == null) goto L6;
        View r4 = (View) r3.getParent();
        r4.getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
        r4.getViewTreeObserver().addOnGlobalLayoutListener(this.p);
        return;
    }

    private void g() {
        n.e(this, "[Render  ]", "YSurfaceVideoView init");     // Catch: Exception -> L5
        setFocusable(true);     // Catch: Exception -> L5
        getHolder().addCallback(this);     // Catch: Exception -> L5
        this.a = false;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        n.c(this, "[Render  ]", "YSurfaceVideoView failed init, exception:" + e.toString());
    }

    private void i(Surface r3, boolean r4) {
        WeakReference<HardDecodeWay> r0 = this.m;
        if (r0 != null) goto L6;
        n.c(this, "[Render  ]", "notifyDecoderStaffToReleaseSurface mWeakHard == null");
        return;
    L6:
        HardDecodeWay r1 = r0.get();
        if (r1 != null) goto L10;
        n.c(this, "[Render  ]", "notifyDecoderStaffToReleaseSurface hardDecodeWay == null");
        return;
    L10:
        r1.setPlayNotify(null);
        r1.setVideoInfoCallback(null);
        r1.onSurfaceDestroyed(r3, r4);
    }

    private void j(int r9, int r10) {
        monitor-enter(this);
        WeakReference<HardDecodeWay> r0 = this.m;     // Catch: Throwable -> L14
        if (r0 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L7:
        HardDecodeWay r1 = r0.get();     // Catch: Throwable -> L14
        if (r1 != null) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L11:
        r1.onSurfaceParentSizeChanged(this, r9, r10, this.g, this.l, this.k);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void k(@NonNull Surface r2) {
        WeakReference<HardDecodeWay> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        HardDecodeWay r1 = r0.get();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onSurfaceCreated(r2);
    }

    private void l() {
        WeakReference<HardDecodeWay> r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        HardDecodeWay r1 = r0.get();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onSurfaceRedraw();
    }

    private void m(@NonNull Surface r9) {
        monitor-enter(this);
        WeakReference<HardDecodeWay> r0 = this.m;     // Catch: Throwable -> L14
        if (r0 != null) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L7:
        HardDecodeWay r1 = r0.get();     // Catch: Throwable -> L14
        if (r1 != null) goto L11;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L11:
        r1.onSurfaceChanged(r9, this.d, this.f, this.g, this.l, this.k);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void n(int r4) {
        if (this.h != r4) goto L5;
        return;
    L5:
        this.h = r4;
        YYVideoLibMgr.instance().onViewStateNotify(this.i, this.h);
    }

    private void p(View r2) {
        if (r2.getParent() == null) goto L6;
        ((View) r2.getParent()).getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
        return;
    }

    @Override // com.yy.videoplayer.decoder.YLightweightVideoViewExt
    public synchronized void HoldDecoderStaff(HardDecodeWay r9) {
        monitor-enter(this);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L21
        r1.append("HoldDecoderStaff mStreamId:");     // Catch: Throwable -> L21
        r1.append(this.i);     // Catch: Throwable -> L21
        r1.append(" hardDecodeWay:");     // Catch: Throwable -> L21
        if (r9 == null) goto L6;
        boolean r2 = true;
    L7:
        r1.append(r2);     // Catch: Throwable -> L21
        n.e(this, "[Render  ]", r1.toString());     // Catch: Throwable -> L21
        if (r9 != null) goto L11;
        monitor-exit(this);
        return;
    L11:
        this.m = new WeakReference(r9);     // Catch: Throwable -> L21
        if (getParent() == null) goto L14;
        r9.onSurfaceParentSizeChanged(this, ((ViewGroup) getParent()).getWidth(), ((ViewGroup) getParent()).getHeight(), this.g, this.l, this.k);     // Catch: Throwable -> L21
    L14:
        r9.setVideoInfoCallback(this.o);     // Catch: Throwable -> L21
        Surface r3 = getRenderSurface();     // Catch: Throwable -> L21
        if (r3 != null) goto L18;
        monitor-exit(this);
        return;
    L18:
        r9.onSurfaceCreated(r3);     // Catch: Throwable -> L21
        r9.onSurfaceChanged(r3, this.d, this.f, this.g, this.l, this.k);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L6:
        r2 = false;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.videoplayer.decoder.YLightweightVideoViewExt
    public Surface getRenderSurface() {
        Object r0 = this.j;
        monitor-enter(r0);
        Surface r1 = this.n;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public VideoConstant.ScaleMode getScaleMode() {
        return this.k;
    }

    public VideoConstant.ViewType getViewType() {
        return VideoConstant.ViewType.SURFACE_VIDEO_VIEW;
    }

    public void h(long r9) {
        n.e(this, "[Render  ]", "linkToStream streamId:" + r9);
        this.i = r9;
        VideoDecoderCenterExt.Link(r9, this);
        StateMonitor.instance().NotifyAddView(r9, 0, VideoConstant.ViewType.SURFACE_VIDEO_VIEW, "YMFSurfaceView");
        HoldDecoderStaff(VideoDecoderCenterExt.getDecoderStaff(r9));
        f(this);
    }

    public void o() {
        n.e(this, "[Render  ]", "YSurfaceVideoView release");
        this.a = true;
    }

    public boolean q(VideoConstant.ScaleMode r3) {
        n.e(this, "[Render  ]", "setScaleMode:" + r3);
        this.k = r3;
        j(this.b, this.c);
        return true;
    }

    public void r(long r3, boolean r5) {
        n.e(this, "[Render  ]", "unlinktostream streamId:" + r3 + " isKeepImage:" + r5);
        p(this);
        i(getRenderSurface(), r5);
        this.m = null;
        VideoDecoderCenterExt.Unlink(r3);
        StateMonitor.instance().NotifyRemoveView(r3);
    }

    public void setVideoInfoCallback(com.yy.videoplayer.a r3) {
        this.o = r3;
        WeakReference<HardDecodeWay> r0 = this.m;
        if (r0 != null) goto L7;
        String r4 = "notifyDecoderStaffToReleaseSurface mWeakHard == null";
    L5:
        n.c(this, "[Render  ]", r4);
        return;
    L7:
        HardDecodeWay r1 = r0.get();
        if (r1 != null) goto L10;
        r4 = "notifyDecoderStaffToReleaseSurface hardDecodeWay == null";
        goto L5
    L10:
        r1.setVideoInfoCallback(r3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        n.e(this, "[Render  ]", "surfaceChanged streamId:" + this.i + " surface: " + r3.getSurface() + " width:" + r5 + " height:" + r6);
        this.d = r5;
        this.f = r6;
        n(0);
        m(r3.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r5) {
        n.e(this, "[Render  ]", "surfaceCreated streamId:" + this.i + " surface: " + r5.getSurface());
        Object r0 = this.j;
        monitor-enter(r0);
        this.n = r5.getSurface();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        n(0);
        k(r5.getSurface());
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r5) {
        n.e(this, "[Render  ]", "surfaceDestroyed streamId:" + this.i + " surface: " + r5.getSurface());
        n(1);
        Object r0 = this.j;
        monitor-enter(r0);
        i(this.n, true);     // Catch: Throwable -> L7
        this.n = null;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder r1) {
        l();
    }
}
