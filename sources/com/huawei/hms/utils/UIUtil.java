package com.huawei.hms.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.support.common.ActivityMgr;
import com.huawei.hms.support.log.HMSLog;
import java.util.Iterator;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class UIUtil {
    public UIUtil() {
    }

    public static Activity getActiveActivity(Activity r2, Context r3) {
        if (isBackground(r3) == false) goto L6;
        HMSLog.i("UIUtil", "isBackground" + isBackground(r3));
        return null;
    L6:
        if (r2 != null) goto L10;
        HMSLog.i("UIUtil", "activity is null");
        return ActivityMgr.INST.getCurrentActivity();
    L10:
        if (r2.isFinishing() == false) goto L13;
        HMSLog.i("UIUtil", "activity isFinishing is " + r2.isFinishing());
        return ActivityMgr.INST.getCurrentActivity();
    L13:
        return r2;
    }

    public static String getProcessName(Context r3, int r4) {
        if (r3 != null) goto L5;
        return "";
    L5:
        ActivityManager r5 = (ActivityManager) r3.getSystemService("activity");
        if (r5 == null) goto L16;
        List<ActivityManager.RunningAppProcessInfo> r6 = r5.getRunningAppProcesses();
        if (r6 == null) goto L16;
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();
    L11:
        if (r7.hasNext() == false) goto L16;
        ActivityManager.RunningAppProcessInfo r1 = r7.next();
        if (r1.pid != r4) goto L11;
        return r1.processName;
    L16:
        return "";
    }

    public static boolean isActivityFullscreen(Activity r1) {
        if ((r1.getWindow().getAttributes().flags & Segment.SHARE_MINIMUM) != 1024) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isBackground(Context r6) {
        if (r6 != null) goto L5;
        return true;
    L5:
        ActivityManager r1 = (ActivityManager) r6.getSystemService("activity");
        KeyguardManager r2 = (KeyguardManager) r6.getSystemService("keyguard");
        if (r1 == null) goto L30;
        if (r2 == null) goto L32;
        List<ActivityManager.RunningAppProcessInfo> r3 = r1.getRunningAppProcesses();
        if (r3 != null) goto L12;
        return true;
    L12:
        String r7 = getProcessName(r6, Process.myPid());
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = r3.iterator();
    L14:
        if (r4.hasNext() == false) goto L34;
        ActivityManager.RunningAppProcessInfo r5 = r4.next();
        if (TextUtils.equals(r5.processName, r7) == false) goto L14;
        HMSLog.i("UIUtil", "appProcess.importance is " + r5.importance);
        if (r5.importance != 100) goto L20;
        boolean r8 = true;
    L21:
        boolean r9 = r2.isKeyguardLocked();
        HMSLog.i("UIUtil", "isForground is " + r8 + "***  isLockedState is " + r9);
        if (r8 == false) goto L31;
        if (r9 == true) goto L33;
        return false;
    L33:
        return true;
    L31:
        return true;
    L20:
        r8 = false;
        goto L21
    L34:
        return true;
    L32:
        return true;
    L30:
        return true;
    }
}
