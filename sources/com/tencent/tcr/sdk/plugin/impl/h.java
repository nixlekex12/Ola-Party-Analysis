package com.tencent.tcr.sdk.plugin.impl;

import android.view.View;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.data.VideoStreamConfig;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.tencent.tcr.sdk.plugin.webrtc.t;
import com.tencent.tcr.sdk.plugin.webrtc.y;
import com.tencent.tcr.sdk.plugin.webrtc.z;
import org.twebrtc.RendererCommon;

/* JADX INFO: loaded from: classes4.dex */
public class h implements RendererCommon.RendererEvents, TcrSession.Observer {
    public final i a;
    public final m b;
    public boolean c;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ h d;

        public a(h r1, int r2, int r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            m r0 = this.d.b;
            int r1 = this.a;
            int r2 = this.b;
            int r3 = this.c;
            r0.getClass();
            com.tencent.component.utils.d.g("TcrSessionImpl", "videoWidth = " + r1 + ", videoHeight = " + r2 + ",rotation=" + r3);
            r0.a(TcrSession.Event.VIDEO_STREAM_CONFIG_CHANGED, new VideoStreamConfig(r1, r2));
            int r4 = com.tencent.tcr.sdk.hide.l.h;
            com.tencent.tcr.sdk.hide.l r5 = com.tencent.tcr.sdk.hide.l.b.a;
            r5.getClass();
            com.tencent.component.utils.k.c(new com.tencent.tcr.sdk.hide.k(r5, r1, r2));
        }
    }

    public h(i r2, m r3) {
        this.c = true;
        this.a = r2;
        this.b = r3;
        r3.b(this);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession.Observer
    public void onEvent(TcrSession.Event r2, Object r3) {
        if (r2 != TcrSession.Event.STATE_CONNECTED) goto L11;
        com.tencent.component.utils.d.g("RendererEventHandler", "onEvent() event=" + r2 + " postDelayed");
        i r4 = (i) this.b.c();
        if (r4 == null) goto L12;
        TcrRenderView.TcrRenderViewType r5 = r4.mTcrRenderViewType;
        TcrRenderView.TcrRenderViewType r0 = TcrRenderView.TcrRenderViewType.SURFACE;
        View r6 = r4.mRenderView;
        if (r5 != r0) goto L9;
        ((y) r6).b.resetState();
        return;
    L9:
        ((z) r6).b.resetState();
        return;
    L12:
        return;
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        TcrRenderView.Observer r0 = this.a.getObserver();
        if (r0 == null) goto L6;
        r0.onFirstFrameRendered();
    L6:
        if (this.c == false) goto L19;
        q r1 = q.a.a;
        if (r1.e == false) goto L10;
        com.tencent.component.utils.d.a("TimeCost", "onFirstFrameRendered() mFirstFrameRendered=true");
    L11:
        com.tencent.tcr.sdk.plugin.manager.c r2 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
        monitor-enter(r2);
        r2.c = true;     // Catch: Throwable -> L16
        r2.d = false;     // Catch: Throwable -> L16
        monitor-exit(r2);
    L16:
        th = move-exception;
        throw th;
    L10:
        long r4 = System.currentTimeMillis() - r1.a;
        com.tencent.component.utils.d.g("TimeCost", "First Frame rendered: " + r4);
        int r3 = t.h;
        t.a.a.b.a = r4;
        com.tencent.tcr.sdk.plugin.manager.g.e.a.a("first_frame", Long.valueOf(r4));
        r1.e = true;
    L19:
        this.c = false;
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(int r2, int r3, int r4) {
        com.tencent.component.utils.k.c(new a(this, r2, r3, r4));
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrozenUpdated(boolean r1) {
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onStats(int r1, int r2, float r3, long r4, long r6) {
    }
}
