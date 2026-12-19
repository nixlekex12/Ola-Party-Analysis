package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.f;
import com.huawei.hms.push.h;
import com.huawei.hms.push.s;
import com.huawei.hms.push.utils.JsonUtil;
import com.huawei.hms.push.v;
import com.huawei.hms.push.w;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class PushReceiver extends BroadcastReceiver {

    private static class a implements Runnable {
        public Context a;
        public Intent b;

        public a(Context r1, Intent r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ a(Context r1, Intent r2, f r3) {
            this(r1, r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = "message_proxy_type";
            Intent r4 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            r4.setPackage(this.b.getPackage());
            JSONObject r5 = PushReceiver.a(this.b);     // Catch: RuntimeException -> L50
            String r6 = JsonUtil.getString(r5, "moduleName", "");     // Catch: RuntimeException -> L50
            int r7 = JsonUtil.getInt(r5, "msgType", 0);     // Catch: RuntimeException -> L50
            int r8 = JsonUtil.getInt(r5, "status", 0);     // Catch: RuntimeException -> L50
            if (ErrorEnum.SUCCESS.getInternalCode() == r8) goto L12;
            r8 = ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode();     // Catch: RuntimeException -> L50
        L12:
            Bundle r9 = new Bundle();     // Catch: RuntimeException -> L50
            if ("Push".equals(r6) == false) goto L28;
            if (r7 != 1) goto L28;
            r9.putString(RemoteMessageConst.MSGTYPE, "delivery");     // Catch: RuntimeException -> L50
            r9.putString("message_id", JsonUtil.getString(r5, RemoteMessageConst.MSGID, ""));     // Catch: RuntimeException -> L50
            r9.putInt("error", r8);     // Catch: RuntimeException -> L50
            r0 = CommonCode.MapKey.TRANSACTION_ID;
            String r1 = JsonUtil.getString(r5, "transactionId", "");     // Catch: RuntimeException -> L50
        L26:
            r9.putString(r0, r1);     // Catch: RuntimeException -> L50
            if (new h().a(this.a, r9, r4) == false) goto L46;
            StringBuilder r2 = new StringBuilder();     // Catch: RuntimeException -> L50
            r2.append("receive ");     // Catch: RuntimeException -> L50
            r2.append(this.b.getAction());     // Catch: RuntimeException -> L50
            r2.append(" and start service success");     // Catch: RuntimeException -> L50
            HMSLog.i("PushReceiver", r2.toString());     // Catch: RuntimeException -> L50
            return;
        L46:
            StringBuilder r3 = new StringBuilder();     // Catch: RuntimeException -> L50
            r3.append("receive ");     // Catch: RuntimeException -> L50
            r3.append(this.b.getAction());     // Catch: RuntimeException -> L50
            r3.append(" and start service failed");     // Catch: RuntimeException -> L50
            HMSLog.e("PushReceiver", r3.toString());     // Catch: RuntimeException -> L50
            return;
        L28:
            if (this.b.getExtras() == null) goto L31;
            r9.putAll(this.b.getExtras());     // Catch: RuntimeException -> L50
        L31:
            r9.putString(RemoteMessageConst.MSGTYPE, "received_message");     // Catch: RuntimeException -> L50
            r9.putString("message_id", this.b.getStringExtra("msgIdStr"));     // Catch: RuntimeException -> L50
            r9.putByteArray(RemoteMessageConst.MSGBODY, this.b.getByteArrayExtra("msg_data"));     // Catch: RuntimeException -> L50
            r9.putString(RemoteMessageConst.DEVICE_TOKEN, w.a(this.b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN)));     // Catch: RuntimeException -> L50
            r9.putInt(RemoteMessageConst.INPUT_TYPE, 1);     // Catch: RuntimeException -> L50
            r1 = this.b.getStringExtra("message_proxy_type");     // Catch: RuntimeException -> L50
        L50:
            HMSLog.e("PushReceiver", "handle push message occur exception.");
        }
    }

    private static class b implements Runnable {
        public Context a;
        public Intent b;

        public b(Context r1, Intent r2) {
            this.a = r1;
            this.b = r2;
        }

        public /* synthetic */ b(Context r1, Intent r2, f r3) {
            this(r1, r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r6 = this.b.getByteArrayExtra(RemoteMessageConst.DEVICE_TOKEN);     // Catch: Exception -> L25 RejectedExecutionException -> L26
            if (r6 == null) goto L23;
            if (r6.length == 0) goto L23;
            StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r7.append("receive a push token: ");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r7.append(this.a.getPackageName());     // Catch: Exception -> L25 RejectedExecutionException -> L26
            HMSLog.i("PushReceiver", r7.toString());     // Catch: Exception -> L25 RejectedExecutionException -> L26
            Intent r8 = new Intent("com.huawei.push.action.MESSAGING_EVENT");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r8.setPackage(this.b.getPackage());     // Catch: Exception -> L25 RejectedExecutionException -> L26
            Bundle r9 = new Bundle();     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putString(RemoteMessageConst.MSGTYPE, "new_token");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putString(RemoteMessageConst.DEVICE_TOKEN, w.a(r6));     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putString(CommonCode.MapKey.TRANSACTION_ID, this.b.getStringExtra(CommonCode.MapKey.TRANSACTION_ID));     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putString("subjectId", this.b.getStringExtra("subjectId"));     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putInt("error", this.b.getIntExtra("error", ErrorEnum.SUCCESS.getInternalCode()));     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r9.putString("belongId", this.b.getStringExtra("belongId"));     // Catch: Exception -> L25 RejectedExecutionException -> L26
            if (new h().a(this.a, r9, r8) == true) goto L30;
            StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r0.append("receive ");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r0.append(this.b.getAction());     // Catch: Exception -> L25 RejectedExecutionException -> L26
            r0.append(" and start service failed");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            HMSLog.e("PushReceiver", r0.toString());     // Catch: Exception -> L25 RejectedExecutionException -> L26
            return;
        L30:
            return;
        L23:
            HMSLog.i("PushReceiver", "get a deviceToken, but it is null or empty");     // Catch: Exception -> L25 RejectedExecutionException -> L26
            return;
        L26:
            String r1 = "execute task error";
        L27:
            HMSLog.e("PushReceiver", r1);
            return;
        L25:
            r1 = "handle push token error";
            goto L27
        }
    }

    public PushReceiver() {
    }

    public static /* synthetic */ JSONObject a(Intent r0) throws RuntimeException {
        return b(r0);
    }

    public static JSONObject a(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
    }

    public static JSONObject a(byte[] r1) {
        return new JSONObject(w.a(r1));
    L4:
        HMSLog.w("PushReceiver", "JSONException:parse message body failed.");
        return null;
    }

    public static JSONObject b(Intent r4) throws RuntimeException {
        JSONObject r5 = a(r4.getByteArrayExtra("msg_data"));
        JSONObject r0 = a(r5);
        String r1 = JsonUtil.getString(r0, RemoteMessageConst.DATA, null);
        if (s.a(r0, b(r0), r1) == false) goto L6;
        return r5;
    L6:
        if (TextUtils.isEmpty(r1) == false) goto L11;
        return null;
    L11:
        return new JSONObject(r1);
    L10:
        return null;
    }

    public static JSONObject b(JSONObject r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return r1.optJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
    }

    public final void a(Context r5, Intent r6) {
    L11:
        String r7 = "handlePushMessageEvent execute task runtime exception.";
    L12:
        HMSLog.e("PushReceiver", r7);
        return;
    L10:
        r7 = "handlePushMessageEvent execute task error";
        goto L12
    L4:
        if (r6.hasExtra("msg_data") == false) goto L8;
        v.a().execute(new a(r5, r6, null));     // Catch: Exception -> L10 RuntimeException -> L11
    L14:
        return;
    L8:
        HMSLog.i("PushReceiver", "This push message dose not sent by hwpush.");     // Catch: Exception -> L10 RuntimeException -> L11
        goto L14
    }

    public final void b(Context r5, Intent r6) {
    L11:
        String r7 = "handlePushMessageEvent execute task runtime exception.";
    L12:
        HMSLog.e("PushReceiver", r7);
        return;
    L10:
        r7 = "handlePushTokenEvent execute task error";
        goto L12
    L4:
        if (r6.hasExtra(RemoteMessageConst.DEVICE_TOKEN) == false) goto L8;
        v.a().execute(new b(r5, r6, null));     // Catch: Exception -> L10 RuntimeException -> L11
    L14:
        return;
    L8:
        HMSLog.i("PushReceiver", "This message dose not sent by hwpush.");     // Catch: Exception -> L10 RuntimeException -> L11
        goto L14
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r4, Intent r5) {
        if (r5 == null) goto L24;
        if (r4 == null) goto L25;
        HMSLog.i("PushReceiver", "push receive broadcast message, Intent:" + r5.getAction() + " pkgName:" + r4.getPackageName());
        r5.getStringExtra("TestIntent");     // Catch: Exception -> L18
        String r0 = r5.getAction();
        if (ResourceLoaderUtil.getmContext() != null) goto L11;
        ResourceLoaderUtil.setmContext(r4.getApplicationContext());
    L11:
        if ("com.huawei.android.push.intent.REGISTRATION".equals(r0) == false) goto L14;
        b(r4, r5);
        return;
    L14:
        if ("com.huawei.android.push.intent.RECEIVE".equals(r0) == false) goto L16;
        a(r4, r5);
        return;
    L16:
        HMSLog.i("PushReceiver", "message can't be recognised.");
        return;
    L18:
        HMSLog.e("PushReceiver", "intent has some error");
        return;
    L25:
        return;
    }
}
