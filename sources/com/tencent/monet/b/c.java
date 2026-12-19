package com.tencent.monet.b;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.a.o;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.data.MonetGLTexturePacket;
import com.tencent.monet.api.data.MonetPacketDescriptor;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.inputstream.MonetSurfaceTexture;
import com.tencent.monet.module.operator.common.MonetOperatorData;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class c implements IMonetSurfaceInputStream, com.tencent.monet.b.a {
    private int a;
    private int b;
    private int c;
    private o d;
    private MonetSurfaceTexture e;
    private com.tencent.monet.b.b f;
    private MonetOperatorData g;
    private boolean h;
    private MonetGLTexturePacket i;
    private b j;
    private SurfaceTexture.OnFrameAvailableListener k;

    class a implements SurfaceTexture.OnFrameAvailableListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture r3) {
            c.j(this.a, (MonetSurfaceTexture) r3);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.tencent.monet.e.b.g("MonetSurfaceInputStream", "onFrameAvailable, processFrame fail, ex=" + e.toString());
        }
    }

    class b extends com.tencent.monet.e.a {
        final /* synthetic */ c b;

        b(c r1, Looper r2) {
            this.b = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r7) {
            switch(r7.what) {
                case 1001: goto L9;
                case 1002: goto L7;
                case 1003: goto L5;
                default: goto L18;
            };
        L5:
            c.l(this.b, true);
            com.tencent.monet.e.b.f("MonetSurfaceInputStream", "start internal refresh loop");
        L6:
            sendEmptyMessage(1001);
            return;
        L7:
            c.l(this.b, false);
            return;
        L18:
            return;
        L9:
            if (c.k(this.b) == true) goto L11;
            com.tencent.monet.e.b.f("MonetSurfaceInputStream", "exit internal refresh loop");
            return;
        L11:
            long r2 = System.currentTimeMillis();
            c r8 = this.b;
            c.i(r8, c.m(r8));
            long r4 = System.currentTimeMillis() - r2;
            if (r4 >= 10) goto L6;
            sendEmptyMessageDelayed(1001, 10 - r4);
        }
    }

    public c(@NonNull MonetContext r3) {
        this.g = null;
        this.h = false;
        this.i = null;
        this.k = new a(this);
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "MonetSurfaceInputStream, ptr=" + this);
        this.d = new o(r3);
        this.j = new b(this, r3.looper());
    }

    public static /* synthetic */ void b(c r0) {
        r0.c();
    }

    private /* synthetic */ void c() {
        this.h = false;
    }

    @TargetApi(15)
    private void d(int r4, int r5) {
        if (this.b == r4) goto L5;
    L6:
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "onVideoSizeChange,old w:h=" + this.b + ":" + this.c + "w:h=" + r4 + ":" + r5);
        this.e.setDefaultBufferSize(r4, r5);
        this.b = r4;
        this.c = r5;
        return;
    L5:
        if (this.c != r5) goto L6;
    }

    private void e(long r3) {
        if ((this.a % 50) != 0) goto L5;
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "process(frame) total time = " + r3 + "ms");
        this.a = 0;
    L5:
        this.a++;
    }

    private void f(@Nullable MonetGLTexturePacket r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        long r0 = System.currentTimeMillis();
        com.tencent.monet.b.b r2 = this.f;
        if (r2 == null) goto L7;
        r2.a(this.g.getDataName(), r5);
    L7:
        e(System.currentTimeMillis() - r0);
    }

    private void g(@NonNull MonetSurfaceTexture r3) {
        if ((r3 instanceof MonetSurfaceTexture) == false) goto L5;
        d(r3.width(), r3.height());
    L5:
        com.tencent.monet.b.b r0 = this.f;
        if (r0 == null) goto L8;
        r0.a();
    L8:
        this.d.j(r3);
        MonetGLTexturePacket r4 = this.d.h();
        this.i = r4;
        if (this.h == true) goto L12;
        f(r4);
        return;
    }

    static /* synthetic */ void i(c r0, MonetGLTexturePacket r1) {
        r0.f(r1);
    }

    static /* synthetic */ void j(c r0, MonetSurfaceTexture r1) {
        r0.g(r1);
    }

    static /* synthetic */ boolean k(c r0) {
        return r0.h;
    }

    static /* synthetic */ boolean l(c r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ MonetGLTexturePacket m(c r0) {
        return r0.i;
    }

    @Override // com.tencent.monet.b.a
    public void a(@NonNull MonetOperatorData r5) {
        this.g = r5;
        this.d.i(new MonetPacketDescriptor(this.b, this.c, r5.getDataFormat()));
    }

    @Override // com.tencent.monet.b.a
    public synchronized void destroy() {
        monitor-enter(this);
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "destroy start, ptr=" + this);     // Catch: Throwable -> L12
        this.j.b(new d(this));     // Catch: Throwable -> L12
        this.j.removeCallbacksAndMessages(null);     // Catch: Throwable -> L12
        MonetSurfaceTexture r0 = this.e;     // Catch: Throwable -> L12
        if (r0 == null) goto L6;
        r0.setOnFrameAvailableListener(null);     // Catch: Throwable -> L12
    L6:
        o r1 = this.d;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.m();     // Catch: Throwable -> L12
    L9:
        this.e = null;     // Catch: Throwable -> L12
        this.f = null;     // Catch: Throwable -> L12
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "destroy end, ptr=" + this);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.monet.api.inputstream.IMonetInputStream
    public void enableInputRefreshLoop(boolean r2) {
        if (r2 == false) goto L5;
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "enable internal refresh loop");
        b r3 = this.j;
        int r0 = 1003;
    L6:
        r3.sendEmptyMessage(r0);
        return;
    L5:
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "disable internal refresh loop");
        r3 = this.j;
        r0 = 1002;
        goto L6
    }

    @Override // com.tencent.monet.api.inputstream.IMonetInputStream
    public int getInputStreamType() {
        return 1;
    }

    @Override // com.tencent.monet.api.inputstream.IMonetSurfaceInputStream
    public synchronized MonetSurfaceTexture getRenderObject() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.e != null) goto L10;
        MonetSurfaceTexture r0 = this.d.q();     // Catch: Throwable -> L13
        this.e = r0;     // Catch: Throwable -> L13
        if (r0 == null) goto L8;
        r0.setOnFrameAvailableListener(this.k);     // Catch: Throwable -> L13
        goto L10
    L8:
        com.tencent.monet.e.b.c("MonetSurfaceInputStream", "getRenderObject, OESTexture create failed, ptr=" + this);     // Catch: Throwable -> L13
        throw new IllegalStateException("getRenderObject failed!");     // Catch: Throwable -> L13
    L10:
        com.tencent.monet.e.b.f("MonetSurfaceInputStream", "getRenderObject,ptr=" + this + "obj=" + this.e);     // Catch: Throwable -> L13
        MonetSurfaceTexture r1 = this.e;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    }

    public void h(@Nullable com.tencent.monet.b.b r1) {
        this.f = r1;
    }
}
