package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.di;
import com.xiaomi.push.dx;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PushMessageHelper {
    private static int pushMode;

    static {
    }

    public PushMessageHelper() {
    }

    public static MiPushCommandMessage generateCommandMessage(String r1, List<String> r2, long r3, String r5, String r6) {
        MiPushCommandMessage r0 = new MiPushCommandMessage();
        r0.setCommand(r1);
        r0.setCommandArguments(r2);
        r0.setResultCode(r3);
        r0.setReason(r5);
        r0.setCategory(r6);
        return r0;
    }

    public static MiPushMessage generateMessage(dx r2, di r3, boolean r4) {
        MiPushMessage r0 = new MiPushMessage();
        r0.setMessageId(r2.m532a());
        if (TextUtils.isEmpty(r2.d()) == true) goto L6;
        r0.setMessageType(1);
        r0.setAlias(r2.d());
    L12:
        r0.setCategory(r2.e());
        if (r2.a() == null) goto L15;
        r0.setContent(r2.a().c());
    L15:
        if (r3 != null) goto L17;
    L23:
        r0.setNotified(r4);
        return r0;
    L17:
        if (TextUtils.isEmpty(r0.getMessageId()) == false) goto L20;
        r0.setMessageId(r3.m464a());
    L20:
        if (TextUtils.isEmpty(r0.getTopic()) == false) goto L22;
        r0.setTopic(r3.m469b());
    L22:
        r0.setDescription(r3.d());
        r0.setTitle(r3.m472c());
        r0.setNotifyType(r3.a());
        r0.setNotifyId(r3.c());
        r0.setPassThrough(r3.b());
        r0.setExtra(r3.m465a());
        goto L23
    L6:
        if (TextUtils.isEmpty(r2.c()) == true) goto L9;
        r0.setMessageType(2);
        r0.setTopic(r2.c());
        goto L12
    L9:
        if (TextUtils.isEmpty(r2.f()) == true) goto L11;
        r0.setMessageType(3);
        r0.setUserAccount(r2.f());
        goto L12
    L11:
        r0.setMessageType(0);
        goto L12
    }

    public static di generateMessage(MiPushMessage r2) {
        di r0 = new di();
        r0.a(r2.getMessageId());
        r0.b(r2.getTopic());
        r0.d(r2.getDescription());
        r0.c(r2.getTitle());
        r0.c(r2.getNotifyId());
        r0.a(r2.getNotifyType());
        r0.b(r2.getPassThrough());
        r0.a(r2.getExtra());
        return r0;
    }

    public static int getPushMode(Context r1) {
        if (pushMode != 0) goto L10;
        if (isUseCallbackPushMode(r1) == false) goto L7;
        int r2 = 1;
    L8:
        setPushMode(r2);
        goto L10
    L7:
        r2 = 2;
    L10:
        return pushMode;
    }

    private static boolean isIntentAvailable(Context r2, Intent r3) {
        List<ResolveInfo> r4 = r2.getPackageManager().queryBroadcastReceivers(r3, 32);     // Catch: Exception -> L10
        if (r4 == null) goto L8;
        if (r4.isEmpty() == true) goto L8;
        return true;
    L8:
        return false;
    L14:
        return true;
    }

    public static boolean isUseCallbackPushMode(Context r3) {
        Intent r0 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r0.setClassName(r3.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return isIntentAvailable(r3, r0);
    }

    public static void sendCommandMessageBroadcast(Context r3, MiPushCommandMessage r4) {
        Intent r0 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r0.setPackage(r3.getPackageName());
        r0.putExtra(RemoteMessageConst.MSGTYPE, 3);
        r0.putExtra("key_command", r4);
        new PushServiceReceiver().onReceive(r3, r0);
    }

    public static void sendQuitMessageBroadcast(Context r3) {
        Intent r0 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r0.setPackage(r3.getPackageName());
        r0.putExtra(RemoteMessageConst.MSGTYPE, 4);
        new PushServiceReceiver().onReceive(r3, r0);
    }

    private static void setPushMode(int r0) {
        pushMode = r0;
    }
}
