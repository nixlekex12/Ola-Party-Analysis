package com.huawei.hms.push;

import android.R;
import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    public static int a(Context r3) {
        int r0 = r3.getApplicationInfo().icon;
        if (r0 != 0) goto L8;
        int r1 = r3.getResources().getIdentifier("btn_star_big_on", "drawable", "android");
        HMSLog.d("PushSelfShowLog", "icon is btn_star_big_on ");
        if (r1 != 0) goto L9;
        HMSLog.d("PushSelfShowLog", "icon is sym_def_app_icon ");
        return R.drawable.sym_def_app_icon;
    L9:
        return r1;
    L8:
        return r0;
    }

    public static Bitmap a(Context r4, k r5) {
        if (r4 == null) goto L24;
        if (r5 == null) goto L26;
    L20:
        String r6 = "build left icon occur NameNotFoundException.";
    L21:
        HMSLog.e("PushSelfShowLog", r6);
        return null;
    L19:
        r6 = "build left icon occur Exception.";
        goto L21
    L8:
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 11) goto L14;
        HMSLog.i("PushSelfShowLog", "huawei phone, and emui5.0, need not show large icon.");     // Catch: Exception -> L19 PackageManager.NameNotFoundException -> L20
        return null;
    L14:
        if ("com.huawei.android.pushagent".equals(r5.k()) == true) goto L25;
        StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L19 PackageManager.NameNotFoundException -> L20
        r2.append("get left bitmap from ");     // Catch: Exception -> L19 PackageManager.NameNotFoundException -> L20
        r2.append(r5.k());     // Catch: Exception -> L19 PackageManager.NameNotFoundException -> L20
        HMSLog.i("PushSelfShowLog", r2.toString());     // Catch: Exception -> L19 PackageManager.NameNotFoundException -> L20
        return ((BitmapDrawable) r4.getPackageManager().getApplicationIcon(r5.k())).getBitmap();
    L25:
        return null;
    L26:
        return null;
    L24:
        return null;
    }

    @TargetApi(23)
    public static void a(Context r0, Notification.Builder r1, k r2) {
        if (r0 == null) goto L8;
        if (r1 == null) goto L8;
        if (r2 == null) goto L8;
        r1.setSmallIcon(b(r0, r2));
        return;
    L8:
        HMSLog.e("PushSelfShowLog", "msg is null");
    }

    public static int b(Context r3, k r4) {
        int r0 = 0;
        if (r3 == null) goto L17;
        if (r4 == null) goto L17;
        if (TextUtils.isEmpty(r4.m()) == true) goto L11;
        String[] r5 = r4.m().split("/");
        if (r5.length != 3) goto L11;
        r0 = r.a(r3, r5[1], r5[2]);
    L11:
        if (r0 != 0) goto L13;
        r0 = r.a(r3, "com.huawei.messaging.default_notification_icon");
    L13:
        if (r0 == 0) goto L16;
        return r0;
    L16:
        return a(r3);
    L17:
        HMSLog.i("PushSelfShowLog", "enter getSmallIconId, context or msg is null");
        return 0;
    }
}
