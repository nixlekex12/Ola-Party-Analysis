package com.huawei.hms.aaid.init;

import android.content.Context;
import com.huawei.hms.opendevice.i;
import com.huawei.hms.support.log.HMSLog;
import com.yy.base.taskexecutor.hook.f;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class AutoInitHelper {
    public AutoInitHelper() {
    }

    public static void doAutoInit(Context r4) {
    L8:
        e = move-exception;
        HMSLog.e("AutoInit", "Push init failed", e);
        return;
    L4:
        if (isAutoInitEnabled(r4) == true) goto L6;
        return;
    L6:
        HMSLog.i("AutoInit", "Push init start");     // Catch: Exception -> L8
        f.h(new f(new com.huawei.hms.opendevice.f(r4), "\u200bcom.huawei.hms.aaid.init.AutoInitHelper", "com.huawei.hms.aaid.init.AutoInitHelper#doAutoInit"), "\u200bcom.huawei.hms.aaid.init.AutoInitHelper").start();     // Catch: Exception -> L8
    }

    public static boolean isAutoInitEnabled(Context r3) {
        i r0 = i.a(r3);
        if (r0.containsKey("push_kit_auto_init_enabled") == true) goto L5;
        return r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3).metaData.getBoolean("push_kit_auto_init_enabled");
    L8:
        return false;
    L5:
        return r0.getBoolean("push_kit_auto_init_enabled");
    }

    public static void setAutoInitEnabled(Context r3, boolean r4) {
        i r0 = i.a(r3);
        boolean r2 = r0.getBoolean("push_kit_auto_init_enabled");
        r0.saveBoolean("push_kit_auto_init_enabled", r4);
        if (r4 == false) goto L7;
        if (r2 == true) goto L8;
        doAutoInit(r3);
        return;
    L8:
        return;
    }
}
