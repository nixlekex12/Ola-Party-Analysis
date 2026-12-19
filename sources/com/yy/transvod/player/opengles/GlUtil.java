package com.yy.transvod.player.opengles;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.transvod.player.log.TLog;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes10.dex */
final class GlUtil {

    public static final class Attribute {

        @Nullable
        private Buffer buffer;
        private final int index;
        private final int location;
        public final String name;
        private int size;

        public Attribute(int r16, int r17) {
            int[] r2 = new int[1];
            GLES20.glGetProgramiv(r16, 35722, r2, 0);
            int[] r6 = new int[1];
            int r3 = r2[0];
            byte[] r14 = new byte[r3];
            int[] r4 = new int[1];
            GLES20.glGetActiveAttrib(r16, r17, r3, r4, 0, r6, 0, new int[1], 0, r14, 0);
            String r1 = new String(r14, 0, GlUtil.access$000(r14));
            this.name = r1;
            this.location = GLES20.glGetAttribLocation(r16, r1);
            this.index = r17;
        }

        public void bind() {
            Buffer r5 = this.buffer;
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(this.location, this.size, 5126, false, 0, r5);
            GLES20.glEnableVertexAttribArray(this.index);
            GlUtil.checkGlError();
        }

        public void setBuffer(float[] r1, int r2) {
            this.buffer = GlUtil.createBuffer(r1);
            this.size = r2;
        }
    }

    public static final class Uniform {
        private final int location;
        public final String name;
        private int texId;
        private final int type;
        private int unit;
        private final float[] value;

        public Uniform(int r18, int r19) {
            int[] r1 = new int[1];
            GLES20.glGetProgramiv(r18, 35719, r1, 0);
            int[] r15 = new int[1];
            int r3 = r1[0];
            byte[] r11 = new byte[r3];
            int[] r4 = new int[1];
            GLES20.glGetActiveUniform(r18, r19, r3, r4, 0, new int[1], 0, r15, 0, r11, 0);
            String r2 = new String(r11, 0, GlUtil.access$000(r11));
            this.name = r2;
            this.location = GLES20.glGetUniformLocation(r18, r2);
            this.type = r15[0];
            this.value = new float[1];
        }

        public void bind() {
            if (this.type != 5126) goto L8;
            GLES20.glUniform1fv(this.location, 1, this.value, 0);
        L5:
            GlUtil.checkGlError();
            return;
        L8:
            if (this.texId == 0) goto L19;
            GLES20.glActiveTexture(this.unit + 33984);
            int r0 = this.type;
            if (r0 != 36198) goto L13;
            GLES20.glBindTexture(36197, this.texId);
        L15:
            GLES20.glUniform1i(this.location, this.unit);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            goto L5
        L13:
            if (r0 != 35678) goto L17;
            GLES20.glBindTexture(3553, this.texId);
            goto L15
        L17:
            throw new IllegalStateException("unexpected uniform type: " + this.type);
        L19:
            throw new IllegalStateException("call setSamplerTexId before bind");
        }

        public void setFloat(float r3) {
            this.value[0] = r3;
        }

        public void setSamplerTexId(int r1, int r2) {
            this.texId = r1;
            this.unit = r2;
        }
    }

    private GlUtil() {
    }

    static /* synthetic */ int access$000(byte[] r0) {
        return strlen(r0);
    }

    private static void addShader(int r4, String r5, int r6) {
        int r7 = GLES20.glCreateShader(r4);
        GLES20.glShaderSource(r7, r5);
        GLES20.glCompileShader(r7);
        int[] r1 = {0};
        GLES20.glGetShaderiv(r7, 35713, r1, 0);
        if (r1[0] == 1) goto L5;
        throwGlError(GLES20.glGetShaderInfoLog(r7) + ", source: " + r5);
    L5:
        GLES20.glAttachShader(r6, r7);
        GLES20.glDeleteShader(r7);
        checkGlError();
    }

    public static void checkGlError() {
        int r0 = 0;
    L3:
        int r1 = GLES20.glGetError();
        if (r1 == 0) goto L6;
        TLog.error("GlUtil", "glError " + GLU.gluErrorString(r1));
        r0 = r1;
        goto L3
    L6:
        if (r0 != 0) goto L9;
        return;
    L9:
        throw new RuntimeException("glError " + GLU.gluErrorString(r0));
    }

    public static int compileProgram(String r3, String r4) {
        int r0 = GLES20.glCreateProgram();
        checkGlError();
        addShader(35633, r3, r0);
        addShader(35632, r4, r0);
        GLES20.glLinkProgram(r0);
        int[] r5 = {0};
        GLES20.glGetProgramiv(r0, 35714, r5, 0);
        if (r5[0] == 1) goto L5;
        throwGlError("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(r0));
    L5:
        checkGlError();
        return r0;
    }

    public static int compileProgram(String[] r1, String[] r2) {
        return compileProgram(TextUtils.join("\n", r1), TextUtils.join("\n", r2));
    }

    public static FloatBuffer createBuffer(int r1) {
        return ByteBuffer.allocateDirect(r1 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer createBuffer(float[] r1) {
        return (FloatBuffer) createBuffer(r1.length).put(r1).flip();
    }

    public static int createExternalTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(r1));
        GLES20.glBindTexture(36197, r1[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        checkGlError();
        return r1[0];
    }

    public static Attribute[] getAttributes(int r5) {
        int[] r0 = new int[1];
        GLES20.glGetProgramiv(r5, 35721, r0, 0);
        int r1 = r0[0];
        if (r1 != 2) goto L10;
        Attribute[] r2 = new Attribute[r1];
        int r3 = 0;
    L6:
        if (r3 >= r0[0]) goto L8;
        r2[r3] = new Attribute(r5, r3);
        r3 = r3 + 1;
        goto L6
    L8:
        return r2;
    L10:
        throw new IllegalStateException("expected two attributes");
    }

    public static Uniform[] getUniforms(int r5) {
        int[] r0 = new int[1];
        GLES20.glGetProgramiv(r5, 35718, r0, 0);
        Uniform[] r1 = new Uniform[r0[0]];
        int r3 = 0;
    L4:
        if (r3 >= r0[0]) goto L6;
        r1[r3] = new Uniform(r5, r3);
        r3 = r3 + 1;
        goto L4
    L6:
        return r1;
    }

    public static boolean isProtectedContentExtensionSupported(Context r5) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 24) goto L6;
        return false;
    L6:
        if (r0 < 26) goto L8;
    L12:
        if (r0 < 26) goto L14;
    L16:
        String r6 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r6 != null) goto L19;
        return false;
    L19:
        if (r6.contains("EGL_EXT_protected_content") == false) goto L23;
        return true;
    L23:
        return false;
    L14:
        if (r5.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance") == true) goto L16;
        return false;
    L8:
        if ("samsung".equals(Build.MANUFACTURER) == false) goto L10;
    L11:
        return false;
    L10:
        if ("XT1650".equals(Build.MODEL) == false) goto L12;
        goto L11
    }

    public static boolean isSurfacelessContextExtensionSupported() {
        String r1 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r1 != null) goto L5;
        return false;
    L5:
        if (r1.contains("EGL_KHR_surfaceless_context") == false) goto L9;
        return true;
    L9:
        return false;
    }

    private static int strlen(byte[] r2) {
        int r0 = 0;
    L4:
        if (r0 >= r2.length) goto L10;
        if (r2[r0] == 0) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L10:
        return r2.length;
    }

    private static void throwGlError(String r1) {
        TLog.error("GlUtil", r1);
        throw new RuntimeException(r1);
    }
}
