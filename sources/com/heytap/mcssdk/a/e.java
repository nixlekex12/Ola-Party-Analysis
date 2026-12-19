package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.mode.SptDataMessage;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends c {
    public e() {
    }

    @Override // com.heytap.mcssdk.a.d
    public final Message a(Context r2, int r3, Intent r4) {
        if (4103 != r3) goto L6;
        Message r5 = a(r4);
        PushManager.statisticMessage(r2, (SptDataMessage) r5, "push_transmit");
        return r5;
    L6:
        return null;
    }

    @Override // com.heytap.mcssdk.a.c
    public final Message a(Intent r3) {
        SptDataMessage r0 = new SptDataMessage();     // Catch: Exception -> L4
        r0.setMessageID(Integer.parseInt(CryptoUtil.desDecrypt(r3.getStringExtra("messageID"))));     // Catch: Exception -> L4
        r0.setTaskID(CryptoUtil.desDecrypt(r3.getStringExtra("taskID")));     // Catch: Exception -> L4
        r0.setAppPackage(CryptoUtil.desDecrypt(r3.getStringExtra("appPackage")));     // Catch: Exception -> L4
        r0.setContent(CryptoUtil.desDecrypt(r3.getStringExtra(RemoteMessageConst.Notification.CONTENT)));     // Catch: Exception -> L4
        r0.setDescription(CryptoUtil.desDecrypt(r3.getStringExtra("description")));     // Catch: Exception -> L4
        r0.setAppID(CryptoUtil.desDecrypt(r3.getStringExtra("appID")));     // Catch: Exception -> L4
        r0.setGlobalID(CryptoUtil.desDecrypt(r3.getStringExtra("globalID")));     // Catch: Exception -> L4
        return r0;
    L4:
        e = move-exception;
        LogUtil.d("OnHandleIntent--" + e.getMessage());
        return null;
    }
}
