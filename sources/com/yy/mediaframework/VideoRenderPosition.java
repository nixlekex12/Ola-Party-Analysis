package com.yy.mediaframework;

import com.yy.mediaframework.gpuimage.util.TextureRotationUtil;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class VideoRenderPosition {
    static final float[] VERTEX_COOR = null;
    public int channalId;
    public int dstHeight;
    public int dstWidth;
    public int fillMode;
    private FloatBuffer mGLTextureBuffer;
    FloatBuffer mTargetVertexBuffer;
    public Rect position;
    public int srcHeight;
    public int srcWidth;

    static {
        VERTEX_COOR = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    }

    public VideoRenderPosition(int r2, Rect r3, int r4) {
        this.srcWidth = -1;
        this.srcHeight = -1;
        this.dstWidth = -1;
        this.dstHeight = -1;
        this.channalId = r2;
        this.position = r3;
        this.fillMode = r4;
        float[] r5 = VERTEX_COOR;
        FloatBuffer r6 = ByteBuffer.allocateDirect(r5.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTargetVertexBuffer = r6;
        r6.put(r5).position(0);
        FloatBuffer r7 = ByteBuffer.allocateDirect(TextureRotationUtil.FULL_RECTANGLE_TEX_COORDS.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLTextureBuffer = r7;
        r7.put(TextureRotationUtil.TEXTURE_NO_ROTATION).position(0);
    }

    public FloatBuffer convertPositionBuffer(int r3, int r4, int r5, int r6) {
        float r0 = 1.0f;
        float r7 = (r5 * 1.0f) / r6;
        float r8 = (r3 * 1.0f) / r4;
        float r9 = -1.0f;
        if (r7 > r8) goto L5;
        float r10 = r7 / r8;
        r9 = -r10;
        r0 = r10;
        float r11 = 1.0f;
        float r12 = -1.0f;
    L6:
        this.mTargetVertexBuffer.put(0, r9);
        this.mTargetVertexBuffer.put(1, r12);
        this.mTargetVertexBuffer.put(2, r0);
        this.mTargetVertexBuffer.put(3, r12);
        this.mTargetVertexBuffer.put(4, r9);
        this.mTargetVertexBuffer.put(5, r11);
        this.mTargetVertexBuffer.put(6, r0);
        this.mTargetVertexBuffer.put(7, r11);
        return this.mTargetVertexBuffer;
    L5:
        r11 = r8 / r7;
        r12 = -r11;
        goto L6
    }

    public FloatBuffer convertTextureBuffer(int r6, int r7, int r8, int r9) {
        int r10 = this.srcWidth;
        if (r10 == 0) goto L41;
        int r11 = this.srcHeight;
        if (r11 == 0) goto L41;
        int r12 = this.dstWidth;
        if (r12 == 0) goto L41;
        int r13 = this.dstHeight;
        if (r13 == 0) goto L41;
        float r0 = (r10 * 1.0f) / r11;
        float r2 = (r12 * 1.0f) / r13;
        float r3 = 0.0f;
        if ((r13 * r10) != (r12 * r11)) goto L14;
    L37:
        float r14 = 0.0f;
    L38:
        float r15 = 1.0f - r3;
        float r1 = 1.0f - r14;
        this.mGLTextureBuffer.put(0, r3);
        this.mGLTextureBuffer.put(1, r14);
        this.mGLTextureBuffer.put(2, r15);
        this.mGLTextureBuffer.put(3, r14);
        this.mGLTextureBuffer.put(4, r3);
        this.mGLTextureBuffer.put(5, r1);
        this.mGLTextureBuffer.put(6, r15);
        this.mGLTextureBuffer.put(7, r1);
    L40:
        return this.mGLTextureBuffer;
    L14:
        if (r10 != 720) goto L19;
        if (r11 != 1280) goto L19;
        if (r0 >= r2) goto L37;
        r14 = (1.0f - (r0 / r2)) * 0.5f;
    L19:
        if (r10 != 1280) goto L26;
        if (r11 != 720) goto L26;
        if (r0 <= r2) goto L37;
        r2 = r2 / r0;
    L24:
        r3 = (1.0f - r2) * 0.5f;
    L26:
        if (r10 != 480) goto L31;
        if (r11 != 640) goto L31;
        if (r0 <= r2) goto L37;
    L31:
        if (r10 != 640) goto L37;
        if (r11 != 480) goto L37;
        if (r0 < r2) goto L37;
        r14 = 0.0f;
        r3 = 0.21875f;
    L41:
        YMFLog.warn(this, "[Util    ]", "invalid size, return default texture coordinations");
        goto L40
    }

    public FloatBuffer getDefaultTextureBuffer() {
        this.mGLTextureBuffer.rewind();
        this.mGLTextureBuffer.put(TextureRotationUtil.TEXTURE_NO_ROTATION).position(0);
        return this.mGLTextureBuffer;
    }

    public FloatBuffer getDefaultVertexBuffer() {
        this.mTargetVertexBuffer.rewind();
        this.mTargetVertexBuffer.put(VERTEX_COOR).position(0);
        return this.mTargetVertexBuffer;
    }

    public FloatBuffer getPositionBuffer(boolean r7) {
        Rect r0 = this.position;
        if (r0 != null) goto L7;
        YMFLog.info(this, "[Util    ]", "getPositionBuffer:: position is null.");
    L6:
        return this.mTargetVertexBuffer;
    L7:
        float r1 = (r0.left * 2.0f) - 1.0f;
        float r4 = (r0.right * 2.0f) - 1.0f;
        float r5 = (r0.top * 2.0f) - 1.0f;
        float r2 = (r0.bottom * 2.0f) - 1.0f;
        if (r7 == false) goto L10;
        r5 = 0.0f - r5;
        r2 = 0.0f - r2;
    L10:
        this.mTargetVertexBuffer.put(0, r1);
        this.mTargetVertexBuffer.put(1, r2);
        this.mTargetVertexBuffer.put(2, r4);
        this.mTargetVertexBuffer.put(3, r2);
        this.mTargetVertexBuffer.put(4, r1);
        this.mTargetVertexBuffer.put(5, r5);
        this.mTargetVertexBuffer.put(6, r4);
        this.mTargetVertexBuffer.put(7, r5);
        goto L6
    }
}
