package com.yy.pushsvc.facknotification;

import android.content.Context;
import android.content.Intent;
import com.yy.pushsvc.IAcquireAppState;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.receiver.YYPushMsgDispatcher;
import com.yy.pushsvc.util.NotificationUtil;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class FackIntercept implements YYPushMsgDispatcher.IChainIntercept {
    public FackIntercept() {
    }

    private void checkNotification(Context r15, int r16, JSONObject r17, int r18, int r19, boolean r20, long r21, int r23, String r24, String r25, String r26, String r27) {
        NotificationEntity r13 = new NotificationEntity(r16, r17.toString(), r18, r19, r20, r21, r23, r24, r25, r26, r27);
        FakeNotificationManager.getInstance().showNotification(r15, r13, false);
    }

    @Override // com.yy.pushsvc.receiver.YYPushMsgDispatcher.IChainIntercept
    public boolean intercept(Intent r23, Context r24) {
        if (FakeNotificationManager.getInstance().getFakeConfig().isFakeNotificationEnable() == true) goto L38;
        return false;
    L38:
        boolean r5 = NotificationUtil.isNotificationEnabled(r24);     // Catch: Throwable -> L37
        if (r23.hasExtra("payload") == false) goto L36;
        String r18 = r23.getStringExtra("ChannelType");     // Catch: Throwable -> L37
        if (r23.hasExtra("pushType") == false) goto L10;
        int r17 = r23.getIntExtra("pushType", 0);     // Catch: Throwable -> L37
    L11:
        long r15 = r23.getLongExtra("MsgID", 0);     // Catch: Throwable -> L37
        JSONObject r11 = new JSONObject(new String(r23.getByteArrayExtra("payload"), StandardCharsets.UTF_8));     // Catch: Throwable -> L37
        if (r11.optInt("suspend_flag", 0) != 1) goto L36;
        IAcquireAppState r3 = YYPush.getInstance().getAcquireAppState();     // Catch: Throwable -> L37
        if (r3 == null) goto L16;
        boolean r4 = r3.isUnDisturb();     // Catch: Throwable -> L37
    L17:
        if (r5 == false) goto L19;
        if (r4 == false) goto L36;
    L19:
        int r13 = NotificationUtil.createNotificationId(r15);     // Catch: Throwable -> L37
        int r10 = r11.optInt("yycustompushtype");     // Catch: Throwable -> L37
        if (r11.has("yycustompushlargetype") == true) goto L22;
    L28:
        int r12 = 0;
    L29:
        boolean r14 = false;
    L30:
        String r19 = r11.optString("title");     // Catch: Throwable -> L37
        String r20 = r11.optString("desc");     // Catch: Throwable -> L37
        long r0 = r23.getLongExtra("PushID", 0);     // Catch: Throwable -> L37
        String r2 = r0 + "";     // Catch: Throwable -> L37
        if (r0 != 0) goto L33;
        String r21 = r11.optString("pushId");     // Catch: Throwable -> L37
    L34:
        checkNotification(r24, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21);     // Catch: Throwable -> L37
        return true;
    L33:
        r21 = r2;
        goto L34
    L22:
        if (r11.has("yycustompushlargedata") == false) goto L28;
        int r6 = r11.getInt("yycustompushlargetype");     // Catch: Throwable -> L37
        JSONObject r1 = r11.optJSONObject("yycustompushlargedata");     // Catch: Throwable -> L37
        if (r6 <= 0) goto L27;
        if (r1 == null) goto L27;
        r12 = r6;
        r14 = true;
    L27:
        r12 = r6;
        goto L29
    L16:
        r4 = false;
        goto L17
    L10:
        r17 = 0;
    L36:
        return false;
    }
}
