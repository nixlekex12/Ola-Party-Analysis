package com.huawei.hms.push.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.plugin.ProxyCenter;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.push.e;
import com.huawei.hms.push.h;
import com.huawei.hms.push.i;
import com.huawei.hms.push.u;
import com.huawei.hms.push.x;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PluginUtil {
    public PluginUtil() {
    }

    public static String a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L13;
        return null;
    L13:
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L11
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L11
        r0.put(RemoteMessageConst.DATA, r4);     // Catch: JSONException -> L11
        r2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, r0);     // Catch: JSONException -> L11
        return r2.toString();
    L11:
        HMSLog.e("PluginUtil", "rebuild message failed");
        return null;
    }

    public static void a(Context r2, String r3) {
        e.a(r2, r3, null, "102");
    }

    public static void a(Context r3, String r4, String r5, String r6) {
        HMSLog.i("PluginUtil", "onNotification");
        if (u.a(r3) == true) goto L6;
        HMSLog.i("PluginUtil", r3.getPackageName() + " disable display notification.");
        e.a(r3, r4, null, "103");
        return;
    L6:
        Intent r7 = new Intent();
        r7.setAction("com.huawei.push.msg.NOTIFY_MSG");
        Charset r1 = x.a;
        r7.putExtra("selfshow_info", r6.getBytes(r1));
        r7.putExtra("selfshow_token", r5.getBytes(r1));
        r7.setPackage(r3.getPackageName());
        i.a(r3, r7);
        HMSLog.i("PluginUtil", "invokeSelfShow done");
    }

    public static boolean a(Context r5) {
        List<ActivityManager.RunningAppProcessInfo> r0 = ((ActivityManager) r5.getSystemService("activity")).getRunningAppProcesses();
        if (r0 != null) goto L6;
        HMSLog.w("PluginUtil", "get running app processes null!");
        return false;
    L6:
        Iterator<ActivityManager.RunningAppProcessInfo> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L22;
        ActivityManager.RunningAppProcessInfo r2 = r1.next();
        if (r2.processName.equals(r5.getPackageName()) == false) goto L8;
        int r6 = r2.importance;
        if (r6 != 100) goto L14;
        return false;
    L14:
        if (r6 == 200) goto L21;
        return true;
    L21:
        return false;
    L22:
        return false;
    }

    public static boolean a(Context r3, String[] r4) {
        if (TextUtils.equals(r4[1], "0") == true) goto L5;
        return false;
    L5:
        if (a(r3) == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals(r4[2], "1") == true) goto L13;
        return false;
    L13:
        return true;
    }

    public static void onAppOpened(Context r1, String r2, String r3, Bundle r4) {
        e.a(r1, r2, r3, "appHasOpenedId");
        e.a(r1, r4, "hmsStatistics");
    }

    public static boolean onDataMessage(Context r2, String r3, String r4, boolean r5) {
        HMSLog.i("PluginUtil", "onDataMessage");
        if (TextUtils.isEmpty(r4) == false) goto L6;
        HMSLog.i("PluginUtil", "Empty message received");
        return true;
    L6:
        if (r5 == false) goto L8;
        a(r2, r3);
    L8:
        Intent r6 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        r6.setPackage(r2.getPackageName());
        Bundle r0 = new Bundle();
        r0.putString("message_id", r3);
        r0.putByteArray(RemoteMessageConst.MSGBODY, r4.getBytes(x.a));
        r0.putString(RemoteMessageConst.MSGTYPE, "received_message");
        return new h().a(r2, r0, r6);
    }

    public static boolean onDeletedMessages(Context r4) {
        HMSLog.i("PluginUtil", "onDeletedMessages");
        if (r4 != null) goto L6;
        return false;
    L6:
        Intent r0 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        r0.setPackage(r4.getPackageName());
        Bundle r1 = new Bundle();
        r1.putString("message_proxy_type", ProxyCenter.getProxy().getProxyType());
        r1.putString(RemoteMessageConst.MSGTYPE, "server_deleted_message");
        return new h().a(r4, r1, r0);
    }

    public static void onMessage(Context r3, String[] r4) {
        HMSLog.i("PluginUtil", "onMessage");
        if (r3 == null) goto L16;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.length >= 5) goto L9;
        return;
    L9:
        if (ResourceLoaderUtil.getmContext() != null) goto L12;
        ResourceLoaderUtil.setmContext(r3.getApplicationContext());
    L12:
        if (a(r3, r4) == false) goto L14;
        a(r3, r4[0], r4[3], r4[4]);
        return;
    L14:
        onDataMessage(r3, r4[0], r4[4], true);
        return;
    }

    public static boolean onNewToken(Context r3, String r4, String r5, ErrorEnum r6) {
        HMSLog.i("PluginUtil", "onNewToken called.");
        Intent r0 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
        r0.setPackage(r3.getPackageName());
        Bundle r1 = new Bundle();
        r1.putInt("error", r6.getInternalCode());
        r1.putString(RemoteMessageConst.MSGTYPE, "new_token");
        r1.putString(RemoteMessageConst.DEVICE_TOKEN, r4);
        if (TextUtils.equals(r5, r3.getPackageName()) == false) goto L5;
        r1.putString("subjectId", null);
    L6:
        r1.putString("message_proxy_type", ProxyCenter.getProxy().getProxyType());
        return new h().a(r3, r1, r0);
    L5:
        r1.putString("subjectId", r5);
        goto L6
    }

    public static void onNotificationArrived(Context r1, String r2, String r3) {
        e.a(r1, r2, r3, "100");
    }

    public static void onNotificationClicked(Context r1, String r2, String r3) {
        e.a(r1, r2, r3, "1");
        onAppOpened(r1, r2, r3, null);
    }

    public static boolean onOldDataMessage(Context r1, String r2, String r3) {
        if (ResourceLoaderUtil.getmContext() != null) goto L6;
        ResourceLoaderUtil.setmContext(r1.getApplicationContext());
    L6:
        return onDataMessage(r1, r2, a(r3), true);
    }

    public static void saveNotifySwitch(Context r2, boolean r3) {
        new PushPreferences(r2, "push_notify_flag").saveBoolean("notify_msg_enable", r3);
    }
}
