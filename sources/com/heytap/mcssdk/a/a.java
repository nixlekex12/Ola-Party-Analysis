package com.heytap.mcssdk.a;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushManager;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.mcssdk.utils.CryptoUtil;
import com.heytap.mcssdk.utils.LogUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {
    public a() {
    }

    @Override // com.heytap.mcssdk.a.d
    public final Message a(Context r2, int r3, Intent r4) {
        if (4098 != r3) goto L6;
        Message r5 = a(r4);
        PushManager.statisticMessage(r2, (AppMessage) r5, "push_transmit");
        return r5;
    L6:
        return null;
    }

    @Override // com.heytap.mcssdk.a.c
    public final Message a(Intent r4) {
        AppMessage r0 = new AppMessage();     // Catch: Exception -> L4
        r0.setMessageID(Integer.parseInt(CryptoUtil.desDecrypt(r4.getStringExtra("messageID"))));     // Catch: Exception -> L4
        r0.setTaskID(CryptoUtil.desDecrypt(r4.getStringExtra("taskID")));     // Catch: Exception -> L4
        r0.setAppPackage(CryptoUtil.desDecrypt(r4.getStringExtra("appPackage")));     // Catch: Exception -> L4
        r0.setContent(CryptoUtil.desDecrypt(r4.getStringExtra(RemoteMessageConst.Notification.CONTENT)));     // Catch: Exception -> L4
        r0.setBalanceTime(Integer.parseInt(CryptoUtil.desDecrypt(r4.getStringExtra("balanceTime"))));     // Catch: Exception -> L4
        r0.setStartDate(Long.parseLong(CryptoUtil.desDecrypt(r4.getStringExtra("startDate"))));     // Catch: Exception -> L4
        r0.setEndDate(Long.parseLong(CryptoUtil.desDecrypt(r4.getStringExtra("endDate"))));     // Catch: Exception -> L4
        r0.setTimeRanges(CryptoUtil.desDecrypt(r4.getStringExtra("timeRanges")));     // Catch: Exception -> L4
        r0.setTitle(CryptoUtil.desDecrypt(r4.getStringExtra("title")));     // Catch: Exception -> L4
        r0.setRule(CryptoUtil.desDecrypt(r4.getStringExtra("rule")));     // Catch: Exception -> L4
        r0.setForcedDelivery(Integer.parseInt(CryptoUtil.desDecrypt(r4.getStringExtra("forcedDelivery"))));     // Catch: Exception -> L4
        r0.setDistinctBycontent(Integer.parseInt(CryptoUtil.desDecrypt(r4.getStringExtra("distinctBycontent"))));     // Catch: Exception -> L4
        LogUtil.d("OnHandleIntent-message:" + r0.toString());     // Catch: Exception -> L4
        return r0;
    L4:
        e = move-exception;
        LogUtil.d("OnHandleIntent--" + e.getMessage());
        return null;
    }
}
