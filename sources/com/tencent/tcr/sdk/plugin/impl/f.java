package com.tencent.tcr.sdk.plugin.impl;

import android.content.Context;
import com.tencent.monet.api.IMonetProcessor;
import com.tencent.monet.api.IMonetProxyFactory;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.MonetSDK;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.inputstream.MonetSurfaceTexture;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.module.singleinput.IMonetModuleChain;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;
import com.tencent.monet.api.outputstream.RenderFrameListener;
import com.tencent.tcr.sdk.plugin.webrtc.t;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    public MonetSurfaceTexture a;
    public IMonetProcessor b;
    public IMonetSurfaceOutputStream c;
    public ScheduledFuture<?> d;
    public int e;
    public final Object f;
    public long g;
    public final RenderFrameListener h;
    public final Runnable i;

    public class a implements RenderFrameListener {
        public final /* synthetic */ f a;

        public a(f r1) {
            this.a = r1;
        }

        @Override // com.tencent.monet.api.outputstream.RenderFrameListener
        public void onFrameRendered() {
            Object r0 = this.a.f;
            monitor-enter(r0);
            this.a.e++;     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ f a;

        public b(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = System.nanoTime();
            Object r2 = this.a.f;
            monitor-enter(r2);
            f r3 = this.a;     // Catch: Throwable -> L11
            long r4 = r3.g;     // Catch: Throwable -> L11
            int r6 = r3.e;     // Catch: Throwable -> L11
            r3.g = r0;     // Catch: Throwable -> L11
            r3.e = 0;     // Catch: Throwable -> L11
            monitor-exit(r2);     // Catch: Throwable -> L11
            long r1 = r0 - r4;
            if (r1 > 0) goto L9;
            return;
        L9:
            float r5 = (((long) r6) * TimeUnit.SECONDS.toNanos(1)) / r1;
            int r7 = t.h;
            t.a.a.b.j = (int) r5;
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    public f() {
        this.a = null;
        this.f = new Object();
        this.h = new a(this);
        this.i = new b(this);
    }

    public void a() {
        IMonetSurfaceOutputStream r0 = this.c;
        if (r0 == null) goto L5;
        r0.updateSurface(null);
    L5:
        IMonetProcessor r1 = this.b;
        if (r1 == null) goto L8;
        r1.destroy();
        this.b = null;
    L8:
        ScheduledFuture<?> r2 = this.d;
        if (r2 == null) goto L12;
        r2.cancel(true);
        return;
    }

    public void a(Context r9) {
        MonetSDK.initSDK(r9);
        IMonetProxyFactory r10 = MonetSDK.createMonetProxyFactory();
        if (r10 != null) goto L6;
        com.tencent.component.utils.d.l("MonetSuperResolution", "monetProxyFactory=null, MonetSDK need init first");
        return;
    L6:
        IMonetProcessor r1 = r10.createMonetProcessor();
        this.b = r1;
        MonetContext r2 = r1.initialize();
        if (r2 != null) goto L10;
        com.tencent.component.utils.d.l("MonetSuperResolution", "init MonetSuperResolution failed, MonetContext is null");
        return;
    L10:
        IMonetSurfaceInputStream r3 = r10.createSurfaceInputStream(r2);
        this.c = r10.createSurfaceOutputStream(r2);
        this.a = r3.getRenderObject();
        IMonetSingleInputModule r4 = r10.createSingleInputModule(r2, "MonetModuleChain");
        if (r4 != null) goto L14;
        com.tencent.component.utils.d.l("MonetSuperResolution", "createSingleInputModule failed, singleInputModule=null");
        return;
    L14:
        IMonetSingleInputModule r11 = r10.createSingleInputModule(r2, "MonetASRModule");
        if (r11 != null) goto L18;
        com.tencent.component.utils.d.l("MonetSuperResolution", "createSingleInputModule failed, ASRModule=null");
        return;
    L18:
        ((IMonetModuleChain) r4).addSingleModule(r11);
        this.b.loadModule(r4, r3, this.c);
        this.b.run();
        this.c.setFrameRenderedListener(this.h);
        this.d = com.tencent.tcr.sdk.hide.j.a.scheduleAtFixedRate(this.i, 0, 1000, TimeUnit.MILLISECONDS);
    }
}
