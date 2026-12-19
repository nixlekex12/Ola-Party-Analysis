package com.tencent.monet.c;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.a.x;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.data.MonetGLTexturePacket;
import com.tencent.monet.api.data.MonetPacket;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;
import com.tencent.monet.api.outputstream.OnNewPacketAvailableListener;
import com.tencent.monet.api.outputstream.RenderFrameListener;

/* JADX INFO: loaded from: classes4.dex */
public class b implements IMonetSurfaceOutputStream, a, OnNewPacketAvailableListener {
    private x a;
    private MonetContext b;
    private RenderFrameListener c;

    public b(@NonNull MonetContext r1) {
        this.b = r1;
    }

    @Override // com.tencent.monet.c.a
    public void a() {
        x r0 = this.a;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    public Size b() {
        x r0 = this.a;
        if (r0 != null) goto L7;
        com.tencent.monet.e.b.c("MonetSurfaceOutput", "render not init");
        return null;
    L7:
        return r0.m();
    }

    public synchronized boolean c() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L8;
        com.tencent.monet.e.b.f("MonetSurfaceOutput", "repeat init!");     // Catch: Throwable -> L17
        monitor-exit(this);
        return true;
    L8:
        x r0 = new x(this.b);     // Catch: Throwable -> L17
        this.a = r0;     // Catch: Throwable -> L17
        if (r0.q() == true) goto L14;
        this.a = null;     // Catch: Throwable -> L17
        com.tencent.monet.e.b.c("MonetSurfaceOutput", "initRender failed!");     // Catch: Throwable -> L17
        monitor-exit(this);
        return false;
    L14:
        com.tencent.monet.e.b.f("MonetSurfaceOutput", "initRender success!");     // Catch: Throwable -> L17
        monitor-exit(this);
        return true;
    }

    @Override // com.tencent.monet.c.a
    public synchronized void destroy() {
        monitor-enter(this);
        com.tencent.monet.e.b.f("MonetSurfaceOutput", "destroy");     // Catch: Throwable -> L9
        x r0 = this.a;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.h();     // Catch: Throwable -> L9
    L6:
        this.a = null;     // Catch: Throwable -> L9
        this.c = null;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.monet.api.outputstream.IMonetOutputStream
    public int getOutputStreamType() {
        return 1;
    }

    @Override // com.tencent.monet.api.outputstream.OnNewPacketAvailableListener
    public void onNewPacketAvailable(@NonNull MonetPacket r4) {
        if (1 == r4.packetType()) goto L8;
        String r5 = "invalid packet. type = " + r4.packetType();
    L5:
        com.tencent.monet.e.b.c("MonetSurfaceOutput", r5);
        return;
    L8:
        if (this.a != null) goto L10;
        r5 = "render not init";
        goto L5
    L10:
        MonetGLTexturePacket r6 = (MonetGLTexturePacket) r4;
        int r0 = r6.textureId();
        if (r0 <= 0) goto L15;
        this.a.i(r6.textureId());
        RenderFrameListener r7 = this.c;
        if (r7 == null) goto L17;
        r7.onFrameRendered();
        return;
    L17:
        return;
    L15:
        com.tencent.monet.e.b.c("MonetSurfaceOutput", "invalid textureId. id = " + r0);
    }

    @Override // com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream
    public void setFrameRenderedListener(RenderFrameListener r1) {
        this.c = r1;
    }

    @Override // com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream
    public synchronized void updateSurface(@Nullable Surface r2) {
        monitor-enter(this);
        if (r2 != null) goto L18;
    L9:
        x r0 = this.a;     // Catch: Throwable -> L15
        if (r0 == null) goto L12;
        r0.j(r2);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L12:
        com.tencent.monet.e.b.c("MonetSurfaceOutput", "render not init!");     // Catch: Throwable -> L15
        goto L13
    L18:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r2.isValid() == true) goto L9;
        com.tencent.monet.e.b.c("MonetSurfaceOutput", "surface invalid!");     // Catch: Throwable -> L15
        throw new IllegalStateException("surface invalid!");     // Catch: Throwable -> L15
    }
}
