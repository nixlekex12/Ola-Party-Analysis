package com.ycloud.mediacodec.utils;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class AvcSpsUtils {
    public AvcSpsUtils() {
    }

    public static byte getProfileIdc(ByteBuffer r1) {
        return r1.get(0);
    }
}
