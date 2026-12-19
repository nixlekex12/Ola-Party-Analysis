package com.ycloud.toolbox.gles.utils;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private static final String a = "d";

    static {
    }

    public static void a(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L6;
        com.ycloud.toolbox.log.c.e(a, r2 + ": glError 0x" + Integer.toHexString(r0) + ":" + b(r0));
        return;
    }

    private static String b(int r0) {
        if (r0 == 0) goto L20;
        switch(r0) {
            case 1280: goto L18;
            case 1281: goto L16;
            case 1282: goto L14;
            case 1283: goto L12;
            case 1284: goto L10;
            case 1285: goto L8;
            case 1286: goto L6;
            default: goto L4;
        };
    L4:
        return "unknown";
    L6:
        return "GL_INVALID_FRAMEBUFFER_OPERATION";
    L8:
        return "GL_OUT_OF_MEMORY";
    L10:
        return "stack underflow";
    L12:
        return "stack overflow";
    L14:
        return "GL_INVALID_OPERATION";
    L16:
        return "GL_INVALID_VALUE";
    L18:
        return "GL_INVALID_ENUM";
    L20:
        return "GL_NO_ERROR";
    }
}
