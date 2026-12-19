package com.heytap.mcssdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.mcssdk.callback.MessageCallback;
import com.heytap.mcssdk.mode.AppMessage;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.SptDataMessage;
import com.heytap.mcssdk.utils.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class AppPushService extends Service implements MessageCallback {
    public AppPushService() {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r1) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r2, int r3, int r4) {
        PushParseHelper.parseIntent(getApplicationContext(), r2, this);
        return super.onStartCommand(r2, r3, r4);
    }

    @Override // com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r1, AppMessage r2) {
    }

    @Override // com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r2, CommandMessage r3) {
        LogUtil.d("mcssdk-processMessage:" + r3.getCommand());
        PushParseHelper.parseCommandMessage(getApplicationContext(), r3, PushManager.getInstance());
    }

    @Override // com.heytap.mcssdk.callback.MessageCallback
    public void processMessage(Context r1, SptDataMessage r2) {
    }
}
