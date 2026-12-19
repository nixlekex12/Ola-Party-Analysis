package com.yy.mediaframework.base;

import com.yy.videoplayer.codecrank.YYCodecRank;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class YYCodecRankReflector {
    private static YYCodecRankReflector mInstance;
    private boolean isLoadYYCodecRank;
    private Object mYYCodecRankInstance;
    private Method methodGetEncoderType;

    static {
    }

    private YYCodecRankReflector() {
        int r1 = YYCodecRank.d;     // Catch: Exception -> L5
        this.isLoadYYCodecRank = true;     // Catch: Exception -> L5
        Method r2 = YYCodecRank.class.getMethod("Instance", new Class[0]);     // Catch: Exception -> L5
        this.methodGetEncoderType = YYCodecRank.class.getMethod("getEncoderType", new Class[0]);     // Catch: Exception -> L5
        this.mYYCodecRankInstance = r2.invoke(null, new Object[0]);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    public static YYCodecRankReflector Instance() {
        monitor-enter(YYCodecRankReflector.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L7;
        mInstance = new YYCodecRankReflector();     // Catch: Throwable -> L10
    L7:
        YYCodecRankReflector r1 = mInstance;     // Catch: Throwable -> L10
        monitor-exit(YYCodecRankReflector.class);     // Catch: Throwable -> L10
        return r1;
    }

    public VideoEncoderType getEncoderType() {
        if (this.isLoadYYCodecRank == false) goto L24;
        Object r0 = this.mYYCodecRankInstance;
        if (r0 == null) goto L24;
        Method r1 = this.methodGetEncoderType;
        if (r1 == null) goto L24;
        int r2 = Integer.parseInt(String.valueOf(r1.invoke(r0, new Object[0])));     // Catch: Exception -> L20
        if (r2 != 1) goto L15;
        return VideoEncoderType.HARD_ENCODER_H265;
    L15:
        if (r2 != 2) goto L19;
        return VideoEncoderType.HARD_ENCODER_H264;
    L19:
        return VideoEncoderType.SOFT_ENCODER_X264;
    L20:
        e = move-exception;
        e.printStackTrace();
        return VideoEncoderType.DEFAULT;
    L24:
        return VideoEncoderType.DEFAULT;
    }
}
