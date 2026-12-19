package org.twebrtc;

import android.graphics.Matrix;
import android.graphics.Point;
import android.opengl.GLES20;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class VideoFrameDrawer {
    public static final float[] srcPoints = null;
    public final float[] dstPoints;

    @Nullable
    public VideoFrame lastI420Frame;
    public int renderHeight;
    public final Matrix renderMatrix;
    public final Point renderSize;
    public int renderWidth;
    public final YuvUploader yuvUploader;

    /* JADX INFO: renamed from: org.twebrtc.VideoFrameDrawer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$org$twebrtc$VideoFrame$TextureBuffer$Type = null;

        static {
            int[] r0 = new int[VideoFrame.TextureBuffer.Type.values().length];
            $SwitchMap$org$twebrtc$VideoFrame$TextureBuffer$Type = r0;
            r0[VideoFrame.TextureBuffer.Type.OES.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$org$twebrtc$VideoFrame$TextureBuffer$Type[VideoFrame.TextureBuffer.Type.RGB.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static class YuvUploader {

        @Nullable
        public ByteBuffer copyBuffer;

        @Nullable
        public int[] yuvTextures;

        public YuvUploader() {
        }

        public /* synthetic */ YuvUploader(AnonymousClass1 r1) {
            this();
        }

        @Nullable
        public int[] getYuvTextures() {
            return this.yuvTextures;
        }

        public void release() {
            this.copyBuffer = null;
            int[] r1 = this.yuvTextures;
            if (r1 == null) goto L6;
            GLES20.glDeleteTextures(3, r1, 0);
            this.yuvTextures = null;
            return;
        }

        @Nullable
        public int[] uploadFromBuffer(VideoFrame.I420Buffer r7) {
            return uploadYuvData(r7.getWidth(), r7.getHeight(), new int[]{r7.getStrideY(), r7.getStrideU(), r7.getStrideV()}, new ByteBuffer[]{r7.getDataY(), r7.getDataU(), r7.getDataV()});
        }

        @Nullable
        public int[] uploadYuvData(int r17, int r18, int[] r19, ByteBuffer[] r20) {
            int r3 = 0;
            int r5 = r17 / 2;
            int[] r2 = {r17, r5, r5};
            int r7 = r18 / 2;
            int[] r6 = {r18, r7, r7};
            int r4 = 0;
            int r8 = 0;
        L3:
            if (r4 >= 3) goto L8;
            int r9 = r19[r4];
            int r10 = r2[r4];
            if (r9 <= r10) goto L7;
            r8 = Math.max(r8, r10 * r6[r4]);
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            if (r8 <= 0) goto L15;
            ByteBuffer r11 = this.copyBuffer;
            if (r11 != null) goto L12;
        L13:
            this.copyBuffer = ByteBuffer.allocateDirect(r8);
            goto L15
        L12:
            if (r11.capacity() < r8) goto L13;
        L15:
            if (this.yuvTextures != null) goto L19;
            this.yuvTextures = new int[3];
            int r12 = 0;
        L17:
            if (r12 >= 3) goto L19;
            this.yuvTextures[r12] = GlUtil.generateTexture(3553);
            r12 = r12 + 1;
        L19:
            if (r3 >= 3) goto L26;
            GLES20.glActiveTexture(33984 + r3);
            GLES20.glBindTexture(3553, this.yuvTextures[r3]);
            int r13 = r19[r3];
            int r14 = r2[r3];
            if (r13 != r14) goto L23;
            ByteBuffer r15 = r20[r3];
        L24:
            GLES20.glTexImage2D(3553, 0, 6409, r2[r3], r6[r3], 0, 6409, 5121, r15);
            r3 = r3 + 1;
            goto L19
        L23:
            YuvHelper.copyPlane(r20[r3], r13, this.copyBuffer, r14, r14, r6[r3]);
            r15 = this.copyBuffer;
            goto L24
        L26:
            return this.yuvTextures;
        }
    }

    static {
        srcPoints = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    }

    public VideoFrameDrawer() {
        this.dstPoints = new float[6];
        this.renderSize = new Point();
        this.yuvUploader = new YuvUploader(null);
        this.renderMatrix = new Matrix();
    }

    private void calculateTransformedRenderSize(int r8, int r9, @Nullable Matrix r10) {
        if (r10 != null) goto L5;
        this.renderWidth = r8;
        this.renderHeight = r9;
        return;
    L5:
        r10.mapPoints(this.dstPoints, srcPoints);
        int r0 = 0;
    L7:
        if (r0 >= 3) goto L9;
        float[] r1 = this.dstPoints;
        int r3 = r0 * 2;
        int r4 = r3 + 0;
        r1[r4] = r1[r4] * r8;
        int r5 = r3 + 1;
        r1[r5] = r1[r5] * r9;
        r0 = r0 + 1;
        goto L7
    L9:
        float[] r11 = this.dstPoints;
        this.renderWidth = distance(r11[0], r11[1], r11[2], r11[3]);
        float[] r12 = this.dstPoints;
        this.renderHeight = distance(r12[0], r12[1], r12[4], r12[5]);
    }

    public static int distance(float r2, float r3, float r4, float r5) {
        return (int) Math.round(Math.hypot(r4 - r2, r5 - r3));
    }

    public static void drawTexture(RendererCommon.GlDrawer r10, VideoFrame.TextureBuffer r11, Matrix r12, int r13, int r14, int r15, int r16, int r17, int r18) {
        Matrix r0 = new Matrix(r11.getTransformMatrix());
        r0.preConcat(r12);
        float[] r3 = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(r0);
        int r1 = r11.getType().ordinal();
        if (r1 != 0) goto L5;
        r10.drawOes(r11.getTextureId(), r3, r13, r14, r15, r16, r17, r18);
        return;
    L5:
        if (r1 != 1) goto L8;
        r10.drawRgb(r11.getTextureId(), r3, r13, r14, r15, r16, r17, r18);
        return;
    L8:
        throw new RuntimeException("Unknown texture type.");
    }

    public void drawFrame(VideoFrame r2, RendererCommon.GlDrawer r3) {
        drawFrame(r2, r3, null);
    }

    public void drawFrame(VideoFrame r9, RendererCommon.GlDrawer r10, Matrix r11) {
        drawFrame(r9, r10, r11, 0, 0, r9.getRotatedWidth(), r9.getRotatedHeight());
    }

    public void drawFrame(VideoFrame r12, RendererCommon.GlDrawer r13, @Nullable Matrix r14, int r15, int r16, int r17, int r18) {
        calculateTransformedRenderSize(r12.getRotatedWidth(), r12.getRotatedHeight(), r14);
        if (this.renderWidth > 0) goto L5;
    L20:
        StringBuilder r1 = com.android.tools.r8.a.a("Illegal frame size: ");
        r1.append(this.renderWidth);
        r1.append("x");
        r1.append(this.renderHeight);
        Logging.w("VideoFrameDrawer", r1.toString());
        return;
    L5:
        if (this.renderHeight <= 0) goto L20;
        boolean r3 = r12.getBuffer() instanceof VideoFrame.TextureBuffer;
        this.renderMatrix.reset();
        this.renderMatrix.preTranslate(0.5f, 0.5f);
        if (r3 == true) goto L10;
        this.renderMatrix.preScale(1.0f, -1.0f);
    L10:
        this.renderMatrix.preRotate(r12.getRotation());
        this.renderMatrix.preTranslate(-0.5f, -0.5f);
        if (r14 == null) goto L13;
        this.renderMatrix.preConcat(r14);
    L13:
        if (r3 == false) goto L16;
        this.lastI420Frame = null;
        drawTexture(r13, (VideoFrame.TextureBuffer) r12.getBuffer(), this.renderMatrix, this.renderWidth, this.renderHeight, r15, r16, r17, r18);
        return;
    L16:
        if (r12 == this.lastI420Frame) goto L18;
        this.lastI420Frame = r12;
        VideoFrame.I420Buffer r2 = r12.getBuffer().toI420();
        this.yuvUploader.uploadFromBuffer(r2);
        r2.release();
    L18:
        r13.drawYuv(this.yuvUploader.getYuvTextures(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(this.renderMatrix), this.renderWidth, this.renderHeight, r15, r16, r17, r18);
    }

    public VideoFrame.Buffer prepareBufferForViewportSize(VideoFrame.Buffer r1, int r2, int r3) {
        r1.retain();
        return r1;
    }

    public void release() {
        this.yuvUploader.release();
        this.lastI420Frame = null;
    }
}
