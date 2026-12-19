package com.yy.transvod.net;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class NetRequestHandler {

    public interface NetErrorCode {
    }

    public interface NetStatKey {
    }

    public interface NetStatus {
    }

    public NetRequestHandler() {
    }

    public static native void onNetComplete(long r0, int r2);

    public static native void onNetCompleteStream(long r0, long r2, int r4);

    public static native void onNetData(long r0, ByteBuffer r2);

    public static native void onNetDataStream(long r0, long r2, ByteBuffer r4);

    public static native void onNetDateInByteArray(long r0, byte[] r2);

    public static native void onNetError(long r0, int r2);

    public static native void onNetErrorStream(long r0, long r2, int r4);

    public static native void onNetFileLength(long r0, long r2);

    public static native void onNetStatIntValue(long r0, int r2, int r3);

    public static native void onNetStatStringValue(long r0, int r2, String r3);

    public static native void onNetStatus(long r0, long r2, int r4);

    public static native void onStreamCreate(long r0, long r2);
}
