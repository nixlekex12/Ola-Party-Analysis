package com.ycloud.toolbox.gles.utils;

import android.content.Context;
import android.opengl.ETC1Util;
import android.opengl.GLES20;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static final String a = "c";
    public static int b;
    public static int c;
    private static AtomicBoolean d;
    private static Object e;

    static /* synthetic */ class a {
    }

    private static class b {
        int a;
        int b;
        int c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    static {
        d = new AtomicBoolean(false);
        e = new Object();
    }

    private static boolean a(int r12, int r13, int r14) {
        com.ycloud.toolbox.gles.render.g r10 = new com.ycloud.toolbox.gles.render.g();
        e r11 = new e(r13, r14);
        r11.a();
        r10.f(r12, com.ycloud.toolbox.gles.utils.b.h, 2, com.ycloud.toolbox.gles.utils.b.j, 2);
        ByteBuffer r7 = ByteBuffer.allocateDirect((r13 * r14) * 4);
        r7.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r13, r14, 6408, 5121, r7);
        d.a("glReadPixels ");
        boolean r0 = false;
        int r1 = r7.get(0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r1 <= 200) goto L5;
        com.ycloud.toolbox.log.c.l(a, "isETC2Supported true,color red value=" + r1);
        r0 = true;
    L6:
        r11.l();
        r11.d();
        r10.a();
        return r0;
    L5:
        com.ycloud.toolbox.log.c.l(a, "isETC2Supported false,color red value=" + r1);
        goto L6
    }

    private static void b(Context r2) {
        Object r0 = e;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (d.get() == true) goto L7;
        c(r2);     // Catch: Throwable -> L9
        d.set(true);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    private static void c(Context r4) {
        com.ycloud.toolbox.gles.c r1 = new com.ycloud.toolbox.gles.c();     // Catch: Exception -> L8
        r1.makeCurrent();     // Catch: Exception -> L6
    L17:
        if (ETC1Util.isETC1Supported() == false) goto L20;
        b |= 2;
    L20:
        if (f(r4) == false) goto L23;
        b |= 4;
    L23:
        if (e('3', '1') == false) goto L25;
        c |= 2;
    L25:
        d.a("checkGLEnv: gl env end");
        r1.release();
        return;
    L6:
        Exception e2 = e;
    L11:
        if (com.ycloud.toolbox.gles.core.b.c() == false) goto L27;
        com.ycloud.toolbox.log.c.v(a, "switch to egl10 for retry.");
        if (r1 == null) goto L15;
        r1.release();
    L15:
        com.ycloud.toolbox.gles.core.b.e(true);
        r1 = new com.ycloud.toolbox.gles.c();
        r1.makeCurrent();
        goto L17
    L27:
        com.ycloud.toolbox.log.c.e(a, "checkGLEnv exception:" + e2.getMessage());
        return;
    L8:
        e = move-exception;
        r1 = null;
        e2 = e;
        goto L11
    }

    public static int d(Context r0) {
        b(r0);
        return b;
    }

    private static boolean e(char r7, char r8) {
        String r0 = GLES20.glGetString(7938);
        if (r0 != null) goto L7;
        String r1 = a;
        StringBuilder r4 = new StringBuilder();
        r4.append("glVersionGreaterThan:");
        r4.append(r7);
        r4.append(".");
        r4.append(r8);
        String r9 = " false, glVer is null";
    L5:
        r4.append(r9);
        com.ycloud.toolbox.log.c.l(r1, r4.toString());
        return false;
    L7:
        int r5 = r0.indexOf(46);
        if (r5 == (-1)) goto L21;
        if (r5 <= 0) goto L21;
        int r6 = r0.charAt(r5 - 1) - r7;
        int r2 = r0.charAt(r5 + 1) - r8;
        if (r6 >= 0) goto L14;
        r1 = a;
        r4 = new StringBuilder();
        r4.append("glVersionGreaterThan:");
        r4.append(r7);
        r4.append(".");
        r4.append(r8);
        r9 = " false, major version is small";
        goto L5
    L14:
        if (r6 != 0) goto L20;
        if (r2 < 0) goto L19;
        String r3 = a;
        StringBuilder r10 = new StringBuilder();
    L17:
        r10.append("glVersionGreaterThan:");
        r10.append(r7);
        r10.append(".");
        r10.append(r8);
        r10.append(" true");
        com.ycloud.toolbox.log.c.l(r3, r10.toString());
        return true;
    L19:
        r1 = a;
        r4 = new StringBuilder();
        r4.append("glVersionGreaterThan:");
        r4.append(r7);
        r4.append(".");
        r4.append(r8);
        r9 = " false, minor version is small";
        goto L5
    L20:
        r3 = a;
        r10 = new StringBuilder();
    L21:
        return false;
    }

    public static boolean f(Context r4) {
        boolean r1 = false;
        if (e('3', '0') == false) goto L9;
        b r5 = g(r4, "test_red.pkm", 37492);
        if (r5 != null) goto L8;
        com.ycloud.toolbox.log.c.v(a, "not really test success, regard as not support");
        return false;
    L8:
        boolean r0 = a(r5.a, r5.b, r5.c);
        GLES20.glDeleteTextures(1, new int[]{r5.a}, 0);
        r1 = r0;
    L9:
        com.ycloud.toolbox.log.c.l(a, "isETC2Supported result:" + r1);
        return r1;
    }

    private static b g(Context r18, String r19, int r20) {
        a r2 = null;
        if (r18 != null) goto L6;
        com.ycloud.toolbox.log.c.e(a, "loadETC2Texture context is null");
        return null;
    L6:
        b r3 = new b(r2);
        h r4 = new h();
        r3.a = r4.f();
        InputStream r5 = r18.getApplicationContext().getAssets().open(r19);     // Catch: IOException -> L34
        byte[] r0 = new byte[Segment.SIZE];     // Catch: Throwable -> L20 Exception -> L22
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();     // Catch: Throwable -> L20 Exception -> L22
    L10:
        int r7 = r5.read(r0);     // Catch: Throwable -> L20 Exception -> L22
        if (r7 == (-1)) goto L13;
        r6.write(r0, 0, r7);     // Catch: Throwable -> L20 Exception -> L22
        goto L10
    L13:
        byte[] r1 = r6.toByteArray();     // Catch: Throwable -> L20 Exception -> L22
        ByteBuffer r8 = ByteBuffer.allocateDirect(r1.length).order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L20 Exception -> L22
        r8.put(r1).position(16);     // Catch: Throwable -> L20 Exception -> L22
        ByteBuffer r9 = ByteBuffer.allocateDirect(16).order(ByteOrder.BIG_ENDIAN);     // Catch: Throwable -> L20 Exception -> L22
        r9.put(r1, 0, 16).position(0);     // Catch: Throwable -> L20 Exception -> L22
        short r13 = r9.getShort(8);     // Catch: Throwable -> L20 Exception -> L22
        short r14 = r9.getShort(10);     // Catch: Throwable -> L20 Exception -> L22
        r3.b = r13;     // Catch: Throwable -> L20 Exception -> L22
        r3.c = r14;     // Catch: Throwable -> L20 Exception -> L22
        GLES20.glCompressedTexImage2D(3553, 0, r20, r13, r14, 0, r1.length - 16, r8);     // Catch: Throwable -> L20 Exception -> L22
        d.a("Loading of ETC2 texture; call to glCompressedTexImage2D()");     // Catch: Throwable -> L20 Exception -> L22
        r5.close();     // Catch: IOException -> L16
    L18:
        r4.d();
        return r3;
    L16:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(a, "loadETC2Texture error:" + e.getMessage());
        goto L18
    L20:
        th = move-exception;
        r5.close();     // Catch: IOException -> L31
        throw th;
    L31:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(a, "loadETC2Texture error:" + e.getMessage());
        throw th;
    L22:
        e = move-exception;
        r4.d();     // Catch: Throwable -> L20
        com.ycloud.toolbox.log.c.e(a, "Could not load ETC2 texture: " + e);     // Catch: Throwable -> L20
        r5.close();     // Catch: IOException -> L26
    L28:
        return null;
    L26:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(a, "loadETC2Texture error:" + e.getMessage());
    L34:
        com.ycloud.toolbox.log.c.e(a, "loadETC2Texture error: open file failed, filename=" + r19);
        return null;
    }
}
