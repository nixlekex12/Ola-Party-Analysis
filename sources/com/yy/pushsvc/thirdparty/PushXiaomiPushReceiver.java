package com.yy.pushsvc.thirdparty;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageReceiver;
import com.yy.pushsvc.receiver.YYPushCallBackManager;
import com.yy.pushsvc.report.PushReporter;
import com.yy.pushsvc.report.TokenRegisterState;
import com.yy.pushsvc.report.YYPushDeviceInfoHttp;
import com.yy.pushsvc.simplify.AppPushInfo;
import com.yy.pushsvc.simplify.TokenStore;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.StringUtil;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class PushXiaomiPushReceiver extends PushMessageReceiver {
    public PushXiaomiPushReceiver() {
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public final void onNotificationMessageArrived(Context r5, MiPushMessage r6) {
        AppPushInfo.preload(r5);     // Catch: Exception -> L4
        TokenStore.getInstance().dispatchNotification(r5, "NotificationArrived", "Xiaomi", new JSONObject(r6.getContent()));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("PushXiaomiPushReceiver.onNotificationMessageArrived unmarshall failed: " + StringUtil.exception2String(e));
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public final void onNotificationMessageClicked(Context r5, MiPushMessage r6) {
        TokenStore.getInstance().dispatchNotification(r5, "NotificationClicked", "Xiaomi", new JSONObject(r6.getContent()));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("PushXiaomiPushReceiver.onNotificationMessageClicked unmarshall failed: " + StringUtil.exception2String(e));
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public final void onReceivePassThroughMessage(Context r3, MiPushMessage r4) {
        AppPushInfo.preload(r3);     // Catch: Exception -> L4
        TokenStore.getInstance().dispatchMsg(r3, "Xiaomi", r4.getContent());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        PushLog.inst().log("PushXiaomiPushReceiver.onReceivePassThroughMessage unmarshall failed: " + StringUtil.exception2String(e));
    }

    @Override // com.xiaomi.mipush.sdk.PushMessageReceiver
    public final void onReceiveRegisterResult(Context r11, MiPushCommandMessage r12) {
        AppPushInfo.preload(r11);
        String r0 = r12.getCommand();
        List<String> r1 = r12.getCommandArguments();
        if (r1 != null) goto L5;
    L7:
        String r2 = null;
    L9:
        if ("register".equals(r0) == true) goto L11;
        TokenRegisterState.getInstance().addRegisterTokenState("Xiaomi", Boolean.FALSE, r0, r12.getReason());
        PushReporter.getInstance().reportEvent(r11, "register_xiaomi_token_failure", "command is " + r0 + ", reason:" + r12.getReason());
        PushLog r13 = PushLog.inst();
        String r14 = "PushXiaomiPushReceiver.onReceiveRegisterResult command failed, command = " + r0 + ", reason:" + r12.getReason();
    L23:
        r13.log(r14);
        return;
    L11:
        if (r12.getResultCode() != 0) goto L21;
        PushLog.inst().log("PushXiaomiPushReceiver.onReceiveRegisterResult regid is " + r2 + ", AppRegion is " + MiPushClient.getAppRegion(r11));
        if (r2 == null) goto L15;
        TokenRegisterState.getInstance().addRegisterTokenState("Xiaomi", Boolean.TRUE, null, null);
        PushReporter.getInstance().reportEvent(r11, "register_xiaomi_token_success");
    L15:
        if (r2 != null) goto L18;
        TokenRegisterState.getInstance().addRegisterTokenState("Xiaomi", Boolean.FALSE, "401", "xiaomiToken is null reason:" + r12.getReason());
        PushReporter.getInstance().reportEvent(r11, "register_xiaomi_token_failure", "xiaomiToken is null," + r12.getReason());
        return;
    L18:
        YYPushDeviceInfoHttp.getInstance().addToken("Xiaomi", r2);
        TokenStore.getInstance().dispatchToken(r11, "Xiaomi", r2);
        String r15 = "xiaomi:" + r2;
        if (YYPushCallBackManager.getInstance().getPushTokenCallBack() == null) goto L25;
        YYPushCallBackManager.getInstance().getPushTokenCallBack().onSuccess(r15);
        PushLog.inst().log("PushXiaomiPushReceiver.onReceiveRegisterResult, call IYYPushTokenCallback.onSuccess, token = " + r15);
        return;
    L25:
        return;
    L21:
        TokenRegisterState.getInstance().addRegisterTokenState("Xiaomi", Boolean.FALSE, String.valueOf(r12.getResultCode()), r12.getReason());
        PushReporter.getInstance().reportEvent(r11, "register_xiaomi_token_failure", "xiaomiToken is null," + r12.getReason());
        r13 = PushLog.inst();
        r14 = "PushXiaomiPushReceiver.onReceiveRegisterResult failed, errorcode = " + r12.getResultCode() + ", message = " + r12.toString();
        goto L23
    L5:
        if (r1.size() <= 0) goto L7;
        r2 = r1.get(0);
        goto L9
    }
}
