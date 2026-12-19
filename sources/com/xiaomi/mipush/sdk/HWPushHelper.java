package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HWPushHelper {
    private static boolean a;

    static {
    }

    public HWPushHelper() {
    }

    public static void convertMessage(Intent r0) {
        g.a(r0);
    }

    public static boolean hasNetwork(Context r0) {
        return g.m238a(r0);
    }

    public static boolean isHmsTokenSynced(Context r3) {
        String r0 = g.a(c.a);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        String r1 = g.a(r3, r0);
        String r4 = x.a(r3).a(am.c);
        if (TextUtils.isEmpty(r1) == false) goto L8;
    L13:
        return false;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if ("synced".equals(r4) == false) goto L13;
        return true;
    }

    public static boolean isUserOpenHmsPush(Context r0) {
        return MiPushClient.getOpenHmsPush(r0);
    }

    public static boolean needConnect() {
        return a;
    }

    public static void notifyHmsNotificationMessageClicked(Context r5, String r6) {
        String r2 = "";
        if (TextUtils.isEmpty(r6) == false) goto L23;
    L16:
        PushMessageReceiver r7 = g.a(r5);
        if (r7 == null) goto L27;
        MiPushMessage r0 = g.a(r2);
        if (r0.getExtra().containsKey("notify_effect") == false) goto L21;
        return;
    L21:
        r7.onNotificationMessageClicked(r5, r0);
        return;
    L27:
        return;
    L23:
        JSONArray r1 = new JSONArray(r6);     // Catch: Exception -> L14
        if (r1.length() <= 0) goto L16;
        int r8 = 0;
    L8:
        if (r8 >= r1.length()) goto L16;
        JSONObject r3 = r1.getJSONObject(r8);     // Catch: Exception -> L14
        if (r3.has("pushMsg") == true) goto L11;
        r8 = r8 + 1;
        goto L8
    L11:
        r2 = r3.getString("pushMsg");     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d(e.toString());
        goto L16
    }

    public static void notifyHmsPassThoughMessageArrived(Context r3, String r4) {
        String r1 = "";
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d(e.toString());
    L11:
        PushMessageReceiver r5 = g.a(r3);
        if (r5 == null) goto L17;
        r5.onReceivePassThroughMessage(r3, g.a(r1));
        return;
    L17:
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        JSONObject r2 = new JSONObject(r4);     // Catch: Exception -> L9
        if (r2.has(RemoteMessageConst.Notification.CONTENT) == false) goto L11;
        r1 = r2.getString(RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L9
        goto L11
    }

    public static void registerHuaWeiAssemblePush(Context r1) {
        AbstractPushManager r2 = d.a(r1).a(c.a);
        if (r2 == null) goto L6;
        r2.register();
        return;
    }

    public static void reportError(String r0, int r1) {
        g.a(r0, r1);
    }

    public static synchronized void setConnectTime(Context r4) {
        monitor-enter(HWPushHelper.class);
        r4.getSharedPreferences("mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();     // Catch: Throwable -> L7
        monitor-exit(HWPushHelper.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void setGetTokenTime(Context r4) {
        monitor-enter(HWPushHelper.class);
        r4.getSharedPreferences("mipush_extra", 0).edit().putLong("last_get_token_time", System.currentTimeMillis()).commit();     // Catch: Throwable -> L7
        monitor-exit(HWPushHelper.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setNeedConnect(boolean r0) {
        a = r0;
    }

    public static synchronized boolean shouldGetToken(Context r7) {
        monitor-enter(HWPushHelper.class);
        boolean r2 = false;
        SharedPreferences r8 = r7.getSharedPreferences("mipush_extra", 0);     // Catch: Throwable -> L10
        if (Math.abs(System.currentTimeMillis() - r8.getLong("last_get_token_time", -1)) <= 172800000) goto L8;
        r2 = true;
    L8:
        monitor-exit(HWPushHelper.class);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean shouldTryConnect(Context r7) {
        monitor-enter(HWPushHelper.class);
        boolean r2 = false;
        SharedPreferences r8 = r7.getSharedPreferences("mipush_extra", 0);     // Catch: Throwable -> L10
        if (Math.abs(System.currentTimeMillis() - r8.getLong("last_connect_time", -1)) <= 5000) goto L8;
        r2 = true;
    L8:
        monitor-exit(HWPushHelper.class);
        return r2;
    L10:
        th = move-exception;
        throw th;
    }

    public static void uploadToken(Context r1, String r2) {
        g.m237a(r1, c.a, r2);
    }
}
