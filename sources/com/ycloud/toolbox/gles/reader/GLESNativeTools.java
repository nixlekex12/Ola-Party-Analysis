package com.ycloud.toolbox.gles.reader;

import com.ycloud.api.common.g;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes5.dex */
public class GLESNativeTools {
    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L10
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L10
        if ((com.ycloud.toolbox.sys.a.a().c & 256) <= 0) goto L8;
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L10
    L7:
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L10
        return;
    L8:
        c.u("MediaNative", "non neon cpu!");     // Catch: UnsatisfiedLinkError -> L10
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L10
    L10:
        e = move-exception;
        c.d("MediaNative", "load so fail");
        e.printStackTrace();
        if (e.getMessage() != null) goto L14;
        return;
    L14:
        if (e.getMessage().isEmpty() == false) goto L16;
        return;
    L16:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L24;
        g.e(true);
        return;
    }

    public GLESNativeTools() {
    }

    public static native void glReadPixelWithJni(int r0, int r1, int r2, int r3, int r4, int r5, int r6);
}
