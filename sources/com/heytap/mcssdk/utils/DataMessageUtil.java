package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;

/* JADX INFO: loaded from: classes3.dex */
public class DataMessageUtil {
    public DataMessageUtil() {
    }

    public void appArrive(Context r4, String r5) {
        Intent r0 = new Intent();     // Catch: Exception -> L4
        r0.setAction(PushManager.getReceiveSdkAction(r4));     // Catch: Exception -> L4
        r0.setPackage(PushManager.getMcsPackageName(r4));     // Catch: Exception -> L4
        r0.putExtra("appPackage", r4.getPackageName());     // Catch: Exception -> L4
        r0.putExtra("messageID", r5);     // Catch: Exception -> L4
        r0.putExtra("type", 12312);     // Catch: Exception -> L4
        r4.startService(r0);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        LogUtil.e("statisticMessage--Exception" + e.getMessage());
    }
}
