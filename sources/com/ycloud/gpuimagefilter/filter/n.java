package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.os.Looper;
import com.orangefilter.OrangeFilter;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class n extends i {
    private c O;
    private c P;
    private c Q;
    private com.ycloud.toolbox.gles.utils.h R;
    private YYMediaSample S;
    private com.ycloud.toolbox.gles.utils.e T;
    private ByteBuffer U;
    private Bitmap V;
    private String W;
    private int X;
    private Bitmap Y;
    private int Z;
    private int a0;
    private com.ycloud.facedetection.b b0;
    private com.ycloud.api.process.c c0;
    private boolean d0;

    public n(Context r1, int r2, Looper r3, boolean r4) {
        super(r1, r2, r3);
        this.d0 = r4;
        this.O = new o0();
        if (com.ycloud.api.common.g.c() == true) goto L5;
    L7:
        this.O.setUseForPlayer(false);
    L8:
        this.P = new n0();
        if (com.ycloud.api.common.g.c() == true) goto L11;
    L14:
        this.S = new YYMediaSample();
        setUseForPlayer(false);
        return;
    L11:
        if (this.d0 == false) goto L13;
        this.P.setUseForPlayer(true);
        goto L14
    L13:
        this.Q = new o();
        goto L14
    L5:
        if (this.d0 == false) goto L7;
        this.O.setUseForPlayer(true);
        goto L8
    }

    private com.ycloud.facedetection.model.a R(Context r3, YYMediaSample r4) {
        com.ycloud.facedetection.model.a r5 = com.ycloud.facedetection.a.r(r3).k();
        if (this.z == false) goto L6;
        r4.mBodyFrameDataArr = new OrangeFilter.OF_BodyFrameData[0];
    L6:
        if (this.x == false) goto L8;
        r4.mFaceFrameDataArr = new OrangeFilter.OF_FaceFrameData[0];
    L8:
        if (r5 == null) goto L17;
        OrangeFilter.OF_FrameData r0 = r5.a;
        if (r0 == null) goto L17;
        if (r5.g <= 0) goto L15;
        r4.mBodyFrameDataArr = r0.bodyFrameDataArr;
    L15:
        if (r5.d <= 0) goto L17;
        r4.mFaceFrameDataArr = r0.faceFrameDataArr;
    L17:
        return r5;
    }

    private void W(ByteBuffer r4, String r5) {
        this.V.copyPixelsFromBuffer(r4);
        FileOutputStream r6 = new FileOutputStream(r5);     // Catch: FileNotFoundException -> L5
    L7:
        if (r6 != null) goto L9;
        return;
    L9:
        this.V.compress(Bitmap.CompressFormat.JPEG, com.ycloud.common.d.d().e().A, r6);
        r6.flush();     // Catch: Throwable -> L12 IOException -> L14
        r6.close();     // Catch: Throwable -> L12 IOException -> L14
    L18:
        return;
    L12:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        com.ycloud.toolbox.log.c.d("ImageProcessFilterGroup", "save to file failed: IOException happened:" + e.toString());     // Catch: Throwable -> L12
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.d("ImageProcessFilterGroup", "saveToFile " + r5 + "not found:" + e.toString());
        r6 = null;
        goto L7
    }

    public boolean S(com.ycloud.facedetection.model.a r2) {
        if (this.x == false) goto L8;
        if (r2 == null) goto L8;
        if (r2.d <= 0) goto L8;
        return true;
    L8:
        return false;
    }

    public void T(boolean r4) {
        if (this.b0 != null) goto L5;
        return;
    L5:
        CopyOnWriteArrayList<V> r0 = this.d.g(8, i.N).e;
        if (r0 != 0) goto L8;
    L13:
        com.ycloud.facedetection.b r5 = this.b0;
        int r1 = 0;
    L14:
        r5.m0(r1);
        return;
    L8:
        if (r0.isEmpty() == true) goto L13;
        if (com.ycloud.facedetection.a.r(this.n).x() == false) goto L16;
        if (r4 == false) goto L17;
        r5 = this.b0;
        r1 = 1;
        goto L14
    L17:
        return;
    }

    public void U(String r18, int r19, boolean r20, int r21) {
        if (this.p == true) goto L5;
        return;
    L5:
        long r3 = System.currentTimeMillis();
        if (r18.equalsIgnoreCase(this.W) == true) goto L8;
    L9:
        this.W = r18;
        this.X = r19;
        if (r18.endsWith("jpg") == false) goto L12;
    L19:
        boolean r5 = true;
    L21:
        if (r5 == false) goto L26;
        com.ycloud.jpeg.a r10 = com.ycloud.jpeg.b.a(r18);
        if (r10 != null) goto L31;
        com.ycloud.toolbox.log.c.e("ImageProcessFilterGroup", "processImages YYJpeg decodeFile :" + r18 + " failed.");
        return;
    L31:
        this.S.reset();
        if (r5 == false) goto L34;
        this.Z = r10.d();
        int r8 = r10.c();
    L35:
        this.a0 = r8;
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "decode " + r18 + " success. hash " + this.X + "  useYYJpeg " + r5);
        float[] r9 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r11 = this.S.mTransform;
        System.arraycopy(r9, 0, r11, 0, r11.length);
        com.ycloud.toolbox.gles.utils.h r12 = this.R;
        if (r12 == null) goto L38;
        r12.d();
    L38:
        if (r5 == false) goto L40;
        ByteBuffer r6 = ByteBuffer.allocate((this.Z * this.a0) * 4);
        this.U = r6;
        r10.a(r6);
        this.R = new com.ycloud.toolbox.gles.utils.h(this.U, this.Z, this.a0, 6408, 5121);
        r10.e();
    L45:
        c r7 = this.Q;
        if (r7 == null) goto L48;
        ((o) r7).q(this.W);
    L48:
        c r13 = this.Q;
        if (r13 == null) goto L51;
        ((o) r13).p(r19);
    L51:
        this.S.mRgbaBytes = this.U.array();
        YYMediaSample r2 = this.S;
        r2.mWidth = this.Z;
        r2.mHeight = this.a0;
        r2.mTextureId = this.R.f();
        YYMediaSample r4 = this.S;
        r4.mTextureTarget = 3553;
        r4.mVideoRotateAngle = r21;
        r4.mPreMultiplyAlpha = r20;
        if (this.d0 == false) goto L56;
        c r14 = this.P;
        if (r14 == null) goto L56;
        ((n0) r14).D(r4.mWidth, r4.mHeight);
    L56:
        processMediaSample(this.S, this);
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "processImage " + r18 + " Finish! cost " + (System.currentTimeMillis() - r3));
        return;
    L40:
        this.R = new com.ycloud.toolbox.gles.utils.h(this.Y, false);
        ByteBuffer r15 = ByteBuffer.allocate((this.Z * this.a0) * 4);
        this.U = r15;
        this.Y.copyPixelsToBuffer(r15);
        Bitmap r16 = this.Y;
        if (r16 == null) goto L45;
        if (r16.isRecycled() == true) goto L45;
        this.Y.recycle();
        this.Y = null;
        goto L45
    L34:
        this.Z = this.Y.getWidth();
        r8 = this.Y.getHeight();
        goto L35
    L26:
        Bitmap r17 = BitmapFactory.decodeFile(r18);
        this.Y = r17;
        if (r17 != null) goto L30;
        com.ycloud.toolbox.log.c.e("ImageProcessFilterGroup", "processImages decodeFile :" + r18 + " failed.");
        return;
    L30:
        r10 = null;
        goto L31
    L12:
        if (r18.endsWith("jpeg") == true) goto L19;
        if (r18.endsWith("JPG") == true) goto L19;
        if (r18.endsWith("JPEG") == true) goto L19;
        r5 = false;
        goto L21
    L8:
        if (r19 == this.X) goto L48;
        goto L9
    }

    public void V(String r21, int r22) {
        if (this.p == true) goto L6;
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "processImages mIsInit is false");
        return;
    L6:
        String r4 = r21.substring(r21.indexOf(".") + 1);
        String r1 = r21.substring(0, r21.indexOf("%"));
        int r6 = 1000 / r22;
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "imgType=" + r4 + " basePath=" + r1 + " timeStep=" + r6);
        String[] r8 = new File(r1).list();
        if (com.ycloud.api.common.g.c() == false) goto L9;
    L11:
        int r9 = 0;
    L13:
        if (r9 >= r8.length) goto L22;
        StringBuilder r10 = new StringBuilder();
        r10.append(r1);
        int r11 = r9 + 1;
        r10.append(r11);
        r10.append(".");
        r10.append(r4);
        String r12 = r10.toString();
        Bitmap r13 = BitmapFactory.decodeFile(r12);
        if (r13 != null) goto L17;
        com.ycloud.toolbox.log.c.e("ImageProcessFilterGroup", "processImages imagePath not exist:" + r12);
    L21:
        r9 = r11;
        goto L13
    L17:
        this.S.mWidth = r13.getWidth();
        this.S.mHeight = r13.getHeight();
        float[] r14 = com.ycloud.toolbox.gles.utils.b.g;
        float[] r15 = this.S.mTransform;
        System.arraycopy(r14, 0, r15, 0, r15.length);
        com.ycloud.toolbox.gles.utils.h r16 = this.R;
        if (r16 == null) goto L20;
        r16.d();
    L20:
        com.ycloud.toolbox.gles.utils.h r17 = new com.ycloud.toolbox.gles.utils.h(r13, true);
        this.R = r17;
        this.S.mTextureId = r17.f();
        this.S.mTimestampMs = r9 * r6;
        this.T.a();
        processMediaSample(this.S, this);
        this.U.clear();
        this.U.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, this.mOutputWidth, this.mOutputHeight, 6408, 5121, this.U);
        W(this.U, r12);
        this.T.l();
        goto L21
    L22:
        Bitmap r2 = this.V;
        if (r2 == null) goto L25;
        r2.recycle();
    L25:
        this.V = null;
        return;
    L9:
        if (this.V != null) goto L11;
        this.V = Bitmap.createBitmap(this.mOutputWidth, this.mOutputHeight, Bitmap.Config.ARGB_8888);
        goto L11
    }

    public void X(com.ycloud.facedetection.b r1) {
        this.b0 = r1;
    }

    public void Y(com.ycloud.api.process.c r1) {
        this.c0 = r1;
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    public void destroy() {
        if (this.p == true) goto L6;
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "destroy mIsInit is false");
        return;
    L6:
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        Context r0 = this.n;
        if (r0 == null) goto L9;
        com.ycloud.facedetection.a.r(r0).D();
    L9:
        this.n = null;
        c r2 = this.O;
        if (r2 == null) goto L12;
        r2.destroy();
        this.O = null;
    L12:
        c r3 = this.P;
        if (r3 == null) goto L15;
        r3.destroy();
        this.P = null;
    L15:
        c r4 = this.Q;
        if (r4 == null) goto L18;
        r4.destroy();
        this.Q = null;
    L18:
        com.ycloud.toolbox.gles.utils.h r5 = this.R;
        if (r5 == null) goto L21;
        r5.d();
        this.R = null;
    L21:
        com.ycloud.toolbox.gles.utils.e r6 = this.T;
        if (r6 == null) goto L24;
        r6.d();
        this.T = null;
    L24:
        y();
        this.p = false;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        this.U = null;
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "destroy");
        Bitmap r1 = this.V;
        if (r1 == null) goto L28;
        r1.recycle();
        this.V = null;
        return;
    }

    public void init(int r21, int r22) {
        if (r21 <= 0) goto L39;
        if (r22 <= 0) goto L39;
        this.mOutputWidth = r21;
        this.mOutputHeight = r22;
        com.ycloud.toolbox.gles.utils.d.a("init start");
        super.H("");
        if (this.O == null) goto L13;
        if (com.ycloud.api.common.g.c() == false) goto L11;
        ((o0) this.O).A(true);
    L11:
        this.O.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
    L13:
        if (this.P == null) goto L21;
        if (com.ycloud.api.common.g.c() == true) goto L17;
        this.P.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
        goto L21
    L17:
        if (this.d0 == false) goto L21;
        ((n0) this.P).x(true);
        this.P.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
    L21:
        if (this.Q != null) goto L23;
    L27:
        this.T = new com.ycloud.toolbox.gles.utils.e(this.mOutputWidth, this.mOutputHeight);
        if (com.ycloud.api.common.g.c() == true) goto L30;
        ByteBuffer r6 = ByteBuffer.allocate((this.mOutputWidth * this.mOutputHeight) * 4);
        this.U = r6;
        r6.order(ByteOrder.nativeOrder());
    L30:
        this.k.a(1610612736, this.O);
        if (com.ycloud.api.common.g.c() == true) goto L33;
    L35:
        com.ycloud.gpuimagefilter.utils.q r7 = this.k;
        c r9 = this.P;
    L36:
        r7.b(1073741824, r9);
        this.k.c();
        this.p = true;
        com.ycloud.toolbox.gles.utils.d.a("init end");
        StringBuilder r8 = new StringBuilder();
        r8.append("init outputWidth=");
        r8.append(r21);
        r8.append(" outputHeight=");
        r8.append(r22);
    L37:
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", r8.toString());
        return;
    L33:
        if (this.d0 == true) goto L35;
        r7 = this.k;
        r9 = this.Q;
        goto L36
    L23:
        if (com.ycloud.api.common.g.c() == false) goto L27;
        if (this.d0 == true) goto L27;
        ((o) this.Q).r(this.c0);
        this.Q.init(this.n, this.mOutputWidth, this.mOutputHeight, false, this.o);
    L39:
        r8 = new StringBuilder();
        r8.append("init outputWidth=");
        r8.append(r21);
        r8.append(" outputHeight=");
        r8.append(r22);
        r8.append(" is not legal");
        goto L37
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r18, Object r19) {
        r18.mShouldUpsideDown = false;
        com.ycloud.facedetection.model.a r5 = null;
        if (com.ycloud.api.common.g.c() == false) goto L42;
        K();
        if (this.r == false) goto L7;
        this.q.processMediaSample(r18, r19);
    L7:
        int r4 = F(r18);
        if ((r4 & 1) <= 0) goto L10;
        boolean r7 = true;
    L11:
        this.x = r7;
        if ((r4 & 8) <= 0) goto L14;
        boolean r8 = true;
    L15:
        this.y = r8;
        boolean r9 = this.B;
        if ((r4 & 32) <= 0) goto L18;
        boolean r6 = true;
    L19:
        this.B = r6;
        if (r9 == r6) goto L26;
        if (r6 == false) goto L24;
        OrangeFilter.setConfigInt(this.o, 9, 2);
        goto L26
    L24:
        OrangeFilter.setConfigInt(this.o, 9, 0);
    L26:
        if (this.x == true) goto L30;
        if (this.z == true) goto L30;
    L44:
        if (com.ycloud.api.common.g.c() == true) goto L46;
    L52:
        this.O.processMediaSample(r18, r19);
        c r1 = this.O;
        if ((r1 instanceof o0) == false) goto L55;
        ((o0) r1).B(false);
    L55:
        return true;
    L46:
        if (Float.compare(r18.mVideoRotateAngle, 90.0f) != 0) goto L48;
    L49:
        c r10 = this.O;
        if ((r10 instanceof o0) == false) goto L52;
        ((o0) r10).B(true);
        goto L52
    L48:
        if (Float.compare(r18.mVideoRotateAngle, 270.0f) != 0) goto L52;
    L30:
        if (r18.mFaceFrameDataArr != null) goto L41;
        int r11 = 1;
        boolean r12 = false;
    L32:
        if (r11 <= 0) goto L37;
        com.ycloud.facedetection.a.r(this.n).H(true);
        com.ycloud.facedetection.a.r(this.n).z(r18.mRgbaBytes, r18.mWidth, r18.mHeight, true, 0, false, r18.mVideoRotateAngle);
        r5 = R(this.n, r18);
        r12 = S(r5);
        r11 = r11 - 1;
        if (r12 == true) goto L37;
        com.ycloud.facedetection.a.r(this.n).C(r5);
    L37:
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "isDetectFace : " + r12);
        if (this.x == false) goto L40;
        T(r12);
    L40:
        com.ycloud.facedetection.a.r(this.n).C(r5);
        goto L44
    L41:
        com.ycloud.toolbox.log.c.l("ImageProcessFilterGroup", "Human action detecting have done before.");
        goto L44
    L18:
        r6 = false;
        goto L19
    L14:
        r8 = false;
        goto L15
    L10:
        r7 = false;
        goto L11
    L42:
        r18.mRgbaBytes = null;
        goto L44
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected void r(c r1) {
        super.r(r1);
    }

    @Override // com.ycloud.gpuimagefilter.filter.i
    protected void s(c r1) {
        super.s(r1);
        if (r1 == null) goto L6;
        com.ycloud.toolbox.gles.utils.d.a("removeFilter end");
        return;
    }
}
