package com.yy.videoplayer.utils;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    public static void a(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L6;
        n.c(null, "[Util    ]", r2 + ": glError 0x" + Integer.toHexString(r0));
        return;
    }

    public static FloatBuffer b(float[] r2) {
        ByteBuffer r0 = ByteBuffer.allocateDirect(r2.length * 4);
        r0.order(ByteOrder.nativeOrder());
        FloatBuffer r1 = r0.asFloatBuffer();
        r1.put(r2);
        r1.position(0);
        return r1;
    }
}
