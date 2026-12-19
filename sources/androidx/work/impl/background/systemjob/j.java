package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.p;
import androidx.work.impl.model.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class j implements androidx.work.impl.e {
    private static final String f = null;
    private final Context a;
    private final JobScheduler b;
    private final androidx.work.impl.j c;
    private final i d;

    static {
        f = androidx.work.j.f("SystemJobScheduler");
    }

    public j(@NonNull Context r3, @NonNull androidx.work.impl.j r4) {
        this(r3, r4, (JobScheduler) r3.getSystemService("jobscheduler"), new i(r3));
    }

    @VisibleForTesting
    public j(Context r1, androidx.work.impl.j r2, JobScheduler r3, i r4) {
        this.a = r1;
        this.c = r2;
        this.b = r3;
        this.d = r4;
    }

    public static void a(@NonNull Context r2) {
        JobScheduler r0 = (JobScheduler) r2.getSystemService("jobscheduler");
        if (r0 == null) goto L12;
        List<JobInfo> r3 = g(r2, r0);
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == true) goto L15;
        Iterator<JobInfo> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L16;
        c(r0, r4.next().getId());
        goto L10
    L16:
        return;
    L15:
        return;
    }

    private static void c(@NonNull JobScheduler r6, int r7) {
        r6.cancel(r7);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        androidx.work.j.c().b(f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(r7)}), new Throwable[]{th});
    }

    @Nullable
    private static List<Integer> f(@NonNull Context r2, @NonNull JobScheduler r3, @NonNull String r4) {
        List<JobInfo> r5 = g(r2, r3);
        if (r5 != null) goto L6;
        return null;
    L6:
        ArrayList r6 = new ArrayList(2);
        Iterator<JobInfo> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L12;
        JobInfo r0 = r7.next();
        if (r4.equals(h(r0)) == false) goto L8;
        r6.add(Integer.valueOf(r0.getId()));
        goto L8
    L12:
        return r6;
    }

    @Nullable
    private static List<JobInfo> g(@NonNull Context r5, @NonNull JobScheduler r6) {
        List<JobInfo> r7 = r6.getAllPendingJobs();     // Catch: Throwable -> L5
    L7:
        if (r7 != null) goto L9;
        return null;
    L9:
        ArrayList r0 = new ArrayList(r7.size());
        ComponentName r1 = new ComponentName(r5, SystemJobService.class);
        Iterator<JobInfo> r8 = r7.iterator();
    L11:
        if (r8.hasNext() == false) goto L15;
        JobInfo r9 = r8.next();
        if (r1.equals(r9.getService()) == false) goto L11;
        r0.add(r9);
        goto L11
    L15:
        return r0;
    L5:
        th = move-exception;
        androidx.work.j.c().b(f, "getAllPendingJobs() is not reliable on this device.", new Throwable[]{th});
        r7 = null;
        goto L7
    }

    @Nullable
    private static String h(@NonNull JobInfo r2) {
        PersistableBundle r3 = r2.getExtras();
        if (r3 != null) goto L11;
        return null;
    L11:
        if (r3.containsKey("EXTRA_WORK_SPEC_ID") == false) goto L13;
        return r3.getString("EXTRA_WORK_SPEC_ID");
    L13:
        return null;
    L14:
        return null;
    }

    public static boolean i(@NonNull Context r7, @NonNull androidx.work.impl.j r8) {
        JobScheduler r0 = (JobScheduler) r7.getSystemService("jobscheduler");
        List<JobInfo> r9 = g(r7, r0);
        List<String> r1 = r8.o().I().c();
        boolean r2 = false;
        if (r9 == null) goto L5;
        int r3 = r9.size();
    L6:
        HashSet r4 = new HashSet(r3);
        if (r9 != null) goto L9;
    L17:
        Iterator<String> r10 = r1.iterator();
    L19:
        if (r10.hasNext() == false) goto L23;
        if (r4.contains(r10.next()) == true) goto L19;
        androidx.work.j.c().a(f, "Reconciling jobs", new Throwable[0]);
        r2 = true;
    L23:
        if (r2 == false) goto L34;
        WorkDatabase r11 = r8.o();
        r11.e();
        q r12 = r11.L();     // Catch: Throwable -> L31
        Iterator<String> r5 = r1.iterator();     // Catch: Throwable -> L31
    L27:
        if (r5.hasNext() == false) goto L29;
        r12.p(r5.next(), -1);     // Catch: Throwable -> L31
        goto L27
    L29:
        r11.A();     // Catch: Throwable -> L31
        r11.i();
    L31:
        th = move-exception;
        r11.i();
        throw th;
    L34:
        return r2;
    L9:
        if (r9.isEmpty() == true) goto L17;
        Iterator<JobInfo> r13 = r9.iterator();
    L12:
        if (r13.hasNext() == false) goto L17;
        JobInfo r6 = r13.next();
        String r14 = h(r6);
        if (TextUtils.isEmpty(r14) == false) goto L15;
        c(r0, r6.getId());
        goto L12
    L15:
        r4.add(r14);
        goto L12
    L5:
        r3 = 0;
        goto L6
    }

    @Override // androidx.work.impl.e
    public boolean b() {
        return true;
    }

    @Override // androidx.work.impl.e
    public void d(@NonNull String r4) {
        List<Integer> r0 = f(this.a, this.b, r4);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L14;
        Iterator<Integer> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        int r2 = r1.next().intValue();
        c(this.b, r2);
        goto L8
    L10:
        this.c.o().I().d(r4);
        return;
    }

    @Override // androidx.work.impl.e
    public void e(@NonNull p... r11) {
        WorkDatabase r0 = this.c.o();
        androidx.work.impl.utils.e r1 = new androidx.work.impl.utils.e(r0);
        int r2 = r11.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L36;
        p r5 = r11[r4];
        r0.e();
        p r6 = r0.L().n(r5.a);     // Catch: Throwable -> L33
        if (r6 != null) goto L10;
        androidx.work.j.c().h(f, "Skipping scheduling " + r5.a + " because it's no longer in the DB", new Throwable[0]);     // Catch: Throwable -> L33
    L12:
        r0.A();     // Catch: Throwable -> L33
        r0.i();
        r4 = r4 + 1;
        goto L3
    L10:
        if (r6.b == WorkInfo.State.ENQUEUED) goto L13;
        androidx.work.j.c().h(f, "Skipping scheduling " + r5.a + " because it is no longer enqueued", new Throwable[0]);     // Catch: Throwable -> L33
        goto L12
    L13:
        androidx.work.impl.model.g r7 = r0.I().b(r5.a);     // Catch: Throwable -> L33
        if (r7 == null) goto L16;
        int r8 = r7.b;     // Catch: Throwable -> L33
    L17:
        if (r7 != null) goto L19;
        this.c.o().I().a(new androidx.work.impl.model.g(r5.a, r8));     // Catch: Throwable -> L33
    L19:
        j(r5, r8);     // Catch: Throwable -> L33
        if (Build.VERSION.SDK_INT != 23) goto L12;
        List<Integer> r9 = f(this.a, this.b, r5.a);     // Catch: Throwable -> L33
        if (r9 == null) goto L12;
        int r10 = r9.indexOf(Integer.valueOf(r8));     // Catch: Throwable -> L33
        if (r10 < 0) goto L27;
        r9.remove(r10);     // Catch: Throwable -> L33
    L27:
        if (r9.isEmpty() == true) goto L29;
        int r12 = r9.get(0).intValue();     // Catch: Throwable -> L33
    L30:
        j(r5, r12);     // Catch: Throwable -> L33
        goto L12
    L29:
        r12 = r1.d(this.c.i().i(), this.c.i().g());     // Catch: Throwable -> L33
        goto L30
    L16:
        r8 = r1.d(this.c.i().i(), this.c.i().g());     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        r0.i();
        throw th;
    }

    @VisibleForTesting
    public void j(p r9, int r10) {
        JobInfo r0 = this.d.a(r9, r10);
        androidx.work.j r1 = androidx.work.j.c();
        String r2 = f;
        r1.a(r2, String.format("Scheduling work ID %s Job ID %s", new Object[]{r9.a, Integer.valueOf(r10)}), new Throwable[0]);
    L14:
        e = move-exception;
        List<JobInfo> r11 = g(this.a, this.b);
        if (r11 == null) goto L18;
        int r12 = r11.size();
    L19:
        String r13 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", new Object[]{Integer.valueOf(r12), Integer.valueOf(this.c.o().L().m().size()), Integer.valueOf(this.c.i().h())});
        androidx.work.j.c().b(f, r13, new Throwable[0]);
        throw new IllegalStateException(r13, e);
    L18:
        r12 = 0;
    L11:
        th = move-exception;
        androidx.work.j.c().b(f, String.format("Unable to schedule %s", new Object[]{r9}), new Throwable[]{th});
        return;
    L4:
        if (this.b.schedule(r0) != 0) goto L23;
        androidx.work.j.c().h(r2, String.format("Unable to schedule work ID %s", new Object[]{r9.a}), new Throwable[0]);     // Catch: Throwable -> L11 IllegalStateException -> L14
        if (r9.q == true) goto L8;
        return;
    L8:
        if (r9.r != OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) goto L25;
        r9.q = false;     // Catch: Throwable -> L11 IllegalStateException -> L14
        androidx.work.j.c().a(r2, String.format("Scheduling a non-expedited job (work ID %s)", new Object[]{r9.a}), new Throwable[0]);     // Catch: Throwable -> L11 IllegalStateException -> L14
        j(r9, r10);     // Catch: Throwable -> L11 IllegalStateException -> L14
    L26:
        return;
    L25:
        return;
    }
}
