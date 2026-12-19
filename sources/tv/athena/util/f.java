package tv.athena.util;

import android.app.ActivityManager;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class f {
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    private final String b() {
        BufferedReader r3 = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));     // Catch: Exception -> L21
        String r2 = r3.readLine();     // Catch: Exception -> L21
        Intrinsics.d(r2, "mBufferedReader.readLine()");     // Catch: Exception -> L21
        int r4 = r2.length() - 1;     // Catch: Exception -> L21
        int r5 = 0;
        boolean r6 = false;
    L4:
        if (r5 > r4) goto L19;
        if (r6 == true) goto L7;
        int r7 = r5;
    L9:
        if (r2.charAt(r7) > ' ') goto L11;
        boolean r8 = true;
    L12:
        if (r6 == false) goto L13;
        if (r8 == false) goto L19;
        r4 = r4 - 1;     // Catch: Exception -> L21
        goto L4
    L13:
        if (r8 == false) goto L14;
        r5 = r5 + 1;     // Catch: Exception -> L21
        goto L4
    L14:
        r6 = true;
        goto L4
    L11:
        r8 = false;
        goto L12
    L7:
        r7 = r4;
    L19:
        String r9 = r2.subSequence(r5, r4 + 1).toString();     // Catch: Exception -> L21
        r3.close();     // Catch: Exception -> L21
        return r9;
    L21:
        Object r10 = g.b().getSystemService("activity");
        if ((r10 instanceof ActivityManager) == true) goto L24;
        r10 = null;
    L24:
        ActivityManager r11 = (ActivityManager) r10;
        if (r11 == null) goto L59;
        List<ActivityManager.RunningAppProcessInfo> r12 = r11.getRunningAppProcesses();
        if (r12 == null) goto L60;
        Iterator<T> r13 = r12.iterator();
    L30:
        if (r13.hasNext() == false) goto L37;
        Object r14 = r13.next();
        if (((ActivityManager.RunningAppProcessInfo) r14).pid != Process.myPid()) goto L34;
        boolean r15 = true;
    L35:
        if (r15 == false) goto L30;
    L38:
        ActivityManager.RunningAppProcessInfo r16 = (ActivityManager.RunningAppProcessInfo) r14;
        if (r16 != null) goto L41;
        return null;
    L41:
        return r16.processName;
    L34:
        r15 = false;
        goto L35
    L37:
        r14 = null;
        goto L38
    L60:
        return null;
    L59:
        return null;
    }

    @Nullable
    public final String a() {
        if (c.a(g.a) == true) goto L6;
        return g.a;
    L6:
        return b();
    }
}
