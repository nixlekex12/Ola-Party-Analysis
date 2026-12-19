package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class m {
    private static final String a = null;
    private static final WeakHashMap<PowerManager.WakeLock, String> b = null;

    static {
        a = androidx.work.j.f("WakeLocks");
        b = new WeakHashMap();
    }

    public static void a() {
        HashMap r0 = new HashMap();
        WeakHashMap<PowerManager.WakeLock, String> r1 = b;
        monitor-enter(r1);
        r0.putAll(r1);     // Catch: Throwable -> L15
        monitor-exit(r1);     // Catch: Throwable -> L15
        Iterator r2 = r0.keySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L14;
        PowerManager.WakeLock r3 = (PowerManager.WakeLock) r2.next();
        if (r3 == null) goto L8;
        if (r3.isHeld() == false) goto L8;
        androidx.work.j.c().h(a, String.format("WakeLock held for %s", new Object[]{r0.get(r3)}), new Throwable[0]);
        goto L8
    L14:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static PowerManager.WakeLock b(@NonNull Context r2, @NonNull String r3) {
        String r4 = "WorkManager: " + r3;
        PowerManager.WakeLock r5 = ((PowerManager) r2.getApplicationContext().getSystemService("power")).newWakeLock(1, r4);
        WeakHashMap<PowerManager.WakeLock, String> r0 = b;
        monitor-enter(r0);
        r0.put(r5, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }
}
