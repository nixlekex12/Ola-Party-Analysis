package com.ycloud.toolbox.gles.utils;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    static {
    }

    private static void a(byte[] r8) {
        int r0 = 0;
    L4:
        if (r0 >= (r8.length - 4)) goto L6;
        float r1 = r8[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r0 + 1;
        float r3 = r8[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r0 + 2;
        float r5 = r8[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        float r6 = (r8[r0 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) / 255.0f;
        r8[r0] = (byte) (r1 * r6);
        r8[r2] = (byte) (r3 * r6);
        r8[r4] = (byte) (r5 * r6);
        r0 = r0 + 4;
        goto L4
    }

    public static Bitmap b(int r2, int r3) {
        ByteBuffer r0 = ByteBuffer.allocateDirect((r2 * r3) * 4);
        r0.order(ByteOrder.LITTLE_ENDIAN);
        return c(r2, r3, r0);
    }

    public static Bitmap c(int r8, int r9, ByteBuffer r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        r10.clear();
        r10.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r8, r9, 6408, 5121, r10);
        d.a("glReadPixels ");
        Bitmap r11 = Bitmap.createBitmap(r8, r9, Bitmap.Config.ARGB_8888);
        if (r11 == null) goto L8;
        r11.copyPixelsFromBuffer(r10);
    L8:
        return r11;
    }

    public static void d(int r8, int r9, int r10, ByteBuffer r11) {
        GLES20.glBindFramebuffer(36160, r8);
        GLES20.glReadPixels(0, 0, r9, r10, 6408, 5121, r11);
        d.a("glReadPixels ");
        GLES20.glBindFramebuffer(36160, 0);
    }

    public static void e(Bitmap r8, int r9, int r10, int r11, boolean r12) {
        d.a("begin transTextureWithBitmap ");
        e r0 = new e(r9);
        if (r9 == 0) goto L12;
        if (r10 <= 0) goto L12;
        if (r11 <= 0) goto L12;
        r0.a();
        ByteBuffer r13 = ByteBuffer.allocateDirect((r10 * r11) * 4);
        r13.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r10, r11, 6408, 5121, r13);
        d.a("glReadPixels ");
        if (r8 == null) goto L11;
        if (r12 == false) goto L10;
        a(r13.array());
    L10:
        r8.copyPixelsFromBuffer(r13);
    L11:
        r0.l();
    L12:
        r0.d();
        d.a("end transTextureWithBitmap ");
    }
}
