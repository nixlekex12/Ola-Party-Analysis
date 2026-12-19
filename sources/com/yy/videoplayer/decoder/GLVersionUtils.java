package com.yy.videoplayer.decoder;

import android.app.ActivityManager;
import android.content.Context;
import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
public class GLVersionUtils {
    static int glVersion;

    static {
    }

    public GLVersionUtils() {
    }

    public static int getGlVersion() {
        return glVersion;
    }

    public static void holdGLVersion(Context r2) {
        glVersion = ((ActivityManager) r2.getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion;
        n.e(null, "[Util    ]", "GLVersionUtils holdGLVersion:" + glVersion);
    }

    public static boolean isGLES20Supported() {
        if (glVersion < 131072) goto L5;
        return true;
    L5:
        return false;
    }
}
