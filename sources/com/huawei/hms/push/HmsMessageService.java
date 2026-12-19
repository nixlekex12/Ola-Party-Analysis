package com.huawei.hms.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.log.HMSLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HmsMessageService extends Service {
    public static final String PROXY_TYPE = "proxy_type";
    public static final String SUBJECT_ID = "subject_id";
    public final Messenger a;

    private class a implements t.a {
        public final /* synthetic */ HmsMessageService a;

        public a(HmsMessageService r1) {
            this.a = r1;
        }

        public /* synthetic */ a(HmsMessageService r1, com.huawei.hms.push.a r2) {
            this(r1);
        }

        @Override // com.huawei.hms.push.t.a
        public void handleMessage(Message r4) {
            if (r4 != null) goto L6;
            HMSLog.e("HmsMessageService", "receive message is null");
            return;
        L6:
            HMSLog.i("HmsMessageService", "handle message start...");
            Bundle r5 = Message.obtain(r4).getData();
            if (r5 == null) goto L10;
            Intent r0 = new Intent();
            r0.putExtras(r5);
            r0.putExtra(RemoteMessageConst.INPUT_TYPE, r5.getInt(RemoteMessageConst.INPUT_TYPE, -1));
            this.a.handleIntentMessage(r0);
            return;
        }
    }

    public HmsMessageService() {
        this.a = new Messenger(new t(new a(this, null)));
    }

    public final Bundle a(Intent r4) {
        Bundle r0 = new Bundle();
        r0.putString("message_id", r4.getStringExtra("message_id"));
        r0.putByteArray(RemoteMessageConst.MSGBODY, r4.getByteArrayExtra(RemoteMessageConst.MSGBODY));
        r0.putString(RemoteMessageConst.DEVICE_TOKEN, r4.getStringExtra(RemoteMessageConst.DEVICE_TOKEN));
        if (r4.getIntExtra(RemoteMessageConst.INPUT_TYPE, -1) != 1) goto L5;
        r0.putInt(RemoteMessageConst.INPUT_TYPE, 1);
    L5:
        return r0;
    }

    public final synchronized void a(Intent r6, Bundle r7, String r8) {
        monitor-enter(this);
        String r0 = r6.getStringExtra(RemoteMessageConst.DEVICE_TOKEN);     // Catch: Throwable -> L24
        a(r0, r8);     // Catch: Throwable -> L24
        Context r1 = getApplicationContext();     // Catch: Throwable -> L24
        int r3 = 0;
        boolean r2 = !TextUtils.isEmpty(BaseUtils.getCacheData(r1, r1.getPackageName(), false));     // Catch: Throwable -> L24
        if (r7.isEmpty() == false) goto L8;
        if (r2 == false) goto L8;
        HMSLog.i("HmsMessageService", "onNewToken to host app.");     // Catch: Throwable -> L24
        onNewToken(r0);     // Catch: Throwable -> L24
        BaseUtils.deleteCacheData(r1, r1.getPackageName());     // Catch: Throwable -> L24
    L8:
        if (TextUtils.isEmpty(r8) == false) goto L21;
        String[] r9 = BaseUtils.getSubjectIds(r1);     // Catch: Throwable -> L24
        if (r9 != null) goto L12;
    L18:
        HMSLog.i("HmsMessageService", "onNewToken to host app with bundle.");     // Catch: Throwable -> L24
        r7.putString("belongId", r6.getStringExtra("belongId"));     // Catch: Throwable -> L24
        onNewToken(r0, r7);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L12:
        if (r9.length == 0) goto L18;
    L15:
        if (r3 >= r9.length) goto L17;
        Bundle r10 = new Bundle();     // Catch: Throwable -> L24
        r10.putString(SUBJECT_ID, r9[r3]);     // Catch: Throwable -> L24
        HMSLog.i("HmsMessageService", "onNewToken to sub app, subjectId:" + r9[r3]);     // Catch: Throwable -> L24
        onNewToken(r0, r10);     // Catch: Throwable -> L24
        a(r0, r9[r3]);     // Catch: Throwable -> L24
        r3 = r3 + 1;     // Catch: Throwable -> L24
        goto L15
    L17:
        BaseUtils.clearSubjectIds(r1);     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);
        return;
    L21:
        HMSLog.i("HmsMessageService", "onNewToken to sub app, subjectId:" + r8);     // Catch: Throwable -> L24
        onNewToken(r0, r7);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public final synchronized void a(Intent r4, Bundle r5, String r6, int r7) {
        monitor-enter(this);
        Context r8 = getApplicationContext();     // Catch: Throwable -> L24
        int r1 = 0;
        boolean r0 = !TextUtils.isEmpty(BaseUtils.getCacheData(r8, r8.getPackageName(), false));     // Catch: Throwable -> L24
        if (r5.isEmpty() == false) goto L8;
        if (r0 == false) goto L8;
        HMSLog.i("HmsMessageService", "onTokenError to host app.");     // Catch: Throwable -> L24
        onTokenError(new BaseException(r7));     // Catch: Throwable -> L24
        BaseUtils.deleteCacheData(r8, r8.getPackageName());     // Catch: Throwable -> L24
    L8:
        if (TextUtils.isEmpty(r6) == false) goto L21;
        String[] r9 = BaseUtils.getSubjectIds(r8);     // Catch: Throwable -> L24
        if (r9 != null) goto L12;
    L18:
        HMSLog.i("HmsMessageService", "onTokenError to host app with bundle.");     // Catch: Throwable -> L24
        onTokenError(new BaseException(r7), r5);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L12:
        if (r9.length == 0) goto L18;
    L15:
        if (r1 >= r9.length) goto L17;
        Bundle r10 = new Bundle();     // Catch: Throwable -> L24
        r10.putString(SUBJECT_ID, r9[r1]);     // Catch: Throwable -> L24
        HMSLog.i("HmsMessageService", "onTokenError to sub app, subjectId:" + r9[r1]);     // Catch: Throwable -> L24
        onTokenError(new BaseException(r7), r10);     // Catch: Throwable -> L24
        r1 = r1 + 1;     // Catch: Throwable -> L24
        goto L15
    L17:
        BaseUtils.clearSubjectIds(r8);     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);
        return;
    L21:
        HMSLog.i("HmsMessageService", "onTokenError to sub app, subjectId:" + r6);     // Catch: Throwable -> L24
        onTokenError(new BaseException(r7), r5);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    public final void a(Intent r7, String r8) {
        ErrorEnum r0 = ErrorEnum.SUCCESS;
        int r1 = r7.getIntExtra("error", r0.getInternalCode());
        a(PushNaming.GETTOKEN_ASYNC_RSP, r8, r1);
        String r2 = r7.getStringExtra("subjectId");
        String r3 = r7.getStringExtra("message_proxy_type");
        HMSLog.i("HmsMessageService", "doOnNewToken:transactionId = " + r8 + " , internalCode = " + r1 + ",subjectId:" + r2 + ",proxyType:" + r3);
        Bundle r9 = new Bundle();
        if (TextUtils.isEmpty(r2) == true) goto L6;
        r9.putString(SUBJECT_ID, r2);
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        r9.putString(PROXY_TYPE, r3);
    L9:
        if (r1 != r0.getInternalCode()) goto L11;
        HMSLog.i("HmsMessageService", "Apply token OnNewToken, subId: " + r2);
        a(r7, r9, r2);
        return;
    L11:
        HMSLog.i("HmsMessageService", "Apply token failed, subId: " + r2);
        a(r7, r9, r2, r1);
    }

    public final void a(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Context r0 = getApplicationContext();
        if (r4.equals(BaseUtils.getLocalToken(r0, r5)) == true) goto L9;
        HMSLog.i("HmsMessageService", "receive a token, refresh the local token");
        BaseUtils.saveToken(r0, r5, r4);
        return;
    L9:
        BaseUtils.reportAaidToken(r0, r4);
    }

    public final void a(String r2, String r3, int r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        r3 = "null";
    L5:
        PushBiUtil.reportExit(getApplicationContext(), r2, r3, r4);
    }

    public final void b(Intent r8) {
        HMSLog.i("HmsMessageService", "parse batch response.");
        String r9 = r8.getStringExtra("batchMsgbody");
        if (TextUtils.isEmpty(r9) == false) goto L21;
        return;
    L21:
        JSONArray r1 = new JSONArray(r9);     // Catch: JSONException -> L19
        int r10 = 0;
    L6:
        if (r10 >= r1.length()) goto L26;
        JSONObject r2 = r1.getJSONObject(r10);     // Catch: JSONException -> L19
        String r3 = r2.optString("transactionId");     // Catch: JSONException -> L19
        String r4 = r2.optString(RemoteMessageConst.MSGID);     // Catch: JSONException -> L19
        int r5 = r2.optInt("ret", ErrorEnum.ERROR_UNKNOWN.getInternalCode());     // Catch: JSONException -> L19
        if (ErrorEnum.SUCCESS.getInternalCode() != r5) goto L17;
        b(r3, r4);     // Catch: JSONException -> L19
    L18:
        r10 = r10 + 1;
        goto L6
    L17:
        b(r3, r4, r5);     // Catch: JSONException -> L19
        goto L18
    L26:
        return;
    L19:
        HMSLog.w("HmsMessageService", "parse batch response failed.");
    }

    public final void b(String r3, String r4) {
        HMSLog.i("HmsMessageService", "onMessageSent, message id:" + r4 + ", transactionId: " + r3);
        a(PushNaming.UPSEND_MSG_ASYNC_RSP, r3, ErrorEnum.SUCCESS.getInternalCode());
        onMessageSent(r4);
    }

    public final void b(String r3, String r4, int r5) {
        HMSLog.i("HmsMessageService", "onSendError, message id:" + r4 + " error:" + r5 + ", transactionId: " + r3);
        a(PushNaming.UPSEND_MSG_ASYNC_RSP, r3, r5);
        onSendError(r4, new SendException(r5));
    }

    public void doMsgReceived(Intent r2) {
        onMessageReceived(new RemoteMessage(a(r2)));
    }

    public void handleIntentMessage(Intent r7) {
        if (r7 != null) goto L73;
        HMSLog.e("HmsMessageService", "receive message is null");
        return;
    L73:
        String r1 = r7.getStringExtra("message_id");     // Catch: Exception -> L66 RuntimeException -> L68
        String r2 = r7.getStringExtra(RemoteMessageConst.MSGTYPE);     // Catch: Exception -> L66 RuntimeException -> L68
        String r3 = r7.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);     // Catch: Exception -> L66 RuntimeException -> L68
        if ("new_token".equals(r2) == false) goto L20;
        HMSLog.i("HmsMessageService", "onNewToken");     // Catch: Exception -> L66 RuntimeException -> L68
        a(r7, r3);     // Catch: Exception -> L66 RuntimeException -> L68
    L72:
        return;
    L20:
        if ("received_message".equals(r2) == false) goto L29;
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L66 RuntimeException -> L68
        r4.append("onMessageReceived, message id:");     // Catch: Exception -> L66 RuntimeException -> L68
        r4.append(r1);     // Catch: Exception -> L66 RuntimeException -> L68
        HMSLog.i("HmsMessageService", r4.toString());     // Catch: Exception -> L66 RuntimeException -> L68
        a(PushNaming.RECEIVE_MSG_RSP, r1, ErrorEnum.SUCCESS.getInternalCode());     // Catch: Exception -> L66 RuntimeException -> L68
        doMsgReceived(r7);     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L29:
        if ("sent_message".equals(r2) == false) goto L35;
        b(r3, r1);     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L35:
        if ("send_error".equals(r2) == false) goto L40;
        b(r3, r1, r7.getIntExtra("error", ErrorEnum.ERROR_UNKNOWN.getInternalCode()));     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L40:
        if ("delivery".equals(r2) == false) goto L53;
        int r8 = r7.getIntExtra("error", ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode());     // Catch: Exception -> L66 RuntimeException -> L68
        StringBuilder r5 = new StringBuilder();     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append("onMessageDelivery, message id:");     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append(r1);     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append(", status:");     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append(r8);     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append(", transactionId: ");     // Catch: Exception -> L66 RuntimeException -> L68
        r5.append(r3);     // Catch: Exception -> L66 RuntimeException -> L68
        HMSLog.i("HmsMessageService", r5.toString());     // Catch: Exception -> L66 RuntimeException -> L68
        a(PushNaming.UPSEND_RECEIPT, r3, r8);     // Catch: Exception -> L66 RuntimeException -> L68
        onMessageDelivered(r1, new SendException(r8));     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L53:
        if ("server_deleted_message".equals(r2) == false) goto L60;
        StringBuilder r9 = new StringBuilder();     // Catch: Exception -> L66 RuntimeException -> L68
        r9.append("delete message, message id:");     // Catch: Exception -> L66 RuntimeException -> L68
        r9.append(r1);     // Catch: Exception -> L66 RuntimeException -> L68
        HMSLog.i("HmsMessageService", r9.toString());     // Catch: Exception -> L66 RuntimeException -> L68
        onDeletedMessages();     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L60:
        if ("batchSent".equals(r2) == false) goto L62;
        b(r7);     // Catch: Exception -> L66 RuntimeException -> L68
        goto L72
    L62:
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L66 RuntimeException -> L68
        r10.append("Receive unknown message: ");     // Catch: Exception -> L66 RuntimeException -> L68
        r10.append(r2);     // Catch: Exception -> L66 RuntimeException -> L68
        HMSLog.e("HmsMessageService", r10.toString());     // Catch: Exception -> L66 RuntimeException -> L68
    L68:
        e = e;
        StringBuilder r6 = new StringBuilder();
        String r11 = "handle intent RuntimeException: ";
    L70:
        r6.append(r11);
        r6.append(e.getMessage());
        HMSLog.e("HmsMessageService", r6.toString());
        return;
    L66:
        e = e;
        r6 = new StringBuilder();
        r11 = "handle intent exception: ";
        goto L70
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r2) {
        HMSLog.i("HmsMessageService", "start to bind");
        return this.a.getBinder();
    }

    public void onDeletedMessages() {
    }

    @Override // android.app.Service
    public void onDestroy() {
        HMSLog.i("HmsMessageService", "start to destroy");
        super.onDestroy();
    }

    public void onMessageDelivered(String r1, Exception r2) {
    }

    public void onMessageReceived(RemoteMessage r1) {
    }

    public void onMessageSent(String r1) {
    }

    public void onNewToken(String r1) {
    }

    public void onNewToken(String r1, Bundle r2) {
    }

    public void onSendError(String r1, Exception r2) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent r2, int r3, int r4) {
        HMSLog.i("HmsMessageService", "start to command , startId = " + r4);
        handleIntentMessage(r2);
        return 2;
    }

    public void onTokenError(Exception r1) {
    }

    public void onTokenError(Exception r1, Bundle r2) {
    }
}
