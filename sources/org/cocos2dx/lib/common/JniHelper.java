package org.cocos2dx.lib.common;

/* JADX INFO: loaded from: classes12.dex */
public class JniHelper {
    public JniHelper() {
    }

    public static native int[] getGLContextAttrs();

    public static native void nativeSetLogFPSInfo(boolean r0);

    public static native void nativeSetShaderCacheEnabled(boolean r0);
}
