package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.l;
import androidx.work.p;
import androidx.work.q;
import com.live.party.R;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class j extends p {
    private static final String j = null;
    private static j k;
    private static j l;
    private static final Object m = null;
    private Context a;
    private androidx.work.a b;
    private WorkDatabase c;
    private androidx.work.impl.utils.taskexecutor.a d;
    private List<e> e;
    private d f;
    private androidx.work.impl.utils.g g;
    private boolean h;
    private BroadcastReceiver.PendingResult i;

    static {
        j = androidx.work.j.f("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    @RestrictTo
    public j(@NonNull Context r3, @NonNull androidx.work.a r4, @NonNull androidx.work.impl.utils.taskexecutor.a r5) {
        this(r3, r4, r5, r3.getResources().getBoolean(R.bool.workmanager_test_configuration));
    }

    @RestrictTo
    public j(@NonNull Context r11, @NonNull androidx.work.a r12, @NonNull androidx.work.impl.utils.taskexecutor.a r13, @NonNull WorkDatabase r14) {
        Context r0 = r11.getApplicationContext();
        androidx.work.j.e(new androidx.work.j.a(r12.j()));
        List<e> r1 = g(r0, r12, r13);
        q(r11, r12, r13, r14, r1, new d(r11, r12, r13, r14, r1));
    }

    @RestrictTo
    public j(@NonNull Context r3, @NonNull androidx.work.a r4, @NonNull androidx.work.impl.utils.taskexecutor.a r5, boolean r6) {
        this(r3, r4, r5, WorkDatabase.C(r3.getApplicationContext(), r5.getBackgroundExecutor(), r6));
    }

    @RestrictTo
    public static void e(@NonNull Context r4, @NonNull androidx.work.a r5) {
        Object r0 = m;
        monitor-enter(r0);
        j r1 = k;     // Catch: Throwable -> L18
        if (r1 != null) goto L7;
    L11:
        if (r1 != null) goto L16;
        Context r6 = r4.getApplicationContext();     // Catch: Throwable -> L18
        if (l != null) goto L15;
        l = new j(r6, r5, new androidx.work.impl.utils.taskexecutor.b(r5.l()));     // Catch: Throwable -> L18
    L15:
        k = l;     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L7:
        if (l == null) goto L11;
        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Nullable
    @RestrictTo
    @Deprecated
    public static j j() {
        Object r0 = m;
        monitor-enter(r0);
        j r1 = k;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        j r2 = l;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    @RestrictTo
    public static j k(@NonNull Context r2) {
        Object r0 = m;
        monitor-enter(r0);
        j r1 = j();     // Catch: Throwable -> L13
        if (r1 != null) goto L11;
        Context r3 = r2.getApplicationContext();     // Catch: Throwable -> L13
        if ((r3 instanceof androidx.work.a.c) == false) goto L10;
        e(r3, ((androidx.work.a.c) r3).a());     // Catch: Throwable -> L13
        r1 = k(r3);     // Catch: Throwable -> L13
        goto L11
    L10:
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r1;
    L13:
        th = move-exception;
        throw th;
    }

    private void q(@NonNull Context r1, @NonNull androidx.work.a r2, @NonNull androidx.work.impl.utils.taskexecutor.a r3, @NonNull WorkDatabase r4, @NonNull List<e> r5, @NonNull d r6) {
        Context r7 = r1.getApplicationContext();
        this.a = r7;
        this.b = r2;
        this.d = r3;
        this.c = r4;
        this.e = r5;
        this.f = r6;
        this.g = new androidx.work.impl.utils.g(r4);
        this.h = false;
        if (Build.VERSION.SDK_INT >= 24) goto L5;
    L9:
        this.d.b(new ForceStopRunnable(r7, this));
        return;
    L5:
        if (androidx.core.content.d.a(r7) == false) goto L9;
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    @Override // androidx.work.p
    @NonNull
    public l a(@NonNull String r2) {
        androidx.work.impl.utils.a r3 = androidx.work.impl.utils.a.d(r2, this);
        this.d.b(r3);
        return r3.e();
    }

    @Override // androidx.work.p
    @NonNull
    public l c(@NonNull List<? extends q> r2) {
        if (r2.isEmpty() == true) goto L7;
        return new g(this, r2).a();
    L7:
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @NonNull
    public l f(@NonNull UUID r2) {
        androidx.work.impl.utils.a r3 = androidx.work.impl.utils.a.b(r2, this);
        this.d.b(r3);
        return r3.e();
    }

    @NonNull
    @RestrictTo
    public List<e> g(@NonNull Context r4, @NonNull androidx.work.a r5, @NonNull androidx.work.impl.utils.taskexecutor.a r6) {
        return Arrays.asList(new e[]{f.a(r4, this), new androidx.work.impl.background.greedy.b(r4, r5, r6, this)});
    }

    @NonNull
    @RestrictTo
    public Context h() {
        return this.a;
    }

    @NonNull
    @RestrictTo
    public androidx.work.a i() {
        return this.b;
    }

    @NonNull
    @RestrictTo
    public androidx.work.impl.utils.g l() {
        return this.g;
    }

    @NonNull
    @RestrictTo
    public d m() {
        return this.f;
    }

    @NonNull
    @RestrictTo
    public List<e> n() {
        return this.e;
    }

    @NonNull
    @RestrictTo
    public WorkDatabase o() {
        return this.c;
    }

    @NonNull
    @RestrictTo
    public androidx.work.impl.utils.taskexecutor.a p() {
        return this.d;
    }

    @RestrictTo
    public void r() {
        Object r0 = m;
        monitor-enter(r0);
        this.h = true;     // Catch: Throwable -> L10
        BroadcastReceiver.PendingResult r1 = this.i;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r1.finish();     // Catch: Throwable -> L10
        this.i = null;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void s() {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        androidx.work.impl.background.systemjob.j.a(h());
    L5:
        o().L().o();
        f.b(i(), o(), n());
    }

    @RestrictTo
    public void t(@NonNull BroadcastReceiver.PendingResult r3) {
        Object r0 = m;
        monitor-enter(r0);
        this.i = r3;     // Catch: Throwable -> L9
        if (this.h == false) goto L7;
        r3.finish();     // Catch: Throwable -> L9
        this.i = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @RestrictTo
    public void u(@NonNull String r2) {
        v(r2, null);
    }

    @RestrictTo
    public void v(@NonNull String r3, @Nullable WorkerParameters.a r4) {
        this.d.b(new androidx.work.impl.utils.k(this, r3, r4));
    }

    @RestrictTo
    public void w(@NonNull String r4) {
        this.d.b(new androidx.work.impl.utils.l(this, r4, true));
    }

    @RestrictTo
    public void x(@NonNull String r4) {
        this.d.b(new androidx.work.impl.utils.l(this, r4, false));
    }
}
