package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: com.pgl.ssdk.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class RunnableC3989s implements Runnable {
    RunnableC3989s() {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context r0 = C3992v.b();
        int r1 = C3990t.b;
        if (r1 != (-1)) goto L11;
        CameraManager r2 = (CameraManager) r0.getSystemService("camera");
        if (r2 != null) goto L15;
        C3990t.b = -2;
    L10:
        r1 = C3990t.b;
        goto L11
    L15:
        C3990t.b = r2.getCameraIdList().length;     // Catch: Throwable -> L8
    L8:
        C3990t.b = -1;
    L11:
        C3990t.b = r1;
        SharedPreferences r3 = L.a(C3992v.b());
        if (r3 == null) goto L17;
        r3.edit().putInt("camera_count", C3990t.b).apply();
        return;
    }
}
