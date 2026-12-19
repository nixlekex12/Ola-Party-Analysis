package androidx.work.impl.utils;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.s;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b implements Runnable {
    private static final String c = null;
    private final androidx.work.impl.g a;
    private final androidx.work.impl.c b;

    static {
        c = androidx.work.j.f("EnqueueRunnable");
    }

    public b(@NonNull androidx.work.impl.g r1) {
        this.a = r1;
        this.b = new androidx.work.impl.c();
    }

    private static boolean b(@NonNull androidx.work.impl.g r5) {
        Set<String> r0 = androidx.work.impl.g.l(r5);
        boolean r1 = c(r5.g(), r5.f(), (String[]) r0.toArray(new String[0]), r5.d(), r5.b());
        r5.k();
        return r1;
    }

    private static boolean c(androidx.work.impl.j r19, @NonNull List<? extends androidx.work.q> r20, String[] r21, String r22, ExistingWorkPolicy r23) {
        androidx.work.impl.j r0 = r19;
        String[] r1 = r21;
        long r4 = System.currentTimeMillis();
        WorkDatabase r6 = r19.o();
        if (r1 != null) goto L5;
    L7:
        boolean r9 = false;
    L8:
        if (r9 == false) goto L26;
        int r10 = r1.length;
        int r11 = 0;
        boolean r12 = true;
        boolean r13 = false;
        boolean r14 = false;
    L10:
        if (r11 >= r10) goto L27;
        String r15 = r1[r11];
        androidx.work.impl.model.p r8 = r6.L().n(r15);
        if (r8 == null) goto L13;
        WorkInfo.State r16 = r8.b;
        if (r16 != WorkInfo.State.SUCCEEDED) goto L18;
        boolean r17 = true;
    L19:
        r12 = r12 & r17;
        if (r16 != WorkInfo.State.FAILED) goto L23;
        r14 = true;
    L25:
        r11 = r11 + 1;
        goto L10
    L23:
        if (r16 != WorkInfo.State.CANCELLED) goto L25;
        r13 = true;
        goto L25
    L18:
        r17 = false;
        goto L19
    L13:
        androidx.work.j.c().b(c, String.format("Prerequisite %s doesn't exist; not enqueuing", new Object[]{r15}), new Throwable[0]);
        return false;
    L27:
        boolean r18 = !TextUtils.isEmpty(r22);
        if (r18 == false) goto L31;
        if (r9 == true) goto L31;
        boolean r110 = true;
    L32:
        if (r110 == false) goto L89;
        List<androidx.work.impl.model.p.b> r111 = r6.L().q(r22);
        if (r111.isEmpty() == true) goto L89;
        if (r23 != ExistingWorkPolicy.APPEND) goto L38;
    L56:
        androidx.work.impl.model.b r24 = r6.D();
        List r112 = new ArrayList();
        Iterator<androidx.work.impl.model.p.b> r113 = r111.iterator();
    L58:
        if (r113.hasNext() == false) goto L75;
        androidx.work.impl.model.p.b r7 = r113.next();
        if (r24.d(r7.a) == true) goto L73;
        WorkInfo.State r114 = r7.b;
        if (r114 != WorkInfo.State.SUCCEEDED) goto L64;
        boolean r25 = true;
    L65:
        boolean r26 = r25 & r12;
        if (r114 != WorkInfo.State.FAILED) goto L69;
        r14 = true;
    L71:
        r112.add(r7.a);
        r12 = r26;
        goto L73
    L69:
        if (r114 != WorkInfo.State.CANCELLED) goto L71;
        r13 = true;
        goto L71
    L64:
        r25 = false;
    L73:
        r24 = r24;
        goto L58
    L75:
        if (r23 != ExistingWorkPolicy.APPEND_OR_REPLACE) goto L83;
        if (r13 == true) goto L78;
        if (r14 == false) goto L83;
    L78:
        androidx.work.impl.model.q r3 = r6.L();
        Iterator<androidx.work.impl.model.p.b> r27 = r3.q(r22).iterator();
    L80:
        if (r27.hasNext() == false) goto L82;
        r3.d(r27.next().a);
        goto L80
    L82:
        r112 = Collections.emptyList();
        boolean r5 = false;
        r13 = false;
    L84:
        r1 = (String[]) r112.toArray(r1);
        if (r1.length <= 0) goto L87;
        r9 = true;
    L88:
        r14 = r5;
        goto L89
    L87:
        r9 = false;
    L83:
        r5 = r14;
        goto L84
    L38:
        if (r23 == ExistingWorkPolicy.APPEND_OR_REPLACE) goto L56;
        if (r23 != ExistingWorkPolicy.KEEP) goto L51;
        Iterator<androidx.work.impl.model.p.b> r28 = r111.iterator();
    L44:
        if (r28.hasNext() == false) goto L51;
        WorkInfo.State r115 = r28.next().b;
        if (r115 == WorkInfo.State.ENQUEUED) goto L152;
        if (r115 != WorkInfo.State.RUNNING) goto L44;
        return false;
    L152:
        return false;
    L51:
        a.c(r22, r0, false).run();
        androidx.work.impl.model.q r29 = r6.L();
        Iterator<androidx.work.impl.model.p.b> r116 = r111.iterator();
    L53:
        if (r116.hasNext() == false) goto L55;
        r29.d(r116.next().a);
        goto L53
    L55:
        boolean r30 = true;
    L90:
        Iterator<? extends androidx.work.q> r31 = r20.iterator();
    L92:
        if (r31.hasNext() == false) goto L132;
        androidx.work.q r117 = r31.next();
        androidx.work.impl.model.p r118 = r117.c();
        if (r9 == false) goto L103;
        if (r12 == true) goto L103;
        if (r14 == false) goto L99;
        WorkInfo.State r119 = WorkInfo.State.FAILED;
    L98:
        r118.b = r119;
    L107:
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 23) goto L113;
        if (r32 > 25) goto L113;
    L111:
        g(r118);
    L118:
        if (r118.b != WorkInfo.State.ENQUEUED) goto L120;
        r30 = true;
    L120:
        r6.L().b(r118);
        if (r9 == false) goto L125;
        int r33 = r1.length;
        int r34 = 0;
    L123:
        if (r34 >= r33) goto L125;
        r6.D().a(new androidx.work.impl.model.a(r117.a(), r1[r34]));
        r34 = r34 + 1;
    L125:
        Iterator<String> r2 = r117.b().iterator();
    L127:
        if (r2.hasNext() == false) goto L129;
        r6.M().b(new s(r2.next(), r117.a()));
        goto L127
    L129:
        if (r18 == false) goto L131;
        r6.J().a(new androidx.work.impl.model.j(r22, r117.a()));
    L131:
        r0 = r19;
        r4 = r4;
    L113:
        if (r32 > 22) goto L118;
        if (h(r0, "androidx.work.impl.background.gcm.GcmScheduler") == false) goto L118;
    L99:
        if (r13 == false) goto L101;
        r119 = WorkInfo.State.CANCELLED;
        goto L98
    L101:
        r119 = WorkInfo.State.BLOCKED;
    L103:
        if (r118.d() == true) goto L106;
        r118.n = r4;
        goto L107
    L106:
        r118.n = 0;
        goto L107
    L132:
        return r30;
    L89:
        r30 = false;
    L31:
        r110 = false;
        goto L32
    L26:
        r12 = true;
        r13 = false;
        r14 = false;
        goto L27
    L5:
        if (r1.length <= 0) goto L7;
        r9 = true;
        goto L8
    }

    private static boolean e(@NonNull androidx.work.impl.g r8) {
        List<androidx.work.impl.g> r0 = r8.e();
        boolean r1 = false;
        if (r0 == null) goto L13;
        Iterator<androidx.work.impl.g> r2 = r0.iterator();
        boolean r3 = false;
    L6:
        if (r2.hasNext() == false) goto L11;
        androidx.work.impl.g r4 = r2.next();
        if (r4.j() == false) goto L9;
        androidx.work.j.c().h(c, String.format("Already enqueued work ids (%s).", new Object[]{TextUtils.join(", ", r4.c())}), new Throwable[0]);
        goto L6
    L9:
        r3 = r3 | e(r4);
        goto L6
    L11:
        r1 = r3;
    L13:
        return b(r8) | r1;
    }

    private static void g(androidx.work.impl.model.p r5) {
        androidx.work.b r1 = r5.j;
        String r2 = r5.c;
        if (r2.equals(ConstraintTrackingWorker.class.getName()) == false) goto L5;
        return;
    L5:
        if (r1.f() == false) goto L7;
    L8:
        androidx.work.d.a r3 = new androidx.work.d.a();
        r3.c(r5.e).e("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", r2);
        r5.c = ConstraintTrackingWorker.class.getName();
        r5.e = r3.a();
        return;
    L7:
        if (r1.i() == true) goto L8;
    }

    private static boolean h(@NonNull androidx.work.impl.j r2, @NonNull String r3) {
        Class<?> r4 = Class.forName(r3);     // Catch: ClassNotFoundException -> L11
        Iterator<androidx.work.impl.e> r5 = r2.n().iterator();     // Catch: ClassNotFoundException -> L11
    L5:
        if (r5.hasNext() == false) goto L10;
        if (r4.isAssignableFrom(r5.next().getClass()) == false) goto L5;
        return true;
    L10:
        return false;
    }

    @VisibleForTesting
    public boolean a() {
        WorkDatabase r0 = this.a.g().o();
        r0.e();
        boolean r1 = e(this.a);     // Catch: Throwable -> L6
        r0.A();     // Catch: Throwable -> L6
        r0.i();
        return r1;
    L6:
        th = move-exception;
        r0.i();
        throw th;
    }

    @NonNull
    public androidx.work.l d() {
        return this.b;
    }

    @VisibleForTesting
    public void f() {
        androidx.work.impl.j r0 = this.a.g();
        androidx.work.impl.f.b(r0.i(), r0.o(), r0.n());
    }

    @Override // java.lang.Runnable
    public void run() {
    L10:
        th = move-exception;
        this.b.a(new androidx.work.l.b.a(th));
        return;
    L3:
        if (this.a.h() == true) goto L9;
        if (a() == false) goto L7;
        f.a(this.a.g().h(), RescheduleReceiver.class, true);     // Catch: Throwable -> L10
        f();     // Catch: Throwable -> L10
    L7:
        this.b.a(androidx.work.l.a);     // Catch: Throwable -> L10
        return;
    L9:
        throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", new Object[]{this.a}));     // Catch: Throwable -> L10
    }
}
