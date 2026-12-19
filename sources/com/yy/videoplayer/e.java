package com.yy.videoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.decoder.SmoothnessCounter;
import com.yy.videoplayer.decoder.StateMonitor;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    private static String j = "YMFEventManager";
    private static e k;
    private boolean a;
    private Handler b;
    private HandlerThread c;
    private ArrayList<VideoRenderNotify> d;
    private HashMap<Long, Boolean> e;
    private HashMap<Long, Integer> f;
    private HashMap<Long, Long> g;
    private HashMap<Long, com.yy.videoplayer.stat.a.C2711a> h;
    private SmoothnessCounter i;

    class a extends Handler {
        final /* synthetic */ e a;

        a(e r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            int r0 = r5.what;     // Catch: Exception -> L13
            if (r0 != 1) goto L5;
            e.a(this.a, (VideoRenderNotify) r5.obj, r5.arg1, r5.arg2);     // Catch: Exception -> L13
        L16:
            return;
        L5:
            if (r0 != 2) goto L7;
            e.c(this.a, ((Long) r5.obj).longValue(), r5.arg1, r5.arg2);     // Catch: Exception -> L13
            goto L16
        L7:
            if (r0 != 3) goto L16;
            e.b(this.a, (VideoDecodeEventNotify) r5.obj);     // Catch: Exception -> L13
        L13:
            e = move-exception;
            n.c(this, "[Render  ]", "YMFEventManager handler exception:" + e.getMessage());
        }
    }

    static {
        k = new e();
    }

    public e() {
        this.i = new SmoothnessCounter(5000);
        this.d = new ArrayList();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i.ResetToInitialState();
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b(j, "\u200bcom.yy.videoplayer.YMFEventManager", "com.yy.videoplayer.YMFEventManager#<init>");
        this.c = r0;
        f.h(r0, "\u200bcom.yy.videoplayer.YMFEventManager").start();
        this.b = new a(this, this.c.getLooper());
    }

    static /* synthetic */ void a(e r0, VideoRenderNotify r1, int r2, int r3) {
        r0.k(r1, r2, r3);
    }

    static /* synthetic */ void b(e r0, VideoDecodeEventNotify r1) {
        r0.j(r1);
    }

    static /* synthetic */ void c(e r0, long r1, int r3, int r4) {
        r0.l(r1, r3, r4);
    }

    public static e d() {
        return k;
    }

    private void g(long r7, long r9) {
        if (this.f.containsKey(Long.valueOf(r7)) == false) goto L16;
        int r0 = this.f.get(Long.valueOf(r7)).intValue() + 1;
        this.f.put(Long.valueOf(r7), Integer.valueOf(r0));
        if (this.g.containsKey(Long.valueOf(r7)) == true) goto L8;
        this.g.put(Long.valueOf(r7), Long.valueOf(r9));
    L8:
        if (this.g.containsKey(Long.valueOf(r7)) == false) goto L13;
        if (this.g.get(Long.valueOf(r7)).longValue() != 0) goto L13;
        this.g.put(Long.valueOf(r7), Long.valueOf(r9));
    L13:
        if ((r9 - this.g.get(Long.valueOf(r7)).longValue()) < 1000) goto L17;
        StateMonitor.instance().NotifyRenderFrameRate(r7, r0);
        this.g.put(Long.valueOf(r7), Long.valueOf(r9));
        this.f.put(Long.valueOf(r7), 0);
        return;
    L17:
        return;
    }

    private void j(VideoDecodeEventNotify r2) {
        YYVideoLibMgr.instance().onDecodeEventNotify(r2);
    }

    private void k(VideoRenderNotify r21, int r22, int r23) {
        long r11 = r21.mStreamId;
        long r13 = r21.mRenderStamp;
        long r9 = r21.mPts;
        int r15 = r21.mWidth;
        int r7 = r21.mHeight;
        com.yy.videoplayer.stat.e.c().o(r11, r22);
        com.yy.videoplayer.stat.e.c().p(r11, System.currentTimeMillis(), r9);
        Boolean r2 = this.e.get(Long.valueOf(r11));
        if (r2 != null) goto L5;
    L7:
        this.d.add(r21);
        if (this.a == false) goto L17;
        Iterator<VideoRenderNotify> r3 = this.d.iterator();
        if (r3.hasNext() == true) goto L13;
        return;
    L13:
        if ((r21.mPts - r3.next().mPts) >= 500) goto L17;
        if (this.d.size() >= 15) goto L17;
        return;
    L17:
        YYVideoLibMgr.instance().onVideoRenderNotify(this.d);
        this.d.clear();
        YYVideoLibMgr.instance().onUpdatePts(r11, r9);
        StateMonitor.NotifyPts(r11, r9);
        StateMonitor.NotifyViewState(r11, r23);
        g(r11, r13);
        if (r2 == null) goto L23;
        if (r2.booleanValue() == true) goto L23;
        YYVideoLibMgr.instance().onFirstFrameSeeNotify(r11, r9, r15, r7);
        YYVideoLibMgr.instance().onFirstFrameRenderNotify(0, r11, r13, r21.mRenderStamp - ((long) r21.mDecodeStamp), 0);
        n.e(this, "[Render  ]", "onFirstFrameRenderNotify streamId:" + r11 + ",now " + k.b() + ",pts:" + r9);
        StateMonitor.NotifyFirstFrameRendered(r11, r13);
        com.yy.videoplayer.stat.a.C2711a r1 = this.h.get(Long.valueOf(r11));
        this.e.put(Long.valueOf(r11), Boolean.TRUE);
    L23:
        if (this.i.RenderOneFrame(r11, r13) == false) goto L26;
        YYVideoLibMgr.instance().onCoefficientOfVariationOfRenderInterval(0, r11, this.i.GetIntervalMilliTs(), this.i.ComputeCoefficientOfVariationAndReset());
        return;
    L26:
        return;
    L5:
        if (r2.booleanValue() == true) goto L7;
        r21.mIgnoreStatistic = true;
        goto L7
    }

    private void l(long r2, int r4, int r5) {
        YYVideoLibMgr.instance().onUpdateVideoSizeChanged(r2, r4, r5);
        this.h.put(Long.valueOf(r2), new com.yy.videoplayer.stat.a.C2711a(r4, r5));
    }

    public void e(long r2, long r4) {
        VideoDecodeEventNotify r0 = new VideoDecodeEventNotify(r2, r4);
        Message r3 = this.b.obtainMessage(3);
        r3.what = 3;
        r3.obj = r0;
        this.b.sendMessage(r3);
    }

    public void f(long r18, long r20, long r22, int r24, int r25, long r26, int r28, int r29, boolean r30) {
        VideoRenderNotify r11 = new VideoRenderNotify(0, r18, r20, r26, r22, r24, r25, r30);
        Message r1 = this.b.obtainMessage(1);
        r1.what = 1;
        r1.obj = r11;
        r1.arg1 = r28;
        r1.arg2 = r29;
        this.b.sendMessage(r1);
        if (r30 == false) goto L6;
        n.e(this, "[Render  ]", "notifyRenderEvnet ignore streamid:" + r18 + " pts " + r20 + " dts " + r22 + " rts " + r26 + " rct " + r28 + " rts - dts " + (r26 - r22));
        return;
    }

    public void h(long r3) {
        this.e.remove(Long.valueOf(r3));
        this.f.remove(Long.valueOf(r3));
        this.g.remove(Long.valueOf(r3));
        this.h.remove(Long.valueOf(r3));
    }

    public void i(long r4) {
        this.e.put(Long.valueOf(r4), Boolean.FALSE);
        this.f.put(Long.valueOf(r4), 0);
        this.g.put(Long.valueOf(r4), 0L);
    }
}
