package com.tencent.xbright.lebwebrtcsdk;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.twebrtc.EglBase;
import org.twebrtc.EglRenderer;
import org.twebrtc.TextureViewRenderer;

/* JADX INFO: loaded from: classes4.dex */
public class LEBWebRTCTextureView extends TextureViewRenderer {
    public EglBase a;
    public long b;
    public long c;
    public boolean d;
    public AtomicBoolean f;
    public ScheduledExecutorService g;

    public LEBWebRTCTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = 0;
        this.c = 0;
        this.d = false;
        this.f = new AtomicBoolean(false);
    }

    public void a() {
        if (this.f.compareAndSet(true, false) == false) goto L6;
        clearImage();
        return;
    }

    @Override // org.twebrtc.TextureViewRenderer
    public void release() {
        if (this.f.get() == false) goto L5;
        a();
    L5:
        monitor-enter(this);
        ScheduledExecutorService r0 = this.g;     // Catch: Throwable -> L18
        if (r0 == null) goto L9;
        r0.shutdownNow();     // Catch: Throwable -> L18
        this.g = null;     // Catch: Throwable -> L18
    L9:
        monitor-exit(this);     // Catch: Throwable -> L18
        super.release();
        EglBase r1 = this.a;     // Catch: Exception -> L15
        if (r1 == null) goto L25;
        r1.release();     // Catch: Exception -> L15
        return;
    L25:
        return;
    L15:
        e = move-exception;
        Log.e("LEBWebRTCTextureView", "egl release exception", e);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public void setRemoteSDP(String r2) {
        if (this.f.get() == true) goto L6;
        return;
    L6:
        throw null;
    }

    public void setScaleType(int r3) {
        if (r3 != 0) goto L4;
        EglRenderer.ScaleType r4 = EglRenderer.ScaleType.SCALE_FIT;
    L11:
        setScaleType(r4);
        return;
    L4:
        if (r3 != 1) goto L6;
        r4 = EglRenderer.ScaleType.SCALE_FILL;
        goto L11
    L6:
        if (r3 == 2) goto L8;
        Log.e("LEBWebRTCTextureView", "invalid scale type " + r3 + ", ignore");
        return;
    L8:
        r4 = EglRenderer.ScaleType.SCALE_CROP;
        goto L11
    }

    public void setStreamUrl(@NonNull String r1) {
        throw null;
    }

    public void setVolume(double r2) {
        this.f.get();
        throw null;
    }
}
