package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class i {
    private static final String a = null;

    static {
        a = androidx.work.j.f("ProcessUtils");
    }

    private i() {
    }

    @Nullable
    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    public static String a(@NonNull Context r6) {
        if (Build.VERSION.SDK_INT < 28) goto L27;
        return h.a();
    L27:
        Method r3 = Class.forName("android.app.ActivityThread", false, i.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L11
        r3.setAccessible(true);     // Catch: Throwable -> L11
        Object r4 = r3.invoke(null, new Object[0]);     // Catch: Throwable -> L11
        if ((r4 instanceof String) == false) goto L13;
        return (String) r4;
    L13:
        int r1 = Process.myPid();
        ActivityManager r7 = (ActivityManager) r6.getSystemService("activity");
        if (r7 == null) goto L26;
        List<ActivityManager.RunningAppProcessInfo> r8 = r7.getRunningAppProcesses();
        if (r8 == null) goto L26;
        if (r8.isEmpty() == true) goto L26;
        Iterator<ActivityManager.RunningAppProcessInfo> r9 = r8.iterator();
    L21:
        if (r9.hasNext() == false) goto L26;
        ActivityManager.RunningAppProcessInfo r2 = r9.next();
        if (r2.pid != r1) goto L21;
        return r2.processName;
    L26:
        return null;
    L11:
        th = move-exception;
        androidx.work.j.c().a(a, "Unable to check ActivityThread for processName", new Throwable[]{th});
        goto L13
    }

    public static boolean b(@NonNull Context r2, @NonNull androidx.work.a r3) {
        String r0 = a(r2);
        if (TextUtils.isEmpty(r3.c()) == true) goto L7;
        String r4 = r3.c();
    L6:
        return TextUtils.equals(r0, r4);
    L7:
        r4 = r2.getApplicationInfo().processName;
        goto L6
    }
}
