package com.yy.pushsvc.thirdparty;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;

/* JADX INFO: loaded from: classes10.dex */
public class PushHuaweiMessageService extends HmsMessageService {
    public PushHuaweiMessageService() {
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage r3) {
        AppPushInfo.preload(getApplicationContext());
        if (r3 != null) goto L6;
        Log.e("PushHuaweiPushReceiver", "Received message entity is null!");
        return;
    L6:
        final String r4 = r3.getData();
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return;
    L9:
        PushThreadPool.getPool().execute(new AnonymousClass2(this, r4));
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(final String r3) {
        AppPushInfo.preload(getApplicationContext());
        PushThreadPool.getPool().execute(new AnonymousClass1(this, r3));
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onSendError(String r3, Exception r4) {
        PushLog.inst().log("PushHuaweiPushReceiver.onSendError =" + r3);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onTokenError(Exception r5) {
        PushLog.inst().log("PushHuaweiPushReceiver.asyncinitAllPush HuaweiApiClient连接失败，错误码：" + r5);
        PushReporter.getInstance().newReportFailEvtToHiido(getApplicationContext(), "HuaweiTokenResEventId", String.valueOf(100), "HuaweiApiClient连接失败");
        PushReporter.getInstance().reportEvent(getApplicationContext(), "register_huawei_token_failure", "HuaweiApiClient连接失败,code:100");
    }
}
