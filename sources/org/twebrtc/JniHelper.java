package org.twebrtc;

import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class JniHelper {
    public JniHelper() {
    }

    @CalledByNative
    public static Object getKey(Map.Entry r0) {
        return r0.getKey();
    }

    @CalledByNative
    public static byte[] getStringBytes(String r1) {
        return r1.getBytes("ISO-8859-1");
    L5:
        throw new RuntimeException("ISO-8859-1 is unsupported");
    }

    @CalledByNative
    public static Object getStringClass() {
        return String.class;
    }

    @CalledByNative
    public static Object getValue(Map.Entry r0) {
        return r0.getValue();
    }
}
