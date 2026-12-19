package com.tencent.tcr.sdk.plugin.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.view.View;
import androidx.annotation.NonNull;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.tencent.tcr.sdk.plugin.webrtc.t;
import com.tencent.tcr.sdk.plugin.webrtc.u;
import com.tencent.tcr.sdk.plugin.webrtc.v;
import com.tencent.tcr.sdk.plugin.webrtc.w;
import com.tencent.tcr.sdk.plugin.webrtc.x;
import com.tencent.tcr.sdk.plugin.webrtc.y;
import com.tencent.tcr.sdk.plugin.webrtc.z;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import org.twebrtc.EglRenderer;
import org.twebrtc.ThreadUtils;
import org.twebrtc.VideoSink;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class i extends TcrRenderView {
    public final h a;
    public EglRenderer.FrameListener b;

    public class a implements EglRenderer.FrameListener {
        public final /* synthetic */ i a;

        public a(i r1) {
            this.a = r1;
        }

        @Override // org.twebrtc.EglRenderer.FrameListener
        public void onFrame(Bitmap r2) {
            TcrRenderView.Observer r0 = this.a.mObserver;
            if (r0 == null) goto L6;
            r0.onFrame(r2);
            return;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[TcrRenderView.ScaleType.values().length];
            a = r0;
            r0[TcrRenderView.ScaleType.SCALE_ASPECT_FIT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[TcrRenderView.ScaleType.SCALE_ASPECT_CROP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[TcrRenderView.ScaleType.SCALE_ASPECT_FILL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public i(@NonNull Context r2, TcrRenderView.TcrRenderViewType r3, @NonNull TcrSession r4) {
        super(r2, r3, r4);
        h r5 = new h(this, (m) r4);
        this.a = r5;
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L5;
        ((y) this.mRenderView).a(TcrSdkPlugin.getVideoDecoderEglBaseContext(), r5);
    L6:
        a(r2);
        setVideoScaleType(com.tencent.tcr.sdk.hide.l.a().b());
        setVideoRotation(com.tencent.tcr.sdk.hide.l.a().c());
        return;
    L5:
        ((z) this.mRenderView).a(TcrSdkPlugin.getVideoDecoderEglBaseContext(), r5);
        goto L6
    }

    public final void a(Context r4) {
        int r2 = 0;
        com.tencent.tcr.sdk.plugin.debug.b.a r0 = new com.tencent.tcr.sdk.plugin.debug.b.a(r4, null, 0);
        addView(r0);
        com.tencent.tcr.sdk.plugin.debug.b.a = new WeakReference(r0);
        if ("true".equalsIgnoreCase(com.tencent.component.utils.h.a("log.tag.tcr.enable-debug-view", "")) == true) goto L6;
        r2 = 8;
    L6:
        r0.setVisibility(r2);
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public View createRenderView(TcrRenderView.TcrRenderViewType r2) {
        if (r2 != TcrRenderView.TcrRenderViewType.SURFACE) goto L7;
        return new y(getContext());
    L7:
        return new z(getContext());
    }

    public TcrRenderView.Observer getObserver() {
        return this.mObserver;
    }

    public VideoSink getVideoSink() {
        return (VideoSink) this.mRenderView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context r0 = getContext();
    L4:
        if ((r0 instanceof ContextWrapper) == false) goto L9;
        if ((r0 instanceof Activity) == true) goto L7;
        r0 = ((ContextWrapper) r0).getBaseContext();
        goto L4
    L7:
        Activity r1 = (Activity) r0;
    L10:
        if (r1 == null) goto L12;
        int r2 = com.tencent.tcr.sdk.plugin.manager.a.e;
        com.tencent.tcr.sdk.plugin.manager.a r3 = com.tencent.tcr.sdk.plugin.manager.a.b.a;
        r3.getClass();
        r3.a = new WeakReference(r1);
        Application r4 = r1.getApplication();
        r4.registerActivityLifecycleCallbacks(r3.b);
        r3.c = r4;
        r3.d = true;
        return;
    L12:
        com.tencent.component.utils.d.b("TcrRenderView", "onAttachedToWindow() but activity=null");
        return;
    L9:
        r1 = null;
        goto L10
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int r0 = com.tencent.tcr.sdk.plugin.manager.a.e;
        com.tencent.tcr.sdk.plugin.manager.a r1 = com.tencent.tcr.sdk.plugin.manager.a.b.a;
        Application r2 = r1.c;
        if (r2 == null) goto L5;
        r2.unregisterActivityLifecycleCallbacks(r1.b);
    L5:
        r1.a = null;
        r1.c = null;
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void release() {
        com.tencent.component.utils.d.a("TcrRenderView", "release " + this);
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L5;
        EglRenderer r0 = ((y) this.mRenderView).b;
    L6:
        r0.release();
        h r1 = this.a;
        m r2 = r1.b;
        Vector<TcrSession.Observer> r3 = r2.j;
        monitor-enter(r3);
        r2.j.removeElement(r1);     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    L5:
        r0 = ((z) this.mRenderView).b;
        goto L6
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void setDisplayDebugView(boolean r3) {
        com.tencent.component.utils.d.a("DebugViewManager", "enableDebugView:" + r3);
        if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L5;
        com.tencent.tcr.sdk.plugin.debug.b.a r0 = null;
    L6:
        if (r0 == null) goto L15;
        if (r3 == false) goto L9;
    L12:
        int r4 = 0;
    L13:
        r0.setVisibility(r4);
        return;
    L9:
        if ("true".equalsIgnoreCase(com.tencent.component.utils.h.a("log.tag.tcr.enable-debug-view", "")) == true) goto L12;
        r4 = 4;
        goto L13
    L15:
        return;
    L5:
        r0 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
        goto L6
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void setEnableFrameCallback(float r3) {
        if (r3 >= 0.0f) goto L5;
        a r0 = null;
    L8:
        this.b = r0;
    L10:
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L12;
        y r1 = (y) this.mRenderView;
        EglRenderer.FrameListener r2 = this.b;
        EglRenderer r4 = r1.b;
    L13:
        r4.setFrameListener(r2, r3);
        return;
    L12:
        z r5 = (z) this.mRenderView;
        r2 = this.b;
        r4 = r5.b;
        goto L13
    L5:
        if (this.b != null) goto L10;
        r0 = new a(this);
        goto L8
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void setEnableSuperResolution(boolean r4) {
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L11;
        v r0 = ((y) this.mRenderView).b;
        if (r0.f != null) goto L8;
        r0.h = r4;
    L18:
        int r1 = t.h;
        t.a.a.b.i = r4;
        return;
    L8:
        if (r0.h == r4) goto L10;
        CountDownLatch r2 = new CountDownLatch(1);
        r0.releaseEglSurface(new u(r0, r2));
        ThreadUtils.awaitUninterruptibly(r2);
    L10:
        r0.a(r4);
        goto L18
    L11:
        x r3 = ((z) this.mRenderView).b;
        if (r3.e != null) goto L15;
        r3.h = r4;
        goto L18
    L15:
        if (r3.h == r4) goto L17;
        CountDownLatch r5 = new CountDownLatch(1);
        r3.releaseEglSurface(new w(r3, r5));
        ThreadUtils.awaitUninterruptibly(r5);
    L17:
        r3.a(r4);
        goto L18
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void setVideoRotation(TcrRenderView.VideoRotation r7) {
        com.tencent.component.utils.d.g("TcrRenderView", "setVideoRotation " + r7);
        int r0 = com.tencent.tcr.sdk.hide.l.h;
        com.tencent.tcr.sdk.hide.l r1 = com.tencent.tcr.sdk.hide.l.b.a;
        if (r1.e == r7) goto L6;
        r1.e = r7;
        com.tencent.component.utils.d.a("ViewPort", String.format(Locale.ENGLISH, "setVideoRotation[%d]", new Object[]{Integer.valueOf(r7.getValue())}));
        r1.d();
    L6:
        String r2 = r7.toString();
        if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L9;
        com.tencent.tcr.sdk.plugin.debug.b.a r3 = null;
    L10:
        if (r3 == null) goto L13;
        r3.c.a("Rotation", r2, false, true);
    L13:
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L15;
        ((y) this.mRenderView).setVideoRotation(r7.getValue());
        return;
    L15:
        ((z) this.mRenderView).setVideoRotation(r7.getValue());
        return;
    L9:
        r3 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
        goto L10
    }

    @Override // com.tencent.tcr.sdk.api.view.TcrRenderView
    public void setVideoScaleType(@NonNull TcrRenderView.ScaleType r8) {
        com.tencent.component.utils.d.a("TcrRenderView", "setScalingType:" + r8);
        int r0 = com.tencent.tcr.sdk.hide.l.h;
        com.tencent.tcr.sdk.hide.l r1 = com.tencent.tcr.sdk.hide.l.b.a;
        if (r1.f == r8) goto L7;
        r1.f = r8;
        com.tencent.component.utils.d.a("ViewPort", String.format(Locale.ENGLISH, "setVideoScaleType[%s]", new Object[]{r8}));
        r1.d();
    L7:
        if (this.mTcrRenderViewType != TcrRenderView.TcrRenderViewType.SURFACE) goto L17;
        int r2 = b.a[r8.ordinal()];
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L14;
        if (r2 == 3) goto L13;
        StringBuilder r3 = new StringBuilder();
    L22:
        r3.append("cannot set:");
        r3.append(r8);
        com.tencent.component.utils.d.l("TcrRenderView", r3.toString());
        return;
    L13:
        y r9 = (y) this.mRenderView;
        EglRenderer.ScaleType r4 = EglRenderer.ScaleType.SCALE_FILL;
    L16:
        r9.setScaleType(r4);
        return;
    L14:
        r9 = (y) this.mRenderView;
        r4 = EglRenderer.ScaleType.SCALE_CROP;
        goto L16
    L15:
        r9 = (y) this.mRenderView;
        r4 = EglRenderer.ScaleType.SCALE_FIT;
        goto L16
    L17:
        int r5 = b.a[r8.ordinal()];
        if (r5 == 1) goto L25;
        if (r5 == 2) goto L24;
        if (r5 == 3) goto L23;
        r3 = new StringBuilder();
        goto L22
    L23:
        z r10 = (z) this.mRenderView;
        EglRenderer.ScaleType r6 = EglRenderer.ScaleType.SCALE_FILL;
    L26:
        r10.setScaleType(r6);
        return;
    L24:
        r10 = (z) this.mRenderView;
        r6 = EglRenderer.ScaleType.SCALE_CROP;
        goto L26
    L25:
        r10 = (z) this.mRenderView;
        r6 = EglRenderer.ScaleType.SCALE_FIT;
        goto L26
    }
}
