package com.yy.base.utils;

import android.os.Build;
import android.os.StrictMode;
import android.os.StrictMode$OnVmViolationListener;
import android.os.strictmode.Violation;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class n1 {

    class a implements StrictMode$OnVmViolationListener {
        a() {
        }

        public void onVmViolation(Violation r1) {
        }
    }

    public static void a() {
        if (com.yy.base.g.f == false) goto L9;
        int r0 = Build.VERSION.SDK_INT;
        Log.i("StrictModeUtil", "Open StrictMode.");
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build());
        StrictMode.VmPolicy.Builder r1 = new StrictMode.VmPolicy.Builder().detectLeakedSqlLiteObjects().penaltyLog();
        r1.detectLeakedClosableObjects();
        r1.detectActivityLeaks();
        r1.detectLeakedRegistrationObjects();
        r1.detectFileUriExposure();
        if (r0 < 28) goto L7;
        l1.a(r1);
        m1.a(r1, new com.yy.base.taskexecutor.p(2, "StrictMode"), new a());
    L7:
        StrictMode.setVmPolicy(r1.build());
        return;
    }
}
