package com.tp.adx.sdk;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tp.ads.q;
import com.tp.adx.open.TPAdOptions;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.open.TPInnerNativeAd;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.util.InnerLog;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InnerBaseMgr {
    public Object a;
    public String b;
    public String c;
    public long d;
    public TPInnerAdListener e;
    public HashMap<String, Runnable> f;
    public Handler g;

    public class a implements Runnable {
        public final /* synthetic */ InnerSendEventMessage a;
        public final /* synthetic */ InnerBaseMgr b;

        /* JADX INFO: renamed from: com.tp.adx.sdk.InnerBaseMgr$a$a, reason: collision with other inner class name */
        public class RunnableC0639a implements Runnable {
            public final /* synthetic */ a a;

            public RunnableC0639a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                TPInnerAdListener r0 = this.a.b.e;
                if (r0 == null) goto L6;
                q.a(1003, "load failed", r0);
                return;
            }
        }

        public a(InnerBaseMgr r1, InnerSendEventMessage r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerSendEventMessage r0 = this.a;
            if (r0 == null) goto L5;
            this.b.a(r0.getRequestId());
            this.a.sendLoadAdNetworkEnd(3);
        L5:
            InnerTaskManager.getInstance().runOnMainThread(new RunnableC0639a(this));
        }
    }

    public InnerBaseMgr(String r1, String r2) {
        this.c = r2;
        this.b = r1;
        this.g = InnerTaskManager.getInstance().getThreadHandler();
        this.f = new HashMap();
    }

    public void a(InnerSendEventMessage r5) {
        a r0 = new a(this, r5);
        this.g.postDelayed(r0, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        this.f.put(r5.getRequestId(), r0);
    }

    public synchronized void a(String r3) {
        monitor-enter(this);
        Runnable r0 = this.f.get(r3);     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        this.g.removeCallbacks(r0);     // Catch: Throwable -> L9
    L6:
        this.f.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public boolean a(TPPayloadInfo.SeatBid.Bid r8) {
        if (r8 != null) goto L7;
        InnerLog.d("maybe payload is c data");
        return false;
    L7:
        if (r8.getExp() <= 0) goto L15;
        r8.setEndTime(this.d + ((long) (r8.getExp() * 1000)));
        if (r8.getEndTime() != 0) goto L12;
        return false;
    L12:
        if (r8.getEndTime() >= (System.currentTimeMillis() + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL)) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    public Object getBidCn() {
        return this.a;
    }

    public TPInnerNativeAd getNativeAd() {
        return null;
    }

    public abstract void loadAd();

    public void registerView(ViewGroup r1, List<View> r2, TPInnerNativeAd r3, boolean r4) {
    }

    public void setAdListener(TPInnerAdListener r1) {
        this.e = r1;
    }

    public void setAdOption(TPAdOptions r3) {
        this.d = r3.getPayloadStartTime();
    }
}
