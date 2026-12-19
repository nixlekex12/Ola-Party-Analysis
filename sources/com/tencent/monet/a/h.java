package com.tencent.monet.a;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.annotation.IntRange;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public class h {
    private static final HashMap<Integer, Integer> a = null;

    static {
        HashMap<Integer, Integer> r0 = new HashMap();
        a = r0;
        r0.put(35678, 3553);
        r0.put(36198, 36197);
    }

    public static int a(@IntRange int r17, @IntRange int r18, @IntRange int r19, int r20) {
        int[] r12 = new int[1];
        GLES20.glGenFramebuffers(1, r12, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r17);
        if (r20 != 34836) goto L5;
        GLES30.glTexStorage2D(3553, 1, 34836, r18, r19);
        GLES20.glTexParameterf(3553, 10240, 9728.0f);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
    L6:
        GLES20.glBindFramebuffer(36160, r12[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r17, 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        com.tencent.monet.e.b.f("MonetGLTextureHelper", "generateFrameBufferId:" + r12[0] + " width:" + r18 + " height:" + r19);
        return r12[0];
    L5:
        GLES20.glTexImage2D(3553, 0, r20, r18, r19, 0, r20, 5121, null);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        goto L6
    }

    public static void b(@IntRange int r3) {
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
    }

    public static int c(int r5) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(d(r5), r1[0]);
        GLES20.glTexParameterf(d(r5), 10240, 9729.0f);
        GLES20.glTexParameterf(d(r5), 10241, 9729.0f);
        GLES20.glTexParameteri(d(r5), 10242, 33071);
        GLES20.glTexParameteri(d(r5), 10243, 33071);
        GLES20.glBindTexture(d(r5), 0);
        com.tencent.monet.e.b.f("MonetGLTextureHelper", "generateTextureId:" + r1[0]);
        return r1[0];
    }

    public static int d(int r1) {
        return a.get(Integer.valueOf(r1)).intValue();
    }
}
