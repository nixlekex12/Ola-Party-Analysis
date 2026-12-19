package com.yy.mediaframework.opengles;

import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class YMFRender implements IRender {
    private YMFFramebuffer mFrameBuffer;
    private YMFTexture mInput2dTexture;
    private YMFTexture[] mInputImageTextures;
    private IProgram mProgram;
    private YMFTexture mWaterMarkTexture;

    public YMFRender(int r1) {
        this.mProgram = YMFProgramFactory.craeteProgram(r1);
    }

    private void checkUpdateProgram(YMFImageBuffer r6) {
        IProgram r0 = this.mProgram;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        releaseProgram();
        boolean r2 = true;
    L9:
        YMFTexture[] r3 = this.mInputImageTextures;
        if (r3 != null) goto L12;
    L17:
        releaseInYuvTextures();
    L18:
        if (r2 == false) goto L20;
        createProgram(r6);
    L20:
        if (r1 == false) goto L23;
        createInputTexture(r6);
        return;
    L23:
        return;
    L12:
        if (r3[0].getWidth() != r6.mWidth) goto L17;
        if (this.mInputImageTextures[0].getHeight() != r6.mHeight) goto L17;
        r1 = false;
        goto L18
    L5:
        if (r0.programType() != imageFormatToProgramType(r6.mFormat)) goto L8;
        r2 = false;
        goto L9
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
        IProgram r5 = YMFProgramFactory.craeteProgram(1);
    L15:
        this.mProgram = r5;
        return;
    L5:
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L8;
        int r6 = 3;
    L12:
        r5 = YMFProgramFactory.craeteProgram(r6);
        goto L15
    L8:
        if (r4 == 36) goto L10;
        YMFLog.error(this, "[Util    ]", "createProgram unsupported image format. ");
        return;
    L10:
        r6 = 0;
        goto L12
    L13:
        r5 = YMFProgramFactory.craeteProgram(2);
        goto L15
    }

    private void createRGBATexture(int r9, int r10) {
        this.mInputImageTextures = new YMFTexture[]{new YMFTexture(3553, r9, r10, 6408, 33984)};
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
        int r0 = this.mProgram.programType();
        if (r0 != 0) goto L5;
    L7:
        YMFTexture r1 = this.mInput2dTexture;
        if (r1 == null) goto L10;
        r1.unBind();
    L10:
        int r2 = 0;
    L11:
        YMFTexture[] r3 = this.mInputImageTextures;
        if (r3 == null) goto L16;
        if (r2 >= r3.length) goto L16;
        r3[r2].unBind();
        r2 = r2 + 1;
    L16:
        YMFFramebuffer r4 = this.mFrameBuffer;
        if (r4 == null) goto L19;
        r4.unBind();
    L19:
        YMFTexture r5 = this.mWaterMarkTexture;
        if (r5 == null) goto L25;
        r5.unBind();
        return;
    L25:
        return;
    L5:
        if (r0 == 4) goto L7;
        goto L7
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

    @Override // com.yy.mediaframework.opengles.IRender
    public void clip(int r2, int r3, int r4, int r5) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.clip(r2, r3, r4, r5);
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipHorizontal() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipHorizontal();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipHorizontalWater() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipHorizontalWater();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipReset() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipReset();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipResetWater() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipResetWater();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipVertical() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipVertical();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void flipVerticalWater() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.flipVerticalWater();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public boolean prepareInputImageData(YMFImageBuffer r10) {
        if (r10 != null) goto L5;
    L19:
        YMFLog.error(this, "[Util    ]", "invalid input YMFImageBuffer.");
        return false;
    L5:
        if (r10.mData == null) goto L19;
        int r1 = r10.mWidth;
        int r2 = r10.mHeight;
        int r3 = r10.getYoffset();
        int r4 = r10.getUoffset();
        int r5 = r10.getVoffset();
        ByteBuffer r6 = r10.mData;
        checkUpdateProgram(r10);
        r6.rewind();
        int r11 = r10.mFormat;
        if (r11 == 0) goto L16;
        if (r11 == 1) goto L16;
        if (r11 != 2) goto L12;
        this.mInputImageTextures[0].updateTextureData(r6.position(r3), r1, r2);
        r1 = r1 / 2;
        r2 = r2 / 2;
        this.mInputImageTextures[1].updateTextureData(r6.position(r4), r1, r2);
        YMFTexture r12 = this.mInputImageTextures[2];
        Buffer r0 = r6.position(r5);
    L17:
        r12.updateTextureData(r0, r1, r2);
    L18:
        return true;
    L12:
        if (r11 != 36) goto L18;
        r12 = this.mInputImageTextures[0];
        r0 = r6.position(0);
    L16:
        this.mInputImageTextures[0].updateTextureData(r6.position(r3), r1, r2);
        r12 = this.mInputImageTextures[1];
        r0 = r6.position(r4);
        r1 = r1 / 2;
        r2 = r2 / 2;
        goto L17
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public boolean prepareInputTexture(YMFTexture r6) {
        if (r6 != null) goto L5;
    L28:
        return false;
    L5:
        if (r6.validate() == false) goto L28;
        IProgram r1 = this.mProgram;
        if (r1 != null) goto L10;
        boolean r3 = true;
    L12:
        if (r1 != null) goto L14;
    L18:
        if (r3 == false) goto L26;
        releaseProgram();
        if (r6.getFormat() != 69) goto L24;
        IProgram r0 = YMFProgramFactory.craeteProgram(0);
    L22:
        this.mProgram = r0;
        goto L26
    L24:
        if (r6.getFormat() != 70) goto L26;
        r0 = YMFProgramFactory.craeteProgram(4);
    L26:
        this.mInput2dTexture = r6;
        r6.bind();
        return true;
    L14:
        if (r1.programType() == 0) goto L18;
        if (this.mProgram.programType() == 4) goto L18;
        r3 = true;
        goto L18
    L10:
        r3 = false;
        goto L12
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public boolean prepareInputTextureTransformMatrix(float[] r2) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L7;
        r0.prepareInputTextureTransformMatrix(r2);
        return true;
    L7:
        return true;
    }

    @Override // com.yy.mediaframework.opengles.IRender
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

    @Override // com.yy.mediaframework.opengles.IRender
    public void prepareWaterTexture(YMFTexture r3) {
        if (r3 != null) goto L4;
    L11:
        this.mProgram.enableWaterMarker(false);
        return;
    L4:
        if (r3.validate() == false) goto L11;
        this.mProgram.enableWaterMarker(true);
        if (this.mProgram.programType() != 0) goto L8;
    L10:
        r3.bind();
        this.mWaterMarkTexture = r3;
        return;
    L8:
        if (this.mProgram.programType() == 4) goto L10;
        r3.setTextureUnit(33987);
        goto L10
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void release() {
        releaseInYuvTextures();
        releaseProgram();
        YMFFramebuffer r0 = this.mFrameBuffer;
        if (r0 == null) goto L6;
        r0.release();
        this.mFrameBuffer = null;
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void render() {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.useProgram();
        this.mProgram.drawFrame();
        reStoreGlContext();
        return;
    }

    @Override // com.yy.mediaframework.opengles.IRender
    public void rotate(int r2) {
        IProgram r0 = this.mProgram;
        if (r0 == null) goto L6;
        r0.rotation(r2);
        return;
    }
}
