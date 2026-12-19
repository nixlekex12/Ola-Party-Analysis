package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class o0 extends c {
    private boolean a;
    private com.ycloud.toolbox.gles.reader.b b;
    private com.ycloud.toolbox.gles.utils.e c;
    private com.ycloud.toolbox.gles.render.g d;
    private int f;
    private int g;
    private com.ycloud.toolbox.gles.render.c h;
    private ExecutorService i;
    ConcurrentLinkedQueue<b> j;
    private com.ycloud.api.videorecord.e k;
    private AspectRatioType l;
    private ByteBuffer m;

    class a implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ b b;
        final /* synthetic */ o0 c;

        a(o0 r1, Bitmap r2, b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r1 = this.a;
            if (r1 == null) goto L35;
            b r0 = this.b;
            if (r0 == null) goto L35;
            Bitmap r2 = o0.q(this.c, r1, r0.b, r0.c, r0.f, r0.g);
            if (r2 != null) goto L11;
            o0.p(this.c, -1, this.b.a);
            return;
        L11:
            long r3 = System.currentTimeMillis();
            FileOutputStream r4 = null;
            boolean r5 = false;
            o0.r(this.c, this.b.a);     // Catch: FileNotFoundException -> L14
            r4 = new FileOutputStream(this.b.a);     // Catch: FileNotFoundException -> L14
        L16:
            if (r4 != null) goto L19;
            o0.p(this.c, -1, this.b.a);
            r2.recycle();
            return;
        L19:
            b r6 = this.b;
            if (r6.d != 0) goto L22;
            Bitmap.CompressFormat r8 = Bitmap.CompressFormat.JPEG;
        L23:
            boolean r7 = r2.compress(r8, r6.e, r4);
            r4.flush();     // Catch: Throwable -> L26 IOException -> L28
            r4.close();     // Catch: Throwable -> L26 IOException -> L28
            o0.p(this.c, 0, this.b.a);     // Catch: Throwable -> L26 IOException -> L28
            r2.recycle();
            r5 = r7;
        L31:
            com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "takeSnapshot " + this.b.a + " ret : " + r5 + " cost :" + (System.currentTimeMillis() - r3));
            return;
        L28:
            e = move-exception;
            com.ycloud.toolbox.log.c.e("TransFormTextureFilter", "save to file failed: IOException happened:" + e.toString());     // Catch: Throwable -> L26
            o0.p(this.c, -1, this.b.a);     // Catch: Throwable -> L26
            r2.recycle();
        L26:
            th = move-exception;
            r2.recycle();
            throw th;
        L22:
            r8 = Bitmap.CompressFormat.PNG;
        L14:
            e = move-exception;
            com.ycloud.toolbox.log.c.e("TransFormTextureFilter", String.format(Locale.getDefault(), "%s not found: %s", new Object[]{this.b.a, e.toString()}));
        L35:
            com.ycloud.toolbox.log.c.e("TransFormTextureFilter", "takePicture error ! bmp == null. ");
            o0 r9 = this.c;
            b r10 = this.b;
            if (r10 != null) goto L38;
            String r11 = " ";
        L39:
            o0.p(r9, -1, r11);
            return;
        L38:
            r11 = r10.a;
            goto L39
        }
    }

    private class b {
        String a;
        int b;
        int c;
        int d;
        int e;
        boolean f;
        AspectRatioType g;
        final /* synthetic */ o0 h;

        private b(o0 r1) {
            this.h = r1;
        }

        /* synthetic */ b(o0 r1, a r2) {
            this(r1);
        }
    }

    public o0() {
        this.j = new ConcurrentLinkedQueue();
        this.k = null;
        this.l = AspectRatioType.ASPECT_RATIO_4_3;
        this.m = null;
    }

    private void E(YYMediaSample r10, b r11) {
        int r7 = r10.mWidth;
        int r12 = r10.mHeight;
        ByteBuffer r8 = ByteBuffer.allocateDirect((r7 * r12) * 4);
        r8.order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(0, 0, r7, r12, 6408, 5121, r8);
        com.ycloud.toolbox.gles.utils.d.a("glReadPixels ");
        Bitmap r13 = Bitmap.createBitmap(r7, r12, Bitmap.Config.ARGB_8888);
        if (r13 == null) goto L5;
        r13.copyPixelsFromBuffer(r8);
    L5:
        y(r13, r11);
    }

    private Bitmap getMirrorBitmap(Bitmap r10, int r11, int r12, boolean r13, AspectRatioType r14) {
        int r0 = r10.getWidth();
        int r1 = r10.getHeight();
        Matrix r7 = new Matrix();
        if (r13 == false) goto L5;
        r7.preScale(-1.0f, 1.0f);
    L5:
        Rect r15 = com.ycloud.toolbox.image.b.a(r0, r1, r14);
        r7.postScale(r11 / (r15.right - r15.left), r12 / (r15.bottom - r15.top));
        int r3 = r15.left;
        int r4 = r15.top;
        Bitmap r16 = Bitmap.createBitmap(r10, r3, r4, r15.right - r3, r15.bottom - r4, r7, true);
        r10.recycle();
        return r16;
    }

    private void notifyResult(int r2, String r3) {
        com.ycloud.api.videorecord.e r0 = this.k;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    static /* synthetic */ void p(o0 r0, int r1, String r2) {
        r0.notifyResult(r1, r2);
    }

    static /* synthetic */ Bitmap q(o0 r0, Bitmap r1, int r2, int r3, boolean r4, AspectRatioType r5) {
        return r0.getMirrorBitmap(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void r(o0 r0, String r1) {
        r0.t(r1);
    }

    private void t(String r4) {
        int r0 = r4.lastIndexOf(File.separatorChar);
        if (r0 >= 0) goto L18;
        com.ycloud.toolbox.log.c.e("TransFormTextureFilter", "path " + r4 + " not available !");
        return;
    L18:
        String r5 = r4.substring(0, r0);     // Catch: Exception -> L15
        File r1 = new File(r5);     // Catch: Exception -> L15
        if (r1.exists() == false) goto L12;
        if (r1.isDirectory() == false) goto L12;
        return;
    L12:
        if (r1.mkdirs() == true) goto L21;
        com.ycloud.toolbox.log.c.e("TransFormTextureFilter", "mkdirs " + r5 + " failed !");     // Catch: Exception -> L15
        return;
    L21:
        return;
    L15:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("TransFormTextureFilter", "Exception: " + e.getMessage());
    }

    private void y(Bitmap r3, b r4) {
        if (this.i != null) goto L5;
        this.i = com.yy.base.taskexecutor.hook.a.h("\u200bcom.ycloud.gpuimagefilter.filter.TransFormTextureFilter", "com.ycloud.gpuimagefilter.filter.TransFormTextureFilter#saveBitmap");
    L5:
        this.i.execute(new a(this, r3, r4));
    }

    public void A(boolean r1) {
        this.a = r1;
    }

    public void B(boolean r2) {
        com.ycloud.toolbox.gles.render.e r0 = this.mBaseMvpTextureRenderer;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }

    public void C(com.ycloud.api.videorecord.e r1) {
        this.k = r1;
    }

    public void D(String r3, int r4, int r5, int r6, int r7, boolean r8) {
        b r0 = new b(this, null);
        r0.a = r3;
        r0.b = r4;
        r0.c = r5;
        r0.d = r6;
        r0.e = r7;
        r0.f = r8;
        r0.g = this.l;
        this.j.offer(r0);
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.reader.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.b();
        this.b = null;
    L5:
        com.ycloud.toolbox.gles.render.g r1 = this.d;
        if (r1 == null) goto L8;
        r1.a();
        this.d = null;
    L8:
        com.ycloud.toolbox.gles.utils.e r2 = this.c;
        if (r2 == null) goto L11;
        r2.d();
        this.c = null;
    L11:
        ExecutorService r3 = this.i;
        if (r3 == null) goto L14;
        r3.shutdown();
        this.i = null;
    L14:
        com.ycloud.toolbox.gles.render.c r4 = this.h;
        if (r4 == null) goto L17;
        r4.a();
        this.h = null;
    L17:
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "destroy");
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public String getFilterName() {
        return "TransFormTextureFilter";
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r2, int r3, int r4, boolean r5, int r6) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.init(r2, r3, r4, r5, r6);
        com.ycloud.toolbox.gles.render.g r7 = new com.ycloud.toolbox.gles.render.g();
        this.d = r7;
        r7.d(36197);
        com.ycloud.toolbox.gles.render.c r8 = new com.ycloud.toolbox.gles.render.c();
        this.h = r8;
        r8.d(36197);
        com.ycloud.toolbox.gles.utils.d.a("init end");
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "init outputWidth=" + r3 + " outputHeight=" + r4);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        return w(r2, r3, true);
    }

    public void s(int r1, int r2) {
        this.g = r2;
        this.f = r1;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void setImageSize(int r1, int r2) {
        super.setImageSize(r1, r2);
    }

    public void u(int r2, int r3) {
        this.f = r2;
        this.g = r3;
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture begin");
        this.c = new com.ycloud.toolbox.gles.utils.e(this.f, this.g);
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture end");
    }

    int v(int r4) {
        int r0 = x(r4);
        int r1 = r0 / 2;
        if (Math.abs(r0 - r4) >= Math.abs(r4 - r1)) goto L6;
        return r0;
    L6:
        return r1;
    }

    public boolean w(YYMediaSample r23, Object r24, boolean r25) {
        changeTextureTarget(r23.mTextureTarget);
        com.ycloud.toolbox.gles.utils.d.a("TransformTexture filter processMediaSample start");
        float r0 = r23.mClipInputTop;
        if (r0 <= 0.0f) goto L36;
        float r2 = r23.mClipInputRight;
        if (r2 <= 0.0f) goto L36;
        float r1 = r23.mClipInputBottom;
        float r3 = r23.mClipInputLeft;
        if (r23.mShouldUpsideDown == false) goto L10;
        this.h.j(true);
        float r4 = 1.0f - r1;
        r1 = 1.0f - r0;
        r0 = r4;
    L10:
        if (this.f != 0) goto L17;
        int r5 = r23.mEncodeWidth;
        if (r5 != 0) goto L15;
        r5 = r23.mWidth;
    L15:
        this.f = v((int) (r5 * (r2 - r3)));
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "TransFormTextureFilter mVideoWidth " + this.f + "  sample.mEncodeWidth " + r23.mEncodeWidth);
    L17:
        if (this.g != 0) goto L23;
        int r6 = r23.mEncodeHeight;
        if (r6 != 0) goto L22;
        r6 = r23.mHeight;
    L22:
        this.g = v((int) (r6 * (r0 - r1)));
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "TransFormTextureFilter mVideoHeight " + this.g + "  sample.mEncodeHeight " + r23.mEncodeHeight);
    L23:
        int r7 = this.f;
        this.mOutputWidth = r7;
        int r8 = this.g;
        this.mOutputHeight = r8;
        if (r23.mEncodeWidth == 0) goto L27;
        r23.mEncodeWidth = r7;
    L27:
        if (r23.mEncodeHeight == 0) goto L30;
        r23.mEncodeHeight = r8;
    L30:
        if (this.mFrameBuffers[0].h() == this.mOutputWidth) goto L32;
    L33:
        this.mFrameBuffers[0] = new com.ycloud.toolbox.gles.utils.e(this.f, this.g);
    L34:
        this.mFrameBuffers[0].a();
        this.h.q(r1, r0, r3, r2);
        this.h.m(VideoModeUtils.VideoMode.ScacleToFill);
        this.h.o(r23.mTextureId, r23.mTransform, r23.mWidth, r23.mHeight, this.f, this.g);
        float[] r9 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r10 = r23.mTransform;
        System.arraycopy(r9, 0, r10, 0, r10.length);
        r23.mTextureId = this.mFrameBuffers[0].g();
        r23.mFrameBufferId = this.mFrameBuffers[0].e();
        r23.mTextureTarget = 3553;
        r23.mWidth = this.mOutputWidth;
        r23.mHeight = this.mOutputHeight;
        com.ycloud.toolbox.gles.utils.e r11 = this.mFrameBuffers[0];
    L52:
        r11.l();
        if (r23.mTextureId1 == (-1)) goto L59;
        this.mFrameBuffers[1].a();
        if (r23.mShouldUpsideDown == false) goto L57;
        setFlipY(true);
    L57:
        drawSquare(r23.mTextureId1, r23.mTransform1, r23.mWidth, r23.mHeight, this.mOutputWidth, this.mOutputHeight);
        float[] r12 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r13 = r23.mTransform1;
        System.arraycopy(r12, 0, r13, 0, r13.length);
        this.mFrameBuffers[1].l();
        r23.mTextureId1 = this.mFrameBuffers[1].g();
    L59:
        if (r23.mExtraTextureId == (-1)) goto L61;
        this.c.a();
        com.ycloud.toolbox.gles.render.g r14 = this.d;
        int r15 = r23.mExtraTextureId;
        FloatBuffer r16 = com.ycloud.toolbox.gles.utils.b.h;
        FloatBuffer r17 = com.ycloud.toolbox.gles.utils.b.k;
        float[] r18 = com.ycloud.toolbox.gles.utils.b.g;
        r14.g(r15, r16, 2, r17, 2, r18, r23.mExtraTextureTransform);
        float[] r19 = r23.mExtraTextureTransform;
        System.arraycopy(r18, 0, r19, 0, r19.length);
        this.c.l();
        r23.mExtraTextureId = this.c.g();
    L61:
        com.ycloud.toolbox.gles.utils.d.a("processMediaSample TransformTextureFitler end");
        if (r25 == false) goto L64;
        deliverToDownStream(r23);
    L64:
        return true;
    L32:
        if (this.mFrameBuffers[0].f() == this.mOutputHeight) goto L34;
    L36:
        if (this.mFrameBuffers[0].h() == this.mOutputWidth) goto L38;
    L39:
        this.mFrameBuffers[0] = new com.ycloud.toolbox.gles.utils.e(this.f, this.g);
    L40:
        this.mFrameBuffers[0].a();
        if (r23.mShouldUpsideDown == false) goto L43;
        setFlipY(true);
    L43:
        setRotateAngle(r23.mVideoRotateAngle);
        this.mBaseMvpTextureRenderer.m(VideoModeUtils.VideoMode.AspectFill);
        drawSquare(r23.mTextureId, r23.mTransform, r23.mWidth, r23.mHeight, this.mOutputWidth, this.mOutputHeight);
        float[] r20 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r21 = r23.mTransform;
        System.arraycopy(r20, 0, r21, 0, r21.length);
        if (r23.mDebugLog == false) goto L46;
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "sample.mTextureId log : TransFormTextureFilter mTextureId = " + r23.mTextureId + " to = " + this.mFrameBuffers[0].g() + " sample.mWidth = " + this.mOutputWidth + " sample.mHeight = " + this.mOutputHeight);
    L46:
        r23.mTextureId = this.mFrameBuffers[0].g();
        r23.mFrameBufferId = this.mFrameBuffers[0].e();
        r23.mTextureTarget = 3553;
        r23.mWidth = this.mOutputWidth;
        r23.mHeight = this.mOutputHeight;
        ConcurrentLinkedQueue<b> r22 = this.j;
        if (r22 != null) goto L49;
    L51:
        r11 = this.mFrameBuffers[0];
        goto L52
    L49:
        if (r22.size() <= 0) goto L51;
        E(r23, this.j.poll());
        goto L51
    L38:
        if (this.mFrameBuffers[0].f() == this.mOutputHeight) goto L40;
        goto L39
    }

    int x(int r1) {
        return ((r1 + 16) - 1) & (-16);
    }

    public void z(AspectRatioType r3) {
        this.l = r3;
        com.ycloud.toolbox.log.c.l("TransFormTextureFilter", "setAspectRatio " + r3);
    }
}
