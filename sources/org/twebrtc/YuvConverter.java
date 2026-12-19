package org.twebrtc;

import android.graphics.Matrix;
import android.opengl.GLES20;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public final class YuvConverter {
    public final GlGenericDrawer drawer;
    public final GlTextureFrameBuffer i420TextureFrameBuffer;
    public final ShaderCallbacks shaderCallbacks;
    public final ThreadUtils.ThreadChecker threadChecker;
    public final VideoFrameDrawer videoFrameDrawer;

    /* JADX INFO: renamed from: org.twebrtc.YuvConverter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class ShaderCallbacks implements GlGenericDrawer.ShaderCallbacks {
        public static final float[] uCoeffs = null;
        public static final float[] vCoeffs = null;
        public static final float[] yCoeffs = null;
        public float[] coeffs;
        public int coeffsLoc;
        public float stepSize;
        public int xUnitLoc;

        static {
            yCoeffs = new float[]{0.256788f, 0.504129f, 0.0979059f, 0.0627451f};
            uCoeffs = new float[]{-0.148223f, -0.290993f, 0.439216f, 0.501961f};
            vCoeffs = new float[]{0.439216f, -0.367788f, -0.0714274f, 0.501961f};
        }

        public ShaderCallbacks() {
        }

        public /* synthetic */ ShaderCallbacks(AnonymousClass1 r1) {
            this();
        }

        @Override // org.twebrtc.GlGenericDrawer.ShaderCallbacks
        public void onNewShader(GlShader r2) {
            this.xUnitLoc = r2.getUniformLocation("xUnit");
            this.coeffsLoc = r2.getUniformLocation("coeffs");
        }

        @Override // org.twebrtc.GlGenericDrawer.ShaderCallbacks
        public void onPrepareShader(GlShader r1, float[] r2, int r3, int r4, int r5, int r6) {
            GLES20.glUniform4fv(this.coeffsLoc, 1, this.coeffs, 0);
            int r7 = this.xUnitLoc;
            float r8 = this.stepSize;
            float r9 = r3;
            GLES20.glUniform2f(r7, (r2[0] * r8) / r9, (r8 * r2[1]) / r9);
        }

        public void setPlaneU() {
            this.coeffs = uCoeffs;
            this.stepSize = 2.0f;
        }

        public void setPlaneV() {
            this.coeffs = vCoeffs;
            this.stepSize = 2.0f;
        }

        public void setPlaneY() {
            this.coeffs = yCoeffs;
            this.stepSize = 1.0f;
        }
    }

    public YuvConverter() {
        this(new VideoFrameDrawer());
    }

    public YuvConverter(VideoFrameDrawer r5) {
        ThreadUtils.ThreadChecker r0 = new ThreadUtils.ThreadChecker();
        this.threadChecker = r0;
        this.i420TextureFrameBuffer = new GlTextureFrameBuffer(6408);
        ShaderCallbacks r1 = new ShaderCallbacks(null);
        this.shaderCallbacks = r1;
        this.drawer = new GlGenericDrawer("uniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 1.5 * xUnit).rgb);\n}\n", r1);
        this.videoFrameDrawer = r5;
        r0.detachThread();
    }

    public static /* synthetic */ void a(ByteBuffer r0) {
        JniCommon.nativeFreeByteBuffer(r0);
    }

    private VideoFrame.I420Buffer convertInternal(VideoFrame.TextureBuffer r19) {
        VideoFrame.TextureBuffer r1 = (VideoFrame.TextureBuffer) this.videoFrameDrawer.prepareBufferForViewportSize(r19, r19.getWidth(), r19.getHeight());
        int r11 = r1.getWidth();
        int r12 = r1.getHeight();
        int r13 = ((r11 + 7) / 8) * 8;
        int r14 = (r12 + 1) / 2;
        int r2 = r12 + r14;
        final ByteBuffer r15 = JniCommon.nativeAllocateByteBuffer(r13 * r2);
        int r10 = r13 / 4;
        Matrix r9 = new Matrix();
        r9.preTranslate(0.5f, 0.5f);
        r9.preScale(1.0f, -1.0f);
        r9.preTranslate(-0.5f, -0.5f);
        this.i420TextureFrameBuffer.setSize(r10, r2);
        GLES20.glBindFramebuffer(36160, this.i420TextureFrameBuffer.getFrameBufferId());
        GlUtil.checkNoGLES2Error("glBindFramebuffer");
        this.shaderCallbacks.setPlaneY();
        VideoFrameDrawer.drawTexture(this.drawer, r1, r9, r11, r12, 0, 0, r10, r12);
        this.shaderCallbacks.setPlaneU();
        int r17 = r10 / 2;
        VideoFrameDrawer.drawTexture(this.drawer, r1, r9, r11, r12, 0, r12, r17, r14);
        this.shaderCallbacks.setPlaneV();
        VideoFrameDrawer.drawTexture(this.drawer, r1, r9, r11, r12, r17, r12, r17, r14);
        GLES20.glReadPixels(0, 0, this.i420TextureFrameBuffer.getWidth(), this.i420TextureFrameBuffer.getHeight(), 6408, 5121, r15);
        GlUtil.checkNoGLES2Error("YuvConverter.convert");
        GLES20.glBindFramebuffer(36160, 0);
        int r3 = (r13 * r12) + 0;
        int r4 = r13 / 2;
        int r5 = r3 + r4;
        r15.position(0);
        r15.limit(r3);
        ByteBuffer r6 = r15.slice();
        r15.position(r3);
        int r16 = ((r14 - 1) * r13) + r4;
        r15.limit(r3 + r16);
        ByteBuffer r7 = r15.slice();
        r15.position(r5);
        r15.limit(r5 + r16);
        ByteBuffer r8 = r15.slice();
        r1.release();
        return JavaI420Buffer.wrap(r11, r12, r6, r13, r7, r13, r8, r13, new m0(r15));
    }

    @Nullable
    public VideoFrame.I420Buffer convert(VideoFrame.TextureBuffer r3) {
        return convertInternal(r3);
    L4:
        e = move-exception;
        Logging.w("YuvConverter", "Failed to convert TextureBuffer", e);
        return null;
    }

    public void release() {
        this.threadChecker.checkIsOnValidThread();
        this.drawer.release();
        this.i420TextureFrameBuffer.release();
        this.videoFrameDrawer.release();
        this.threadChecker.detachThread();
    }
}
