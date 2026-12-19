package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class SystemJobService extends JobService implements androidx.work.impl.b {
    private static final String c = null;
    private androidx.work.impl.j a;
    private final Map<String, JobParameters> b;

    static {
        c = androidx.work.j.f("SystemJobService");
    }

    public SystemJobService() {
        this.b = new HashMap();
    }

    @Nullable
    private static String a(@NonNull JobParameters r2) {
        PersistableBundle r3 = r2.getExtras();     // Catch: NullPointerException -> L11
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.containsKey("EXTRA_WORK_SPEC_ID") == false) goto L14;
        return r3.getString("EXTRA_WORK_SPEC_ID");
    L14:
        return null;
    L15:
        return null;
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r6, boolean r7) {
        androidx.work.j.c().a(c, String.format("%s executed on JobScheduler", new Object[]{r6}), new Throwable[0]);
        Map<String, JobParameters> r0 = this.b;
        monitor-enter(r0);
        JobParameters r8 = this.b.remove(r6);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r8 == null) goto L14;
        jobFinished(r8, r7);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        androidx.work.impl.j r0 = androidx.work.impl.j.k(getApplicationContext());     // Catch: IllegalStateException -> L5
        this.a = r0;     // Catch: IllegalStateException -> L5
        r0.m().d(this);     // Catch: IllegalStateException -> L5
        return;
    L6:
        if (Application.class.equals(getApplication().getClass()) == false) goto L10;
        androidx.work.j.c().h(c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        return;
    L10:
        throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        androidx.work.impl.j r0 = this.a;
        if (r0 == null) goto L6;
        r0.m().i(this);
        return;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters r9) {
        if (this.a != null) goto L6;
        androidx.work.j.c().a(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
        jobFinished(r9, true);
        return false;
    L6:
        String r0 = a(r9);
        if (TextUtils.isEmpty(r0) == false) goto L10;
        androidx.work.j.c().b(c, "WorkSpec id not found!", new Throwable[0]);
        return false;
    L10:
        Map<String, JobParameters> r3 = this.b;
        monitor-enter(r3);
    L32:
        th = move-exception;
        throw th;
    L13:
        if (this.b.containsKey(r0) == false) goto L17;
        androidx.work.j.c().a(c, String.format("Job is already being executed by SystemJobService: %s", new Object[]{r0}), new Throwable[0]);     // Catch: Throwable -> L32
        monitor-exit(r3);     // Catch: Throwable -> L32
        return false;
    L17:
        androidx.work.j.c().a(c, String.format("onStartJob for %s", new Object[]{r0}), new Throwable[0]);     // Catch: Throwable -> L32
        this.b.put(r0, r9);     // Catch: Throwable -> L32
        monitor-exit(r3);     // Catch: Throwable -> L32
        WorkerParameters.a r2 = null;
        int r4 = Build.VERSION.SDK_INT;
        if (r4 < 24) goto L30;
        r2 = new WorkerParameters.a();
        if (k.a(r9) == null) goto L25;
        r2.b = Arrays.asList(k.a(r9));
    L25:
        if (l.a(r9) == null) goto L28;
        r2.a = Arrays.asList(l.a(r9));
    L28:
        if (r4 < 28) goto L30;
        r2.c = m.a(r9);
    L30:
        this.a.v(r0, r2);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters r7) {
        if (this.a != null) goto L6;
        androidx.work.j.c().a(c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
        return true;
    L6:
        String r8 = a(r7);
        if (TextUtils.isEmpty(r8) == false) goto L10;
        androidx.work.j.c().b(c, "WorkSpec id not found!", new Throwable[0]);
        return false;
    L10:
        androidx.work.j.c().a(c, String.format("onStopJob for %s", new Object[]{r8}), new Throwable[0]);
        Map<String, JobParameters> r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r8);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        this.a.x(r8);
        return !this.a.m().f(r8);
    L16:
        th = move-exception;
        throw th;
    }
}
