package org.twebrtc;

import android.opengl.GLES20;
import androidx.annotation.Nullable;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class GlGenericDrawer implements RendererCommon.GlDrawer {
    public static final FloatBuffer FULL_RECTANGLE_BUFFER = null;
    public static final FloatBuffer FULL_RECTANGLE_TEXTURE_BUFFER = null;

    @Nullable
    public GlShader currentShader;

    @Nullable
    public ShaderType currentShaderType;
    public final String genericFragmentSource;
    public int inPosLocation;
    public int inTcLocation;
    public final ShaderCallbacks shaderCallbacks;
    public int texMatrixLocation;
    public final String vertexShader;

    public interface ShaderCallbacks {
        void onNewShader(GlShader r1);

        void onPrepareShader(GlShader r1, float[] r2, int r3, int r4, int r5, int r6);
    }

    public static final enum ShaderType extends Enum<ShaderType> {
        public static final /* synthetic */ ShaderType[] $VALUES = null;
        public static final ShaderType OES = null;
        public static final ShaderType RGB = null;
        public static final ShaderType YUV = null;

        static {
            ShaderType r0 = new ShaderType("OES", 0);
            OES = r0;
            ShaderType r1 = new ShaderType("RGB", 1);
            RGB = r1;
            ShaderType r3 = new ShaderType("YUV", 2);
            YUV = r3;
            $VALUES = new ShaderType[]{r0, r1, r3};
        }

        public ShaderType(String r1, int r2) {
            super(r1, r2);
        }

        public static ShaderType valueOf(String r1) {
            return (ShaderType) Enum.valueOf(ShaderType.class, r1);
        }

        public static ShaderType[] values() {
            return (ShaderType[]) $VALUES.clone();
        }
    }

    static {
        FULL_RECTANGLE_BUFFER = GlUtil.createFloatBuffer(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        FULL_RECTANGLE_TEXTURE_BUFFER = GlUtil.createFloatBuffer(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    }

    public GlGenericDrawer(String r1, String r2, ShaderCallbacks r3) {
        this.vertexShader = r1;
        this.genericFragmentSource = r2;
        this.shaderCallbacks = r3;
    }

    public GlGenericDrawer(String r2, ShaderCallbacks r3) {
        this("varying vec2 tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\nuniform mat4 tex_mat;\nvoid main() {\n  gl_Position = in_pos;\n  tc = (tex_mat * in_tc).xy;\n}\n", r2, r3);
    }

    public static String createFragmentShaderString(String r3, ShaderType r4) {
        StringBuilder r0 = new StringBuilder();
        ShaderType r1 = ShaderType.OES;
        if (r4 != r1) goto L5;
        r0.append("#extension GL_OES_EGL_image_external : require\n");
    L5:
        r0.append("precision mediump float;\n");
        r0.append("varying vec2 tc;\n");
        if (r4 != ShaderType.YUV) goto L9;
        r0.append("uniform sampler2D y_tex;\n");
        r0.append("uniform sampler2D u_tex;\n");
        r0.append("uniform sampler2D v_tex;\n");
        r0.append("vec4 sample(vec2 p) {\n");
        r0.append("  float y = texture2D(y_tex, p).r * 1.16438;\n");
        r0.append("  float u = texture2D(u_tex, p).r;\n");
        r0.append("  float v = texture2D(v_tex, p).r;\n");
        r0.append("  return vec4(y + 1.59603 * v - 0.874202,\n");
        r0.append("    y - 0.391762 * u - 0.812968 * v + 0.531668,\n");
        r0.append("    y + 2.01723 * u - 1.08563, 1);\n");
        r0.append("}\n");
    L8:
        r0.append(r3);
        return r0.toString();
    L9:
        if (r4 != r1) goto L11;
        String r5 = "samplerExternalOES";
    L12:
        r0.append("uniform ");
        r0.append(r5);
        r0.append(" tex;\n");
        r3 = r3.replace("sample(", "texture2D(tex, ");
        goto L8
    L11:
        r5 = "sampler2D";
        goto L12
    }

    private void prepareShader(ShaderType r14, float[] r15, int r16, int r17, int r18, int r19) {
        if (r14.equals(this.currentShaderType) == false) goto L5;
        GlShader r6 = this.currentShader;
    L13:
        r6.useProgram();
        GLES20.glEnableVertexAttribArray(this.inPosLocation);
        GLES20.glVertexAttribPointer(this.inPosLocation, 2, 5126, false, 0, FULL_RECTANGLE_BUFFER);
        GLES20.glEnableVertexAttribArray(this.inTcLocation);
        GLES20.glVertexAttribPointer(this.inTcLocation, 2, 5126, false, 0, FULL_RECTANGLE_TEXTURE_BUFFER);
        GLES20.glUniformMatrix4fv(this.texMatrixLocation, 1, false, r15, 0);
        this.shaderCallbacks.onPrepareShader(r6, r15, r16, r17, r18, r19);
        GlUtil.checkNoGLES2Error("Prepare shader");
        return;
    L5:
        this.currentShaderType = null;
        GlShader r5 = this.currentShader;
        if (r5 == null) goto L8;
        r5.release();
        this.currentShader = null;
    L8:
        GlShader r2 = createShader(r14);
        this.currentShaderType = r14;
        this.currentShader = r2;
        r2.useProgram();
        if (r14 != ShaderType.YUV) goto L11;
        GLES20.glUniform1i(r2.getUniformLocation("y_tex"), 0);
        GLES20.glUniform1i(r2.getUniformLocation("u_tex"), 1);
        GLES20.glUniform1i(r2.getUniformLocation("v_tex"), 2);
    L12:
        GlUtil.checkNoGLES2Error("Create shader");
        this.shaderCallbacks.onNewShader(r2);
        this.texMatrixLocation = r2.getUniformLocation("tex_mat");
        this.inPosLocation = r2.getAttribLocation("in_pos");
        this.inTcLocation = r2.getAttribLocation("in_tc");
        r6 = r2;
        goto L13
    L11:
        GLES20.glUniform1i(r2.getUniformLocation("tex"), 0);
        goto L12
    }

    public GlShader createShader(ShaderType r4) {
        return new GlShader(this.vertexShader, createFragmentShaderString(this.genericFragmentSource, r4));
    }

    @Override // org.twebrtc.RendererCommon.GlDrawer
    public void drawOes(int r8, float[] r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        prepareShader(ShaderType.OES, r9, r10, r11, r14, r15);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r8);
        GLES20.glViewport(r12, r13, r14, r15);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(36197, 0);
    }

    @Override // org.twebrtc.RendererCommon.GlDrawer
    public void drawRgb(int r8, float[] r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        prepareShader(ShaderType.RGB, r9, r10, r11, r14, r15);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r8);
        GLES20.glViewport(r12, r13, r14, r15);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, 0);
    }

    @Override // org.twebrtc.RendererCommon.GlDrawer
    public void drawYuv(int[] r8, float[] r9, int r10, int r11, int r12, int r13, int r14, int r15) {
        prepareShader(ShaderType.YUV, r9, r10, r11, r14, r15);
        int r16 = 0;
    L4:
        if (r16 >= 3) goto L6;
        GLES20.glActiveTexture(33984 + r16);
        GLES20.glBindTexture(3553, r8[r16]);
        r16 = r16 + 1;
        goto L4
    L6:
        GLES20.glViewport(r12, r13, r14, r15);
        GLES20.glDrawArrays(5, 0, 4);
        int r17 = 0;
    L7:
        if (r17 >= 3) goto L9;
        GLES20.glActiveTexture(r17 + 33984);
        GLES20.glBindTexture(3553, 0);
        r17 = r17 + 1;
        goto L7
    }

    @Override // org.twebrtc.RendererCommon.GlDrawer
    public void release() {
        GlShader r0 = this.currentShader;
        if (r0 == null) goto L6;
        r0.release();
        this.currentShader = null;
        this.currentShaderType = null;
        return;
    }
}
