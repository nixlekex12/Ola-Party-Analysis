package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    static final Object i = null;
    static final HashMap<ComponentName, h> j = null;
    b a;
    h b;
    a c;
    boolean d;
    boolean f;
    boolean g;
    final ArrayList<d> h;

    final class a extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ JobIntentService a;

        a(JobIntentService r1) {
            this.a = r1;
        }

        protected Void a(Void... r3) {
        L2:
            e r4 = this.a.a();
            if (r4 == null) goto L5;
            this.a.e(r4.getIntent());
            r4.a();
            goto L2
        L5:
            return null;
        }

        protected void b(Void r1) {
            this.a.g();
        }

        protected void c(Void r1) {
            this.a.g();
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onCancelled(Void r1) {
            b(r1);
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ void onPostExecute(Void r1) {
            c(r1);
        }
    }

    interface b {
        IBinder a();

        e b();
    }

    static final class c extends h {
        private final Context d;
        private final PowerManager.WakeLock e;
        private final PowerManager.WakeLock f;
        boolean g;
        boolean h;

        c(Context r4, ComponentName r5) {
            super(r5);
            this.d = r4.getApplicationContext();
            PowerManager r6 = (PowerManager) r4.getSystemService("power");
            PowerManager.WakeLock r0 = r6.newWakeLock(1, r5.getClassName() + ":launch");
            this.e = r0;
            r0.setReferenceCounted(false);
            PowerManager.WakeLock r7 = r6.newWakeLock(1, r5.getClassName() + ":run");
            this.f = r7;
            r7.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.h
        public void b() {
            monitor-enter(this);
        L11:
            th = move-exception;
            throw th;
        L4:
            if (this.h == true) goto L6;
        L9:
            monitor-exit(this);     // Catch: Throwable -> L11
            return;
        L6:
            if (this.g == false) goto L8;
            this.e.acquire(60000);     // Catch: Throwable -> L11
        L8:
            this.h = false;     // Catch: Throwable -> L11
            this.f.release();     // Catch: Throwable -> L11
            goto L9
        }

        @Override // androidx.core.app.JobIntentService.h
        public void c() {
            monitor-enter(this);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (this.h == true) goto L6;
            this.h = true;     // Catch: Throwable -> L8
            this.f.acquire(600000);     // Catch: Throwable -> L8
            this.e.release();     // Catch: Throwable -> L8
        L6:
            monitor-exit(this);     // Catch: Throwable -> L8
        }

        @Override // androidx.core.app.JobIntentService.h
        public void d() {
            monitor-enter(this);
            this.g = false;     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    final class d implements e {
        final Intent a;
        final int b;
        final /* synthetic */ JobIntentService c;

        d(JobIntentService r1, Intent r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // androidx.core.app.JobIntentService.e
        public void a() {
            this.c.stopSelf(this.b);
        }

        @Override // androidx.core.app.JobIntentService.e
        public Intent getIntent() {
            return this.a;
        }
    }

    interface e {
        void a();

        Intent getIntent();
    }

    @RequiresApi
    static final class f extends JobServiceEngine implements b {
        final JobIntentService a;
        final Object b;
        JobParameters c;

        final class a implements e {
            final JobWorkItem a;
            final /* synthetic */ f b;

            a(f r1, JobWorkItem r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // androidx.core.app.JobIntentService.e
            public void a() {
                Object r0 = this.b.b;
                monitor-enter(r0);
                JobParameters r1 = this.b.c;     // Catch: Throwable -> L9
                if (r1 == null) goto L7;
                p.a(r1, this.a);     // Catch: Throwable -> L9
            L7:
                monitor-exit(r0);     // Catch: Throwable -> L9
                return;
            L9:
                th = move-exception;
                throw th;
            }

            @Override // androidx.core.app.JobIntentService.e
            public Intent getIntent() {
                return o.a(this.a);
            }
        }

        f(JobIntentService r2) {
            super(r2);
            this.b = new Object();
            this.a = r2;
        }

        @Override // androidx.core.app.JobIntentService.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.b
        public e b() {
            Object r0 = this.b;
            monitor-enter(r0);
            JobParameters r1 = this.c;     // Catch: Throwable -> L14
            if (r1 != null) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return null;
        L8:
            JobWorkItem r2 = n.a(r1);     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
            if (r2 == null) goto L13;
            o.a(r2).setExtrasClassLoader(this.a.getClassLoader());
            return new a(this, r2);
        L13:
            return null;
        L14:
            th = move-exception;
            throw th;
        }

        public boolean onStartJob(JobParameters r2) {
            this.c = r2;
            this.a.c(false);
            return true;
        }

        public boolean onStopJob(JobParameters r3) {
            boolean r4 = this.a.b();
            Object r0 = this.b;
            monitor-enter(r0);
            this.c = null;     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return r4;
        L8:
            th = move-exception;
            throw th;
        }
    }

    @RequiresApi
    static final class g extends h {
        private final JobInfo d;
        private final JobScheduler e;

        g(Context r3, ComponentName r4, int r5) {
            super(r4);
            a(r5);
            this.d = new JobInfo.Builder(r5, this.a).setOverrideDeadline(0).build();
            this.e = (JobScheduler) r3.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    static abstract class h {
        final ComponentName a;
        boolean b;
        int c;

        h(ComponentName r1) {
            this.a = r1;
        }

        void a(int r4) {
            if (this.b == true) goto L6;
            this.b = true;
            this.c = r4;
            return;
        L6:
            if (this.c != r4) goto L9;
            return;
        L9:
            throw new IllegalArgumentException("Given job ID " + r4 + " is different than previous " + this.c);
        }

        public void b() {
        }

        public void c() {
        }

        public void d() {
        }
    }

    static {
        i = new Object();
        j = new HashMap();
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        ArrayList<d> r0 = null;
    L6:
        this.h = r0;
        return;
    L5:
        r0 = new ArrayList();
        goto L6
    }

    static h d(Context r3, ComponentName r4, boolean r5, int r6) {
        HashMap<ComponentName, h> r0 = j;
        h r1 = r0.get(r4);
        if (r1 == null) goto L5;
        return r1;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        if (r5 == false) goto L9;
        h r7 = new g(r3, r4, r6);
    L11:
        h r2 = r7;
        r0.put(r4, r2);
        return r2;
    L9:
        throw new IllegalArgumentException("Can't be here without a job id");
    L10:
        r7 = new c(r3, r4);
        goto L11
    }

    e a() {
        b r0 = this.a;
        if (r0 != null) goto L5;
        ArrayList<d> r1 = this.h;
        monitor-enter(r1);
    L16:
        th = move-exception;
        throw th;
    L9:
        if (this.h.size() <= 0) goto L14;
        d r2 = this.h.remove(0);     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        return r2;
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L16
        return null;
    L5:
        return r0.b();
    }

    boolean b() {
        a r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel(this.d);
    L5:
        this.f = true;
        return f();
    }

    void c(boolean r3) {
        if (this.c != null) goto L10;
        this.c = new a(this);
        h r0 = this.b;
        if (r0 == null) goto L8;
        if (r3 == false) goto L8;
        r0.c();
    L8:
        this.c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return;
    }

    protected abstract void e(@NonNull Intent r1);

    public boolean f() {
        return true;
    }

    void g() {
        ArrayList<d> r0 = this.h;
        if (r0 == null) goto L19;
        monitor-enter(r0);
        this.c = null;     // Catch: Throwable -> L16
        ArrayList<d> r1 = this.h;     // Catch: Throwable -> L16
        if (r1 == null) goto L12;
        if (r1.size() <= 0) goto L12;
        c(false);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L12:
        if (this.g == true) goto L14;
        this.b.b();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent r1) {
        b r2 = this.a;
        if (r2 != null) goto L5;
        return null;
    L5:
        return r2.a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT < 26) goto L5;
        this.a = new f(this);
        this.b = null;
        return;
    L5:
        this.a = null;
        this.b = d(this, new ComponentName(this, getClass()), false, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> r0 = this.h;
        if (r0 == null) goto L12;
        monitor-enter(r0);
        this.g = true;     // Catch: Throwable -> L9
        this.b.b();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent r3, int r4, int r5) {
        if (this.h == null) goto L17;
        this.b.d();
        ArrayList<d> r6 = this.h;
        monitor-enter(r6);
        ArrayList<d> r0 = this.h;     // Catch: Throwable -> L14
        if (r3 != null) goto L10;
        r3 = new Intent();     // Catch: Throwable -> L14
    L10:
        r0.add(new d(this, r3, r5));     // Catch: Throwable -> L14
        c(true);     // Catch: Throwable -> L14
        monitor-exit(r6);     // Catch: Throwable -> L14
        return 3;
    L14:
        th = move-exception;
        throw th;
    L17:
        return 2;
    }
}
