package com.yy.videoplayer.render;

import android.opengl.Matrix;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.decoder.gles_decoder.GlUtil;
import com.yy.videoplayer.utils.h;
import com.yy.videoplayer.utils.n;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class YMFShaderData {
    private static final float[] TEXTURE_COORDINATE = null;
    private static final float[] TEXTURE_COORDINATE_UP_DOWN = null;
    private static final float[] VERTEX_COORDINATE = null;
    private boolean bFlipHorizontal;
    private boolean bFlipVertial;
    private float[] mIdentityMatrixTexture;
    private float[] mIdentityMatrixVertex;
    private int mTexCoordStride;
    private FloatBuffer mTextureCoordArray;
    private FloatBuffer mTextureCoordUpDownArray;
    private FloatBuffer mVertexCoordArray;
    private int mVertexCoordStride;
    private int mVertexCount;
    private FloatBuffer mWaterCoordArray;

    static {
        VERTEX_COORDINATE = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        TEXTURE_COORDINATE_UP_DOWN = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        TEXTURE_COORDINATE = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public YMFShaderData() {
        this.mIdentityMatrixVertex = new float[16];
        this.mIdentityMatrixTexture = new float[16];
        this.mTexCoordStride = 8;
        this.mVertexCoordStride = 8;
        float[] r0 = VERTEX_COORDINATE;
        this.mVertexCount = r0.length / 2;
        this.mVertexCoordArray = h.b(r0);
        this.mTextureCoordArray = h.b(TEXTURE_COORDINATE);
        float[] r1 = TEXTURE_COORDINATE_UP_DOWN;
        this.mTextureCoordUpDownArray = h.b(r1);
        this.mWaterCoordArray = h.b(r1);
        Matrix.setIdentityM(this.mIdentityMatrixVertex, 0);
        Matrix.setIdentityM(this.mIdentityMatrixTexture, 0);
    }

    public boolean checkUpdateMirrorMode(boolean r2) {
        if (this.bFlipHorizontal == r2) goto L5;
        return true;
    L5:
        return false;
    }

    public void clip(int r10, int r11, int r12, int r13, int r14) {
        this.mTextureCoordArray = h.b(TEXTURE_COORDINATE);
        if (this.bFlipVertial == false) goto L6;
        flipVertical(false);
    L6:
        if (this.bFlipHorizontal == false) goto L8;
        flipHorizontal(false);
    L8:
        int r15 = Math.abs(r10 - r12);
        int r16 = Math.abs(r11 - r13);
        float[] r2 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r2);
        if (r15 <= 0) goto L19;
        float r17 = r15 / r10;
        int r18 = r14 & 3;
        if (r18 != 1) goto L13;
        r2[0] = r2[0] + r17;
        r2[4] = r2[4] + r17;
        goto L19
    L13:
        if (r18 == 2) goto L17;
        if (r18 != 3) goto L19;
        float r19 = r17 / 2.0f;
        r2[0] = r2[0] + r19;
        r2[4] = r2[4] + r19;
        r2[2] = r2[2] - r19;
        r2[6] = r2[6] - r19;
        goto L19
    L17:
        r2[2] = r2[2] - r17;
        r2[6] = r2[6] - r17;
    L19:
        if (r16 <= 0) goto L29;
        float r110 = r16 / r11;
        int r111 = r14 & 12;
        if (r111 != 4) goto L23;
        r2[1] = r2[1] - r110;
        r2[3] = r2[3] - r110;
        goto L29
    L23:
        if (r111 == 8) goto L27;
        if (r111 != 12) goto L29;
        float r112 = r110 / 2.0f;
        r2[1] = r2[1] - r112;
        r2[3] = r2[3] - r112;
        r2[5] = r2[5] + r112;
        r2[7] = r2[7] + r112;
        goto L29
    L27:
        r2[5] = r2[5] + r110;
        r2[7] = r2[7] + r110;
    L29:
        this.mTextureCoordArray = h.b(r2);
    }

    public void clip(int r4, int r5, int r6, int r7, int r8, int r9) {
        this.mTextureCoordArray = h.b(TEXTURE_COORDINATE);
        if (this.bFlipVertial == false) goto L6;
        flipVertical(false);
    L6:
        if (this.bFlipHorizontal == false) goto L8;
        flipHorizontal(false);
    L8:
        this.mTextureCoordArray.rewind();
        float[] r0 = {r6, r6, r7, r6, r6, r6, r7, r6};
        this.mTextureCoordArray.get(r0);
        float r10 = r4;
        float r11 = r6 / r10;
        float r12 = r7 / r10;
        float r13 = r5;
        float r14 = r8 / r13;
        float r15 = r9 / r13;
        this.mTextureCoordArray = h.b(r0);
    }

    public void clip(int r22, int r23, int r24, int r25, VideoConstant.ScaleMode r26) {
        float[] r5 = new float[8];
        float r6 = r22;
        float r7 = r23;
        float r8 = r6 / r7;
        float r9 = r24;
        float r10 = r25;
        float r11 = r9 / r10;
        float[] r12 = VERTEX_COORDINATE;
        System.arraycopy(r12, 0, r5, 0, r12.length);
        if (r26 != VideoConstant.ScaleMode.ClipToBounds) goto L11;
        if (r8 >= r11) goto L8;
        float r13 = r11 / r8;
        r5[1] = r5[1] * r13;
        r5[3] = r5[3] * r13;
        r5[5] = r5[5] * r13;
        r5[7] = r5[7] * r13;
    L27:
        this.mVertexCoordArray = GlUtil.createFloatBuffer(r5);
        return;
    L8:
        if (r8 <= r11) goto L27;
        float r14 = r8 / r11;
        r5[0] = r5[0] * r14;
        r5[2] = r5[2] * r14;
        r5[4] = r5[4] * r14;
        r5[6] = r5[6] * r14;
        goto L27
    L11:
        if (r26 != VideoConstant.ScaleMode.AspectFit) goto L19;
        if (r8 >= r11) goto L16;
        float r15 = r8 / r11;
        r5[0] = r5[0] * r15;
        r5[2] = r5[2] * r15;
        r5[4] = r5[4] * r15;
        r5[6] = r5[6] * r15;
        goto L27
    L16:
        if (r8 <= r11) goto L27;
        float r16 = r11 / r8;
        r5[1] = r5[1] * r16;
        r5[3] = r5[3] * r16;
        r5[5] = r5[5] * r16;
        r5[7] = r5[7] * r16;
        goto L27
    L19:
        if (r26 != VideoConstant.ScaleMode.Original) goto L27;
        if (r22 >= r24) goto L24;
        if (r23 >= r25) goto L24;
        float r17 = r6 / r9;
        float r18 = r7 / r10;
        r5[0] = r5[0] * r17;
        r5[2] = r5[2] * r17;
        r5[4] = r5[4] * r17;
        r5[6] = r5[6] * r17;
        r5[1] = r5[1] * r18;
        r5[3] = r5[3] * r18;
        r5[5] = r5[5] * r18;
        r5[7] = r5[7] * r18;
    L24:
        if (r8 >= r11) goto L26;
        float r19 = r8 / r11;
        r5[0] = r5[0] * r19;
        r5[2] = r5[2] * r19;
        r5[4] = r5[4] * r19;
        r5[6] = r5[6] * r19;
        goto L27
    L26:
        float r110 = r11 / r8;
        r5[1] = r5[1] * r110;
        r5[3] = r5[3] * r110;
        r5[5] = r5[5] * r110;
        r5[7] = r5[7] * r110;
        goto L27
    }

    public void flipHorizontal(boolean r5) {
        float[] r0 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r0);
        r0[0] = 1.0f - r0[0];
        r0[2] = 1.0f - r0[2];
        r0[4] = 1.0f - r0[4];
        r0[6] = 1.0f - r0[6];
        this.mTextureCoordArray = h.b(r0);
        if (r5 == false) goto L5;
        this.bFlipHorizontal = !this.bFlipHorizontal;
    L5:
        n.e(this, "[Util    ]", hashCode() + " flipHorizontal:" + this.bFlipHorizontal);
    }

    public void flipVertical(boolean r6) {
        float[] r0 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r0);
        r0[1] = 1.0f - r0[1];
        r0[3] = 1.0f - r0[3];
        r0[5] = 1.0f - r0[5];
        r0[7] = 1.0f - r0[7];
        this.mTextureCoordArray = h.b(r0);
        if (r6 == false) goto L5;
        this.bFlipVertial = !this.bFlipVertial;
    L5:
        n.e(this, "[Util    ]", hashCode() + " flipVertical:" + this.bFlipVertial);
    }

    public FloatBuffer getTextureCoordData() {
        return this.mTextureCoordArray;
    }

    public int getTextureCoordStride() {
        return this.mTexCoordStride;
    }

    public float[] getTextureMatrix() {
        return this.mIdentityMatrixTexture;
    }

    public FloatBuffer getVertexCoordData() {
        return this.mVertexCoordArray;
    }

    public int getVertexCoordStride() {
        return this.mVertexCoordStride;
    }

    public int getVertexCount() {
        return this.mVertexCount;
    }

    public float[] getVertexMatrix() {
        return this.mIdentityMatrixVertex;
    }

    public FloatBuffer getWaterMarkCoordData() {
        return this.mWaterCoordArray;
    }

    public void setRotation(float r7) {
        Matrix.rotateM(this.mIdentityMatrixVertex, 0, r7, 0.0f, 0.0f, 1.0f);
    }
}
