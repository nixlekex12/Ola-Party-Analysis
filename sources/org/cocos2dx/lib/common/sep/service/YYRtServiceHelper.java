package org.cocos2dx.lib.common.sep.service;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import java.util.Iterator;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class YYRtServiceHelper {
    public static int mainPid;
    private static Context sRuntimeContext;

    static {
    }

    public YYRtServiceHelper() {
    }

    public static void checkMainProcessAliveAndKill() {
        Context r0 = sRuntimeContext;
        if (r0 == null) goto L10;
        int r1 = mainPid;
        if (r1 != 0) goto L7;
        return;
    L7:
        if (isMainProcessAlive(r0, r1) == false) goto L12;
        killProcess();
        return;
    L12:
        return;
    }

    public static void initContext(Context r0) {
        sRuntimeContext = r0.getApplicationContext();
    }

    public static boolean isMainProcessAlive(Context r2, int r3) {
        if (r3 != 0) goto L14;
        return false;
    L14:
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = ((ActivityManager) r2.getSystemService("activity")).getRunningAppProcesses().iterator();     // Catch: Throwable -> L13
    L7:
        if (r4.hasNext() == false) goto L12;
        if (r4.next().pid != r3) goto L7;
        return true;
    L12:
        return false;
    }

    public static void killProcess() {
        Log.i("UnityMultipleProcessHelper", "kill process");
        Process.killProcess(Process.myPid());
    }
}
