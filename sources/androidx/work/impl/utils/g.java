package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class g {
    private final WorkDatabase a;

    public g(@NonNull WorkDatabase r1) {
        this.a = r1;
    }

    public static void b(@NonNull Context r10, @NonNull androidx.sqlite.db.j r11) {
        SharedPreferences r12 = r10.getSharedPreferences("androidx.work.util.preferences", 0);
        if (r12.contains("reschedule_needed") == false) goto L5;
    L6:
        long r5 = 0;
        long r7 = r12.getLong("last_cancel_all_time_ms", 0);
        if (r12.getBoolean("reschedule_needed", false) == false) goto L9;
        r5 = 1;
    L9:
        r11.E();
        r11.M("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(r7)});     // Catch: Throwable -> L13
        r11.M("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(r5)});     // Catch: Throwable -> L13
        r12.edit().clear().apply();     // Catch: Throwable -> L13
        r11.L();     // Catch: Throwable -> L13
        r11.N();
        return;
    L13:
        th = move-exception;
        r11.N();
        throw th;
    L5:
        if (r12.contains("last_cancel_all_time_ms") == true) goto L6;
    }

    public boolean a() {
        Long r0 = this.a.H().b("reschedule_needed");
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.longValue() != 1) goto L7;
        return true;
    }

    public void c(boolean r3) {
        androidx.work.impl.model.d r0 = new androidx.work.impl.model.d("reschedule_needed", r3);
        this.a.H().a(r0);
    }
}
