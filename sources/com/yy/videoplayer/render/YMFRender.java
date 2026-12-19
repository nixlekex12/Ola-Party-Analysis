package com.yy.videoplayer.render;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.yy.videoplayer.decoder.VideoConstant;
import com.yy.videoplayer.utils.n;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class YMFRender implements IRender {
    private YMFTexture mBackgroundTexture;
    private YMFFramebuffer mFrameBuffer;
    private YMFTexture mInput2dTexture;
    private YMFTexture[] mInputImageTextures;
    private IProgram mProgram;
    private YMFTexture mWaterMarkTexture;

    public YMFRender(int r1) {
        this.mProgram = YMFProgramFactory.createProgram(r1);
    }

    private void bindTexture() {
        YMFTexture r0 = this.mInput2dTexture;
        if (r0 == null) goto L5;
        r0.bind();
    L5:
        YMFTexture r1 = this.mBackgroundTexture;
        if (r1 == null) goto L9;
        r1.bindBackgroundTexture();
        return;
    }

    private void checkUpdateProgram(YMFImageBuffer r7) {
        IProgram r0 = this.mProgram;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        releaseProgram();
        boolean r2 = true;
        boolean r3 = true;
    L9:
        YMFTexture[] r4 = this.mInputImageTextures;
        if (r4 != null) goto L12;
    L17:
        releaseInYuvTextures();
    L18:
        if (r2 == false) goto L20;
        createProgram(r7);
    L20:
        if (r1 == false) goto L23;
        createInputTexture(r7);
        return;
    L23:
        return;
    L12:
        if (r4[0].getWidth() != r7.mWidth) goto L17;
        if (this.mInputImageTextures[0].getHeight() != r7.mHeight) goto L17;
        r1 = r3;
        goto L18
    L5:
        if (r0.programType() != imageFormatToProgramType(r7.mFormat)) goto L8;
        r2 = false;
        r3 = false;
        goto L9
    }

    private YMFTexture createBitmapTexture(Bitmap r10, int r11, int r12) {
        this.mInputImageTextures = new YMFTexture[]{new YMFTexture(r10, 3553, r11, r12, 6408, 33989)};
        return this.mInputImageTextures[0];
    }

    private void createInputTexture(YMFImageBuffer r3) {
        int r0 = r3.mFormat;
        if (r0 != 0) goto L5;
    L13:
        createYuv420spTexture(r3.mWidth, r3.mHeight);
        return;
    L5:
        if (r0 == 1) goto L13;
        if (r0 != 2) goto L9;
        createYuv420pTexture(r3.mWidth, r3.mHeight);
        return;
    L9:
        if (r0 != 36) goto L17;
        createRGBATexture(r3.mWidth, r3.mHeight);
        return;
    }

    private void createProgram(YMFImageBuffer r3) {
        int r4 = r3.mFormat;
        if (r4 != 0) goto L5;
        IProgram r5 = YMFProgramFactory.createProgram(1);
    L15:
        this.mProgram = r5;
        return;
    L5:
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L8;
        int r6 = 3;
    L12:
        r5 = YMFProgramFactory.createProgram(r6);
        goto L15
    L8:
        if (r4 == 36) goto L10;
        n.c(this, "[Render  ]", "createProgram unsupported image format. ");
        return;
    L10:
        r6 = 0;
        goto L12
    L13:
        r5 = YMFProgramFactory.createProgram(2);
        goto L15
    }

    private YMFTexture createRGBATexture(int r9, int r10) {
        this.mInputImageTextures = new YMFTexture[]{new YMFTexture(3553, r9, r10, 6408, 33984)};
        return this.mInputImageTextures[0];
    }

    private void createYuv420pTexture(int r10, int r11) {
        YMFTexture[] r0 = new YMFTexture[3];
        this.mInputImageTextures = r0;
        r0[0] = new YMFTexture(3553, r10, r11, 6409, 33984);
        int r12 = r10 / 2;
        int r13 = r11 / 2;
        this.mInputImageTextures[1] = new YMFTexture(3553, r12, r13, 6409, 33985);
        this.mInputImageTextures[2] = new YMFTexture(3553, r12, r13, 6409, 33986);
    }

    private void createYuv420spTexture(int r10, int r11) {
        YMFTexture[] r1 = new YMFTexture[2];
        this.mInputImageTextures = r1;
        r1[0] = new YMFTexture(3553, r10, r11, 6409, 33984);
        this.mInputImageTextures[1] = new YMFTexture(3553, r10 / 2, r11 / 2, 6410, 33985);
    }

    public static int imageFormatToProgramType(int r2) {
        if (r2 != 0) goto L5;
        return 1;
    L5:
        if (r2 == 1) goto L15;
        if (r2 != 2) goto L8;
        return 3;
    L8:
        if (r2 == 36) goto L11;
        return 4;
    L11:
        return 0;
    L15:
        return 2;
    }

    private void reStoreGlContext() {
        if (this.mProgram.programType() != 0) goto L8;
        YMFTexture r0 = this.mInput2dTexture;
        if (r0 == null) goto L8;
        r0.unBind();
    L8:
        int r1 = 0;
    L9:
        YMFTexture[] r2 = this.mInputImageTextures;
        if (r2 == null) goto L14;
        if (r1 >= r2.length) goto L14;
        r2[r1].unBind();
        r1 = r1 + 1;
    L14:
        YMFFramebuffer r3 = this.mFrameBuffer;
        if (r3 == null) goto L17;
        r3.unBind();
    L17:
        YMFTexture r4 = this.mWaterMarkTexture;
        if (r4 == null) goto L20;
        r4.unBind();
    L20:
        YMFTexture r5 = this.mBackgroundTexture;
        if (r5 == null) goto L23;
        r5.unBindBackgroundTexture();
    L23:
        GLES20.glUseProgram(0);
    }

    private void releaseInYuvTextures() {
        int r0 = 0;
    L3:
        YMFTexture[] r1 = this.mInputImageTextures;
        if (r1 == null) goto L8;
        if (r0 >= r1.length) goto L8;
        r1[r0].release();
        r0 = r0 + 1;
    L8:
        this.mInputImageTextures = null;
    }

    private void releaseProgram() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.release();
        this.mProgram = null;
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public boolean checkUpdateMirrorMode(boolean r2) {
        IProgram r0 = this.mProgram;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.checkUpdateMirrorMode(r2);
    }

    @Override // com.yy.videoplayer.render.IRender
    public void clip(int r9, int r10, int r11, int r12, int r13, int r14, boolean r15) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.clip(r9, r10, r11, r12, r13, r14, r15);
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void clip(int r7, int r8, int r9, int r10, VideoConstant.ScaleMode r11) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.clip(r7, r8, r9, r10, r11);
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void flipHorizontal() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipHorizontal();
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void flipVertical() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipVertical();
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public int prepareInputBackgroundTexture(Bitmap r1, int r2, int r3) {
        YMFTexture r4 = createBitmapTexture(r1, r2, r3);
        if (r4 != null) goto L5;
        return -1;
    L5:
        if (r4.validate() == false) goto L16;
        IProgram r5 = this.mProgram;
        if (r5 != null) goto L10;
    L11:
        releaseProgram();
        this.mProgram = YMFProgramFactory.createProgram(0);
    L12:
        this.mBackgroundTexture = r4;
        r4.bindBackgroundTexture();
        return 0;
    L10:
        if (r5.programType() == 0) goto L12;
    L16:
        return -1;
    }

    @Override // com.yy.videoplayer.render.IRender
    public boolean prepareInputImageData(YMFImageBuffer r11) {
        if (r11 != null) goto L5;
    L28:
        n.c(this, "[Render  ]", "invalid input YMFImageBuffer.");
        return false;
    L5:
        if (r11.mData == null) goto L28;
        r11.tryLockData();     // Catch: Throwable -> L20 Exception -> L22
        int r2 = r11.mWidth;     // Catch: Throwable -> L20 Exception -> L22
        int r3 = r11.mHeight;     // Catch: Throwable -> L20 Exception -> L22
        int r4 = r11.getYoffset();     // Catch: Throwable -> L20 Exception -> L22
        int r5 = r11.getUoffset();     // Catch: Throwable -> L20 Exception -> L22
        int r6 = r11.getVoffset();     // Catch: Throwable -> L20 Exception -> L22
        ByteBuffer r7 = r11.mData;     // Catch: Throwable -> L20 Exception -> L22
        checkUpdateProgram(r11);     // Catch: Throwable -> L20 Exception -> L22
        r7.rewind();     // Catch: Throwable -> L20 Exception -> L22
        int r8 = r11.mFormat;     // Catch: Throwable -> L20 Exception -> L22
        if (r8 == 0) goto L18;
        if (r8 == 1) goto L18;
        if (r8 != 2) goto L13;
        this.mInputImageTextures[0].updateTextureData(r7.position(r4), r2, r3);     // Catch: Throwable -> L20 Exception -> L22
        this.mInputImageTextures[1].updateTextureData(r7.position(r5), r2 / 2, r3 / 2);     // Catch: Throwable -> L20 Exception -> L22
        YMFTexture r0 = this.mInputImageTextures[2];     // Catch: Throwable -> L20 Exception -> L22
        Buffer r9 = r7.position(r6);     // Catch: Throwable -> L20 Exception -> L22
        int r10 = r2 / 2;     // Catch: Throwable -> L20 Exception -> L22
        int r12 = r3 / 2;     // Catch: Throwable -> L20 Exception -> L22
    L17:
        r0.updateTextureData(r9, r10, r12);     // Catch: Throwable -> L20 Exception -> L22
    L24:
        r11.tryUnlockData();
        return true;
    L13:
        if (r8 != 36) goto L24;
        this.mInputImageTextures[0].updateTextureData(r7.position(0), r2, r3);     // Catch: Throwable -> L20 Exception -> L22
    L18:
        this.mInputImageTextures[0].updateTextureData(r7.position(r4), r2, r3);     // Catch: Throwable -> L20 Exception -> L22
        r0 = this.mInputImageTextures[1];     // Catch: Throwable -> L20 Exception -> L22
        r9 = r7.position(r5);     // Catch: Throwable -> L20 Exception -> L22
        r10 = r2 / 2;     // Catch: Throwable -> L20 Exception -> L22
        r12 = r3 / 2;     // Catch: Throwable -> L20 Exception -> L22
    L22:
        e = move-exception;
        n.c(this, "YMFRender", " data error:" + e.toString());     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r11.tryUnlockData();
        throw th;
    }

    @Override // com.yy.videoplayer.render.IRender
    public boolean prepareInputTexture(YMFTexture r3) {
        if (r3 != null) goto L5;
    L14:
        return false;
    L5:
        if (r3.validate() == false) goto L14;
        IProgram r1 = this.mProgram;
        if (r1 != null) goto L10;
    L11:
        releaseProgram();
        this.mProgram = YMFProgramFactory.createProgram(0);
    L12:
        this.mInput2dTexture = r3;
        r3.bind();
        return true;
    L10:
        if (r1.programType() == 0) goto L12;
        goto L11
    }

    @Override // com.yy.videoplayer.render.IRender
    public boolean prepareOutputTexture(YMFTexture r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if (r2.validate() == true) goto L7;
        return false;
    L7:
        if (this.mFrameBuffer != null) goto L9;
        this.mFrameBuffer = new YMFFramebuffer();
    L9:
        this.mFrameBuffer.attachTexture(r2.getTextureId());
        return true;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void prepareWaterTexture(YMFTexture r3) {
        if (r3 != null) goto L4;
    L6:
        this.mProgram.enableWaterMarker(false);
        return;
    L4:
        if (r3.validate() == false) goto L6;
        this.mProgram.enableWaterMarker(true);
        r3.bind();
        this.mWaterMarkTexture = r3;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void release() {
        releaseInYuvTextures();
        releaseProgram();
        YMFFramebuffer r0 = this.mFrameBuffer;
        if (r0 == null) goto L6;
        r0.release();
        this.mFrameBuffer = null;
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void render() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.useProgram();
        bindTexture();
        this.mProgram.drawFrame();
        reStoreGlContext();
        return;
    }

    @Override // com.yy.videoplayer.render.IRender
    public void rotate(int r2) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.rotation(r2);
        return;
    }
}
