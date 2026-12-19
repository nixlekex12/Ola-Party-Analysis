package com.yy.mediaframework.opengles;

import android.opengl.Matrix;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class YMFShaderData {
    private static final float[] TEXTURE_COORDINATE = null;
    private static final float[] VERTEX_COORDINATE = null;
    private boolean bFlipHorizontal;
    private boolean bFlipHorizontalWater;
    private boolean bFlipVertial;
    private boolean bFlipVertialWater;
    private float[] mIdentityMatrixTexture;
    private float[] mIdentityMatrixVertex;
    private int mTexCoordStride;
    private FloatBuffer mTextureCoordArray;
    private FloatBuffer mVertexCoordArray;
    private int mVertexCoordStride;
    private int mVertexCount;
    private FloatBuffer mWaterCoordArray;

    static {
        VERTEX_COORDINATE = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        TEXTURE_COORDINATE = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    }

    public YMFShaderData() {
        this.mIdentityMatrixVertex = new float[16];
        this.mIdentityMatrixTexture = new float[16];
        this.mTexCoordStride = 8;
        this.mVertexCoordStride = 8;
        float[] r0 = VERTEX_COORDINATE;
        this.mVertexCount = r0.length / 2;
        this.mVertexCoordArray = GlUtil.createFloatBuffer(r0);
        float[] r1 = TEXTURE_COORDINATE;
        this.mTextureCoordArray = GlUtil.createFloatBuffer(r1);
        this.mWaterCoordArray = GlUtil.createFloatBuffer(r1);
        Matrix.setIdentityM(this.mIdentityMatrixVertex, 0);
        Matrix.setIdentityM(this.mIdentityMatrixTexture, 0);
    }

    public void clip(int r6, int r7, int r8, int r9) {
        this.mTextureCoordArray = GlUtil.createFloatBuffer(TEXTURE_COORDINATE);
        int r10 = Math.abs(r6 - r8);
        int r11 = Math.abs(r7 - r9);
        float[] r0 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r0);
        if (r10 <= 0) goto L5;
        float r12 = (r10 / r6) / 2.0f;
        r0[0] = r0[0] + r12;
        r0[4] = r0[4] + r12;
        r0[2] = r0[2] - r12;
        r0[6] = r0[6] - r12;
        YMFLog.info(this, "[Util    ]", "clip left and right");
    L5:
        if (r11 <= 0) goto L7;
        float r13 = (r11 / r7) / 2.0f;
        r0[1] = r0[1] + r13;
        r0[3] = r0[3] + r13;
        r0[5] = r0[5] - r13;
        r0[7] = r0[7] - r13;
        YMFLog.info(this, "[Util    ]", "clip top and bottom");
    L7:
        this.mTextureCoordArray = GlUtil.createFloatBuffer(r0);
        if (this.bFlipVertial == false) goto L11;
        flipVertical(false);
    L11:
        if (this.bFlipHorizontal == false) goto L14;
        flipHorizontal(false);
        return;
    }

    public void flipHorizontal(boolean r5) {
        float[] r0 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r0);
        r0[0] = 1.0f - r0[0];
        r0[2] = 1.0f - r0[2];
        r0[4] = 1.0f - r0[4];
        r0[6] = 1.0f - r0[6];
        this.mTextureCoordArray = GlUtil.createFloatBuffer(r0);
        if (r5 == false) goto L6;
        this.bFlipHorizontal = !this.bFlipHorizontal;
        return;
    }

    public void flipHorizontalWater(boolean r6) {
        float[] r0 = new float[8];
        this.mWaterCoordArray.rewind();
        this.mWaterCoordArray.get(r0);
        r0[1] = 1.0f - r0[1];
        r0[3] = 1.0f - r0[3];
        r0[5] = 1.0f - r0[5];
        r0[7] = 1.0f - r0[7];
        this.mWaterCoordArray = GlUtil.createFloatBuffer(r0);
        if (r6 == false) goto L6;
        this.bFlipHorizontalWater = !this.bFlipHorizontalWater;
        return;
    }

    public void flipReset() {
        this.mTextureCoordArray = GlUtil.createFloatBuffer(TEXTURE_COORDINATE);
        this.bFlipVertial = false;
        this.bFlipHorizontal = false;
    }

    public void flipResetWater() {
        this.mWaterCoordArray = GlUtil.createFloatBuffer(TEXTURE_COORDINATE);
        this.bFlipVertialWater = false;
        this.bFlipHorizontalWater = false;
    }

    public void flipVertical(boolean r6) {
        float[] r0 = new float[8];
        this.mTextureCoordArray.rewind();
        this.mTextureCoordArray.get(r0);
        r0[1] = 1.0f - r0[1];
        r0[3] = 1.0f - r0[3];
        r0[5] = 1.0f - r0[5];
        r0[7] = 1.0f - r0[7];
        this.mTextureCoordArray = GlUtil.createFloatBuffer(r0);
        if (r6 == false) goto L6;
        this.bFlipVertial = !this.bFlipVertial;
        return;
    }

    public void flipVerticalWater(boolean r6) {
        float[] r0 = new float[8];
        this.mWaterCoordArray.rewind();
        this.mWaterCoordArray.get(r0);
        r0[1] = 1.0f - r0[1];
        r0[3] = 1.0f - r0[3];
        r0[5] = 1.0f - r0[5];
        r0[7] = 1.0f - r0[7];
        this.mWaterCoordArray = GlUtil.createFloatBuffer(r0);
        if (r6 == false) goto L6;
        this.bFlipVertialWater = !this.bFlipVertialWater;
        return;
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

    public void setInputTextureTransformMatrix(float[] r4) {
        int r0 = 0;
    L3:
        float[] r1 = this.mIdentityMatrixTexture;
        if (r0 >= r1.length) goto L6;
        r1[r0] = r4[r0];
        r0 = r0 + 1;
        goto L3
    }

    public void setRotation(float r9) {
        Matrix.setIdentityM(this.mIdentityMatrixVertex, 0);
        Matrix.rotateM(this.mIdentityMatrixVertex, 0, r9, 0.0f, 0.0f, 1.0f);
    }
}
