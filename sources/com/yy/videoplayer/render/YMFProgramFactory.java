package com.yy.videoplayer.render;

import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
public class YMFProgramFactory {
    public YMFProgramFactory() {
    }

    public static IProgram createProgram(int r2) {
        if (r2 == 0) goto L15;
        if (r2 == 1) goto L19;
        if (r2 == 2) goto L18;
        if (r2 == 3) goto L17;
        n.c(null, "[Util    ]", "Unknown program type.");
        return null;
    L17:
        return new YMFProgramI420();
    L18:
        return new YMFProgramNV12();
    L19:
        return new YMFProgramNV21();
    L15:
        return new YMFProgram2D();
    }
}
