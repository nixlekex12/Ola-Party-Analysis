package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e {
    private final WorkDatabase a;

    public e(@NonNull WorkDatabase r1) {
        this.a = r1;
    }

    public static void a(@NonNull Context r8, @NonNull androidx.sqlite.db.j r9) {
        SharedPreferences r10 = r8.getSharedPreferences("androidx.work.util.id", 0);
        if (r10.contains("next_job_scheduler_id") == false) goto L5;
    L6:
        int r3 = r10.getInt("next_job_scheduler_id", 0);
        int r5 = r10.getInt("next_alarm_manager_id", 0);
        r9.E();
        r9.M("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(r3)});     // Catch: Throwable -> L10
        r9.M("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(r5)});     // Catch: Throwable -> L10
        r10.edit().clear().apply();     // Catch: Throwable -> L10
        r9.L();     // Catch: Throwable -> L10
        r9.N();
        return;
    L10:
        th = move-exception;
        r9.N();
        throw th;
    L5:
        if (r10.contains("next_job_scheduler_id") == true) goto L6;
    }

    private int c(String r4) {
        this.a.e();
        Long r0 = this.a.H().b(r4);     // Catch: Throwable -> L14
        int r1 = 0;
        if (r0 == null) goto L6;
        int r2 = r0.intValue();     // Catch: Throwable -> L14
    L8:
        if (r2 == Integer.MAX_VALUE) goto L11;
        r1 = r2 + 1;     // Catch: Throwable -> L14
    L11:
        e(r4, r1);     // Catch: Throwable -> L14
        this.a.A();     // Catch: Throwable -> L14
        this.a.i();
        return r2;
    L6:
        r2 = 0;
    L14:
        th = move-exception;
        this.a.i();
        throw th;
    }

    private void e(String r5, int r6) {
        this.a.H().a(new androidx.work.impl.model.d(r5, r6));
    }

    public int b() {
        monitor-enter(e.class);
        int r1 = c("next_alarm_manager_id");     // Catch: Throwable -> L7
        monitor-exit(e.class);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public int d(int r3, int r4) {
        monitor-enter(e.class);
        int r1 = c("next_job_scheduler_id");     // Catch: Throwable -> L12
        if (r1 < r3) goto L9;
        if (r1 > r4) goto L9;
        r3 = r1;
    L10:
        monitor-exit(e.class);     // Catch: Throwable -> L12
        return r3;
    L9:
        e("next_job_scheduler_id", r3 + 1);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
