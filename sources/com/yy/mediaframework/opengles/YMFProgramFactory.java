package com.yy.mediaframework.opengles;

import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class YMFProgramFactory {
    public YMFProgramFactory() {
    }

    public static IProgram craeteProgram(int r2) {
        if (r2 == 0) goto L18;
        if (r2 == 1) goto L23;
        if (r2 == 2) goto L22;
        if (r2 == 3) goto L21;
        if (r2 == 4) goto L20;
        YMFLog.error(null, "[Util    ]", "Unknown program type.");
        return null;
    L20:
        return new YMFProgramOES();
    L21:
        return new YMFProgramI420();
    L22:
        return new YMFProgramNV12();
    L23:
        return new YMFProgramNV21();
    L18:
        return new YMFProgram2D();
    }
}
