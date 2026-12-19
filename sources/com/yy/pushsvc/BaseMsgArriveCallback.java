package com.yy.pushsvc;

import android.content.Context;
import android.content.Intent;
import com.yy.pushsvc.util.PushLog;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class BaseMsgArriveCallback implements IMsgArriveCallback {
    public BaseMsgArriveCallback() {
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onAppBindRes(int r2, String r3, Context r4) {
        PushLog.inst().log("BaseMsgArriveCallback,onAppBindRes,account=" + r3);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onAppUnbindRes(int r2, String r3, Context r4) {
        PushLog.inst().log("BaseMsgArriveCallback,onAppUnbindRes,account=" + r3);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onDelTagRes(int r3, Context r4) {
        PushLog.inst().log("BaseMsgArriveCallback,onDelTagRes,resCode=" + r3);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onNotificationArrived(long r1, byte[] r3, String r4, Context r5) {
        PushLog.inst().log("BaseMsgArriveCallback,onNotificationArrived,payload=" + new String(r3));
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onNotificationClicked(long r1, byte[] r3, String r4, Context r5) {
        PushLog.inst().log("BaseMsgArriveCallback,onNotificationClicked,payload=" + new String(r3));
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushMessageReceived(long r1, byte[] r3, String r4, Context r5, Map<String, String> r6) {
        PushLog.inst().log("BaseMsgArriveCallback,onPushMessageReceived,msgBody=" + new String(r3));
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onPushUnreadMsgReceived(Context r11, String r12, JSONArray r13) {
        PushLog.inst().log("BaseMsgArriveCallback,onPushUnreadMsgReceived,payload=" + r13.toString());
        int r0 = 0;
    L4:
        if (r0 >= r13.length()) goto L10;
        JSONObject r1 = (JSONObject) r13.get(r0);     // Catch: Exception -> L7
        long r4 = r1.getLong("msgid");     // Catch: Exception -> L7
        String r2 = r1.getString("payload");     // Catch: Exception -> L7
        r1.getLong("pushid");     // Catch: Exception -> L7
        onPushMessageReceived(r4, r2.getBytes(), r12, r11, null);     // Catch: Exception -> L7
    L9:
        r0 = r0 + 1;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onSetTagRes(int r3, Context r4) {
        PushLog.inst().log("BaseMsgArriveCallback,onSetTagRes,resCode=" + r3);
    }

    @Override // com.yy.pushsvc.IMsgArriveCallback
    public void onTokenReceived(String r2, byte[] r3, boolean r4, Context r5) {
        PushLog.inst().log("BaseMsgArriveCallback,onTokenReceived,type=" + r2 + ",token=" + new String(r3));
    }

    public void startClickActivity(long r2, byte[] r4, Context r5, Class r6) {
        Intent r0 = new Intent(r5, r6);
        r0.putExtra("payload", new String(r4));
        r0.putExtra("msgid", r2 + "");
        r0.addFlags(536870912);
        r0.addFlags(67108864);
        r0.addFlags(268435456);
        r5.startActivity(r0);
    }
}
