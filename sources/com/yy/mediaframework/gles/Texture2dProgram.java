package com.yy.mediaframework.gles;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class Texture2dProgram {
    static final float[] SLAVE_VEX_RIGHT_BOTTOM = null;
    private float mColorAdjust;
    private float[] mKernel;
    private int mProgramHandle;
    private ProgramType mProgramType;
    private int mSlaveProgramHandle;
    private final FloatBuffer mSlaveVertexBuffer;
    private float[] mTexOffset;
    private int mTextureTarget;
    private int maExtraTextureCoord2Loc;
    private int maExtraTextureCoordLoc;
    private int maPositionLoc;
    private int maSlavePicPositionLoc;
    private int maSlavePicTextureCoordLoc;
    private int maTextureCoordLoc;
    private int muColorAdjustLoc;
    private int muExtraTexture2EnableLoc;
    private int muExtraTexture2Loc;
    private int muExtraTextureEnableLoc;
    private int muExtraTextureLoc;
    private int muKernelLoc;
    private int muMVPMatrixLoc;
    private int muSlavePicMVPMatrixLoc;
    private int muSlavePicTexMatrixLoc;
    private int muSlavePicTextureLoc;
    private int muTexMatrixLoc;
    private int muTexOffsetLoc;
    private int muTextureLoc;

    /* JADX INFO: renamed from: com.yy.mediaframework.gles.Texture2dProgram$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType = null;

        static {
            int[] r0 = new int[ProgramType.values().length];
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType = r0;
            r0[ProgramType.TEXTURE_2D.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[ProgramType.TEXTURE_2D_WITH_EXTRA_TXT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[ProgramType.TEXTURE_2D_WITH_EXTRA_TXT_2.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[ProgramType.TEXTURE_EXT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[ProgramType.TEXTURE_EXT_BW.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[ProgramType.TEXTURE_EXT_FILT.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    public static final enum ProgramType extends Enum<ProgramType> {
        private static final /* synthetic */ ProgramType[] $VALUES = null;
        public static final ProgramType TEXTURE_2D = null;
        public static final ProgramType TEXTURE_2D_WITH_EXTRA_TXT = null;
        public static final ProgramType TEXTURE_2D_WITH_EXTRA_TXT_2 = null;
        public static final ProgramType TEXTURE_EXT = null;
        public static final ProgramType TEXTURE_EXT_BW = null;
        public static final ProgramType TEXTURE_EXT_FILT = null;

        static {
            ProgramType r0 = new ProgramType("TEXTURE_2D", 0);
            TEXTURE_2D = r0;
            ProgramType r1 = new ProgramType("TEXTURE_2D_WITH_EXTRA_TXT", 1);
            TEXTURE_2D_WITH_EXTRA_TXT = r1;
            ProgramType r3 = new ProgramType("TEXTURE_2D_WITH_EXTRA_TXT_2", 2);
            TEXTURE_2D_WITH_EXTRA_TXT_2 = r3;
            ProgramType r5 = new ProgramType("TEXTURE_EXT", 3);
            TEXTURE_EXT = r5;
            ProgramType r7 = new ProgramType("TEXTURE_EXT_BW", 4);
            TEXTURE_EXT_BW = r7;
            ProgramType r9 = new ProgramType("TEXTURE_EXT_FILT", 5);
            TEXTURE_EXT_FILT = r9;
            $VALUES = new ProgramType[]{r0, r1, r3, r5, r7, r9};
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

    static {
        SLAVE_VEX_RIGHT_BOTTOM = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, -1.0f, 1.0f, -1.0f};
    }

    public Texture2dProgram(ProgramType r7) {
        this.mKernel = new float[9];
        this.mProgramType = r7;
        switch(AnonymousClass1.$SwitchMap$com$yy$mediaframework$gles$Texture2dProgram$ProgramType[r7.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        this.mTextureTarget = 36197;
        String r1 = "#extension GL_OES_EGL_image_external : require\n#define KERNEL_SIZE 9\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float uKernel[KERNEL_SIZE];\nuniform vec2 uTexOffset[KERNEL_SIZE];\nuniform float uColorAdjust;\nvoid main() {\n    int i = 0;\n    vec4 sum = vec4(0.0);\n    if (vTextureCoord.x < vTextureCoord.y - 0.005) {\n        for (i = 0; i < KERNEL_SIZE; i++) {\n            vec4 texc = texture2D(sTexture, vTextureCoord + uTexOffset[i]);\n            sum += texc * uKernel[i];\n        }\n    sum += uColorAdjust;\n    } else if (vTextureCoord.x > vTextureCoord.y + 0.005) {\n        sum = texture2D(sTexture, vTextureCoord);\n    } else {\n        sum.r = 1.0;\n    }\n    gl_FragColor = sum;\n}\n";
    L12:
        int r2 = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", r1);
    L13:
        this.mProgramHandle = r2;
    L15:
        if (this.mProgramHandle == 0) goto L23;
        YMFLog.info(this, "[Util    ]", "Created program " + this.mProgramHandle + " (" + r7 + ")");
        int r8 = GLES20.glGetAttribLocation(this.mProgramHandle, "aPosition");
        this.maPositionLoc = r8;
        GlUtil.checkLocation(r8, "aPosition");
        int r9 = GLES20.glGetAttribLocation(this.mProgramHandle, "aTextureCoord");
        this.maTextureCoordLoc = r9;
        GlUtil.checkLocation(r9, "aTextureCoord");
        int r10 = GLES20.glGetAttribLocation(this.mSlaveProgramHandle, "aPosition");
        this.maSlavePicPositionLoc = r10;
        GlUtil.checkLocation(r10, "aPosition");
        int r11 = GLES20.glGetAttribLocation(this.mSlaveProgramHandle, "aTextureCoord");
        this.maSlavePicTextureCoordLoc = r11;
        GlUtil.checkLocation(r11, "aTextureCoord");
        int r12 = GLES20.glGetUniformLocation(this.mProgramHandle, "uMVPMatrix");
        this.muMVPMatrixLoc = r12;
        GlUtil.checkLocation(r12, "uMVPMatrix");
        int r13 = GLES20.glGetUniformLocation(this.mProgramHandle, "uTexMatrix");
        this.muTexMatrixLoc = r13;
        GlUtil.checkLocation(r13, "uTexMatrix");
        int r14 = GLES20.glGetUniformLocation(this.mSlaveProgramHandle, "uMVPMatrix");
        this.muSlavePicMVPMatrixLoc = r14;
        GlUtil.checkLocation(r14, "uMVPMatrix");
        int r15 = GLES20.glGetUniformLocation(this.mSlaveProgramHandle, "uTexMatrix");
        this.muSlavePicTexMatrixLoc = r15;
        GlUtil.checkLocation(r15, "uTexMatrix");
        this.muExtraTextureEnableLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "uExtraTxtEnabled");
        this.maExtraTextureCoordLoc = GLES20.glGetAttribLocation(this.mProgramHandle, "aExtraTextureCoord");
        this.muExtraTextureLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "uExtraTexture");
        this.muExtraTexture2EnableLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "uExtraTxt2Enabled");
        this.maExtraTextureCoord2Loc = GLES20.glGetAttribLocation(this.mProgramHandle, "aExtraTextureCoord2");
        this.muExtraTexture2Loc = GLES20.glGetUniformLocation(this.mProgramHandle, "uExtraTexture2");
        this.muTextureLoc = GLES20.glGetUniformLocation(this.mProgramHandle, "uTexture");
        this.muSlavePicTextureLoc = GLES20.glGetUniformLocation(this.mSlaveProgramHandle, "sTexture");
        int r16 = GLES20.glGetUniformLocation(this.mProgramHandle, "uKernel");
        this.muKernelLoc = r16;
        if (r16 >= 0) goto L19;
        this.muKernelLoc = -1;
        this.muTexOffsetLoc = -1;
        this.muColorAdjustLoc = -1;
    L20:
        float[] r17 = SLAVE_VEX_RIGHT_BOTTOM;
        FloatBuffer r0 = ByteBuffer.allocateDirect(r17.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mSlaveVertexBuffer = r0;
        r0.put(r17).position(0);
        return;
    L19:
        int r18 = GLES20.glGetUniformLocation(this.mProgramHandle, "uTexOffset");
        this.muTexOffsetLoc = r18;
        GlUtil.checkLocation(r18, "uTexOffset");
        int r19 = GLES20.glGetUniformLocation(this.mProgramHandle, "uColorAdjust");
        this.muColorAdjustLoc = r19;
        GlUtil.checkLocation(r19, "uColorAdjust");
        setKernel(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 0.0f);
        setTexSize(256, 256);
        goto L20
    L23:
        throw new RuntimeException("Unable to create program");
    L7:
        this.mTextureTarget = 36197;
        r1 = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    vec4 tc = texture2D(sTexture, vTextureCoord);\n    float color = tc.r * 0.3 + tc.g * 0.59 + tc.b * 0.11;\n    gl_FragColor = vec4(color, color, color, 1.0);\n}\n";
        goto L12
    L8:
        this.mTextureTarget = 36197;
        r2 = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        goto L13
    L9:
        this.mTextureTarget = 3553;
        this.mProgramHandle = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec4 aExtraTextureCoord;\nattribute vec4 aExtraTextureCoord2;\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\nvarying vec2 vExtraTextureCoord2;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vExtraTextureCoord = vec2(aExtraTextureCoord.x, aExtraTextureCoord.y);\n    vExtraTextureCoord2 = vec2(aExtraTextureCoord2.x, aExtraTextureCoord2.y);\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\nvarying vec2 vExtraTextureCoord2;\nuniform sampler2D uTexture;\nuniform sampler2D uExtraTexture;\nuniform sampler2D uExtraTexture2;\nuniform int uExtraTxtEnabled;\nuniform int uExtraTxt2Enabled;\nuniform int uSlavePicEnabled;\n\nvoid main() {\n    vec4 outputColor = texture2D(uTexture, vTextureCoord);\n    if (uExtraTxt2Enabled == 1) {\n        vec4 overlay2 = texture2D(uExtraTexture2, vExtraTextureCoord2);\n        outputColor.r = overlay2.r * overlay2.a + outputColor.r * outputColor.a * (1.0 - overlay2.a);\n        outputColor.g = overlay2.g * overlay2.a + outputColor.g * outputColor.a * (1.0 - overlay2.a);\n        outputColor.b = overlay2.b * overlay2.a + outputColor.b * outputColor.a * (1.0 - overlay2.a);\n        outputColor.a = overlay2.a + outputColor.a - overlay2.a * outputColor.a;\n    }\n    if (uExtraTxtEnabled == 1) {\n        vec4 overlay = texture2D(uExtraTexture, vExtraTextureCoord);\n        outputColor.r = overlay.r + outputColor.r * (1.0 - overlay.a);\n        outputColor.g = overlay.g + outputColor.g * (1.0 - overlay.a);\n        outputColor.b = overlay.b + outputColor.b * (1.0 - overlay.a);\n        outputColor.a = overlay.a + outputColor.a - overlay.a * outputColor.a;\n    }\n    gl_FragColor = outputColor;\n}");
        this.mSlaveProgramHandle = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n");
        goto L15
    L10:
        this.mTextureTarget = 3553;
        r2 = GlUtil.createProgram("uniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec4 aExtraTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vExtraTextureCoord = vec2(aExtraTextureCoord.x, aExtraTextureCoord.y);\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}", "precision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\nuniform sampler2D uTexture;\nuniform sampler2D uExtraTexture;\nuniform int uExtraTxtEnabled;\n\nvoid main() {\n    if (uExtraTxtEnabled == 1) {\n       vec4 base = texture2D(uTexture, vTextureCoord);\n       vec4 overlay = texture2D(uExtraTexture, vExtraTextureCoord);\n       vec4 outputColor;\n       outputColor.r = overlay.r + base.r * base.a * (1.0 - overlay.a);\n       outputColor.g = overlay.g + base.g * base.a * (1.0 - overlay.a);\n       outputColor.b = overlay.b + base.b * base.a * (1.0 - overlay.a);\n       outputColor.a = overlay.a + base.a * (1.0 - overlay.a);\n       gl_FragColor = outputColor;\n    }\n    else {\n        gl_FragColor = texture2D(uTexture, vTextureCoord);\n    }\n}");
        goto L13
    L11:
        this.mTextureTarget = 3553;
        r1 = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        goto L12
    L5:
        throw new RuntimeException("Unhandled type " + r7);
    }

    private void drawSticker(int r7, int r8, FloatBuffer r9) {
        if (r7 <= 0) goto L5;
        GLES20.glUniform1i(this.muExtraTexture2EnableLoc, 1);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, r7);
        GLES20.glUniform1i(this.muExtraTexture2Loc, 2);
        GLES20.glEnableVertexAttribArray(this.maExtraTextureCoord2Loc);
        GLES20.glVertexAttribPointer(this.maExtraTextureCoord2Loc, 2, 5126, false, r8, r9);
        String r10 = "glVertexAttribPointer";
    L6:
        GlUtil.checkGlError(r10);
        return;
    L5:
        GLES20.glUniform1i(this.muExtraTexture2EnableLoc, 0);
        GLES20.glUniform1i(this.muExtraTexture2Loc, 2);
        r10 = "glDrawArrays";
        goto L6
    }

    private void drawWaterMark(int r7, int r8, FloatBuffer r9) {
        if (r7 <= 0) goto L5;
        GLES20.glUniform1i(this.muExtraTextureEnableLoc, 1);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, r7);
        GLES20.glUniform1i(this.muExtraTextureLoc, 1);
        GLES20.glEnableVertexAttribArray(this.maExtraTextureCoordLoc);
        GLES20.glVertexAttribPointer(this.maExtraTextureCoordLoc, 2, 5126, false, r8, r9);
        String r10 = "glVertexAttribPointer";
    L6:
        GlUtil.checkGlError(r10);
        return;
    L5:
        r10 = "glDrawArrays";
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glUniform1i(this.muExtraTextureEnableLoc, 0);
        GLES20.glUniform1i(this.muExtraTextureLoc, 1);
        goto L6
    }

    private String transform2String(FloatBuffer r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder("vertex buffer::");
        int r1 = 0;
    L7:
        if (r1 >= r5.limit()) goto L9;
        r0.append(r5.get(r1) + " ");
        r1 = r1 + 1;
        goto L7
    L9:
        r5.rewind();
        return r0.toString();
    }

    private String transform2String(float[] r5) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append(String.valueOf(r5[r2]));
        r0.append("_");
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    @TargetApi(15)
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

    public void draw(float[] r14, FloatBuffer r15, int r16, int r17, int r18, int r19, float[] r20, FloatBuffer r21, int r22, int r23) {
        draw(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, null, -1);
    }

    public void draw(float[] r17, FloatBuffer r18, int r19, int r20, int r21, int r22, float[] r23, FloatBuffer r24, int r25, int r26, FloatBuffer r27, int r28) {
        draw(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, null, -1, null);
    }

    public void draw(float[] r16, FloatBuffer r17, int r18, int r19, int r20, int r21, float[] r22, FloatBuffer r23, int r24, int r25, FloatBuffer r26, int r27, FloatBuffer r28, int r29) {
        GlUtil.checkGlError("draw start");
        GLES20.glUseProgram(this.mProgramHandle);
        GlUtil.checkGlError("glUseProgram");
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
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r24);
        GLES20.glUniform1i(this.muTextureLoc, 0);
        int r1 = this.muKernelLoc;
        if (r1 < 0) goto L6;
        GLES20.glUniform1fv(r1, 9, this.mKernel, 0);
        GLES20.glUniform2fv(this.muTexOffsetLoc, 9, this.mTexOffset, 0);
        GLES20.glUniform1f(this.muColorAdjustLoc, this.mColorAdjust);
    L6:
        if (this.muExtraTextureEnableLoc < 0) goto L9;
        drawWaterMark(r27, r25, r26);
    L9:
        if (this.muExtraTexture2EnableLoc < 0) goto L11;
        drawSticker(r29, r25, r28);
    L11:
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDrawArrays(5, r18, r19);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.maPositionLoc);
        GLES20.glDisableVertexAttribArray(this.maTextureCoordLoc);
        GLES20.glBindTexture(this.mTextureTarget, 0);
        GLES20.glUseProgram(0);
    }

    public void draw(float[] r1, FloatBuffer r2, int r3, int r4, int r5, int r6, float[] r7, FloatBuffer r8, int r9, int r10, FloatBuffer r11, int r12, FloatBuffer r13, int r14, float[] r15) {
        draw(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    }

    public void drawSlavePicture(int r12, float[] r13, float[] r14, float[] r15, int r16, int r17, int r18, int r19, int r20, FloatBuffer r21, FloatBuffer r22) {
        if (r12 >= 0) goto L6;
        YMFLog.info(this, "[Util    ]", "invalid slavePicTextureId:" + r12);
        return;
    L6:
        GLES20.glUseProgram(this.mSlaveProgramHandle);
        GLES20.glActiveTexture(33984);
        GlUtil.checkGlError("glActiveTexture");
        GLES20.glBindTexture(36197, r12);
        GlUtil.checkGlError("glBindTexture");
        GLES20.glUniform1i(this.muSlavePicTextureLoc, 0);
        GLES20.glUniformMatrix4fv(this.muSlavePicMVPMatrixLoc, 1, false, r13, 0);
        GlUtil.checkGlError("glUniformMatrix4fv");
        if (r14 != null) goto L9;
        GLES20.glUniformMatrix4fv(this.muSlavePicTexMatrixLoc, 1, false, r15, 0);
    L10:
        GlUtil.checkGlError("glUniformMatrix4fv");
        GLES20.glEnableVertexAttribArray(this.maSlavePicPositionLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        if (r21 == null) goto L13;
        r21.rewind();
    L13:
        int r5 = this.maSlavePicPositionLoc;
        if (r21 != null) goto L16;
        FloatBuffer r10 = this.mSlaveVertexBuffer;
    L17:
        GLES20.glVertexAttribPointer(r5, r16, 5126, false, r17, r10);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.maSlavePicTextureCoordLoc);
        GlUtil.checkGlError("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.maSlavePicTextureCoordLoc, 2, 5126, false, r18, r22);
        GlUtil.checkGlError("glVertexAttribPointer");
        GLES20.glDrawArrays(5, r19, r20);
        GlUtil.checkGlError("glDrawArrays");
        GLES20.glDisableVertexAttribArray(this.maSlavePicPositionLoc);
        GLES20.glDisableVertexAttribArray(this.maSlavePicTextureCoordLoc);
        GLES20.glBindTexture(36197, 0);
        GLES20.glUseProgram(0);
        return;
    L16:
        r10 = r21;
        goto L17
    L9:
        GLES20.glUniformMatrix4fv(this.muSlavePicTexMatrixLoc, 1, false, r14, 0);
        goto L10
    }

    public ProgramType getProgramType() {
        return this.mProgramType;
    }

    public void release() {
        GLES20.glDeleteProgram(this.mProgramHandle);
        this.mProgramHandle = -1;
    }

    public void setKernel(float[] r4, float r5) {
        if (r4.length != 9) goto L7;
        System.arraycopy(r4, 0, this.mKernel, 0, 9);
        this.mColorAdjust = r5;
        return;
    L7:
        throw new IllegalArgumentException("Kernel size is " + r4.length + " vs. 9");
    }

    public void setTexSize(int r6, int r7) {
        float r8 = 1.0f / r6;
        float r0 = 1.0f / r7;
        float r1 = -r8;
        float r2 = -r0;
        this.mTexOffset = new float[]{r1, r2, 0.0f, r2, r8, r2, r1, 0.0f, 0.0f, 0.0f, r8, 0.0f, r1, r0, 0.0f, r0, r8, r0};
    }
}
