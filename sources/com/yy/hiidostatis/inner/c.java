package com.yy.hiidostatis.inner;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static final Object d = null;
    private static Handler e;
    private InterfaceC1015c a;
    private b b;
    private d c;

    static /* synthetic */ class a {
    }

    private class b extends BroadcastReceiver {
        final /* synthetic */ c a;

        private b(c r1) {
            this.a = r1;
        }

        /* synthetic */ b(c r1, a r2) {
            this(r1);
        }

        public void a(Context r4) {
            com.yy.hiidostatis.inner.util.log.c.b(this, "ConnectionChangeReceiver registerReceiver", new Object[0]);     // Catch: Throwable -> L5
            r4.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));     // Catch: Throwable -> L5
            return;
        L5:
            com.yy.hiidostatis.inner.util.log.c.y(this, "ConnectionChangeReceiver registerReceiver failure", new Object[0]);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            if (r3.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") == true) goto L5;
            return;
        L5:
            if (c.a(this.a) == null) goto L9;
            com.yy.hiidostatis.inner.util.log.c.x(this, "ConnectionChangeReceiver onReceive .flush cache", new Object[0]);
            c.a(this.a).a(r2);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.inner.c$c, reason: collision with other inner class name */
    public interface InterfaceC1015c {
        void a(Context r1);
    }

    private class d {
        private com.yy.hiidostatis.inner.util.b a;
        private com.yy.hiidostatis.inner.util.b.InterfaceC1017b b;
        private long c;
        final /* synthetic */ c d;

        class a implements com.yy.hiidostatis.inner.util.b.InterfaceC1017b {
            final /* synthetic */ Context a;
            final /* synthetic */ d b;

            a(d r1, Context r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiidostatis.inner.util.b.InterfaceC1017b
            public void a(int r4) {
                if (c.a(this.b.d) == null) goto L6;
                com.yy.hiidostatis.inner.util.log.c.b(this, "ReportTimer. flush cache. %d times", new Object[]{Integer.valueOf(r4 + 1)});
                c.a(this.b.d).a(this.a);
                return;
            }
        }

        private d(c r3) {
            this.d = r3;
            this.c = 1800000;
        }

        /* synthetic */ d(c r1, a r2) {
            this(r1);
        }

        public void a(Handler r8, Context r9, Long r10) {
        L14:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
            return;
        L4:
            if (this.a == null) goto L6;
            return;
        L6:
            if (r10 != null) goto L8;
        L12:
            this.a = new com.yy.hiidostatis.inner.util.b(r8, 0, this.c, true);     // Catch: Throwable -> L14
            a r11 = new a(this, r9);     // Catch: Throwable -> L14
            this.b = r11;     // Catch: Throwable -> L14
            this.a.b(r11);     // Catch: Throwable -> L14
            this.a.c(this.c);     // Catch: Throwable -> L14
            com.yy.hiidostatis.inner.util.log.c.a("ReportTimer start. interval:%d ms", new Object[]{Long.valueOf(this.c)});     // Catch: Throwable -> L14
            return;
        L8:
            if (r10.longValue() < 60000) goto L12;
            if (r10.longValue() > 3600000) goto L12;
            this.c = r10.longValue();     // Catch: Throwable -> L14
            goto L12
        }

        public void b(Context r3) {
            if (this.a != null) goto L11;
            return;
        L11:
            com.yy.hiidostatis.inner.util.log.c.a("ReportTimer stop.", new Object[0]);     // Catch: Throwable -> L8
            this.a.d();     // Catch: Throwable -> L8
            this.a = null;     // Catch: Throwable -> L8
            this.b = null;     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
        }
    }

    static {
        d = new Object();
        e = new Handler(Looper.getMainLooper());
    }

    public c() {
        this.c = new d(this, null);
    }

    static /* synthetic */ InterfaceC1015c a(c r0) {
        return r0.a;
    }

    public void b(Context r4) {
        if ((r4 instanceof Application) == true) goto L7;
        r4 = r4.getApplicationContext();
    L7:
        if (this.b != null) goto L18;
        Object r0 = d;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (this.b != null) goto L13;
        b r1 = new b(this, null);     // Catch: Throwable -> L15
        this.b = r1;     // Catch: Throwable -> L15
        r1.a(r4);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    }

    public void c(InterfaceC1015c r1) {
        this.a = r1;
    }

    public void d(Context r3, Long r4) {
        this.c.a(e, r3, r4);
    }

    public void e(Context r2) {
        this.c.b(r2);
    }
}
