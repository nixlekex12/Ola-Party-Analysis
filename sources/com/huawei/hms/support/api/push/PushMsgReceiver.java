package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.i;
import com.huawei.hms.push.u;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: loaded from: classes4.dex */
public class PushMsgReceiver extends BroadcastReceiver {
    public PushMsgReceiver() {
    }

    public static void a(Context r2, Intent r3) {
        if (r3.hasExtra("selfshow_info") == true) goto L5;
        return;
    L5:
        if (u.a(r2) == true) goto L7;
        HMSLog.i("PushMsgReceiver", r2.getPackageName() + " disable display notification.");
    L7:
        i.a(r2, r3);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r4, Intent r5) {
        if (r5 == null) goto L25;
        if (r4 == null) goto L26;
        HMSLog.i("PushMsgReceiver", "push receive broadcast message, Intent:" + r5.getAction() + " pkgName:" + r4.getPackageName());
        r5.getStringExtra("TestIntent");     // Catch: Exception -> L20
        String r0 = r5.getAction();
        if (ResourceLoaderUtil.getmContext() != null) goto L11;
        ResourceLoaderUtil.setmContext(r4.getApplicationContext());
    L11:
        if ("com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(r0) == false) goto L13;
    L18:
        a(r4, r5);
        return;
    L13:
        if ("com.huawei.intent.action.PUSH".equals(r0) == true) goto L15;
    L17:
        HMSLog.i("PushMsgReceiver", "message can't be recognised.");
        return;
    L15:
        if (HwBuildEx.VERSION.EMUI_SDK_INT >= 10) goto L17;
    L20:
        HMSLog.e("PushMsgReceiver", "intent has some error");
        return;
    L26:
        return;
    }
}
