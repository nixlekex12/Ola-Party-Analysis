package com.yy.hiyo.applicationroute;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import com.yy.hiyo.MainActivity;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    private static int a = -1;

    static {
    }

    private static boolean a(ActivityManager.RunningTaskInfo r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        ComponentName r1 = r3.topActivity;
        String r2 = null;
        if (r1 == null) goto L8;
        String r4 = r1.getClassName();
    L9:
        ComponentName r5 = r3.baseActivity;
        if (r5 == null) goto L12;
        r2 = r5.getClassName();
    L12:
        String r6 = MainActivity.class.getName();
        if (r6.equals(r4) == true) goto L15;
        return false;
    L15:
        if (r6.equals(r2) == false) goto L19;
        return true;
    L19:
        return false;
    L8:
        r4 = null;
        goto L9
    }

    public static boolean b(Context r4) {
        if (r4 == null) goto L25;
        int r0 = a;
        if (r0 == (-1)) goto L26;
        if (r0 != 1) goto L28;
        return true;
    L28:
        return false;
    L26:
        List<ActivityManager.RunningTaskInfo> r5 = ((ActivityManager) r4.getSystemService("activity")).getRunningTasks(1);     // Catch: SecurityException -> L22
        if (r5 == null) goto L19;
        if (r5.size() <= 0) goto L19;
        if (a(r5.get(0)) == false) goto L16;
        int r6 = 1;
    L17:
        a = r6;     // Catch: SecurityException -> L22
        goto L19
    L16:
        r6 = 0;
    L19:
        if (a != 1) goto L29;
        return true;
    L29:
        return false;
    L22:
        a = 0;
        return false;
    L25:
        throw new RuntimeException("context is null!!!");
    }
}
