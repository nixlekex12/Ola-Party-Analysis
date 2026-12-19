package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class t {
    private static volatile t d;
    private final c a;

    @GuardedBy
    final Set<com.bumptech.glide.manager.c.a> b;

    @GuardedBy
    private boolean c;

    class a implements com.bumptech.glide.util.f.b<ConnectivityManager> {
        final /* synthetic */ Context a;
        final /* synthetic */ t b;

        a(t r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        public ConnectivityManager a() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }

        @Override // com.bumptech.glide.util.f.b
        public /* bridge */ /* synthetic */ ConnectivityManager get() {
            return a();
        }
    }

    class b implements com.bumptech.glide.manager.c.a {
        final /* synthetic */ t a;

        b(t r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.manager.c.a
        public void a(boolean r4) {
            com.bumptech.glide.util.m.b();
            t r0 = this.a;
            monitor-enter(r0);
            ArrayList r1 = new ArrayList(this.a.b);     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            Iterator r2 = r1.iterator();
        L8:
            if (r2.hasNext() == false) goto L10;
            ((com.bumptech.glide.manager.c.a) r2.next()).a(r4);
            goto L8
        L10:
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    private interface c {
        boolean register();

        void unregister();
    }

    @RequiresApi
    private static final class d implements c {
        boolean a;
        final com.bumptech.glide.manager.c.a b;
        private final com.bumptech.glide.util.f.b<ConnectivityManager> c;
        private final ConnectivityManager.NetworkCallback d;

        class a extends ConnectivityManager.NetworkCallback {
            final /* synthetic */ d a;

            /* JADX INFO: renamed from: com.bumptech.glide.manager.t$d$a$a, reason: collision with other inner class name */
            class RunnableC0172a implements Runnable {
                final /* synthetic */ boolean a;
                final /* synthetic */ a b;

                RunnableC0172a(a r1, boolean r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.b.a(this.a);
                }
            }

            a(d r1) {
                this.a = r1;
            }

            private void b(boolean r2) {
                com.bumptech.glide.util.m.z(new RunnableC0172a(this, r2));
            }

            void a(boolean r3) {
                com.bumptech.glide.util.m.b();
                d r0 = this.a;
                boolean r1 = r0.a;
                r0.a = r3;
                if (r1 == r3) goto L6;
                r0.b.a(r3);
                return;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network r1) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network r1) {
                b(false);
            }
        }

        d(com.bumptech.glide.util.f.b<ConnectivityManager> r2, com.bumptech.glide.manager.c.a r3) {
            this.d = new a(this);
            this.c = r2;
            this.b = r3;
        }

        @Override // com.bumptech.glide.manager.t.c
        @SuppressLint({"MissingPermission"})
        public boolean register() {
            if (androidx.work.impl.constraints.trackers.e.a(this.c.get()) == null) goto L5;
            boolean r0 = true;
        L6:
            this.a = r0;
            androidx.work.impl.constraints.trackers.f.a(this.c.get(), this.d);     // Catch: RuntimeException -> L9
            return true;
        L9:
            e = move-exception;
            if (com.bumptech.glide.util.m.u("ConnectivityMonitor", 5) == false) goto L13;
            Log.w("ConnectivityMonitor", "Failed to register callback", e);
        L13:
            return false;
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.bumptech.glide.manager.t.c
        public void unregister() {
            this.c.get().unregisterNetworkCallback(this.d);
        }
    }

    private static final class e implements c {
        static final Executor g = null;
        final Context a;
        final com.bumptech.glide.manager.c.a b;
        private final com.bumptech.glide.util.f.b<ConnectivityManager> c;
        volatile boolean d;
        volatile boolean e;
        final BroadcastReceiver f;

        class a extends BroadcastReceiver {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NonNull Context r1, Intent r2) {
                this.a.c();
            }
        }

        class b implements Runnable {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e r0 = this.a;
                r0.d = r0.a();
                e r1 = this.a;     // Catch: SecurityException -> L5
                r1.a.registerReceiver(r1.f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));     // Catch: SecurityException -> L5
                this.a.e = true;     // Catch: SecurityException -> L5
                return;
            L5:
                e = move-exception;
                if (com.bumptech.glide.util.m.u("ConnectivityMonitor", 5) == false) goto L9;
                Log.w("ConnectivityMonitor", "Failed to register", e);
            L9:
                this.a.e = false;
            }
        }

        class c implements Runnable {
            final /* synthetic */ e a;

            c(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.e == true) goto L5;
                return;
            L5:
                this.a.e = false;
                e r0 = this.a;
                r0.a.unregisterReceiver(r0.f);
            }
        }

        class d implements Runnable {
            final /* synthetic */ e a;

            d(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean r0 = this.a.d;
                e r1 = this.a;
                r1.d = r1.a();
                if (r0 == this.a.d) goto L6;
                com.bumptech.glide.util.m.u("ConnectivityMonitor", 3);
                e r2 = this.a;
                r2.b(r2.d);
                return;
            }
        }

        /* JADX INFO: renamed from: com.bumptech.glide.manager.t$e$e, reason: collision with other inner class name */
        class RunnableC0173e implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ e b;

            RunnableC0173e(e r1, boolean r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.b.a(this.a);
            }
        }

        static {
            g = AsyncTask.SERIAL_EXECUTOR;
        }

        e(Context r2, com.bumptech.glide.util.f.b<ConnectivityManager> r3, com.bumptech.glide.manager.c.a r4) {
            this.f = new a(this);
            this.a = r2.getApplicationContext();
            this.c = r3;
            this.b = r4;
        }

        @SuppressLint({"MissingPermission"})
        boolean a() {
            NetworkInfo r1 = this.c.get().getActiveNetworkInfo();     // Catch: RuntimeException -> L10
            if (r1 != null) goto L6;
        L8:
            return false;
        L6:
            if (r1.isConnected() == false) goto L8;
            return true;
        L10:
            e = move-exception;
            if (com.bumptech.glide.util.m.u("ConnectivityMonitor", 5) == false) goto L14;
            Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
        L14:
            return true;
        }

        void b(boolean r2) {
            com.bumptech.glide.util.m.z(new RunnableC0173e(this, r2));
        }

        void c() {
            g.execute(new d(this));
        }

        @Override // com.bumptech.glide.manager.t.c
        public boolean register() {
            g.execute(new b(this));
            return true;
        }

        @Override // com.bumptech.glide.manager.t.c
        public void unregister() {
            g.execute(new c(this));
        }
    }

    private t(@NonNull Context r5) {
        this.b = new HashSet();
        com.bumptech.glide.util.f.b r0 = com.bumptech.glide.util.f.a(new a(this, r5));
        b r1 = new b(this);
        if (Build.VERSION.SDK_INT < 24) goto L5;
        c r6 = new d(r0, r1);
    L6:
        this.a = r6;
        return;
    L5:
        r6 = new e(r5, r0, r1);
        goto L6
    }

    static t a(@NonNull Context r2) {
        if (d != null) goto L15;
        monitor-enter(t.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new t(r2.getApplicationContext());     // Catch: Throwable -> L11
    L9:
        monitor-exit(t.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    @GuardedBy
    private void b() {
        if (this.c == false) goto L5;
        return;
    L5:
        if (this.b.isEmpty() == true) goto L10;
        this.c = this.a.register();
        return;
    }

    @GuardedBy
    private void c() {
        if (this.c == true) goto L5;
        return;
    L5:
        if (this.b.isEmpty() == false) goto L10;
        this.a.unregister();
        this.c = false;
        return;
    }

    synchronized void d(com.bumptech.glide.manager.c.a r2) {
        monitor-enter(this);
        this.b.add(r2);     // Catch: Throwable -> L6
        b();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void e(com.bumptech.glide.manager.c.a r2) {
        monitor-enter(this);
        this.b.remove(r2);     // Catch: Throwable -> L6
        c();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
