package com.yy.pushsvc.thirdparty;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushHuaweiActivity extends Activity {
    public PushHuaweiActivity() {
    }

    public static /* synthetic */ void a(PushHuaweiActivity r0) {
        r0.handleOnCreate();
    }

    private void handleOnCreate() {
        AppPushInfo.getYYPushVersion(getApplicationContext());     // Catch: Exception -> L4
        PushLog.inst().log("PushHuaweiActivity.onCreate:StartPushHuaweiActivity");     // Catch: Exception -> L4
        parseIntent(getIntent());     // Catch: Exception -> L4
        finish();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().e("PushHuaweiActivity", "onCreate fail", e);
    }

    private void parseIntent(Intent r9) {
        if (r9.getData() == null) goto L26;
        String r0 = r9.getData().getQuery();
        if (r0.startsWith("msgid") == false) goto L21;
        long r2 = Long.parseLong(r9.getData().getQueryParameter("msgid"));
        String r1 = r0.substring(r0.indexOf(ContainerUtils.FIELD_DELIMITER) + 1);
        if (r1.startsWith("pushid") == false) goto L20;
        long r6 = Long.parseLong(r9.getData().getQueryParameter("pushid"));
        String r10 = r1.substring(r1.indexOf(ContainerUtils.FIELD_DELIMITER) + 1);
        if (r10.startsWith("payload") == false) goto L19;
        String r11 = r10.substring(r10.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 1);
        if (r11.equals("") == false) goto L13;
        PushLog r12 = PushLog.inst();
        String r3 = "PushHuaweiActivity.parseIntent payload is empty";
    L22:
        r12.log(r3);
        return;
    L13:
        JSONObject r4 = new JSONObject();
        r4.put("msgid", r2);     // Catch: JSONException -> L16
        r4.put("payload", new String(Base64.decode(r11, 0)));     // Catch: JSONException -> L16
        r4.put("pushid", r6);     // Catch: JSONException -> L16
    L18:
        TokenStore.getInstance().init(getApplicationContext());
        TokenStore.getInstance().dispatchNotification(getApplicationContext(), "NotificationClicked", "HUAWEI", r4);
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        goto L18
    L19:
        r12 = PushLog.inst();
        r3 = "PushHuaweiActivity.parseIntent newSubContent.startsWith not payload";
        goto L22
    L20:
        r12 = PushLog.inst();
        r3 = "PushHuaweiActivity.parseIntent content has no pushid";
        goto L22
    L21:
        r12 = PushLog.inst();
        r3 = "PushHuaweiActivity.parseIntent content.startsWith not msgid";
        goto L22
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        PushThreadPool.getPool().execute(new a(this));
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (isFinishing() == true) goto L6;
        finish();
        return;
    }
}
