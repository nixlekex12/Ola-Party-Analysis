package com.yy.mediaframework.gles;

import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YYGLUtil {
    public YYGLUtil() {
    }

    public static void checkGlError(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 != 0) goto L5;
        return;
    L5:
        String r3 = r2 + ": glError 0x" + Integer.toHexString(r0);
        YMFLog.error(null, "[Util    ]", r3);
        throw new RuntimeException(r3);
    }
}
