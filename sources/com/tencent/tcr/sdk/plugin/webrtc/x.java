package com.tencent.tcr.sdk.plugin.webrtc;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;
import org.twebrtc.SurfaceTextureEglRenderer;
import org.twebrtc.VideoFrame;

/* JADX INFO: loaded from: classes4.dex */
public class x extends SurfaceTextureEglRenderer {
    public int a;
    public int b;
    public int c;
    public int d;
    public Surface e;
    public final Context f;
    public com.tencent.tcr.sdk.plugin.impl.f g;
    public boolean h;

    public x(String r1, Context r2) {
        super(r1);
        this.f = r2;
    }

    public final void a(boolean r3) {
        this.h = r3;
        if (r3 == false) goto L7;
        com.tencent.tcr.sdk.plugin.impl.f r4 = new com.tencent.tcr.sdk.plugin.impl.f();
        this.g = r4;
        r4.a(this.f);
        setGlClearColorValue(0.0f, 0.0f, 0.0f, 1.0f);
        this.g.a.setDefaultBufferSize(this.a, this.b);
        this.g.a.width(this.a);
        this.g.a.height(this.b);
        createEglSurface(this.g.a);
        IMonetSurfaceOutputStream r5 = this.g.c;
        if (r5 == null) goto L12;
        r5.updateSurface(this.e);
        return;
    L12:
        return;
    L7:
        com.tencent.tcr.sdk.plugin.impl.f r6 = this.g;
        if (r6 == null) goto L10;
        r6.a();
        this.g = null;
    L10:
        setGlClearColorValue(0.0f, 0.0f, 0.0f, 0.0f);
        createEglSurface(this.e);
    }

    @Override // org.twebrtc.SurfaceTextureEglRenderer, org.twebrtc.EglRenderer, org.twebrtc.VideoSink
    public void onFrame(VideoFrame r3) {
        this.a = r3.getRotatedWidth();
        this.b = r3.getRotatedHeight();
        super.onFrame(r3);
        com.tencent.tcr.sdk.plugin.impl.f r4 = this.g;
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
        com.tencent.component.utils.d.g("SurfaceTextureEglRendererWithMonet", "update MonetSurfaceTexture buffer size w=" + this.a + " h=" + this.b);
        this.g.a.setDefaultBufferSize(this.a, this.b);
        this.g.a.width(this.a);
        this.g.a.height(this.b);
        goto L12
    }

    @Override // org.twebrtc.SurfaceTextureEglRenderer, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
        this.e = new Surface(r1);
        a(this.h);
    }

    @Override // org.twebrtc.SurfaceTextureEglRenderer, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        com.tencent.tcr.sdk.plugin.impl.f r0 = this.g;
        if (r0 == null) goto L5;
        r0.a();
        this.g = null;
    L5:
        Surface r1 = this.e;
        if (r1 == null) goto L9;
        r1.release();
    L9:
        return super.onSurfaceTextureDestroyed(r2);
    }
}
