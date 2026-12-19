package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class w {
    final Context a;
    final String b;
    int c;
    final v d;
    final v.c e;

    @Nullable
    s f;
    final Executor g;
    final r h;
    final AtomicBoolean i;
    final ServiceConnection j;
    final Runnable k;
    final Runnable l;

    class a extends r.a {
        final /* synthetic */ w a;

        /* JADX INFO: renamed from: androidx.room.w$a$a, reason: collision with other inner class name */
        class RunnableC0087a implements Runnable {
            final /* synthetic */ String[] a;
            final /* synthetic */ a b;

            RunnableC0087a(a r1, String[] r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.d.f(this.a);
            }
        }

        a(w r1) {
            this.a = r1;
        }

        @Override // androidx.room.r
        public void f(String[] r3) {
            this.a.g.execute(new RunnableC0087a(this, r3));
        }
    }

    class b implements ServiceConnection {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r1, IBinder r2) {
            w r3 = this.a;
            r3.f = s.a.Z(r2);
            w r4 = this.a;
            r4.g.execute(r4.k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r2) {
            w r3 = this.a;
            r3.g.execute(r3.l);
            this.a.f = null;
        }
    }

    class c implements Runnable {
        final /* synthetic */ w a;

        c(w r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w r0 = this.a;     // Catch: RemoteException -> L6
            s r1 = r0.f;     // Catch: RemoteException -> L6
            if (r1 == null) goto L11;
            r0.c = r1.J(r0.h, r0.b);     // Catch: RemoteException -> L6
            w r2 = this.a;     // Catch: RemoteException -> L6
            r2.d.a(r2.e);     // Catch: RemoteException -> L6
            return;
        L11:
            return;
        L6:
            e = move-exception;
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }

    class d implements Runnable {
        final /* synthetic */ w a;

        d(w r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w r0 = this.a;
            r0.d.i(r0.e);
        }
    }

    class e extends v.c {
        final /* synthetic */ w b;

        e(w r1, String[] r2) {
            this.b = r1;
            super(r2);
        }

        @Override // androidx.room.v.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.v.c
        public void b(@NonNull Set<String> r4) {
            if (this.b.i.get() == false) goto L12;
            return;
        L12:
            w r0 = this.b;     // Catch: RemoteException -> L9
            s r1 = r0.f;     // Catch: RemoteException -> L9
            if (r1 == null) goto L14;
            r1.G(r0.c, (String[]) r4.toArray(new String[0]));     // Catch: RemoteException -> L9
            return;
        L14:
            return;
        L9:
            e = move-exception;
            Log.w("ROOM", "Cannot broadcast invalidation", e);
        }
    }

    w(Context r4, String r5, Intent r6, v r7, Executor r8) {
        this.h = new a(this);
        this.i = new AtomicBoolean(false);
        b r0 = new b(this);
        this.j = r0;
        this.k = new c(this);
        this.l = new d(this);
        Context r9 = r4.getApplicationContext();
        this.a = r9;
        this.b = r5;
        this.d = r7;
        this.g = r8;
        this.e = new e(this, (String[]) r7.a.keySet().toArray(new String[0]));
        r9.bindService(r6, r0, 1);
    }
}
