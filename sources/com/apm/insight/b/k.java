package com.apm.insight.b;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static MessageQueue a;
    private static Field b;
    private static Field c;

    static {
    }

    protected static Message a(Message r3) {
        Field r0 = c;
        if (r0 != null) goto L12;
        Field r1 = Class.forName("android.os.Message").getDeclaredField("next");     // Catch: Exception -> L6
        c = r1;     // Catch: Exception -> L6
        r1.setAccessible(true);     // Catch: Exception -> L6
        return (Message) c.get(r3);
    L6:
        return null;
    L12:
        return (Message) r0.get(r3);
    L9:
        return null;
    }

    public static Message a(MessageQueue r3) {
        Field r0 = b;
        if (r0 != null) goto L12;
        Field r1 = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");     // Catch: Exception -> L6
        b = r1;     // Catch: Exception -> L6
        r1.setAccessible(true);     // Catch: Exception -> L6
        return (Message) b.get(r3);
    L6:
        return null;
    L12:
        return (Message) r0.get(r3);
    L9:
        return null;
    }

    public static MessageQueue a() {
        if (a != null) goto L15;
        if (Looper.getMainLooper() == null) goto L15;
        Looper r0 = Looper.getMainLooper();
        if (r0 != Looper.myLooper()) goto L11;
        MessageQueue r1 = Looper.myQueue();
    L9:
        a = r1;
        goto L15
    L11:
        if (Build.VERSION.SDK_INT < 23) goto L17;
        r1 = l.a(r0);
        goto L9
    L17:
        Field r2 = r0.getClass().getDeclaredField("mQueue");     // Catch: Throwable -> L16
        r2.setAccessible(true);     // Catch: Throwable -> L16
        a = (MessageQueue) r2.get(r0);     // Catch: Throwable -> L16
    L15:
        return a;
    }

    public static JSONArray a(int r7, long r8) {
        MessageQueue r0 = a();
        JSONArray r1 = new JSONArray();
        if (r0 != null) goto L26;
        return r1;
    L26:
        monitor-enter(r0);     // Catch: Throwable -> L21
        Message r2 = a(r0);     // Catch: Throwable -> L18
        if (r2 != null) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L10:
        int r3 = 0;
        int r4 = 0;
    L11:
        if (r2 == null) goto L16;
        if (r3 >= r7) goto L16;
        r3 = r3 + 1;     // Catch: Throwable -> L18
        r4 = r4 + 1;     // Catch: Throwable -> L18
        JSONObject r5 = a(r2, r8);     // Catch: Throwable -> L18
        r5.put("id", r4);     // Catch: JSONException -> L24 Throwable -> L18
    L15:
        r1.put(r5);     // Catch: Throwable -> L18
        r2 = a(r2);     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return r1;
    }

    private static JSONObject a(Message r4, long r5) {
        JSONObject r0 = new JSONObject();
        if (r4 != null) goto L19;
        return r0;
    L19:
        r0.put(RemoteMessageConst.Notification.WHEN, r4.getWhen() - r5);     // Catch: JSONException -> L16
        if (r4.getCallback() == null) goto L8;
        r0.put("callback", String.valueOf(r4.getCallback()));     // Catch: JSONException -> L16
    L8:
        r0.put("what", r4.what);     // Catch: JSONException -> L16
        if (r4.getTarget() == null) goto L11;
        r0.put("target", String.valueOf(r4.getTarget()));     // Catch: JSONException -> L16
    L12:
        r0.put("arg1", r4.arg1);     // Catch: JSONException -> L16
        r0.put("arg2", r4.arg2);     // Catch: JSONException -> L16
        Object r6 = r4.obj;     // Catch: JSONException -> L16
        if (r6 == null) goto L18;
        r0.put("obj", r6);     // Catch: JSONException -> L16
    L18:
        return r0;
    L11:
        r0.put("barrier", r4.arg1);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        goto L18
    }
}
