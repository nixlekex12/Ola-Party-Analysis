package com.yy.pushsvc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.pushsvc.grouping.GroupingManager;
import com.yy.pushsvc.repush.RepushManager;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.NotificationUtil;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushNotificationActivity extends Activity {
    public PushNotificationActivity() {
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r11) {
        super.onCreate(r11);
        Intent r12 = getIntent();
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.hasExtra("payload") == false) goto L23;
        long r2 = 0;
        long r4 = r12.getLongExtra(RemoteMessageConst.MSGID, 0);
        String r1 = r12.getStringExtra("pushId");
        String r6 = r12.getStringExtra("channelType");
        int r7 = r12.getIntExtra("notificationId", 0);
        String r13 = r12.getStringExtra("payload");
        NotificationUtil.cancelNotification(this, r7);
        RepushManager.getInstance().removeAll();
        GroupingManager.removePush(r7 + "");
        if (TextUtils.isEmpty(r1) == false) goto L20;
    L12:
        NotificationCounter.getInstance().onCancelNotification(NotificationUtil.createNotificationId(r4));
        NotificationUtil.collapseStatusBar(this);
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L15
        r3.put("payload", r13);     // Catch: JSONException -> L15
        r3.put("msgid", r4);     // Catch: JSONException -> L15
        r3.put("pushid", r2);     // Catch: JSONException -> L15
        TokenStore.getInstance().dispatchNotification(this, "NotificationClicked", r6, r3);     // Catch: JSONException -> L15
        return;
    L15:
        e = move-exception;
        PushLog.inst().log("PushNotificationActivity.onCreate dispatchNotification, exception:" + e);
        return;
    L20:
        r2 = Long.parseLong(r1);     // Catch: NumberFormatException -> L10
    L10:
        e = move-exception;
        PushLog.inst().log("PushNotificationActivity.onCreate parsePushId, exception:" + e);
        goto L12
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        finish();
    }
}
