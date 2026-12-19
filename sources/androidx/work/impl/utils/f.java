package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final String a = null;

    static {
        a = androidx.work.j.f("PackageManagerHelper");
    }

    public static void a(@NonNull Context r9, @NonNull Class<?> r10, boolean r11) {
        String r0 = "enabled";
        PackageManager r5 = r9.getPackageManager();     // Catch: Exception -> L13
        ComponentName r6 = new ComponentName(r9, r10.getName());     // Catch: Exception -> L13
        if (r11 == false) goto L6;
        int r12 = 1;
    L7:
        r5.setComponentEnabledSetting(r6, r12, 1);     // Catch: Exception -> L13
        androidx.work.j r13 = androidx.work.j.c();     // Catch: Exception -> L13
        String r7 = a;     // Catch: Exception -> L13
        Object[] r8 = new Object[2];     // Catch: Exception -> L13
        r8[0] = r10.getName();     // Catch: Exception -> L13
        if (r11 == false) goto L10;
        Object r14 = "enabled";
    L11:
        r8[1] = r14;     // Catch: Exception -> L13
        r13.a(r7, String.format("%s %s", r8), new Throwable[0]);     // Catch: Exception -> L13
        return;
    L10:
        r14 = "disabled";
        goto L11
    L6:
        r12 = 2;
    L13:
        e = move-exception;
        androidx.work.j r15 = androidx.work.j.c();
        String r16 = a;
        Object[] r2 = new Object[2];
        r2[0] = r10.getName();
        if (r11 == true) goto L18;
        r0 = "disabled";
    L18:
        r2[1] = r0;
        r15.a(r16, String.format("%s could not be %s", r2), new Throwable[]{e});
    }
}
