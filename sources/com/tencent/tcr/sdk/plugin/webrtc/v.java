package com.tencent.tcr.sdk.plugin.webrtc;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;
import org.twebrtc.SurfaceEglRenderer;
import org.twebrtc.VideoFrame;

/* JADX INFO: loaded from: classes4.dex */
public class v extends SurfaceEglRenderer {
    public int a;
    public int b;
    public int c;
    public int d;
    public com.tencent.tcr.sdk.plugin.impl.f e;
    public Surface f;
    public final Context g;
    public boolean h;

    public v(String r1, Context r2) {
        super(r1);
        this.g = r2;
    }

    public final void a(boolean r3) {
        this.h = r3;
        if (r3 == false) goto L7;
        com.tencent.tcr.sdk.plugin.impl.f r4 = new com.tencent.tcr.sdk.plugin.impl.f();
        this.e = r4;
        r4.a(this.g);
        setGlClearColorValue(0.0f, 0.0f, 0.0f, 1.0f);
        this.e.a.setDefaultBufferSize(this.a, this.b);
        this.e.a.width(this.a);
        this.e.a.height(this.b);
        createEglSurface(this.e.a);
        IMonetSurfaceOutputStream r5 = this.e.c;
        if (r5 == null) goto L12;
        r5.updateSurface(this.f);
        return;
    L12:
        return;
    L7:
        com.tencent.tcr.sdk.plugin.impl.f r6 = this.e;
        if (r6 == null) goto L10;
        r6.a();
        this.e = null;
    L10:
        setGlClearColorValue(0.0f, 0.0f, 0.0f, 0.0f);
        createEglSurface(this.f);
    }

    @Override // org.twebrtc.SurfaceEglRenderer, org.twebrtc.EglRenderer, org.twebrtc.VideoSink
    public void onFrame(VideoFrame r3) {
        this.a = r3.getRotatedWidth();
        this.b = r3.getRotatedHeight();
        super.onFrame(r3);
        com.tencent.tcr.sdk.plugin.impl.f r4 = this.e;
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.a != this.c) goto L10;
        if (this.b != this.d) goto L10;
    L12:
        this.c = this.a;
        this.d = this.b;
        return;
    L10:
        if (r4.a == null) goto L12;
        com.tencent.component.utils.d.g("SurfaceEglRendererWithMonet", "update MonetSurfaceTexture buffer size w=" + this.a + " h=" + this.b);
        this.e.a.setDefaultBufferSize(this.a, this.b);
        this.e.a.width(this.a);
        this.e.a.height(this.b);
        goto L12
    }

    @Override // org.twebrtc.SurfaceEglRenderer, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r1) {
        this.f = r1.getSurface();
        a(this.h);
    }

    @Override // org.twebrtc.SurfaceEglRenderer, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        com.tencent.tcr.sdk.plugin.impl.f r0 = this.e;
        if (r0 == null) goto L5;
        r0.a();
        this.e = null;
    L5:
        super.surfaceDestroyed(r2);
    }
}
