package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.p;
import androidx.work.j;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b implements androidx.work.impl.b {
    private static final String d = null;
    private final Context a;
    private final Map<String, androidx.work.impl.b> b;
    private final Object c;

    static {
        d = j.f("CommandHandler");
    }

    b(@NonNull Context r1) {
        this.a = r1;
        this.b = new HashMap();
        this.c = new Object();
    }

    static Intent a(@NonNull Context r2) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_CONSTRAINTS_CHANGED");
        return r0;
    }

    static Intent b(@NonNull Context r2, @NonNull String r3) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_DELAY_MET");
        r0.putExtra("KEY_WORKSPEC_ID", r3);
        return r0;
    }

    static Intent d(@NonNull Context r2, @NonNull String r3, boolean r4) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_EXECUTION_COMPLETED");
        r0.putExtra("KEY_WORKSPEC_ID", r3);
        r0.putExtra("KEY_NEEDS_RESCHEDULE", r4);
        return r0;
    }

    static Intent e(@NonNull Context r2) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_RESCHEDULE");
        return r0;
    }

    static Intent f(@NonNull Context r2, @NonNull String r3) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_SCHEDULE_WORK");
        r0.putExtra("KEY_WORKSPEC_ID", r3);
        return r0;
    }

    static Intent g(@NonNull Context r2, @NonNull String r3) {
        Intent r0 = new Intent(r2, SystemAlarmService.class);
        r0.setAction("ACTION_STOP_WORK");
        r0.putExtra("KEY_WORKSPEC_ID", r3);
        return r0;
    }

    private void h(@NonNull Intent r5, int r6, @NonNull e r7) {
        j.c().a(d, String.format("Handling constraints changed %s", new Object[]{r5}), new Throwable[0]);
        new c(this.a, r6, r7).a();
    }

    private void i(@NonNull Intent r8, int r9, @NonNull e r10) {
        Bundle r11 = r8.getExtras();
        Object r0 = this.c;
        monitor-enter(r0);
        String r12 = r11.getString("KEY_WORKSPEC_ID");     // Catch: Throwable -> L10
        j r1 = j.c();     // Catch: Throwable -> L10
        String r2 = d;     // Catch: Throwable -> L10
        r1.a(r2, String.format("Handing delay met for %s", new Object[]{r12}), new Throwable[0]);     // Catch: Throwable -> L10
        if (this.b.containsKey(r12) == true) goto L7;
        d r3 = new d(this.a, r9, r12, r10);     // Catch: Throwable -> L10
        this.b.put(r12, r3);     // Catch: Throwable -> L10
        r3.e();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        j.c().a(r2, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", new Object[]{r12}), new Throwable[0]);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private void j(@NonNull Intent r7, int r8) {
        Bundle r0 = r7.getExtras();
        String r1 = r0.getString("KEY_WORKSPEC_ID");
        boolean r2 = r0.getBoolean("KEY_NEEDS_RESCHEDULE");
        j.c().a(d, String.format("Handling onExecutionCompleted %s, %s", new Object[]{r7, Integer.valueOf(r8)}), new Throwable[0]);
        c(r1, r2);
    }

    private void k(@NonNull Intent r5, int r6, @NonNull e r7) {
        j.c().a(d, String.format("Handling reschedule %s, %s", new Object[]{r5, Integer.valueOf(r6)}), new Throwable[0]);
        r7.g().s();
    }

    private void l(@NonNull Intent r11, int r12, @NonNull e r13) {
        String r14 = r11.getExtras().getString("KEY_WORKSPEC_ID");
        j r0 = j.c();
        String r1 = d;
        r0.a(r1, String.format("Handling schedule work for %s", new Object[]{r14}), new Throwable[0]);
        WorkDatabase r2 = r13.g().o();
        r2.e();
        p r3 = r2.L().n(r14);     // Catch: Throwable -> L21
        if (r3 != null) goto L10;
        j.c().h(r1, "Skipping scheduling " + r14 + " because it's no longer in the DB", new Throwable[0]);     // Catch: Throwable -> L21
        r2.i();
        return;
    L10:
        if (r3.b.isFinished() == false) goto L14;
        j.c().h(r1, "Skipping scheduling " + r14 + "because it is finished.", new Throwable[0]);     // Catch: Throwable -> L21
        r2.i();
        return;
    L14:
        long r5 = r3.a();     // Catch: Throwable -> L21
        if (r3.b() == true) goto L17;
        j.c().a(r1, String.format("Setting up Alarms for %s at %s", new Object[]{r14, Long.valueOf(r5)}), new Throwable[0]);     // Catch: Throwable -> L21
        a.c(this.a, r13.g(), r14, r5);     // Catch: Throwable -> L21
    L18:
        r2.A();     // Catch: Throwable -> L21
        r2.i();
        return;
    L17:
        j.c().a(r1, String.format("Opportunistically setting an alarm for %s at %s", new Object[]{r14, Long.valueOf(r5)}), new Throwable[0]);     // Catch: Throwable -> L21
        a.c(this.a, r13.g(), r14, r5);     // Catch: Throwable -> L21
        r13.k(new e.b(r13, a(this.a), r12));     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r2.i();
        throw th;
    }

    private void m(@NonNull Intent r6, @NonNull e r7) {
        String r8 = r6.getExtras().getString("KEY_WORKSPEC_ID");
        j.c().a(d, String.format("Handing stopWork work for %s", new Object[]{r8}), new Throwable[0]);
        r7.g().x(r8);
        a.a(this.a, r7.g(), r8);
        r7.c(r8, false);
    }

    private static boolean n(@Nullable Bundle r4, @NonNull String... r5) {
        if (r4 != null) goto L5;
    L15:
        return false;
    L5:
        if (r4.isEmpty() == true) goto L15;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L13;
        if (r4.get(r5[r2]) == null) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r3, boolean r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        androidx.work.impl.b r1 = this.b.remove(r3);     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.c(r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    boolean o() {
        Object r0 = this.c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.b.isEmpty() == true) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @WorkerThread
    void p(@NonNull Intent r6, int r7, @NonNull e r8) {
        String r0 = r6.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(r0) == false) goto L6;
        h(r6, r7, r8);
        return;
    L6:
        if ("ACTION_RESCHEDULE".equals(r0) == false) goto L9;
        k(r6, r7, r8);
        return;
    L9:
        if (n(r6.getExtras(), new String[]{"KEY_WORKSPEC_ID"}) == true) goto L12;
        j.c().b(d, String.format("Invalid request for %s, requires %s.", new Object[]{r0, "KEY_WORKSPEC_ID"}), new Throwable[0]);
        return;
    L12:
        if ("ACTION_SCHEDULE_WORK".equals(r0) == false) goto L15;
        l(r6, r7, r8);
        return;
    L15:
        if ("ACTION_DELAY_MET".equals(r0) == false) goto L18;
        i(r6, r7, r8);
        return;
    L18:
        if ("ACTION_STOP_WORK".equals(r0) == false) goto L21;
        m(r6, r8);
        return;
    L21:
        if ("ACTION_EXECUTION_COMPLETED".equals(r0) == false) goto L23;
        j(r6, r7);
        return;
    L23:
        j.c().h(d, String.format("Ignoring intent %s", new Object[]{r6}), new Throwable[0]);
    }
}
