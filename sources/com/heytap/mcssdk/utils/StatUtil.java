package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.MessageStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StatUtil {
    public StatUtil() {
    }

    private static boolean isSupportStatisticByMcs(Context r2) {
        String r0 = PushManager.getMcsPackageName(r2);
        if (Utils.isExistPackage(r2, r0) == true) goto L5;
        return false;
    L5:
        if (Utils.getVersionCode(r2, r0) < 1017) goto L10;
        return true;
    L10:
        return false;
    }

    public static void statisticMessage(Context r1, MessageStat r2) {
        LinkedList r0 = new LinkedList();
        r0.add(r2);
        statisticMessage(r1, r0);
    }

    public static void statisticMessage(Context r2, List<MessageStat> r3) {
        LinkedList r0 = new LinkedList();
        r0.addAll(r3);
        LogUtil.d("isSupportStatisticByMcs:" + isSupportStatisticByMcs(r2) + ",list size:" + r0.size());
        if (r0.size() > 0) goto L5;
        return;
    L5:
        if (isSupportStatisticByMcs(r2) == false) goto L9;
        statisticMessageByMcs(r2, r0);
        return;
    }

    private static void statisticMessageByMcs(Context r3, List<MessageStat> r4) {
        Intent r0 = new Intent();     // Catch: Exception -> L8
        r0.setAction(PushManager.getReceiveSdkAction(r3));     // Catch: Exception -> L8
        r0.setPackage(PushManager.getMcsPackageName(r3));     // Catch: Exception -> L8
        r0.putExtra("appPackage", r3.getPackageName());     // Catch: Exception -> L8
        r0.putExtra("type", 12291);     // Catch: Exception -> L8
        r0.putExtra("count", r4.size());     // Catch: Exception -> L8
        ArrayList<String> r1 = new ArrayList();     // Catch: Exception -> L8
        Iterator<MessageStat> r5 = r4.iterator();     // Catch: Exception -> L8
    L4:
        if (r5.hasNext() == false) goto L6;
        r1.add(r5.next().toJsonObject());     // Catch: Exception -> L8
        goto L4
    L6:
        r0.putStringArrayListExtra("list", r1);     // Catch: Exception -> L8
        r3.startService(r0);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        LogUtil.e("statisticMessage--Exception" + e.getMessage());
    }
}
