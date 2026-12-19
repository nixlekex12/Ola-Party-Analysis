package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcClassLoader {
    public WebRtcClassLoader() {
    }

    @CalledByNative
    public static Object getClassLoader() {
        ClassLoader r0 = WebRtcClassLoader.class.getClassLoader();
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new RuntimeException("Failed to get WebRTC class loader.");
    }
}
