package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.BuildCompat;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ForceStopRunnable implements Runnable {
    private static final String d = null;
    private static final long f = 0;
    private final Context a;
    private final androidx.work.impl.j b;
    private int c;

    @RestrictTo
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String a = null;

        static {
            a = androidx.work.j.f("ForceStopRunnable$Rcvr");
        }

        public BroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context r4, @Nullable Intent r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if ("ACTION_FORCE_STOP_RESCHEDULE".equals(r5.getAction()) == false) goto L8;
            androidx.work.j.c().g(a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(r4);
            return;
        }
    }

    static {
        d = androidx.work.j.f("ForceStopRunnable");
        f = TimeUnit.DAYS.toMillis(3650);
    }

    public ForceStopRunnable(@NonNull Context r1, @NonNull androidx.work.impl.j r2) {
        this.a = r1.getApplicationContext();
        this.b = r2;
        this.c = 0;
    }

    @VisibleForTesting
    static Intent c(Context r3) {
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName(r3, BroadcastReceiver.class));
        r0.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return r0;
    }

    private static PendingIntent d(Context r2, int r3) {
        return PendingIntent.getBroadcast(r2, -1, c(r2), r3);
    }

    @SuppressLint({"ClassVerificationFailure"})
    static void g(Context r5) {
        AlarmManager r0 = (AlarmManager) r5.getSystemService("alarm");
        if (BuildCompat.c() == false) goto L5;
        int r1 = 167772160;
    L6:
        PendingIntent r6 = d(r5, r1);
        long r2 = System.currentTimeMillis() + f;
        if (r0 == null) goto L10;
        r0.setExact(0, r2, r6);
        return;
    L10:
        return;
    L5:
        r1 = 134217728;
        goto L6
    }

    @VisibleForTesting
    public boolean a() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        boolean r0 = androidx.work.impl.background.systemjob.j.i(this.a, this.b);
    L6:
        WorkDatabase r2 = this.b.o();
        androidx.work.impl.model.q r3 = r2.L();
        androidx.work.impl.model.n r4 = r2.K();
        r2.e();
        List<androidx.work.impl.model.p> r5 = r3.t();     // Catch: Throwable -> L24
        if (r5 != null) goto L10;
    L12:
        boolean r7 = false;
    L13:
        if (r7 == false) goto L18;
        Iterator<androidx.work.impl.model.p> r6 = r5.iterator();     // Catch: Throwable -> L24
    L16:
        if (r6.hasNext() == false) goto L18;
        androidx.work.impl.model.p r8 = r6.next();     // Catch: Throwable -> L24
        r3.a(WorkInfo.State.ENQUEUED, new String[]{r8.a});     // Catch: Throwable -> L24
        r3.p(r8.a, -1);     // Catch: Throwable -> L24
    L18:
        r4.e();     // Catch: Throwable -> L24
        r2.A();     // Catch: Throwable -> L24
        r2.i();
        if (r7 == true) goto L22;
        if (r0 == true) goto L22;
        return false;
    L22:
        return true;
    L10:
        if (r5.isEmpty() == true) goto L12;
        r7 = true;
    L24:
        th = move-exception;
        r2.i();
        throw th;
    L5:
        r0 = false;
        goto L6
    }

    @VisibleForTesting
    public void b() {
        boolean r0 = a();
        if (h() == false) goto L6;
        androidx.work.j.c().a(d, "Rescheduling Workers.", new Throwable[0]);
        this.b.s();
        this.b.l().c(false);
        return;
    L6:
        if (e() == false) goto L8;
        androidx.work.j.c().a(d, "Application was force-stopped, rescheduling.", new Throwable[0]);
        this.b.s();
        return;
    L8:
        if (r0 == false) goto L13;
        androidx.work.j.c().a(d, "Found unfinished work, scheduling it.", new Throwable[0]);
        androidx.work.impl.f.b(this.b.i(), this.b.o(), this.b.n());
        return;
    }

    @SuppressLint({"ClassVerificationFailure"})
    @VisibleForTesting
    public boolean e() {
        int r0 = 536870912;
    L27:
        e = move-exception;
        androidx.work.j.c().h(d, "Ignoring exception", new Throwable[]{e});
        return true;
    L4:
        if (BuildCompat.c() == false) goto L6;
        r0 = 570425344;
    L6:
        PendingIntent r1 = d(this.a, r0);     // Catch: IllegalArgumentException -> L25 Throwable -> L27
        if (Build.VERSION.SDK_INT < 30) goto L21;
        if (r1 == null) goto L10;
        r1.cancel();     // Catch: IllegalArgumentException -> L25 Throwable -> L27
    L10:
        List r2 = c.a((ActivityManager) this.a.getSystemService("activity"), null, 0, 0);     // Catch: IllegalArgumentException -> L25 Throwable -> L27
        if (r2 != null) goto L13;
    L24:
        return false;
    L13:
        if (r2.isEmpty() == true) goto L24;
        int r3 = 0;
    L16:
        if (r3 >= r2.size()) goto L24;
        if (d.a((ApplicationExitInfo) r2.get(r3)) == 10) goto L19;
        r3 = r3 + 1;     // Catch: IllegalArgumentException -> L25 Throwable -> L27
        goto L16
    L19:
        return true;
    L21:
        if (r1 != null) goto L24;
        g(this.a);     // Catch: IllegalArgumentException -> L25 Throwable -> L27
        return true;
    }

    @VisibleForTesting
    public boolean f() {
        androidx.work.a r0 = this.b.i();
        if (TextUtils.isEmpty(r0.c()) == false) goto L6;
        androidx.work.j.c().a(d, "The default process name was not specified.", new Throwable[0]);
        return true;
    L6:
        boolean r1 = i.b(this.a, r0);
        androidx.work.j.c().a(d, String.format("Is default app process = %s", new Object[]{Boolean.valueOf(r1)}), new Throwable[0]);
        return r1;
    }

    @VisibleForTesting
    boolean h() {
        return this.b.l().a();
    }

    @VisibleForTesting
    public void i(long r1) {
        Thread.sleep(r1);     // Catch: InterruptedException -> L4
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
    L30:
        th = move-exception;
        this.b.r();
        throw th;
    L3:
        if (f() == true) goto L6;
        this.b.r();
        return;
    L6:
        androidx.work.impl.i.e(this.a);     // Catch: Throwable -> L30
        androidx.work.j.c().a(d, "Performing cleanup operations.", new Throwable[0]);     // Catch: Throwable -> L30
        b();     // Catch: SQLiteAccessPermException -> L9 SQLiteConstraintException -> L11 Throwable -> L13 SQLiteDatabaseLockedException -> L15 SQLiteDatabaseCorruptException -> L17 SQLiteCantOpenDatabaseException -> L19 Throwable -> L30
    L25:
        this.b.r();
        return;
    L13:
        e = move-exception;
        int r1 = this.c + 1;     // Catch: Throwable -> L30
        this.c = r1;     // Catch: Throwable -> L30
        if (r1 >= 3) goto L22;
        long r4 = ((long) r1) * 300;     // Catch: Throwable -> L30
        androidx.work.j.c().a(d, String.format("Retrying after %s", new Object[]{Long.valueOf(r4)}), new Throwable[]{e});     // Catch: Throwable -> L30
        i(((long) this.c) * 300);     // Catch: Throwable -> L30
        goto L6
    L22:
        androidx.work.j r5 = androidx.work.j.c();     // Catch: Throwable -> L30
        String r6 = d;     // Catch: Throwable -> L30
        r5.b(r6, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", new Throwable[]{e});     // Catch: Throwable -> L30
        IllegalStateException r7 = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);     // Catch: Throwable -> L30
        androidx.work.g r0 = this.b.i().d();     // Catch: Throwable -> L30
        if (r0 == null) goto L27;
        androidx.work.j.c().a(r6, "Routing exception to the specified exception handler", new Throwable[]{r7});     // Catch: Throwable -> L30
        r0.a(r7);     // Catch: Throwable -> L30
        goto L25
    L27:
        throw r7;     // Catch: Throwable -> L30
    }
}
