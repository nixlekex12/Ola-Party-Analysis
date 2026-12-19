package com.tencent.monet.a;

import android.annotation.TargetApi;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class a {
    public static EGLConfig a(@NonNull EGLDisplay r13, int r14) {
        if (r14 != 3) goto L5;
        int r2 = 68;
    L6:
        EGLConfig[] r0 = new EGLConfig[1];
        if (EGL14.eglChooseConfig(r13, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, r2, 12610, 1, 12344}, 0, r0, 0, 1, new int[1], 0) == true) goto L10;
        com.tencent.monet.e.b.c("MonetEGL14Config", "unable to find RGBA8888 config, version:" + r14);
        return null;
    L10:
        com.tencent.monet.e.b.f("MonetEGL14Config", "find RGBA8888 config, version:" + r14);
        return r0[0];
    L5:
        r2 = 4;
        goto L6
    }
}
