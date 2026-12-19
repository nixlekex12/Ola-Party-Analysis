package com.tp.adx.sdk.tracking;

import com.tp.adx.common.e;
import com.tp.adx.common.o;
import com.tp.adx.common.p;
import com.tp.adx.sdk.util.InnerLog;

/* JADX INFO: loaded from: classes4.dex */
public class InnerTrackingManager {
    public static InnerTrackingManager a;

    public interface InnerTrackingListener {
        void onFailed(int r1, String r2);

        void onSuccess(String r1);
    }

    public class a implements e.a {
        public final /* synthetic */ InnerTrackingListener a;

        public a(InnerTrackingManager r1, InnerTrackingListener r2) {
            this.a = r2;
        }

        public void a(Object r2) {
            this.a.onSuccess((String) r2);
        }
    }

    public InnerTrackingManager() {
    }

    public static synchronized InnerTrackingManager getInstance() {
        monitor-enter(InnerTrackingManager.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L15;
        monitor-enter(InnerTrackingManager.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (a != null) goto L10;
        a = new InnerTrackingManager();     // Catch: Throwable -> L12
    L10:
        monitor-exit(InnerTrackingManager.class);     // Catch: Throwable -> L12
    L15:
        InnerTrackingManager r1 = a;     // Catch: Throwable -> L18
        monitor-exit(InnerTrackingManager.class);
        return r1;
    }

    public synchronized void innerTracking(String r3, InnerTrackingListener r4) {
        monitor-enter(this);
        if (r3 == null) goto L14;
    L17:
        th = move-exception;
        throw th;
    L5:
        if (r3.length() <= 0) goto L14;
        InnerLog.v("InnerTrackingManager innerTracking send url:" + r3);     // Catch: Throwable -> L17
        if (p.a != null) goto L10;
        p.a = new p();     // Catch: Throwable -> L17
    L10:
        p r0 = p.a;     // Catch: Throwable -> L17
        a r1 = new a(this, r4);     // Catch: Throwable -> L17
        r0.getClass();     // Catch: Throwable -> L17
        o r5 = new o(r3);     // Catch: Throwable -> L17
        r5.a = r1;     // Catch: Throwable -> L17
        r5.f();     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L14:
        r4.onFailed(2, "url is null");     // Catch: Throwable -> L17
        monitor-exit(this);
    }
}
