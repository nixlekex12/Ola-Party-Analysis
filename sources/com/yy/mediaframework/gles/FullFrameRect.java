package com.yy.mediaframework.gles;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class FullFrameRect {
    public final FloatBuffer DEFAULT_TEX_COORD_BUFFER;
    public final float[] IDENTITY_MATRIX;
    private FloatBuffer[] mCurTexCoordArray;
    private boolean[] mFlipX;
    private boolean[] mFlipY;
    private FloatBuffer mMainTextureCoord;
    private FloatBuffer[] mOrigTexCoordArray;
    private Texture2dProgram mProgram;
    private Drawable2d mRectDrawable;
    private FloatBuffer mSlaveTextureCoord;
    private FloatBuffer mWaterMarkTextureCoord;
    private boolean need2print;

    public FullFrameRect(Texture2dProgram r2) {
        this(r2, Drawable2d.Prefab.FULL_RECTANGLE);
    }

    public FullFrameRect(Texture2dProgram r5, Drawable2d.Prefab r6) {
        float[] r0 = new float[16];
        this.IDENTITY_MATRIX = r0;
        FloatBuffer r1 = Drawable2d.FULL_RECTANGLE_TEX_BUF;
        this.DEFAULT_TEX_COORD_BUFFER = r1;
        this.mCurTexCoordArray = new FloatBuffer[4];
        this.mOrigTexCoordArray = new FloatBuffer[4];
        this.mFlipX = new boolean[]{false, false, false, false};
        this.mFlipY = new boolean[]{false, false, false, false};
        this.need2print = true;
        this.mProgram = r5;
        Matrix.setIdentityM(r0, 0);
        Drawable2d r2 = new Drawable2d(r6);
        this.mRectDrawable = r2;
        FloatBuffer[] r7 = this.mCurTexCoordArray;
        FloatBuffer[] r3 = this.mOrigTexCoordArray;
        FloatBuffer r4 = r2.getTexCoordArray();
        r3[0] = r4;
        r7[0] = r4;
        this.mMainTextureCoord = r4;
        FloatBuffer[] r8 = this.mCurTexCoordArray;
        FloatBuffer[] r9 = this.mOrigTexCoordArray;
        r9[1] = r1;
        r8[1] = r1;
        this.mWaterMarkTextureCoord = r1;
        r9[2] = r1;
        r8[2] = r1;
        r9[3] = r1;
        r8[3] = r1;
        this.mSlaveTextureCoord = r1;
    }

    public FullFrameRect(Texture2dProgram r5, Drawable2d.Prefab r6, FloatBuffer r7, FloatBuffer r8) {
        float[] r0 = new float[16];
        this.IDENTITY_MATRIX = r0;
        FloatBuffer r1 = Drawable2d.FULL_RECTANGLE_TEX_BUF;
        this.DEFAULT_TEX_COORD_BUFFER = r1;
        this.mCurTexCoordArray = new FloatBuffer[4];
        this.mOrigTexCoordArray = new FloatBuffer[4];
        this.mFlipX = new boolean[]{false, false, false, false};
        this.mFlipY = new boolean[]{false, false, false, false};
        this.need2print = true;
        this.mProgram = r5;
        Matrix.setIdentityM(r0, 0);
        Drawable2d r2 = new Drawable2d(r6);
        this.mRectDrawable = r2;
        FloatBuffer[] r9 = this.mCurTexCoordArray;
        FloatBuffer[] r3 = this.mOrigTexCoordArray;
        FloatBuffer r4 = r2.getTexCoordArray();
        r3[0] = r4;
        r9[0] = r4;
        this.mMainTextureCoord = r4;
        FloatBuffer[] r10 = this.mCurTexCoordArray;
        FloatBuffer[] r11 = this.mOrigTexCoordArray;
        r11[1] = r7;
        r10[1] = r7;
        this.mWaterMarkTextureCoord = r7;
        r11[2] = r8;
        r10[2] = r8;
        r11[3] = r1;
        r10[3] = r1;
        this.mSlaveTextureCoord = r1;
    }

    private String convertFloatBuffer2String(FloatBuffer r4) {
        if (r4 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder("Buffer::");
        int r1 = 0;
    L7:
        if (r1 >= r4.capacity()) goto L9;
        r0.append(r4.get(r1));
        r0.append("  ");
        r1 = r1 + 1;
        goto L7
    L9:
        r4.rewind();
        return r0.toString();
    }

    public void adjustAllTexutre(float r6, float r7, float r8, float r9) {
        FloatBuffer[] r0 = this.mCurTexCoordArray;
        FloatBuffer[] r1 = this.mOrigTexCoordArray;
        int r2 = 0;
        FloatBuffer r3 = r1[0];
        r0[0] = r3;
        this.mMainTextureCoord = r3;
        r0[1] = r1[1];
        r0[2] = r1[2];
        r0[3] = r1[3];
    L3:
        FloatBuffer[] r4 = this.mCurTexCoordArray;
        if (r2 >= r4.length) goto L12;
        if (this.mFlipX[r2] == false) goto L9;
        r4[r2] = GlUtil.setFlipX(r4[r2]);
    L9:
        if (this.mFlipY[r2] == false) goto L11;
        FloatBuffer[] r5 = this.mCurTexCoordArray;
        r5[r2] = GlUtil.setFlipY(r5[r2]);
    L11:
        FloatBuffer[] r10 = this.mCurTexCoordArray;
        r10[r2] = GlUtil.adjustTexture(r10[r2], r6, r7, r8, r9);
        r2 = r2 + 1;
        goto L3
    }

    public void adjustTexture(float r6, float r7, float r8, float r9) {
        this.need2print = true;
        FloatBuffer[] r1 = this.mCurTexCoordArray;
        FloatBuffer[] r2 = this.mOrigTexCoordArray;
        r1[0] = r2[0];
        r1[1] = r2[1];
        r1[2] = r2[2];
        r1[3] = r2[3];
        int r0 = 0;
    L3:
        FloatBuffer[] r3 = this.mCurTexCoordArray;
        if (r0 >= r3.length) goto L12;
        if (this.mFlipX[r0] == false) goto L9;
        r3[r0] = GlUtil.setFlipX(r3[r0]);
    L9:
        if (this.mFlipY[r0] == false) goto L11;
        FloatBuffer[] r4 = this.mCurTexCoordArray;
        r4[r0] = GlUtil.setFlipY(r4[r0]);
    L11:
        r0 = r0 + 1;
        goto L3
    L12:
        FloatBuffer r10 = GlUtil.adjustTexture(r3[0], r6, r7, r8, r9);
        r3[0] = r10;
        this.mMainTextureCoord = r10;
    }

    public void adjustTextureArea(RectF r6, int r7, int r8, boolean r9) {
        this.need2print = true;
        FloatBuffer[] r1 = this.mCurTexCoordArray;
        FloatBuffer[] r2 = this.mOrigTexCoordArray;
        r1[0] = r2[0];
        r1[1] = r2[1];
        r1[2] = r2[2];
        r1[3] = r2[3];
        int r0 = 0;
    L3:
        FloatBuffer[] r3 = this.mCurTexCoordArray;
        if (r0 >= r3.length) goto L12;
        if (this.mFlipX[r0] == false) goto L9;
        r3[r0] = GlUtil.setFlipX(r3[r0]);
    L9:
        if (this.mFlipY[r0] == false) goto L11;
        FloatBuffer[] r4 = this.mCurTexCoordArray;
        r4[r0] = GlUtil.setFlipY(r4[r0]);
    L11:
        r0 = r0 + 1;
        goto L3
    L12:
        FloatBuffer r10 = GlUtil.adjustTextureArea(r6, r7, r8, r9);
        r3[0] = r10;
        this.mMainTextureCoord = r10;
    }

    public void adjustVertex(int r7, int r8, int r9, int r10, int r11) {
        Drawable2d r0 = this.mRectDrawable;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.clipVertex(r7, r8, r9, r10, r11);
    }

    public void changeDrawable2d(Drawable2d.Prefab r2) {
        this.mRectDrawable = new Drawable2d(r2);
    }

    public void changeProgram(Texture2dProgram r2) {
        this.mProgram.release();
        this.mProgram = r2;
    }

    public int createTextureObject() {
        return this.mProgram.createTextureObject();
    }

    public void drawFrame(int r29, FloatBuffer r30, FloatBuffer r31, float[] r32, int r33, int r34, int r35, float[] r36, FloatBuffer r37, FloatBuffer r38) {
        if (r35 < 0) goto L5;
        Texture2dProgram r3 = this.mProgram;
        float[] r4 = this.IDENTITY_MATRIX;
        int r7 = this.mRectDrawable.getVertexCount();
        int r8 = this.mRectDrawable.getCoordsPerVertex();
        int r9 = this.mRectDrawable.getVertexStride();
        int r13 = this.mRectDrawable.getTexCoordStride();
        FloatBuffer[] r5 = this.mCurTexCoordArray;
        r3.draw(r4, r30, 0, r7, r8, r9, r32, r31, r29, r13, r5[1], r33, r5[2], r34);
        this.mProgram.drawSlavePicture(r35, this.IDENTITY_MATRIX, r36, r32, this.mRectDrawable.getCoordsPerVertex(), this.mRectDrawable.getVertexStride(), this.mRectDrawable.getTexCoordStride(), 0, this.mRectDrawable.getVertexCount(), r37, r38);
        return;
    L5:
        Texture2dProgram r14 = this.mProgram;
        float[] r15 = this.IDENTITY_MATRIX;
        int r17 = this.mRectDrawable.getVertexCount();
        int r18 = this.mRectDrawable.getCoordsPerVertex();
        int r19 = this.mRectDrawable.getVertexStride();
        int r23 = this.mRectDrawable.getTexCoordStride();
        FloatBuffer[] r6 = this.mCurTexCoordArray;
        r14.draw(r15, r30, 0, r17, r18, r19, r32, r31, r29, r23, r6[1], r33, r6[2], r34);
    }

    public void drawFrame(int r29, FloatBuffer r30, FloatBuffer r31, float[] r32, int r33, int r34, int r35, float[] r36, FloatBuffer r37, FloatBuffer r38, boolean r39) {
        if (r35 < 0) goto L9;
        Texture2dProgram r3 = this.mProgram;
        float[] r4 = this.IDENTITY_MATRIX;
        int r7 = this.mRectDrawable.getVertexCount();
        int r8 = this.mRectDrawable.getCoordsPerVertex();
        int r9 = this.mRectDrawable.getVertexStride();
        int r13 = this.mRectDrawable.getTexCoordStride();
        if (r39 == false) goto L7;
        FloatBuffer r2 = this.mWaterMarkTextureCoord;
    L8:
        r3.draw(r4, r30, 0, r7, r8, r9, r32, r31, r29, r13, r2, r33, this.mCurTexCoordArray[2], r34);
        this.mProgram.drawSlavePicture(r35, this.IDENTITY_MATRIX, r36, r32, this.mRectDrawable.getCoordsPerVertex(), this.mRectDrawable.getVertexStride(), this.mRectDrawable.getTexCoordStride(), 0, this.mRectDrawable.getVertexCount(), r37, r38);
        return;
    L7:
        r2 = this.mCurTexCoordArray[1];
        goto L8
    L9:
        Texture2dProgram r14 = this.mProgram;
        float[] r15 = this.IDENTITY_MATRIX;
        int r17 = this.mRectDrawable.getVertexCount();
        int r18 = this.mRectDrawable.getCoordsPerVertex();
        int r19 = this.mRectDrawable.getVertexStride();
        int r23 = this.mRectDrawable.getTexCoordStride();
        if (r39 == false) goto L12;
        FloatBuffer r5 = this.mWaterMarkTextureCoord;
    L13:
        r14.draw(r15, r30, 0, r17, r18, r19, r32, r31, r29, r23, r5, r33, this.mCurTexCoordArray[2], r34);
        return;
    L12:
        r5 = this.mCurTexCoordArray[1];
        goto L13
    }

    public void drawFrame(int r14, float[] r15, int r16, int r17, int r18, float[] r19, FloatBuffer r20) {
        if (r18 < 0) goto L5;
        FloatBuffer r0 = GlUtil.setFlipY(this.mSlaveTextureCoord);
    L6:
        FloatBuffer r10 = r0;
        drawFrame(r14, this.mRectDrawable.getVertexArray(), this.mMainTextureCoord, r15, r16, r17, r18, r19, r20, r10, false);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public void drawFrame(int r14, float[] r15, int r16, int r17, int r18, float[] r19, FloatBuffer r20, FloatBuffer r21) {
        FloatBuffer r2 = this.mRectDrawable.getVertexArray();
        FloatBuffer r3 = this.mMainTextureCoord;
        if (r21 != null) goto L5;
        FloatBuffer r0 = GlUtil.setFlipY(this.mSlaveTextureCoord);
    L6:
        drawFrame(r14, r2, r3, r15, r16, r17, r18, r19, r20, r0, false);
        return;
    L5:
        r0 = GlUtil.setFlipY(r21);
        goto L6
    }

    public void drawFrame(int r14, float[] r15, int r16, int r17, int r18, float[] r19, FloatBuffer r20, boolean r21) {
        if (r18 < 0) goto L5;
        FloatBuffer r0 = GlUtil.setFlipY(this.mSlaveTextureCoord);
    L6:
        FloatBuffer r10 = r0;
        drawFrame(r14, this.mRectDrawable.getVertexArray(), this.mMainTextureCoord, r15, r16, r17, r18, r19, r20, r10, r21);
        return;
    L5:
        r0 = null;
        goto L6
    }

    public void flipSlaveScreenX() {
        this.mSlaveTextureCoord = GlUtil.setFlipX(this.mCurTexCoordArray[3]);
    }

    public void flipXMasterPicture() {
        this.mMainTextureCoord = GlUtil.setFlipX(this.mCurTexCoordArray[0]);
        this.mSlaveTextureCoord = this.mCurTexCoordArray[3];
    }

    public void flipXScreen() {
        this.mMainTextureCoord = GlUtil.setFlipX(this.mCurTexCoordArray[0]);
        this.mSlaveTextureCoord = GlUtil.setFlipX(this.mCurTexCoordArray[3]);
    }

    public void flipXSlavePicture() {
        FloatBuffer[] r0 = this.mCurTexCoordArray;
        this.mMainTextureCoord = r0[0];
        this.mSlaveTextureCoord = GlUtil.setFlipX(r0[3]);
    }

    public void flipXYScreen() {
        this.mMainTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[0]));
        this.mSlaveTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[3]));
    }

    public void flipXYScreen(boolean r3) {
        this.mMainTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[0]));
        this.mSlaveTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[3]));
        if (r3 == false) goto L6;
        this.mWaterMarkTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[1]);
        return;
    }

    public void flipYScreen() {
        this.mMainTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[0]);
        this.mSlaveTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[3]);
    }

    public void flipYScreen(boolean r3) {
        this.mMainTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[0]);
        this.mSlaveTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[3]);
        if (r3 == false) goto L6;
        this.mWaterMarkTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[1]);
        return;
    }

    public void flipYScreenXMaster() {
        this.mMainTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[0]));
        this.mSlaveTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[3]);
    }

    public void flipYScreenXSlave() {
        this.mMainTextureCoord = GlUtil.setFlipY(this.mCurTexCoordArray[0]);
        this.mSlaveTextureCoord = GlUtil.setFlipX(GlUtil.setFlipY(this.mCurTexCoordArray[3]));
    }

    public Texture2dProgram getProgram() {
        return this.mProgram;
    }

    public void release() {
        release(true);
    }

    public void release(boolean r2) {
        Texture2dProgram r0 = this.mProgram;
        if (r0 == null) goto L8;
        if (r2 == false) goto L6;
        r0.release();
    L6:
        this.mProgram = null;
        return;
    }

    public void resetFlip() {
        FloatBuffer[] r0 = this.mCurTexCoordArray;
        this.mMainTextureCoord = r0[0];
        this.mSlaveTextureCoord = r0[3];
    }

    public void scaleMVPMatrix(float r4, float r5) {
        Matrix.setIdentityM(this.IDENTITY_MATRIX, 0);
        Matrix.scaleM(this.IDENTITY_MATRIX, 0, r4, r5, 1.0f);
    }

    public void setTextureFlipX(int r4) {
        Log.e("FullFrameRect", "setTextureFlipX:" + r4);
        this.need2print = true;
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L10;
        if (r4 == 2) goto L10;
        if (r4 == 3) goto L10;
        YMFLog.info(this, "[Util    ]", "setTextureFlipX::no support type");
        return;
    L10:
        boolean[] r1 = this.mFlipX;
        r1[r4] = true ^ r1[r4];
        this.mCurTexCoordArray[r4] = GlUtil.setFlipX(this.mOrigTexCoordArray[r4]);
    }

    public void setTextureFlipY(int r4) {
        this.need2print = true;
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L10;
        if (r4 == 2) goto L10;
        if (r4 == 3) goto L10;
        YMFLog.info(this, "[Util    ]", "setTextureFlipY::no support type");
        return;
    L10:
        boolean[] r1 = this.mFlipY;
        r1[r4] = true ^ r1[r4];
        this.mCurTexCoordArray[r4] = GlUtil.setFlipY(this.mOrigTexCoordArray[r4]);
    }
}
