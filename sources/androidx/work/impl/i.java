package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class i {
    private static final String a = null;
    private static final String[] b = null;

    static {
        a = androidx.work.j.f("WrkDbPathHelper");
        b = new String[]{"-journal", "-shm", "-wal"};
    }

    @NonNull
    @VisibleForTesting
    public static File a(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 23) goto L7;
        return b(r2);
    L7:
        return c(r2, "androidx.work.workdb");
    }

    @NonNull
    @VisibleForTesting
    public static File b(@NonNull Context r1) {
        return r1.getDatabasePath("androidx.work.workdb");
    }

    @RequiresApi
    private static File c(@NonNull Context r1, @NonNull String r2) {
        return new File(r1.getNoBackupFilesDir(), r2);
    }

    @NonNull
    public static String d() {
        return "androidx.work.workdb";
    }

    public static void e(@NonNull Context r9) {
        File r0 = b(r9);
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        if (r0.exists() == false) goto L28;
        androidx.work.j.c().a(a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
        Map<File, File> r10 = f(r9);
        Iterator<File> r1 = r10.keySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L29;
        File r2 = r1.next();
        File r3 = r10.get(r2);
        if (r2.exists() == false) goto L8;
        if (r3 == null) goto L8;
        if (r3.exists() == false) goto L16;
        androidx.work.j.c().h(a, String.format("Over-writing contents of %s", new Object[]{r3}), new Throwable[0]);
    L16:
        if (r2.renameTo(r3) == false) goto L18;
        String r4 = String.format("Migrated %s to %s", new Object[]{r2, r3});
    L19:
        androidx.work.j.c().a(a, r4, new Throwable[0]);
        goto L8
    L18:
        r4 = String.format("Renaming %s to %s failed", new Object[]{r2, r3});
        goto L19
    L29:
        return;
    }

    @NonNull
    @VisibleForTesting
    public static Map<File, File> f(@NonNull Context r10) {
        HashMap r0 = new HashMap();
        if (Build.VERSION.SDK_INT < 23) goto L7;
        File r1 = b(r10);
        File r11 = a(r10);
        r0.put(r1, r11);
        String[] r2 = b;
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        String r5 = r2[r4];
        r0.put(new File(r1.getPath() + r5), new File(r11.getPath() + r5));
        r4 = r4 + 1;
    L7:
        return r0;
    }
}
