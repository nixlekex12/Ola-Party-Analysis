package com.yy.pushsvc.template;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.PushNotificationActivity;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ClickIntentUtil {
    public ClickIntentUtil() {
    }

    public static Intent createIntent(Context r3, String r4, String r5, String r6, int r7, long r8, String r10) {
        Intent r0 = null;
        Intent r1 = new Intent(r3, PushNotificationActivity.class);     // Catch: Throwable -> L8
        JSONObject r9 = new JSONObject(r4);     // Catch: Throwable -> L6
        r9.put("push_style", "efox");     // Catch: Throwable -> L6
        r9.put("yypushskiplink", r5);     // Catch: Throwable -> L6
        r9.remove("yycustompushdata");     // Catch: Throwable -> L6
        r9.remove("yycustompushlargedata");     // Catch: Throwable -> L6
        r1.putExtra("payload", r9.toString());     // Catch: Throwable -> L6
        r1.putExtra(RemoteMessageConst.MSGID, r8);     // Catch: Throwable -> L6
        r1.putExtra("pushId", r6);     // Catch: Throwable -> L6
        r1.putExtra("channelType", r10);     // Catch: Throwable -> L6
        r1.putExtra("notificationId", r7);     // Catch: Throwable -> L6
        return r1;
    L6:
        th = th;
        r0 = r1;
    L9:
        PushLog.inst().log("ClickIntentUtil ,json construct failed =" + Log.getStackTraceString(th));
        return r0;
    L8:
        th = th;
        goto L9
    }
}
