package com.yy.appbase.permission.checker;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import androidx.annotation.RequiresPermission;
import com.yy.base.utils.q1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class i implements k {
    private static a a;

    private static class a implements k, com.yy.framework.core.t {
        private volatile boolean a;
        private volatile boolean b;
        private volatile LocationListener c;

        /* JADX INFO: renamed from: com.yy.appbase.permission.checker.i$a$a, reason: collision with other inner class name */
        class RunnableC0753a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0753a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                z.i().p(com.yy.framework.core.e.e, this.a);
            }
        }

        class b implements LocationListener {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location r1) {
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String r1) {
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String r1) {
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(String r1, int r2, Bundle r3) {
            }
        }

        a() {
            this.a = true;
            this.c = new b(this);
            com.yy.base.taskexecutor.u.W(new RunnableC0753a(this));
        }

        @Override // com.yy.appbase.permission.checker.k
        @RequiresPermission
        public synchronized boolean a() throws Throwable {
            monitor-enter(this);
        L21:
            th = move-exception;
            throw th;
        L4:
            if (this.b == false) goto L8;
            boolean r0 = this.a;     // Catch: Throwable -> L21
            monitor-exit(this);
            return r0;
        L8:
            LocationManager r1 = null;
            this.a = true;     // Catch: Throwable -> L11
            r1 = q1.j(com.yy.base.g.b);     // Catch: Throwable -> L11
            r1.requestLocationUpdates("gps", 10000, 10000.0f, this.c);     // Catch: Throwable -> L11
            r1.removeUpdates(this.c);     // Catch: Throwable -> L11
            com.yy.base.logger.m.l("LocationTest", "location true", new Object[0]);     // Catch: Throwable -> L11
        L18:
            this.b = true;     // Catch: Throwable -> L21
            boolean r2 = this.a;     // Catch: Throwable -> L21
            monitor-exit(this);
            return r2;
        L11:
            th = move-exception;
            this.a = false;     // Catch: Throwable -> L21
            if (r1 == null) goto L16;
            r1.removeUpdates(this.c);     // Catch: Throwable -> L21
        L16:
            if (com.yy.base.g.f == false) goto L18;
            com.yy.base.logger.m.e("LocationTest", th);     // Catch: Throwable -> L21
            goto L18
        }

        @Override // com.yy.framework.core.t
        public void notify(y r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.a != com.yy.framework.core.e.e) goto L15;
            Object r4 = r3.b;
            if ((r4 instanceof Boolean) == true) goto L9;
            return;
        L9:
            if (((Boolean) r4).booleanValue() == false) goto L14;
            this.b = false;
            return;
        L14:
            return;
        }
    }

    static {
        a = new a();
    }

    public i(Context r1) {
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        return a.a();
    }
}
