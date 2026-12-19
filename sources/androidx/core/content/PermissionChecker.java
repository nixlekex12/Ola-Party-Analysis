package androidx.core.content;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionChecker {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface PermissionResult {
    }

    public static int a(@NonNull Context r3, @NonNull String r4) {
        if (Binder.getCallingPid() != Process.myPid()) goto L5;
        String r0 = r3.getPackageName();
    L7:
        return b(r3, r4, Binder.getCallingPid(), Binder.getCallingUid(), r0);
    L5:
        r0 = null;
        goto L7
    }

    public static int b(@NonNull Context r2, @NonNull String r3, int r4, int r5, @Nullable String r6) {
        if (r2.checkPermission(r3, r4, r5) != (-1)) goto L5;
        return -1;
    L5:
        String r7 = androidx.core.app.k.c(r3);
        if (r7 != null) goto L8;
        return 0;
    L8:
        if (r6 != null) goto L16;
        String[] r8 = r2.getPackageManager().getPackagesForUid(r5);
        if (r8 != null) goto L12;
    L15:
        return -1;
    L12:
        if (r8.length <= 0) goto L15;
        r6 = r8[0];
    L16:
        int r0 = Process.myUid();
        String r1 = r2.getPackageName();
        if (r0 == r5) goto L19;
    L21:
        boolean r9 = false;
    L22:
        if (r9 == false) goto L24;
        int r10 = androidx.core.app.k.a(r2, r5, r7, r6);
    L25:
        if (r10 == 0) goto L29;
        return -2;
    L29:
        return 0;
    L24:
        r10 = androidx.core.app.k.b(r2, r7, r6);
        goto L25
    L19:
        if (androidx.core.util.c.a(r1, r6) == false) goto L21;
        r9 = true;
        goto L22
    }

    public static int c(@NonNull Context r3, @NonNull String r4) {
        return b(r3, r4, Process.myPid(), Process.myUid(), r3.getPackageName());
    }
}
