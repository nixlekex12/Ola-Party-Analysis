package com.yy.videoplayer.decoder.gles_decoder;

import com.yy.videoplayer.decoder.VideoConstant;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class FullFrameRect {
    private static final float[] FULL_RECTANGLE_COORDS = null;
    private Texture2dProgram mProgram;
    private final Drawable2d mRectDrawable;
    private boolean mUseMultiVideoView;
    private float[] vertices;

    static {
        FULL_RECTANGLE_COORDS = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    }

    public FullFrameRect(Texture2dProgram r3) {
        this.mRectDrawable = new Drawable2d(Drawable2d.Prefab.FULL_RECTANGLE);
        this.vertices = new float[8];
        this.mUseMultiVideoView = false;
        this.mProgram = r3;
    }

    public void changeProgram(Texture2dProgram r2) {
        this.mProgram.release();
        this.mProgram = r2;
    }

    public int createTextureObject() {
        return this.mProgram.createTextureObject();
    }

    public void drawFrame(int r8, int r9, int r10, float[] r11) {
        drawFrame(-1, r11, -1, r8, r9, r10);
    }

    public void drawFrame(int r8, float[] r9, int r10) {
        drawFrame(r8, r9, r10, -1, -1, -1);
    }

    public void drawFrame(int r18, float[] r19, int r20, int r21, int r22, int r23) {
        if (this.mUseMultiVideoView == true) goto L5;
        this.mProgram.draw(GlUtil.IDENTITY_MATRIX, this.mRectDrawable.getVertexArray(), 0, this.mRectDrawable.getVertexCount(), this.mRectDrawable.getCoordsPerVertex(), this.mRectDrawable.getVertexStride(), r19, this.mRectDrawable.getTexCoordArray(), r18, this.mRectDrawable.getTexCoordStride(), r20, r21, r22, r23);
        return;
    L5:
        FloatBuffer r1 = GlUtil.createFloatBuffer(this.vertices);
        this.mProgram.draw(GlUtil.IDENTITY_MATRIX, r1, 0, this.mRectDrawable.getVertexCount(), this.mRectDrawable.getCoordsPerVertex(), this.mRectDrawable.getVertexStride(), r19, this.mRectDrawable.getTexCoordArray(), r18, this.mRectDrawable.getTexCoordStride(), r20, r21, r22, r23);
        r1.clear();
    }

    public Texture2dProgram getProgram() {
        return this.mProgram;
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

    public void setUseMultiVideoview(boolean r1) {
        this.mUseMultiVideoView = r1;
    }

    public void upDateVertexCoord(int r8, int r9, int r10, int r11, VideoConstant.ScaleMode r12) {
        float r13 = r8 / r9;
        float r14 = r10 / r11;
        float[] r15 = FULL_RECTANGLE_COORDS;
        System.arraycopy(r15, 0, this.vertices, 0, r15.length);
        if (r12 != VideoConstant.ScaleMode.ClipToBounds) goto L9;
        if (r13 >= r14) goto L7;
        float r16 = r14 / r13;
        float[] r17 = this.vertices;
        r17[1] = r17[1] * r16;
        r17[3] = r17[3] * r16;
        r17[5] = r17[5] * r16;
        r17[7] = r17[7] * r16;
        return;
    L7:
        float r18 = r13 / r14;
        float[] r19 = this.vertices;
        r19[0] = r19[0] * r18;
        r19[2] = r19[2] * r18;
        r19[4] = r19[4] * r18;
        r19[6] = r19[6] * r18;
        return;
    L9:
        if (r12 == VideoConstant.ScaleMode.AspectFit) goto L11;
        return;
    L11:
        if (r13 >= r14) goto L13;
        float r20 = r13 / r14;
        float[] r21 = this.vertices;
        r21[0] = r21[0] * r20;
        r21[2] = r21[2] * r20;
        r21[4] = r21[4] * r20;
        r21[6] = r21[6] * r20;
        return;
    L13:
        float r22 = r14 / r13;
        float[] r23 = this.vertices;
        r23[1] = r23[1] * r22;
        r23[3] = r23[3] * r22;
        r23[5] = r23[5] * r22;
        r23[7] = r23[7] * r22;
    }
}
