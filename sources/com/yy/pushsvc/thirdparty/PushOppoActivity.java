package com.yy.pushsvc.thirdparty;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import com.yy.pushsvc.util.StringUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushOppoActivity extends Activity {
    public PushOppoActivity() {
    }

    static /* synthetic */ void access$000(PushOppoActivity r0) {
        r0.handleOnCreate();
    }

    private void handleOnCreate() {
        Log.e("PushOppoActivity", "onCreate: startActivity");     // Catch: Exception -> L4
        PushLog.inst().log("PushOppoActivity.onCreate:StartPushOppoActivity");     // Catch: Exception -> L4
        TokenStore.getInstance().init(getApplicationContext());     // Catch: Exception -> L4
        parseIntent(getIntent());     // Catch: Exception -> L4
        finish();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("PushOppoActivity.onCreate, exception:" + StringUtil.exception2String(e));
    }

    private void parseIntent(Intent r10) {
        long r4 = 0;
        if (r10.hasExtra("msgid") == false) goto L6;
        long r6 = Long.parseLong(r10.getStringExtra("msgid"));     // Catch: JSONException -> L16
    L8:
        if (r10.hasExtra("payload") == false) goto L10;
        String r3 = r10.getStringExtra("payload");     // Catch: JSONException -> L16
    L12:
        if (r10.hasExtra("pushid") == false) goto L14;
        r4 = Long.parseLong(r10.getStringExtra("pushid"));     // Catch: JSONException -> L16
    L14:
        JSONObject r11 = new JSONObject();     // Catch: JSONException -> L16
        r11.put("msgid", r6);     // Catch: JSONException -> L16
        r11.put("pushid", r4);     // Catch: JSONException -> L16
        r11.put("payload", r3);     // Catch: JSONException -> L16
        TokenStore.getInstance().init(getApplicationContext());     // Catch: JSONException -> L16
        TokenStore.getInstance().dispatchNotification(getApplicationContext(), "NotificationClicked", "OPPO", r11);     // Catch: JSONException -> L16
        PushLog.inst().log("PushOppoActivity.parseIntent, msgid:" + r6 + ",pushid=" + r4 + ", payload:" + r3);     // Catch: JSONException -> L16
        return;
    L10:
        r3 = "";
        goto L12
    L6:
        r6 = 0;
    L16:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r2) {
        super.onCreate(r2);
        PushThreadPool.getPool().execute(new AnonymousClass1(this));
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();     // Catch: Throwable -> L8
        if (isFinishing() == true) goto L6;
        finish();     // Catch: Throwable -> L8
    L6:
        setVisible(true);     // Catch: Throwable -> L8
        Log.e("PushOppoActivity", "onStart()");     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        Log.e("PushOppoActivity", "onStart: erro= " + th);
    }
}
