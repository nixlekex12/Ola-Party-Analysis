package com.yy.pushsvc.thirdparty;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.yy.pushsvc.receiver.YYPushCallBackManager;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.report.TokenRegisterState;
import com.yy.pushsvc.report.YYPushDeviceInfoHttp;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushLog;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushFirebaseMessagingService extends FirebaseMessagingService {
    public PushFirebaseMessagingService() {
    }

    private boolean isJsonObject(String r6) {
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L9
        if (r2.has("token") == false) goto L8;
        PushLog.inst().log("PushFirebaseMessagingSe.isJsonObject getToken from fcm , token:" + r2.getString("token"));     // Catch: Exception -> L9
        return true;
    L8:
        return false;
    L9:
        e = move-exception;
        PushLog.inst().log("PushFirebaseMessagingSe.isJsonObject exception:" + e);
        return false;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onDeletedMessages() {
        PushReporter.getInstance().newReportSucEvtToHiido(getApplicationContext(), "FcmDeleteMessageEventId");     // Catch: Throwable -> L4
        super.onDeletedMessages();     // Catch: Throwable -> L4
        return;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(@NonNull RemoteMessage r12) {
        AppPushInfo.preload(getApplicationContext());     // Catch: Throwable -> L23
        PushLog.inst().log("PushFirebaseMessagingService.onMessageReceived receive msg");     // Catch: Throwable -> L23
        String r3 = "";
        if (r12.getData().size() > 0) goto L6;
    L21:
        r12.getNotification();     // Catch: Throwable -> L23
        return;
    L6:
        if (r12.getData().containsKey("payload") == false) goto L9;
        r3 = r12.getData().get("payload");     // Catch: Throwable -> L23
    L9:
        if (r12.getData().containsKey("msgid") == false) goto L11;
        long r7 = Long.parseLong(r12.getData().get("msgid"));     // Catch: Throwable -> L23
    L13:
        if (r12.getData().containsKey("pushid") == false) goto L15;
        long r9 = Long.parseLong(r12.getData().get("pushid"));     // Catch: Throwable -> L23
    L17:
        if (r7 != 0) goto L20;
        PushLog.inst().log("PushFirebaseMessagingSe.onMessageReceived msgid is 0 filter the msg");     // Catch: Throwable -> L23
        return;
    L20:
        JSONObject r4 = new JSONObject();     // Catch: Throwable -> L23
        r4.put("payload", r3);     // Catch: Throwable -> L23
        r4.put("msgid", r7);     // Catch: Throwable -> L23
        r4.put("pushid", r9);     // Catch: Throwable -> L23
        r4.put("MsgData", r12.getData());     // Catch: Throwable -> L23
        TokenStore.getInstance().dispatchMsg(getApplicationContext(), FirebaseMessaging.INSTANCE_ID_SCOPE, r4);     // Catch: Throwable -> L23
        goto L21
    L15:
        r9 = 0;
        goto L17
    L11:
        r7 = 0;
    L23:
        th = move-exception;
        PushLog.inst().log("PushFirebaseMessagingSe.handle message received error" + Log.getStackTraceString(th));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageSent(String r1) {
        super.onMessageSent(r1);     // Catch: Throwable -> L4
        return;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(@NonNull String r5) {
        AppPushInfo.preload(getApplicationContext());     // Catch: Throwable -> L13
        if (AppPushInfo.isDealFcmToken() == true) goto L17;
        AppPushInfo.setIsDealFcmToken();     // Catch: Throwable -> L13
        if (isJsonObject(r5) == false) goto L8;
        r5 = new JSONObject(r5).optString("token", r5);     // Catch: Throwable -> L13
    L8:
        PushLog.inst().log("PushFirebaseMessagingSe.onNewToken NewToken:" + r5);     // Catch: Throwable -> L13
        YYPushDeviceInfoHttp.getInstance().addToken(FirebaseMessaging.INSTANCE_ID_SCOPE, r5);     // Catch: Throwable -> L13
        PushReporter.getInstance().reportEvent(getApplicationContext(), "register_fcm_token_success");     // Catch: Throwable -> L13
        TokenRegisterState.getInstance().addRegisterTokenState(FirebaseMessaging.INSTANCE_ID_SCOPE, Boolean.TRUE, null, null);     // Catch: Throwable -> L13
        PushReporter.getInstance().newReportSucEvtToHiido(getApplicationContext(), "FcmTokenCallBackIsJsonObject");     // Catch: Throwable -> L13
        TokenStore.getInstance().dispatchToken(getApplicationContext(), FirebaseMessaging.INSTANCE_ID_SCOPE, r5);     // Catch: Throwable -> L13
        String r0 = "fcm:" + r5;     // Catch: Throwable -> L13
        if (YYPushCallBackManager.getInstance().getPushTokenCallBack() == null) goto L11;
        YYPushCallBackManager.getInstance().getPushTokenCallBack().onSuccess(r0);     // Catch: Throwable -> L13
        PushLog.inst().log("PushFirebaseMessagingSe.onNewToken, call IYYPushTokenCallback.onSuccess, token = " + r0);     // Catch: Throwable -> L13
        YYPushCallBackManager.getInstance().getPushTokenCallBack().onUpdateServerUninstallFcmToken(r5);     // Catch: Throwable -> L13
        return;
    L11:
        Log.e("PushFirebaseMessagingSe", "onNewToken callback is null");     // Catch: Throwable -> L13
        AppPushInfo.saveFcmToken(r0);     // Catch: Throwable -> L13
        return;
    L17:
        return;
    L13:
        th = move-exception;
        PushLog.inst().log("PushFirebaseMessagingSe.handle new token error" + Log.getStackTraceString(th));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onSendError(String r1, Exception r2) {
        super.onSendError(r1, r2);     // Catch: Throwable -> L4
        return;
    }
}
