package tv.athena.live.component.business.report.cache;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    private HashMap<Long, d> a;
    private boolean b;
    private Handler c;
    private Runnable d;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.a);
            c.b(this.a, false);
        }
    }

    public c() {
        this.a = new HashMap();
        this.c = new Handler();
        this.d = new a(this);
    }

    static /* synthetic */ void a(c r0) {
        r0.d();
    }

    static /* synthetic */ boolean b(c r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    private synchronized void d() {
        monitor-enter(this);
        long r0 = System.currentTimeMillis() - tv.athena.live.component.business.report.cache.a.a;     // Catch: Throwable -> L10
        Iterator<d> r2 = this.a.values().iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L7;
        r2.next().b(r0);     // Catch: Throwable -> L10
        goto L5
    L7:
        tv.athena.live.utils.a.f("AudioCacheService", "after discardExpiredData, cached size: " + tv.athena.live.component.business.report.cache.a.b);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void h() {
        if (this.b == false) goto L5;
        return;
    L5:
        this.c.postDelayed(this.d, tv.athena.live.component.business.report.cache.a.a);
        this.b = true;
    }

    public void c(Long r7, byte[] r8, long r9) {
        d r0 = this.a.get(r7);
        if (r0 != null) goto L12;
        r0 = new d();
        monitor-enter(this);
        this.a.put(r7, r0);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        tv.athena.live.utils.a.f("RoomCachedAudio", "cache user " + r7);
    L9:
        th = move-exception;
        throw th;
    L12:
        if (r8 != null) goto L14;
        return;
    L14:
        if (r8.length <= 0) goto L20;
        long r2 = System.currentTimeMillis();
        r0.b(r2 - tv.athena.live.component.business.report.cache.a.a);
        r0.a(r8, r2, r9);
        h();
        return;
    }

    public synchronized HashMap<Long, byte[]> e(long r5) {
        monitor-enter(this);
        HashMap<Long, byte[]> r0 = new HashMap();     // Catch: Throwable -> L12
        Iterator<Map.Entry<Long, d>> r1 = this.a.entrySet().iterator();     // Catch: Throwable -> L12
    L5:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<Long, d> r2 = r1.next();     // Catch: Throwable -> L12
        byte[] r3 = r2.getValue().d(r5);     // Catch: Throwable -> L12
        if (r3 == null) goto L5;
        r0.put(r2.getKey(), r3);     // Catch: Throwable -> L12
        goto L5
    L10:
        monitor-exit(this);
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    public byte[] f(long r2, long r4) {
        d r3 = this.a.get(Long.valueOf(r2));
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.d(r4);
    }

    public void g() {
        this.c.removeCallbacks(this.d);
        this.b = false;
    }
}
