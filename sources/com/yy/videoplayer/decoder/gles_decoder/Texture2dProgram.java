package com.yy.videoplayer.decoder.gles_decoder;

import android.opengl.GLES20;
import com.yy.videoplayer.utils.n;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class Texture2dProgram {
    private int mProgramHandle;
    private ProgramType mProgramType;
    protected int mSampleULoc;
    protected int mSampleVLoc;
    protected int mSampleYLoc;
    private int mTextureTarget;
    private int mWaterEnabledLoc;
    private int mWaterTextureLoc;
    private int maPositionLoc;
    private int maTextureCoordLoc;
    private int muMVPMatrixLoc;
    private int muTexMatrixLoc;

    /* JADX INFO: renamed from: com.yy.videoplayer.decoder.gles_decoder.Texture2dProgram$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType = null;

        static {
            int[] r0 = new int[ProgramType.values().length];
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType = r0;
            r0[ProgramType.TEXTURE_2D.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType[ProgramType.TEXTURE_EXT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType[ProgramType.TEXTURE_WATERMARK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType[ProgramType.TEXTURE_YUV.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum ProgramType extends Enum<ProgramType> {
        private static final /* synthetic */ ProgramType[] $VALUES = null;
        public static final ProgramType TEXTURE_2D = null;
        public static final ProgramType TEXTURE_EXT = null;
        public static final ProgramType TEXTURE_WATERMARK = null;
        public static final ProgramType TEXTURE_YUV = null;

        static {
            ProgramType r0 = new ProgramType("TEXTURE_2D", 0);
            TEXTURE_2D = r0;
            ProgramType r1 = new ProgramType("TEXTURE_EXT", 1);
            TEXTURE_EXT = r1;
            ProgramType r3 = new ProgramType("TEXTURE_WATERMARK", 2);
            TEXTURE_WATERMARK = r3;
            ProgramType r5 = new ProgramType("TEXTURE_YUV", 3);
            TEXTURE_YUV = r5;
            $VALUES = new ProgramType[]{r0, r1, r3, r5};
        }

        private ProgramType(String r1, int r2) {
            super(r1, r2);
        }

        public static ProgramType valueOf(String r1) {
            return (ProgramType) Enum.valueOf(ProgramType.class, r1);
        }

        public static ProgramType[] values() {
            return (ProgramType[]) $VALUES.clone();
        }
    }

    public Texture2dProgram(ProgramType r5) {
        this.mProgramType = r5;
        int r0 = AnonymousClass1.$SwitchMap$com$yy$videoplayer$decoder$gles_decoder$Texture2dProgram$ProgramType[r5.ordinal()];
        if (r0 != 1) goto L5;
        this.mTextureTarget = 3553;
        String r6 = "precision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
    L16:
        int r7 = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", r6);
    L17:
        this.mProgramHandle = r7;
        int r8 = this.mProgramHandle;
        if (r8 == 0) goto L22;
        int r9 = GLES20.glGetAttribLocation(r8, "aPosition");
        this.maPositionLoc = r9;
        GlUtil.checkLocation(r9, "aPosition");
        int r10 = GLES20.glGetAttribLocation(this.mProgramHandle, "aTextureCoord");
        this.maTextureCoordLoc = r10;
        GlUtil.checkLocation(r10, "aTextureCoord");
        int r11 = GLES20.glGetUniformLocation(this.mProgramHandle, "uMVPMatrix");
        this.muMVPMatrixLoc = r11;
        GlUtil.checkLocation(r11, "uMVPMatrix");
        int r12 = GLES20.glGetUniformLocation(this.mProgramHandle, "uTexMatrix");
        this.muTexMatrixLoc = r12;
        GlUtil.checkLocation(r12, "uTexMatrix");
        this.mWaterTextureLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "waterTexture");
        this.mWaterEnabledLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "waterEnabled");
        this.mSampleYLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "tex_y");
        this.mSampleULoc = GLES20.glGetUniformLocation(this.mProgramHandle, "tex_u");
        this.mSampleVLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "tex_v");
        return;
    L22:
        throw new RuntimeException("Unable to create program");
    L5:
        if (r0 != 2) goto L7;
        this.mTextureTarget = 36197;
        r6 = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        goto L16
    L7:
        if (r0 != 3) goto L9;
        this.mTextureTarget = 3553;
        r7 = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 waterTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    waterTextureCoord = aTextureCoord.xy;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "precision highp float;\nvarying vec2 vTextureCoord;\nvarying vec2 glPositionCoord;\nvarying vec2 waterTextureCoord;\nuniform sampler2D sTexture;\nuniform sampler2D waterTexture;\nuniform int waterEnabled;\nvoid main() {\n    if (waterEnabled == 1) {\n        vec4 wColor = texture2D(waterTexture, waterTextureCoord);\n        gl_FragColor = vec4(texture2D(sTexture, vTextureCoord).rgb * wColor.a + wColor.rgb, 1.0);\n    }\n    else {\n        gl_FragColor = texture2D(sTexture, vTextureCoord);\n    }\n}\n");
        goto L17
    L9:
        if (r0 != 4) goto L12;
        this.mTextureTarget = 3553;
        r6 = "precision highp float;varying vec2 vTextureCoord;uniform sampler2D tex_y;uniform sampler2D tex_u;uniform sampler2D tex_v;void main() {    vec3 yuv;    yuv.x = texture2D(tex_y, vTextureCoord).r;    yuv.y = texture2D(tex_u, vTextureCoord).r - 0.5;    yuv.z = texture2D(tex_v, vTextureCoord).r - 0.5;    yuv.x = 1.1643 * yuv.x - 0.0728;    vec3 rgb = vec3(        yuv.x + 1.5958 * yuv.z,        yuv.x - 0.39173 * yuv.y - 0.8129 * yuv.z,        yuv.x + 2.017 * yuv.y    );    gl_FragColor = vec4(rgb, 1);}";
        goto L16
    L12:
        throw new RuntimeException("Unhandled type " + r5);
    }

    public int createTextureObject() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GlUtil.checkGlError("glGenTextures");
        int r0 = r1[0];
        GLES20.glBindTexture(this.mTextureTarget, r0);
        GlUtil.checkGlError("glBindTexture " + r0);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GlUtil.checkGlError("glTexParameter");
        return r0;
    }

    public void draw(float[] r16, FloatBuffer r17, int r18, int r19, int r20, int r21, float[] r22, FloatBuffer r23, int r24, int r25, int r26, int r27, int r28, int r29) {
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.mProgramHandle);
        GlUtil.checkGlError("glUseProgram");
        int r2 = this.mSampleYLoc;
        GLES20.glActiveTexture(33984);
        if (r2 < 0) goto L5;
        GLES20.glBindTexture(3553, r27);
        GLES20.glUniform1i(this.mSampleYLoc, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, r28);
        GLES20.glUniform1i(this.mSampleULoc, 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, r29);
        GLES20.glUniform1i(this.mSampleVLoc, 2);
    L6:
        int r3 = this.mWaterEnabledLoc;
        if (r3 >= 0) goto L9;
    L12:
        GLES20.glUniformMatrix4fv(this.muMVPMatrixLoc, 1, false, r16, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(this.muTexMatrixLoc, 1, false, r22, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(this.maPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maPositionLoc, r20, 5126, false, r21, r17);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.maTextureCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maTextureCoordLoc, 2, 5126, false, r25, r23);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, r18, r19);
        GlUtil.checkGlErrorNoException("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.maPositionLoc);
        GLES20.glDisableVertexAttribArray(this.maTextureCoordLoc);
        GLES20.glBindTexture(this.mTextureTarget, 0);
        GLES20.glUseProgram(0);
        return;
    L9:
        if (r26 == (-1)) goto L11;
        GLES20.glUniform1i(r3, 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, r26);
        GLES20.glUniform1i(this.mWaterTextureLoc, 2);
        goto L12
    L11:
        GLES20.glUniform1i(r3, 0);
        GLES20.glUniform1i(this.mWaterTextureLoc, 0);
        goto L12
    L5:
        GLES20.glBindTexture(this.mTextureTarget, r24);
        goto L6
    }

    public ProgramType getProgramType() {
        return this.mProgramType;
    }

    public void release() {
        n.e(null, "[Util    ]", "deleting program:" + this.mProgramHandle);
        GLES20.glDeleteProgram(this.mProgramHandle);
        this.mProgramHandle = -1;
    }
}
