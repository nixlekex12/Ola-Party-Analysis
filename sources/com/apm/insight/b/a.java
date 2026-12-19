package com.apm.insight.b;

import android.app.ActivityManager;

/* JADX INFO: loaded from: classes.dex */
public class a {
    static String a(ActivityManager.ProcessErrorStateInfo r4) {
        if (com.apm.insight.i.s() == true) goto L6;
        return "|------------- processErrorStateInfo--------------|\ndisable anr info\n\"-----------------------end----------------------------\"";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("|------------- processErrorStateInfo--------------|\n");
        r0.append("condition: " + r4.condition + "\n");
        r0.append("processName: " + r4.processName + "\n");
        r0.append("pid: " + r4.pid + "\n");
        r0.append("uid: " + r4.uid + "\n");
        r0.append("tag: " + r4.tag + "\n");
        r0.append("shortMsg : " + r4.shortMsg + "\n");
        r0.append("longMsg : " + r4.longMsg + "\n");
        r0.append("-----------------------end----------------------------");
        return r0.toString();
    }

    static boolean a(ActivityManager.ProcessErrorStateInfo r2, ActivityManager.ProcessErrorStateInfo r3) {
        if (String.valueOf(r2.condition).equals(String.valueOf(r3.condition)) == true) goto L5;
    L17:
        return false;
    L5:
        if (String.valueOf(r2.processName).equals(String.valueOf(r3.processName)) == false) goto L17;
        if (String.valueOf(r2.pid).equals(String.valueOf(r3.pid)) == false) goto L17;
        if (String.valueOf(r2.uid).equals(String.valueOf(r3.uid)) == false) goto L17;
        if (String.valueOf(r2.tag).equals(String.valueOf(r3.tag)) == false) goto L17;
        if (String.valueOf(r2.shortMsg).equals(String.valueOf(r3.shortMsg)) == false) goto L17;
        if (String.valueOf(r2.longMsg).equals(String.valueOf(r3.longMsg)) == false) goto L17;
        return true;
    }
}
