package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {
    public b() {
    }

    @Override // com.heytap.mcssdk.a.d
    public final Message a(Context r1, int r2, Intent r3) {
        if (4105 == r2) goto L5;
        return null;
    L5:
        return a(r3);
    }

    @Override // com.heytap.mcssdk.a.c
    public final Message a(Intent r3) {
        CommandMessage r0 = new CommandMessage();     // Catch: Exception -> L4
        r0.setCommand(Integer.parseInt(CryptoUtil.desDecrypt(r3.getStringExtra("command"))));     // Catch: Exception -> L4
        r0.setResponseCode(Integer.parseInt(CryptoUtil.desDecrypt(r3.getStringExtra("code"))));     // Catch: Exception -> L4
        r0.setContent(CryptoUtil.desDecrypt(r3.getStringExtra(RemoteMessageConst.Notification.CONTENT)));     // Catch: Exception -> L4
        r0.setAppKey(CryptoUtil.desDecrypt(r3.getStringExtra("appKey")));     // Catch: Exception -> L4
        r0.setAppSecret(CryptoUtil.desDecrypt(r3.getStringExtra("appSecret")));     // Catch: Exception -> L4
        r0.setAppPackage(CryptoUtil.desDecrypt(r3.getStringExtra("appPackage")));     // Catch: Exception -> L4
        LogUtil.d("OnHandleIntent-message:" + r0.toString());     // Catch: Exception -> L4
        return r0;
    L4:
        e = move-exception;
        LogUtil.d("OnHandleIntent--" + e.getMessage());
        return null;
    }
}
