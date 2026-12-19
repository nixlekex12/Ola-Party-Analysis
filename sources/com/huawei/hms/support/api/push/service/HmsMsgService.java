package com.huawei.hms.support.api.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.huawei.hms.push.c;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.i;
import com.huawei.hms.push.u;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class HmsMsgService extends Service {

    private static class a extends Handler {
        public Context a;

        public a(Context r1) {
            this.a = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r6) {
            Bundle r0 = r6.getData();
            if (Objects.equals(this.a.getApplicationContext().getPackageManager().getNameForUid(r6.sendingUid), HMSPackageManager.getInstance(this.a).getHMSPackageName()) == false) goto L17;
            if (r0 == null) goto L17;
            if (HMSPackageManager.getInstance(this.a).getHMSPackageStates() == PackageManagerHelper.PackageStates.ENABLED) goto L8;
            HMSLog.i("HmsMsgService", "service not start by hms");
            goto L17
        L8:
            HMSLog.i("HmsMsgService", "chose push type");
            if (Objects.equals(c.b(r0, "push_action"), "com.huawei.push.msg.NOTIFY_MSG") == false) goto L15;
            if (ResourceLoaderUtil.getmContext() != null) goto L13;
            ResourceLoaderUtil.setmContext(this.a.getApplicationContext());
        L13:
            HMSLog.i("HmsMsgService", "invokeSelfShow");
            HmsMsgService.a(this.a, r0);
            goto L17
        L15:
            if (Objects.equals(c.b(r0, "push_action"), "com.huawei.push.msg.PASSBY_MSG") == false) goto L17;
            HMSLog.i("HmsMsgService", "sendBroadcastToHms");
            HmsMsgService.b(this.a, r0);
        L17:
            super.handleMessage(r6);
        }
    }

    public HmsMsgService() {
    }

    public static /* synthetic */ void a(Context r0, Bundle r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void b(Context r0, Bundle r1) {
        d(r0, r1);
    }

    public static void c(Context r4, Bundle r5) {
        if (u.a(r4) == true) goto L5;
        HMSLog.i("HmsMsgService", r4.getPackageName() + " disable display notification.");
    L5:
        Intent r0 = new Intent();
        r0.setAction("com.huawei.push.msg.NOTIFY_MSG");
        r0.putExtra("selfshow_info", c.a(r5, "selfshow_info"));
        r0.putExtra("selfshow_token", c.a(r5, "selfshow_token"));
        r0.setPackage(c.c(r5, "push_package"));
        i.a(r4, r0);
        HMSLog.i("HmsMsgService", "invokeSelfShow done");
    }

    public static void d(Context r6, Bundle r7) {
        Intent r4 = new Intent();     // Catch: Exception -> L13 SecurityException -> L14
        r4.setAction("com.huawei.android.push.intent.RECEIVE");     // Catch: Exception -> L13 SecurityException -> L14
        r4.putExtra("msg_data", c.a(r7, "msg_data"));     // Catch: Exception -> L13 SecurityException -> L14
        r4.putExtra(RemoteMessageConst.DEVICE_TOKEN, c.a(r7, RemoteMessageConst.DEVICE_TOKEN));     // Catch: Exception -> L13 SecurityException -> L14
        r4.putExtra("msgIdStr", c.c(r7, "msgIdStr"));     // Catch: Exception -> L13 SecurityException -> L14
        r4.setFlags(32);     // Catch: Exception -> L13 SecurityException -> L14
        r4.setPackage(c.c(r7, "push_package"));     // Catch: Exception -> L13 SecurityException -> L14
        StringBuilder r8 = new StringBuilder();     // Catch: Exception -> L13 SecurityException -> L14
        r8.append(r6.getPackageName());     // Catch: Exception -> L13 SecurityException -> L14
        r8.append(".permission.PROCESS_PUSH_MSG");     // Catch: Exception -> L13 SecurityException -> L14
        r6.sendBroadcast(r4, r8.toString());     // Catch: Exception -> L13 SecurityException -> L14
        HMSLog.i("HmsMsgService", "send broadcast passby done");     // Catch: Exception -> L13 SecurityException -> L14
    L19:
        return;
    L14:
        String r9 = "send broadcast SecurityException";
    L15:
        HMSLog.i("HmsMsgService", r9);
        return;
    L13:
        r9 = "send broadcast Exception";
        goto L15
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r2) {
        HMSLog.i("HmsMsgService", "onBind");
        return new Messenger(new a(this)).getBinder();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r1, int r2, int r3) {
        HMSLog.i("HmsMsgService", "Enter onStartCommand.");
        return 2;
    }
}
