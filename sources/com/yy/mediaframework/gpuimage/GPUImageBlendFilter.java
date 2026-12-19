package com.yy.mediaframework.gpuimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.mediaframework.gles.Drawable2d;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageBlendFilter extends GPUImageFilter {
    private FloatBuffer mExtraTexBuffer;
    private int mExtraTextureId;
    private int maExtraTextureCoordLoc;
    private int muExtraTextureLoc;

    public GPUImageBlendFilter(Context r9, int r10) {
        super("uniform mat4 uTexMatrix;\n\nattribute vec4 position;\n\nattribute vec4 inputTextureCoordinate;\nattribute vec4 aExtraTextureCoord;\n\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\n\n\nvoid main() {\n    gl_Position = position;\n    vExtraTextureCoord = vec2(aExtraTextureCoord.x, 1.0 - aExtraTextureCoord.y);  //OpenGL纹理系统坐标 与 Android图像坐标 Y轴是颠倒的。这里旋转过来\n    vTextureCoord = (uTexMatrix * inputTextureCoordinate).xy;\n}", "precision mediump float;\n\nvarying vec2 vTextureCoord;\nvarying vec2 vExtraTextureCoord;\n\nuniform sampler2D inputImageTexture;\nuniform sampler2D uExtraTexture;\n\nvoid main() {\n    vec4 base = texture2D(inputImageTexture, vTextureCoord);\n    vec4 overlay = texture2D(uExtraTexture, vExtraTextureCoord);\n    vec4 outputColor;\n    outputColor.r = overlay.r + base.r * base.a * (1.0 - overlay.a);\n    outputColor.g = overlay.g + base.g * base.a * (1.0 - overlay.a);\n    outputColor.b = overlay.b + base.b * base.a * (1.0 - overlay.a);\n    outputColor.a = overlay.a + base.a * (1.0 - overlay.a);\n    gl_FragColor = outputColor;\n}");
        this.mExtraTextureId = -1;
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inScaled = false;
        createBlendTexture(BitmapFactory.decodeResource(r9.getResources(), r10, r0), 720, 1280, 40, 100, 2);
    }

    private void createBlendTexture(Bitmap r19, int r20, int r21, int r22, int r23, int r24) {
        if (this.mExtraTextureId != (-1)) goto L5;
        this.mExtraTextureId = genAndFillWaterMarkTexture(r20, r21);
    L5:
        int r4 = r19.getWidth();
        int r15 = r19.getHeight();
        if (r24 != 1) goto L8;
        int r13 = r22;
        int r12 = r23;
    L16:
        YMFLog.debug(this, "[Util    ]", "createBlendTexture txtId:" + this.mExtraTextureId + ", width:" + r20 + ", height:" + r21 + ", bmpWidth:" + r4 + ", bmpHeight:" + r15 + ", offsetX:" + r22 + ", offsetY:" + r23 + ", gravity:" + r24 + ", srcX:" + r13 + ", srcY:" + r12);
        int[] r1 = new int[r4 * r15];
        int r3 = r12;
        int r2 = r13;
        r19.getPixels(r1, 0, r4, 0, 0, r4, r15);
        byte[] r7 = new byte[(r20 * r21) * 4];
        int r9 = 0;
        int r10 = 0;
    L17:
        if (r9 >= r21) goto L30;
        int r11 = 0;
    L19:
        if (r11 >= r20) goto L29;
        if (r9 >= r3) goto L22;
    L27:
        r7[r10] = 0;
        r7[r10 + 1] = 0;
        r7[r10 + 2] = 0;
        r7[r10 + 3] = 0;
    L28:
        r11 = r11 + 1;
        r10 = r10 + 4;
        r1 = r1;
        goto L19
    L22:
        if (r9 >= (r3 + r15)) goto L27;
        if (r11 < r2) goto L27;
        if (r11 >= (r2 + r4)) goto L27;
        int r14 = r1[(r11 - r2) + ((r9 - r3) * r4)];
        byte r16 = (byte) ((r14 >> 24) & 255);
        float r17 = (((byte) ((r14 >> 16) & 255)) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) * 1.0f;
        float r5 = r16 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r7[r10] = (byte) ((r17 * r5) / 255.0f);
        r7[r10 + 1] = (byte) ((((((byte) ((r14 >> 8) & 255)) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) * 1.0f) * r5) / 255.0f);
        r7[r10 + 2] = (byte) ((((((byte) (r14 & 255)) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) * 1.0f) * r5) / 255.0f);
        r7[r10 + 3] = r16;
        goto L28
    L29:
        r9 = r9 + 1;
        r1 = r1;
        goto L17
    L30:
        GLES20.glTexSubImage2D(3553, 0, 0, 0, r20, r21, 6408, 5121, ByteBuffer.wrap(r7));
        this.mExtraTexBuffer = GlUtil.createFloatBuffer(Drawable2d.FULL_RECTANGLE_TEX_COORDS);
        return;
    L8:
        if (r24 == 3) goto L13;
        int r8 = (r20 - r4) - r22;
        if (r24 == 4) goto L12;
        r12 = r23;
        r13 = r8;
        goto L16
    L12:
        int r18 = (r21 - r15) - r23;
        r13 = r8;
    L14:
        r12 = r18;
        goto L16
    L13:
        r18 = (r21 - r15) - r23;
        r13 = r22;
        goto L14
    }

    private int genAndFillWaterMarkTexture(int r15, int r16) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        int r0 = (r15 * r16) * 4;
        byte[] r3 = new byte[r0];
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L5;
        r3[r4] = 0;
        r4 = r4 + 1;
        goto L3
    L5:
        GLES20.glTexImage2D(3553, 0, 6408, r15, r16, 0, 6408, 5121, ByteBuffer.wrap(r3));
        return r1[0];
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    protected void onDrawArraysPre(int r7, FloatBuffer r8, FloatBuffer r9, int r10, float[] r11) {
        super.onDrawArraysPre(r7, r8, r9, r10, r11);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.mExtraTextureId);
        GLES20.glUniform1i(this.muExtraTextureLoc, 1);
        GLES20.glEnableVertexAttribArray(this.maExtraTextureCoordLoc);
        GLES20.glVertexAttribPointer(this.maExtraTextureCoordLoc, 2, 5126, false, 0, this.mExtraTexBuffer);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.maExtraTextureCoordLoc = GLES20.glGetAttribLocation(getProgram(), "aExtraTextureCoord");
        this.muExtraTextureLoc = GLES20.glGetUniformLocation(getProgram(), "uExtraTexture");
    }
}
