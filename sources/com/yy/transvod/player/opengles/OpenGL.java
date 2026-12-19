package com.yy.transvod.player.opengles;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
@TargetApi(16)
final class OpenGL {
    private static final String TAG = "OpenGL";
    private volatile boolean bScreen;
    private Object callback;
    private Executor executor;
    private final AtomicBoolean mAvailable;
    private int[] mBufferIds;
    public float[] mClearColor;
    private float mDisplayAspectRatio;
    private int mDisplayMode;
    private float[] mFrameModelViewVertexArray;
    private boolean mIsSpecialMp4WithAlpha;
    private int mLastSampleInfoType;
    private MediaInfo mMediaInfo;
    private int mOESTextureId;
    private int mOrientateMode;
    private GLProgram[] mPrograms;
    private GLProgram[] mProgramsWithAlpha;
    private int mRotateMode;
    private int mSamplerFilter;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private int[] mTextureIds;
    private boolean mTextureSizeDirty;
    private float[] mTextureTransform;
    boolean mUseTexture;
    private FloatBuffer[] mVertexBuffers;
    private int mVideoRotateMode;

    static {
    }

    public OpenGL(int r8) {
        this.mPrograms = new GLProgram[4];
        this.mOESTextureId = -1;
        this.mTextureIds = new int[3];
        this.mBufferIds = new int[1];
        this.mVertexBuffers = new FloatBuffer[1];
        this.mDisplayMode = -1;
        this.mRotateMode = -1;
        this.mVideoRotateMode = -1;
        this.mOrientateMode = -1;
        this.mMediaInfo = MediaInfo.alloc();
        float[] r3 = OpenGLConst.MATRIX4FV_VERTEX;
        this.mFrameModelViewVertexArray = new float[r3.length];
        this.mTextureTransform = new float[r3.length];
        this.mUseTexture = false;
        this.mAvailable = new AtomicBoolean(false);
        this.mLastSampleInfoType = 0;
        this.mSamplerFilter = 1;
        this.mTextureSizeDirty = true;
        this.mClearColor = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.mDisplayAspectRatio = 0.0f;
        this.bScreen = false;
        this.mSamplerFilter = r8;
        this.mVertexBuffers[0] = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mVertexBuffers[0].put(r3).rewind();
        int r0 = 0;
    L3:
        GLProgram[] r4 = this.mPrograms;
        if (r0 >= r4.length) goto L6;
        r4[r0] = new GLProgram();
        r0 = r0 + 1;
        goto L3
    L6:
        int r1 = 0;
    L7:
        int[] r5 = this.mTextureIds;
        if (r1 >= r5.length) goto L10;
        r5[r1] = -1;
        r1 = r1 + 1;
        goto L7
    L10:
        int r2 = 0;
    L11:
        int[] r6 = this.mBufferIds;
        if (r2 >= r6.length) goto L14;
        r6[r2] = -1;
        r2 = r2 + 1;
        goto L11
    L14:
        Matrix.setIdentityM(this.mTextureTransform, 0);
        TLog.info(this, String.format("OpenGL samplerFilter = %d", new Object[]{Integer.valueOf(r8)}));
    }

    static /* synthetic */ Object access$000(OpenGL r0) {
        return r0.callback;
    }

    public static void calculateVertexUV(float[] r18, int r19, int r20, MediaInfo r21, int r22, int r23, float r24) {
        int r4 = r21.width;
        int r5 = r21.height;
        int r7 = r21.planeWidth;
        float r6 = r4 / r7;
        int r9 = r21.planeHeight;
        float r8 = r5 / r9;
        if (r20 == 1) goto L7;
        if (r20 == 3) goto L7;
        r5 = r4;
        r4 = r5;
    L9:
        if (r21.type != 8) goto L11;
        r6 = 1.0f;
        r8 = 1.0f;
    L11:
        float r1 = OpenGLUtils.getThreePositionFloat(r6);
        float r10 = OpenGLUtils.getThreePositionFloat(r8);
        r18[2] = 0.0f;
        r18[3] = 0.0f;
        r18[6] = r1;
        r18[7] = 0.0f;
        r18[10] = 0.0f;
        r18[11] = r10;
        r18[14] = r1;
        r18[15] = r10;
        if (r19 == 2) goto L14;
        return;
    L14:
        if (r24 <= 0.0f) goto L16;
        float r11 = 1.0f / r24;
    L17:
        int r12 = OpenGLUtils.float2int(r22 * r11);
        if (r12 <= r23) goto L25;
        float r2 = ((r12 - r23) >> 1) / r12;
        if (r20 == 1) goto L24;
        if (r20 == 3) goto L24;
        r18[3] = r18[3] + r2;
        r18[7] = r18[7] + r2;
        r18[11] = r18[11] - r2;
        r18[15] = r18[15] - r2;
        return;
    L24:
        r18[2] = r18[2] + r2;
        r18[6] = r18[6] - r2;
        r18[10] = r18[10] + r2;
        r18[14] = r18[14] - r2;
        return;
    L25:
        int r3 = OpenGLUtils.float2int(r23 / r11);
        float r13 = ((r3 - r22) >> 1) / r3;
        if (r20 == 1) goto L30;
        if (r20 == 3) goto L30;
        r18[2] = r18[2] + r13;
        r18[6] = r18[6] - r13;
        r18[10] = r18[10] + r13;
        r18[14] = r18[14] - r13;
        return;
    L30:
        r18[3] = r18[3] + r13;
        r18[7] = r18[7] + r13;
        r18[11] = r18[11] - r13;
        r18[15] = r18[15] - r13;
        return;
    L16:
        r11 = r4 / r5;
    L7:
        r6 = r5 / r9;
        r8 = r4 / r7;
        goto L9
    }

    public static void calculateVertexXY(float[] r17, int r18, int r19, MediaInfo r20, int r21, int r22, float r23) {
        r17[0] = -1.0f;
        r17[1] = 1.0f;
        r17[4] = 1.0f;
        r17[5] = 1.0f;
        r17[8] = -1.0f;
        r17[9] = -1.0f;
        r17[12] = 1.0f;
        r17[13] = -1.0f;
        int r5 = r20.width;
        int r1 = r20.height;
        if (r19 == 1) goto L8;
        if (r19 == 3) goto L8;
        r5 = r1;
        r1 = r5;
    L8:
        if (r18 == 1) goto L10;
        return;
    L10:
        if (r23 <= 0.0f) goto L12;
        float r7 = 1.0f / r23;
    L13:
        float r2 = r21;
        int r6 = OpenGLUtils.float2int(r2 * r7);
        if (r6 > r22) goto L21;
        float r3 = (r22 - r6) / r22;
        if (r19 == 1) goto L20;
        if (r19 == 3) goto L20;
        r17[1] = r17[1] - r3;
        r17[5] = r17[5] - r3;
        r17[9] = r17[9] + r3;
        r17[13] = r17[13] + r3;
        return;
    L20:
        r17[0] = r17[0] + r3;
        r17[4] = r17[4] - r3;
        r17[8] = r17[8] + r3;
        r17[12] = r17[12] - r3;
        return;
    L21:
        float r4 = (r21 - OpenGLUtils.float2int(r22 / r7)) / r2;
        if (r19 == 1) goto L26;
        if (r19 == 3) goto L26;
        r17[0] = r17[0] + r4;
        r17[4] = r17[4] - r4;
        r17[8] = r17[8] + r4;
        r17[12] = r17[12] - r4;
        return;
    L26:
        r17[1] = r17[1] - r4;
        r17[5] = r17[5] - r4;
        r17[9] = r17[9] + r4;
        r17[13] = r17[13] + r4;
        return;
    L12:
        r7 = r5 / r1;
        goto L13
    }

    private static boolean checkFrameType(MediaSample r1) {
        int r2 = r1.info.type;
        if (r2 != 2) goto L5;
        return true;
    L5:
        if (r2 != 3) goto L7;
        return true;
    L7:
        if (r2 != 4) goto L9;
        return true;
    L9:
        if (r2 == 8) goto L16;
        return false;
    L16:
        return true;
    }

    private boolean checkSizeInfo() {
        MediaInfo r0 = this.mMediaInfo;
        int r1 = r0.width;
        if (r1 <= 0) goto L15;
        int r2 = r0.height;
        if (r2 <= 0) goto L15;
        if (r0.planeWidth < r1) goto L15;
        if (r0.planeHeight < r2) goto L15;
        if (this.mSurfaceWidth <= 0) goto L15;
        if (this.mSurfaceHeight <= 0) goto L15;
        return true;
    L15:
        return false;
    }

    private void createBuffers() {
        int[] r0 = this.mBufferIds;
        GLES20.glGenBuffers(r0.length, r0, 0);
        int r1 = 0;
    L3:
        int[] r2 = this.mBufferIds;
        if (r1 >= r2.length) goto L6;
        GLES20.glBindBuffer(34962, r2[r1]);
        GLES20.glBufferData(34962, 64, this.mVertexBuffers[r1], 35044);
        OpenGLUtils.checkGlError("glBufferData()");
        r1 = r1 + 1;
        goto L3
    L6:
        GLES20.glBindBuffer(34962, 0);
    }

    private void createProgramsWithAlphaIfNeeds(boolean r6) {
        if (r6 == true) goto L5;
        return;
    L5:
        if (this.mProgramsWithAlpha != null) goto L21;
        this.mProgramsWithAlpha = new GLProgram[4];
        int r2 = 0;
    L7:
        GLProgram[] r3 = this.mProgramsWithAlpha;
        if (r2 >= r3.length) goto L18;
        r3[r2] = new GLProgram();
        r2 = r2 + 1;
        goto L7
    L18:
        r3[0].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;     \nprecision mediump int;       \nvarying vec2 v_texCoord;     \nuniform sampler2D u_texRGB;  \nvoid main(void)              \n{\n   vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y); \n   vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);   \n   vec3 rgb = texture2D(u_texRGB, rgbCoord).rgb;\n   vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb; \n   gl_FragColor = vec4(rgb, alpha.r);     \n}\n", 4, this.mSamplerFilter);     // Catch: Exception -> L16
        this.mProgramsWithAlpha[1].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;  \nprecision mediump int;    \nvarying vec2 v_texCoord;  \nuniform sampler2D u_texY; \nuniform sampler2D u_texU; \nuniform sampler2D u_texV; \nconst mat3 op = mat3(1.164, 1.164, 1.164, 0.0, -0.391, 2.018, 1.596, -0.813, 0.0); \nvec3 getSampleColor(vec2 coord) {\n   vec3 rgb, yuv; \n   yuv.x = texture2D(u_texY, coord).r - 0.0625; \n   yuv.y = texture2D(u_texU, coord).r - 0.5;    \n   yuv.z = texture2D(u_texV, coord).r - 0.5;    \n   rgb = op * yuv;                 \n   rgb.r = clamp(rgb.r, 0.0, 1.0); \n   rgb.g = clamp(rgb.g, 0.0, 1.0); \n   rgb.b = clamp(rgb.b, 0.0, 1.0);\n   return rgb;\n}\nvoid main(void)   \n{ \n   vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);\n   vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n   vec3 rgb = getSampleColor(rgbCoord);\n   vec3 alpha = getSampleColor(alphaCoord);\n   gl_FragColor = vec4(rgb, alpha.r);  \n}\n", 2, this.mSamplerFilter);     // Catch: Exception -> L16
        this.mProgramsWithAlpha[2].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;   \nprecision mediump int;     \nvarying vec2 v_texCoord;   \nuniform sampler2D u_texY;  \nuniform sampler2D u_texUV; \nconst mat3 op = mat3(1.164, 1.164, 1.164, 0.0, -0.391, 2.018, 1.596, -0.813, 0.0);\nvec3 getSampleColor(vec2 coord) {\n   vec3 rgb, yuv; \n   yuv.x = texture2D(u_texY, coord).r - 0.0625;            \n   yuv.yz = texture2D(u_texUV, coord).ra - vec2(0.5, 0.5); \n   rgb = op * yuv;                 \n   rgb.r = clamp(rgb.r, 0.0, 1.0); \n   rgb.g = clamp(rgb.g, 0.0, 1.0); \n   rgb.b = clamp(rgb.b, 0.0, 1.0); \n   return rgb;\n}\nvoid main(void)   \n{                 \n   vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);         \n   vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n   vec3 rgb = getSampleColor(rgbCoord);\n   vec3 alpha = getSampleColor(alphaCoord);\n   gl_FragColor = vec4(rgb, alpha.r); \n} \n", 3, this.mSamplerFilter);     // Catch: Exception -> L16
        int r7 = this.mSamplerFilter;     // Catch: Exception -> L16
        if (r7 != 0) goto L14;
        GLProgram r4 = this.mProgramsWithAlpha[3];     // Catch: Exception -> L16
        String r5 = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nprecision mediump int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nvoid main(void) {\n    vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);\n    vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n    vec3 rgb = texture2D(u_texRGB, rgbCoord).rgb;\n    vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n    gl_FragColor = vec4(rgb, alpha.r);\n}\n";
    L13:
        r4.create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", r5, 8, r7);     // Catch: Exception -> L16
        return;
    L14:
        r4 = this.mProgramsWithAlpha[3];     // Catch: Exception -> L16
        r5 = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nprecision highp int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nuniform vec2 u_textureSize;\nuniform int u_samplerFilter;\nvec3 cubicHermite(vec3 A, vec3 B, vec3 C, vec3 D, float t) {\n    float t2 = t * t;\n    float t3 = t * t * t;\n    vec3 a = -A / 2.0 + (3.0 * B) / 2.0 - (3.0 * C) / 2.0 + D / 2.0;\n    vec3 b = A - (5.0 * B) / 2.0 + 2.0 * C - D / 2.0;\n    vec3 c = -A / 2.0 + C / 2.0;\n    vec3 d = B;\n    vec3 rgb = a * t3 + b * t2 + c * t + d;\n    return rgb;\n}\nvec3 bicubic(vec2 P) {\n    vec2 c_onePixel = (1.0 / u_textureSize);\n    vec2 c_twoPixels = (2.0 / u_textureSize);\n    vec2 pixel = P * u_textureSize + 0.5;\n    vec2 frac = fract(pixel);\n    pixel = floor(pixel) / u_textureSize - vec2(c_onePixel / 2.0);\n    vec3 C01 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, 0.0)).rgb;\n    vec3 C11 = texture2D(u_texRGB, pixel + vec2(0.0, 0.0)).rgb;\n    vec3 C21 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, 0.0)).rgb;\n    vec3 C31 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, 0.0)).rgb;\n    vec3 C02 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C12 = texture2D(u_texRGB, pixel + vec2(0.0, c_onePixel.y)).rgb;\n    vec3 C22 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C32 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, c_onePixel.y)).rgb;\n    vec3 CP1X = cubicHermite(C01, C11, C21, C31, frac.x);\n    vec3 CP2X = cubicHermite(C02, C12, C22, C32, frac.x);\n    return mix(CP1X, CP2X, frac.y);\n}\nvoid main(void) {\n    vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);\n    vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n    if (u_samplerFilter == 0) {\n        vec3 rgb = texture2D(u_texRGB, rgbCoord).rgb;\n        vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    } else if (u_samplerFilter == 1) {\n        vec3 rgb = bicubic(rgbCoord).rgb;\n        vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    } else {\n        vec3 rgb = bicubic(rgbCoord).rgb;\n        vec3 alpha = bicubic(alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    }\n}\n";
    L16:
        this.mProgramsWithAlpha = null;
        return;
    }

    private void createTextures() {
        int[] r0 = this.mTextureIds;
        GLES20.glGenTextures(r0.length, r0, 0);
        int r1 = 0;
    L4:
        if (r1 >= this.mTextureIds.length) goto L6;
        GLES20.glActiveTexture(33984 + r1);
        GLES20.glBindTexture(3553, this.mTextureIds[r1]);
        float r2 = getGLSamplerFilter();
        GLES20.glTexParameterf(3553, 10240, r2);
        GLES20.glTexParameterf(3553, 10241, r2);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        r1 = r1 + 1;
        goto L4
    L6:
        GLES20.glBindTexture(3553, 0);
    }

    private void doRotate() {
        float[] r1 = OpenGLConst.MATRIX4FV_IDENTITY;
        float[] r2 = this.mFrameModelViewVertexArray;
        System.arraycopy(r1, 0, r2, 0, r2.length);
        int r3 = this.mVideoRotateMode;
        if (r3 != 1) goto L5;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 90.0f, 0.0f, 0.0f, 1.0f);
    L9:
        int r4 = this.mRotateMode;
        if (r4 != 1) goto L12;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 90.0f, 0.0f, 0.0f, 1.0f);
    L17:
        if (this.mUseTexture == false) goto L19;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 180.0f, 1.0f, 0.0f, 0.0f);
    L19:
        updateVertexBuffer("setRotateMode()");
        return;
    L12:
        if (r4 != 2) goto L14;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 180.0f, 0.0f, 0.0f, 1.0f);
        goto L17
    L14:
        if (r4 != 3) goto L17;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 270.0f, 0.0f, 0.0f, 1.0f);
        goto L17
    L5:
        if (r3 != 2) goto L7;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 180.0f, 0.0f, 0.0f, 1.0f);
        goto L9
    L7:
        if (r3 != 3) goto L9;
        Matrix.rotateM(this.mFrameModelViewVertexArray, 0, 270.0f, 0.0f, 0.0f, 1.0f);
        goto L9
    }

    private void drawFrame(GLProgram r3, MediaSample r4, ByteBuffer[] r5) {
        glesSetupclearcolor();
        GLES20.glClear(16384);
        r3.setup(this.mBufferIds[0]);
        setupTexData(r4, this.mTextureIds, r5);
        r3.setupModelView(this.mFrameModelViewVertexArray);
        r3.setupTextureTransform(this.mTextureTransform);
        r3.execute();
        GLES20.glBindTexture(3553, 0);
    }

    private void drawTexture(GLProgram r4, int r5) {
        if (this.mTextureSizeDirty == false) goto L5;
        MediaInfo r0 = this.mMediaInfo;
        r4.setTextureSize(r0.planeWidth, r0.planeHeight);
        this.mTextureSizeDirty = false;
    L5:
        glesSetupclearcolor();
        GLES20.glClear(16384);
        r4.setup(this.mBufferIds[0]);
        r4.setupModelView(this.mFrameModelViewVertexArray);
        r4.setupTextureTransform(this.mTextureTransform);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r5);
        OpenGLUtils.checkGlError("glBindTexture()");
        r4.execute();
        GLES20.glBindTexture(36197, 0);
        OpenGLUtils.checkGlError("glBindTexture()");
    }

    private GLProgram[] getCurrentProgrames() {
        GLProgram[] r0 = this.mPrograms;
        if (this.mIsSpecialMp4WithAlpha == false) goto L8;
        GLProgram[] r1 = this.mProgramsWithAlpha;
        if (r1 != null) goto L7;
        return r0;
    L7:
        return r1;
    L8:
        return r0;
    }

    private int getGLSamplerFilter() {
        int r0 = this.mSamplerFilter;
        if (r0 != 0) goto L5;
    L7:
        return 9729;
    L5:
        if (r0 == 1) goto L7;
        return 9728;
    }

    private GLProgram getProgram(int r4) {
        GLProgram[] r0 = getCurrentProgrames();
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L17;
        if (r4 == 4) goto L15;
        if (r4 == 8) goto L13;
        return null;
    L13:
        return r0[3];
    L15:
        return r0[0];
    L17:
        return r0[2];
    L19:
        return r0[1];
    }

    private void glesSetupclearcolor() {
        if (this.mIsSpecialMp4WithAlpha == false) goto L5;
        float r0 = 0.0f;
    L6:
        float[] r1 = this.mClearColor;
        GLES20.glClearColor(r1[0], r1[1], r1[2], r0);
        return;
    L5:
        r0 = this.mClearColor[3];
        goto L6
    }

    private void printVertex(String r13, float[] r14) {
        String[] r0 = {"Extend", "Scale", "Crop"};
        String[] r1 = {"None", "Rotate90", "Rotate180", "Rotate270"};
        String[] r2 = {"Vertical", "Horizontal"};
        Object[] r3 = new Object[25];
        r3[0] = Integer.valueOf(this.mMediaInfo.width);
        r3[1] = Integer.valueOf(this.mMediaInfo.height);
        r3[2] = Integer.valueOf(this.mMediaInfo.planeWidth);
        r3[3] = Integer.valueOf(this.mMediaInfo.planeHeight);
        r3[4] = Integer.valueOf(this.mSurfaceWidth);
        r3[5] = Integer.valueOf(this.mSurfaceHeight);
        int r4 = this.mDisplayMode;
        String r11 = ChangedBindAccount.PayPlatform.UNKNOWN;
        if (r4 >= 0) goto L5;
        String r5 = ChangedBindAccount.PayPlatform.UNKNOWN;
    L6:
        r3[6] = r5;
        int r6 = this.mRotateMode;
        if (r6 >= 0) goto L9;
        String r7 = ChangedBindAccount.PayPlatform.UNKNOWN;
    L10:
        r3[7] = r7;
        int r8 = this.mOrientateMode;
        if (r8 < 0) goto L14;
        r11 = r2[r8];
    L14:
        r3[8] = r11;
        r3[9] = Float.valueOf(r14[0]);
        r3[10] = Float.valueOf(r14[1]);
        r3[11] = Float.valueOf(r14[2]);
        r3[12] = Float.valueOf(r14[3]);
        r3[13] = Float.valueOf(r14[4]);
        r3[14] = Float.valueOf(r14[5]);
        r3[15] = Float.valueOf(r14[6]);
        r3[16] = Float.valueOf(r14[7]);
        r3[17] = Float.valueOf(r14[8]);
        r3[18] = Float.valueOf(r14[9]);
        r3[19] = Float.valueOf(r14[10]);
        r3[20] = Float.valueOf(r14[11]);
        r3[21] = Float.valueOf(r14[12]);
        r3[22] = Float.valueOf(r14[13]);
        r3[23] = Float.valueOf(r14[14]);
        r3[24] = Float.valueOf(r14[15]);
        TLog.info(this, r13 + String.format(" frameSize:%dx%d, planeSize:%dx%d, surfaceSize:%dx%d\ndisplayMode:%s, Rotation:%s, Orientation:%s,\nVertex =\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n", r3));
        return;
    L9:
        r7 = r1[r6];
        goto L10
    L5:
        r5 = r0[r4];
        goto L6
    }

    private void readGLRenderData() {
        if (this.bScreen == true) goto L5;
        return;
    L5:
        final int r0 = this.mSurfaceWidth;
        final int r8 = this.mSurfaceHeight;
        final ByteBuffer r9 = ByteBuffer.allocateDirect((r0 * r8) * 4);
        r9.order(ByteOrder.nativeOrder());
        r9.position(0);
        GLES20.glReadPixels(0, 0, r0, r8, 6408, 5121, r9);
        this.bScreen = false;
        this.executor.execute(new AnonymousClass1(this, r0, r8, r9));
    }

    private void setupSurfaceTexture(int r3) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r3);
        float r4 = getGLSamplerFilter();
        GLES20.glTexParameterf(36197, 10240, r4);
        GLES20.glTexParameterf(36197, 10241, r4);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
    }

    private static void setupTexData(MediaSample r26, int[] r27, ByteBuffer[] r28) {
        MediaInfo r2 = r26.info;
        int r12 = r2.planeWidth;
        int r3 = r2.planeHeight;
        int r4 = 0;
    L4:
        if (r4 >= r28.length) goto L13;
        ByteBuffer r5 = r28[r4];
        if (r5 == null) goto L12;
        if (r5.position() <= 0) goto L12;
        TLog.error(TAG, "ByteBuffer.position MUST not be more than 0, otherwise it will crash. Maybe it is a bug.");
        throw new RuntimeException("unexpected ByteBuffer.");
    L12:
        r4 = r4 + 1;
        goto L4
    L13:
        int r0 = r26.info.type;
        if (r0 != 4) goto L19;
        GLES20.glPixelStorei(3317, 1);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r27[0]);
        ByteBuffer r11 = r28[0];
        if (r11 == null) goto L41;
        GLES20.glTexImage2D(3553, 0, 6407, r12, r3, 0, 6407, 5121, r11);
        return;
    L41:
        return;
    L19:
        if (r0 != 2) goto L31;
        GLES20.glPixelStorei(3317, 1);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r27[0]);
        ByteBuffer r1 = r28[0];
        if (r1 == null) goto L23;
        char r16 = 2;
        GLES20.glTexImage2D(3553, 0, 6409, r12, r3, 0, 6409, 5121, r1);
    L24:
        int r6 = r12 >> 1;
        int r7 = r3 >> 1;
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, r27[1]);
        ByteBuffer r25 = r28[1];
        if (r25 == null) goto L27;
        GLES20.glTexImage2D(3553, 0, 6409, r6, r7, 0, 6409, 5121, r25);
    L27:
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, r27[r16]);
        ByteBuffer r29 = r28[r16];
        if (r29 == null) goto L43;
        GLES20.glTexImage2D(3553, 0, 6409, r6, r7, 0, 6409, 5121, r29);
        return;
    L43:
        return;
    L23:
        r16 = 2;
        goto L24
    L31:
        if (r0 != 3) goto L45;
        GLES20.glPixelStorei(3317, 1);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r27[0]);
        GLES20.glTexImage2D(3553, 0, 6409, r12, r3, 0, 6409, 5121, r28[0]);
        OpenGLUtils.checkGlError("glTexImage2D()");
        int r8 = r12 >> 1;
        int r9 = r3 >> 1;
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, r27[1]);
        ByteBuffer r13 = r28[1];
        if (r13 == null) goto L35;
        GLES20.glTexImage2D(3553, 0, 6410, r8, r9, 0, 6410, 5121, r13);
    L35:
        OpenGLUtils.checkGlError("glTexImage2D()");
        return;
    }

    private static void setupTexParam(int r5, int[] r6) {
        int[] r1 = {33984, 33985, 33986};
        int r3 = 0;
        if (r5 != 4) goto L6;
        GLES20.glActiveTexture(r1[0]);
        GLES20.glBindTexture(3553, r6[0]);
        return;
    L6:
        if (r5 != 2) goto L9;
    L7:
        if (r3 >= 3) goto L16;
        GLES20.glActiveTexture(r1[r3]);
        GLES20.glBindTexture(3553, r6[r3]);
        r3 = r3 + 1;
        goto L7
    L16:
        return;
    L9:
        if (r5 != 3) goto L15;
    L10:
        if (r3 >= 2) goto L17;
        GLES20.glActiveTexture(r1[r3]);
        GLES20.glBindTexture(3553, r6[r3]);
        r3 = r3 + 1;
        goto L10
    L17:
        return;
    }

    private void updateVertexBuffer(String r12) {
        if (checkSizeInfo() == true) goto L6;
        TLog.info(this, "updateVertexBuffer return : " + r12 + " mMediaInfo = " + this.mMediaInfo.width + "x" + this.mMediaInfo.height + " " + this.mMediaInfo.planeWidth + "x" + this.mMediaInfo.planeHeight + " mSurfaceSize = " + this.mSurfaceWidth + "x" + this.mSurfaceHeight);
        return;
    L6:
        float[] r0 = new float[OpenGLConst.MATRIX4FV_VERTEX.length];
        this.mVertexBuffers[0].get(r0).rewind();
        MediaInfo r4 = this.mMediaInfo;
        int r9 = r4.width;
        int r10 = r4.planeWidth;
        this.mTextureSizeDirty = true;
        if (this.mIsSpecialMp4WithAlpha == false) goto L10;
        r4.width = r9 / 2;
        r4.planeWidth = r10 / 2;
    L10:
        if (this.mOrientateMode != 1) goto L12;
        calculateVertexUV(r0, this.mDisplayMode, this.mVideoRotateMode, r4, this.mSurfaceHeight, this.mSurfaceWidth, this.mDisplayAspectRatio);
        calculateVertexXY(r0, this.mDisplayMode, this.mVideoRotateMode, this.mMediaInfo, this.mSurfaceHeight, this.mSurfaceWidth, this.mDisplayAspectRatio);
    L13:
        MediaInfo r1 = this.mMediaInfo;
        r1.width = r9;
        r1.planeWidth = r10;
        this.mVertexBuffers[0].put(r0).rewind();
        GLES20.glBindBuffer(34962, this.mBufferIds[0]);
        GLES20.glBufferData(34962, 64, this.mVertexBuffers[0], 35044);
        OpenGLUtils.checkGlError("glBufferData()");
        GLES20.glBindBuffer(34962, 0);
        printVertex(r12, r0);
        return;
    L12:
        calculateVertexUV(r0, this.mDisplayMode, this.mVideoRotateMode, r4, this.mSurfaceWidth, this.mSurfaceHeight, this.mDisplayAspectRatio);
        calculateVertexXY(r0, this.mDisplayMode, this.mVideoRotateMode, this.mMediaInfo, this.mSurfaceWidth, this.mSurfaceHeight, this.mDisplayAspectRatio);
        goto L13
    }

    public int acquireOESTexId() {
        return this.mOESTextureId;
    }

    public boolean available() {
        return this.mAvailable.get();
    }

    public void createOesTexture() {
        int r0 = OpenGLUtils.createTexture();
        this.mOESTextureId = r0;
        setupSurfaceTexture(r0);
        GLES20.glBindTexture(36197, 0);
    }

    public void draw(MediaSample r5, ByteBuffer[] r6) {
        if (checkFrameType(r5) == true) goto L5;
        return;
    L5:
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        if (r5.info.type == 8) goto L24;
        Matrix.setIdentityM(this.mTextureTransform, 0);
        if (this.mUseTexture == false) goto L21;
        this.mUseTexture = false;
        doRotate();
    L21:
        drawFrame(getProgram(r5.info.type), r5, r6);
    L22:
        this.mLastSampleInfoType = r5.info.type;
        readGLRenderData();
        return;
    L24:
        r5.surfaceTexture.updateTexImage();     // Catch: Exception -> L15
        if (TLog.isDebug() == false) goto L11;
        TLog.traceLog(this, "[trace-pts]", "surfaceTexture getTimestamp = " + (r5.surfaceTexture.getTimestamp() / 1000000));
    L11:
        r5.surfaceTexture.getTransformMatrix(this.mTextureTransform);
        if (this.mUseTexture == true) goto L14;
        this.mUseTexture = true;
        doRotate();
    L14:
        drawTexture(getCurrentProgrames()[3], this.mOESTextureId);
    L15:
        e = move-exception;
        TLog.error(this, "draw : surfaceTexture.updateTexImage error" + e.toString());
    }

    public void drawClear() {
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        glesSetupclearcolor();
        GLES20.glClear(16384);
    }

    public boolean reDraw() {
        if (this.mLastSampleInfoType != 0) goto L5;
        return false;
    L5:
        GLES20.glViewport(0, 0, this.mSurfaceWidth, this.mSurfaceHeight);
        int r0 = this.mLastSampleInfoType;
        if (r0 != 8) goto L8;
        drawTexture(getCurrentProgrames()[3], this.mOESTextureId);
        return true;
    L8:
        GLProgram r1 = getProgram(r0);
        glesSetupclearcolor();
        GLES20.glClear(16384);
        r1.setup(this.mBufferIds[0]);
        setupTexParam(this.mLastSampleInfoType, this.mTextureIds);
        r1.setupModelView(this.mFrameModelViewVertexArray);
        r1.setupTextureTransform(this.mTextureTransform);
        r1.execute();
        GLES20.glBindTexture(3553, 0);
        return true;
    }

    public void readPixels(Executor r2, Object r3) {
        this.bScreen = true;
        this.executor = r2;
        this.callback = r3;
    }

    public void release() {
        if (available() == true) goto L7;
        String r0 = "opengl no need to release.";
    L5:
        TLog.info(this, r0);
        return;
    L7:
        TLog.info(this, "OpenGL.release enter.");
        int r1 = 0;
    L8:
        int[] r2 = this.mBufferIds;
        if (r1 >= r2.length) goto L11;
        r2[r1] = OpenGLUtils.safeDeleteBuffer(r2[r1]);
        r1 = r1 + 1;
        goto L8
    L11:
        int r3 = 0;
    L12:
        int[] r4 = this.mTextureIds;
        if (r3 >= r4.length) goto L15;
        r4[r3] = OpenGLUtils.safeDeleteTexture(r4[r3]);
        r3 = r3 + 1;
        goto L12
    L15:
        this.mOESTextureId = OpenGLUtils.safeDeleteTexture(this.mOESTextureId);
        int r5 = 0;
    L16:
        GLProgram[] r6 = this.mPrograms;
        if (r5 >= r6.length) goto L20;
        r6[r5].destroy();
        r5 = r5 + 1;
        goto L16
    L20:
        if (this.mProgramsWithAlpha == null) goto L26;
        int r7 = 0;
    L22:
        GLProgram[] r8 = this.mProgramsWithAlpha;
        if (r7 >= r8.length) goto L25;
        r8[r7].destroy();
        r7 = r7 + 1;
        goto L22
    L25:
        this.mProgramsWithAlpha = null;
    L26:
        this.mAvailable.set(false);
        this.mLastSampleInfoType = 0;
        r0 = "OpenGL.release leave.";
        goto L5
    }

    public void reset() {
        this.mLastSampleInfoType = 0;
        this.mMediaInfo.reset();
    }

    public void setClearColor(float r3, float r4, float r5, float r6) {
        float[] r0 = this.mClearColor;
        r0[0] = r3;
        r0[1] = r4;
        r0[2] = r5;
        r0[3] = r6;
    }

    public void setDisplayMode(int r2) {
        if (this.mDisplayMode == r2) goto L6;
        this.mDisplayMode = r2;
        updateVertexBuffer("setDisplayMode()");
        return;
    }

    public void setIsSpecialMp4WithAlpha(boolean r2) {
        if (available() == false) goto L6;
        createProgramsWithAlphaIfNeeds(r2);
    L6:
        if (this.mIsSpecialMp4WithAlpha == r2) goto L9;
        this.mIsSpecialMp4WithAlpha = r2;
        updateVertexBuffer("setIsSpecialMp4WithAlpha");
        return;
    }

    public void setOrientateMode(int r2) {
        if (this.mOrientateMode == r2) goto L6;
        this.mOrientateMode = r2;
        updateVertexBuffer("setOrientateMode()");
        return;
    }

    public void setRotateMode(int r2) {
        if (this.mRotateMode == r2) goto L6;
        this.mRotateMode = r2;
        doRotate();
        return;
    }

    public void setVideoRTypeAndDARatio(int r2, float r3) {
        if (this.mVideoRotateMode == r2) goto L6;
        this.mVideoRotateMode = r2;
        doRotate();
    L6:
        if (this.mDisplayAspectRatio == r3) goto L9;
        this.mDisplayAspectRatio = r3;
        return;
    }

    public void setVideoRotateMode(int r2) {
        if (this.mVideoRotateMode == r2) goto L6;
        this.mVideoRotateMode = r2;
        doRotate();
        return;
    }

    public void setup(int r7, int r8) {
        if (this.mAvailable.getAndSet(true) == false) goto L7;
        String r9 = "already created.";
    L5:
        TLog.info(this, r9);
        return;
    L7:
        TLog.info(this, "OpenGL.setup enter displayWidth = " + r7 + ", displayHeight = " + r8);
        this.mMediaInfo.reset();
        this.mPrograms[0].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;     \nprecision mediump int;       \nvarying vec2 v_texCoord;     \nuniform sampler2D u_texRGB;  \nvoid main(void)              \n{                            \n   vec4 color = texture2D(u_texRGB, v_texCoord); \n   gl_FragColor = color;     \n}                            \n", 4, this.mSamplerFilter);     // Catch: Exception -> L15
        this.mPrograms[1].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;  \nprecision mediump int;    \nvarying vec2 v_texCoord;  \nuniform sampler2D u_texY; \nuniform sampler2D u_texU; \nuniform sampler2D u_texV; \nconst mat3 op = mat3(1.164, 1.164, 1.164, 0.0, -0.391, 2.018, 1.596, -0.813, 0.0); \nvoid main(void)   \n{                 \n   vec3 rgb, yuv; \n   yuv.x = texture2D(u_texY, v_texCoord).r - 0.0625; \n   yuv.y = texture2D(u_texU, v_texCoord).r - 0.5;    \n   yuv.z = texture2D(u_texV, v_texCoord).r - 0.5;    \n   rgb = op * yuv;                 \n   rgb.r = clamp(rgb.r, 0.0, 1.0); \n   rgb.g = clamp(rgb.g, 0.0, 1.0); \n   rgb.b = clamp(rgb.b, 0.0, 1.0); \n   gl_FragColor = vec4(rgb, 1.0);  \n}                                  \n", 2, this.mSamplerFilter);     // Catch: Exception -> L15
        this.mPrograms[2].create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", "precision mediump float;   \nprecision mediump int;     \nvarying vec2 v_texCoord;   \nuniform sampler2D u_texY;  \nuniform sampler2D u_texUV; \nconst mat3 op = mat3(1.164, 1.164, 1.164, 0.0, -0.391, 2.018, 1.596, -0.813, 0.0); \nvoid main(void)   \n{                 \n   vec3 rgb, yuv; \n   yuv.x = texture2D(u_texY, v_texCoord).r - 0.0625;            \n   yuv.yz = texture2D(u_texUV, v_texCoord).ra - vec2(0.5, 0.5); \n   rgb = op * yuv;                 \n   rgb.r = clamp(rgb.r, 0.0, 1.0); \n   rgb.g = clamp(rgb.g, 0.0, 1.0); \n   rgb.b = clamp(rgb.b, 0.0, 1.0); \n   gl_FragColor = vec4(rgb, 1.0);  \n}                                  \n", 3, this.mSamplerFilter);     // Catch: Exception -> L15
        int r1 = this.mSamplerFilter;     // Catch: Exception -> L15
        if (r1 != 0) goto L12;
        GLProgram r3 = this.mPrograms[3];     // Catch: Exception -> L15
        String r4 = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nprecision mediump int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nvoid main(void) {\n    vec3 color = texture2D(u_texRGB, v_texCoord).rgb;\n    gl_FragColor = vec4(color, 1.0);\n}\n";
    L11:
        r3.create("precision mediump float;    \nprecision mediump int;      \nattribute vec2 a_position;  \nattribute vec2 a_texCoord;  \nvarying vec2 v_texCoord;    \nuniform mat4 u_modelView;   \nuniform mat4 u_projection;  \nuniform mat4 u_textureTransform;  \nvoid main()                 \n{                           \n   vec4 value = vec4(a_position, 0.0, 1.0); \n   gl_Position = u_modelView * value;       \n   v_texCoord = (u_textureTransform * vec4(a_texCoord, 0.0, 1.0)).xy; \n}                           \n", r4, 8, r1);     // Catch: Exception -> L15
        createProgramsWithAlphaIfNeeds(this.mIsSpecialMp4WithAlpha);
        createBuffers();
        createTextures();
        this.mSurfaceWidth = r7;
        this.mSurfaceHeight = r8;
        r9 = "OpenGL.setup leave.";
        goto L5
    L12:
        r3 = this.mPrograms[3];     // Catch: Exception -> L15
        r4 = "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nprecision highp int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nuniform vec2 u_textureSize;\nuniform int u_samplerFilter;\nvec3 cubicHermite(vec3 A, vec3 B, vec3 C, vec3 D, float t) {\n    float t2 = t * t;\n    float t3 = t * t * t;\n    vec3 a = -A / 2.0 + (3.0 * B) / 2.0 - (3.0 * C) / 2.0 + D / 2.0;\n    vec3 b = A - (5.0 * B) / 2.0 + 2.0 * C - D / 2.0;\n    vec3 c = -A / 2.0 + C / 2.0;\n    vec3 d = B;\n    vec3 rgb = a * t3 + b * t2 + c * t + d;\n    return rgb;\n}\nvec3 bicubic(vec2 P) {\n    vec2 c_onePixel = (1.0 / u_textureSize);\n    vec2 c_twoPixels = (2.0 / u_textureSize);\n    vec2 pixel = P * u_textureSize + 0.5;\n    vec2 frac = fract(pixel);\n    pixel = floor(pixel) / u_textureSize - vec2(c_onePixel / 2.0);\n    vec3 C01 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, 0.0)).rgb;\n    vec3 C11 = texture2D(u_texRGB, pixel + vec2(0.0, 0.0)).rgb;\n    vec3 C21 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, 0.0)).rgb;\n    vec3 C31 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, 0.0)).rgb;\n    vec3 C02 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C12 = texture2D(u_texRGB, pixel + vec2(0.0, c_onePixel.y)).rgb;\n    vec3 C22 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C32 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, c_onePixel.y)).rgb;\n    vec3 CP1X = cubicHermite(C01, C11, C21, C31, frac.x);\n    vec3 CP2X = cubicHermite(C02, C12, C22, C32, frac.x);\n    return mix(CP1X, CP2X, frac.y);\n}\nvoid main(void) {\n    vec3 color;\n    if (u_samplerFilter == 0) {\n        color = texture2D(u_texRGB, v_texCoord).rgb;\n    } else {\n        color = bicubic(v_texCoord).rgb;\n    }\n    gl_FragColor = vec4(color, 1.0);\n}\n";
    L15:
        e = move-exception;
        throw e;
    }

    public void updateFrameSize(MediaInfo r2) {
        if (this.mMediaInfo.isChanged(r2) == true) goto L5;
        return;
    L5:
        this.mMediaInfo.copy(r2);
        updateVertexBuffer("updateFrameSize()");
    }

    public void updateSurfaceSize(int r1, int r2) {
        this.mSurfaceWidth = r1;
        this.mSurfaceHeight = r2;
        updateVertexBuffer("updateSurfaceSize()");
    }
}
