package com.ycloud.gpuimagefilter.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.ycloud.ymrmodel.YYMediaSample;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class n0 extends c {
    private float A;
    private float B;
    private float C;
    private float D;
    private int E;
    private int F;
    private float G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Bitmap f865J;
    private com.ycloud.toolbox.gles.utils.h K;
    private AtomicBoolean L;
    private WeakReference<com.ycloud.api.common.b> M;
    private float N;
    private com.ycloud.toolbox.gles.utils.e O;
    private com.ycloud.toolbox.gles.reader.b P;
    private com.ycloud.toolbox.gles.render.e Q;
    private com.ycloud.toolbox.gles.render.g R;
    private FloatBuffer a;
    private FloatBuffer b;
    private float[] c;
    private float[] d;
    private float[] f;
    private float[] g;
    private float[] h;
    private float i;
    private float j;
    private float k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private int v;
    private int w;
    private int x;
    private int y;
    private float z;

    public n0() {
        this.c = new float[16];
        this.d = new float[16];
        this.f = new float[16];
        this.g = new float[16];
        this.h = new float[8];
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = 1.0f;
        this.n = 1.0f;
        this.o = 18.0f;
        this.r = true;
        this.H = 1;
        this.I = -1;
        this.L = new AtomicBoolean(false);
        this.M = new WeakReference(null);
        this.N = 1.0f;
        this.P = null;
        this.Q = null;
        this.R = null;
    }

    private float[] B() {
        Matrix.setIdentityM(this.g, 0);
        Matrix.translateM(this.g, 0, 0.0f, 0.0f, 0.0f);
        Matrix.setIdentityM(this.f, 0);
        if (this.u == true) goto L5;
        Matrix.rotateM(this.f, 0, this.p, 0.0f, 0.0f, 1.0f);
    L6:
        float[] r7 = (float[]) this.f.clone();
        Matrix.multiplyMM(this.f, 0, this.g, 0, r7, 0);
        Matrix.setIdentityM(this.d, 0);
        if (this.s == true) goto L21;
        int r0 = this.H;
        if (r0 != 2) goto L15;
        if (this.B >= this.D) goto L13;
        Matrix.scaleM(this.d, 0, 1.0f, 1.0f / this.m, 1.0f);
    L48:
        float[] r5 = (float[]) this.d.clone();
        Matrix.multiplyMM(this.d, 0, this.f, 0, r5, 0);
        return this.d;
    L13:
        Matrix.scaleM(this.d, 0, 1.0f / this.n, 1.0f, 1.0f);
        goto L48
    L15:
        if (r0 != 3) goto L18;
        Matrix.scaleM(this.d, 0, 1.0f, 1.0f, 1.0f);
        goto L48
    L18:
        if (this.B >= this.D) goto L20;
        Matrix.scaleM(this.d, 0, this.m, 1.0f, 1.0f);
        goto L48
    L20:
        Matrix.scaleM(this.d, 0, 1.0f, this.n, 1.0f);
        goto L48
    L21:
        float r1 = this.B;
        float r4 = this.C;
        if (r1 != r4) goto L33;
        float r2 = this.p;
        if (r2 <= 0.0f) goto L28;
        if (r2 > 90.0f) goto L28;
    L31:
        Matrix.scaleM(this.d, 0, this.n, 1.0f, 1.0f);
    L28:
        if (r2 > 180.0f) goto L30;
    L32:
        Matrix.scaleM(this.d, 0, 1.0f, this.n, 1.0f);
        goto L48
    L30:
        if (r2 > 270.0f) goto L32;
    L33:
        float r8 = this.D;
        if (r1 >= r8) goto L37;
        Matrix.scaleM(this.d, 0, this.j, 1.0f, 1.0f);
        goto L48
    L37:
        if (r4 <= r8) goto L47;
        float r3 = this.p;
        if (r3 <= 0.0f) goto L43;
        if (r3 > 90.0f) goto L43;
    L46:
        Matrix.scaleM(this.d, 0, this.l, 1.0f, 1.0f);
    L43:
        if (r3 <= 180.0f) goto L47;
        if (r3 <= 270.0f) goto L46;
    L47:
        Matrix.scaleM(this.d, 0, 1.0f, this.l, 1.0f);
        goto L48
    L5:
        Matrix.rotateM(this.f, 0, -this.p, 0.0f, 0.0f, 1.0f);
        goto L6
    }

    private void H(int r12, int r13, int r14) {
        WeakReference<com.ycloud.api.common.b> r0 = this.M;
        if (r0 == null) goto L16;
        com.ycloud.api.common.b r1 = r0.get();
        if (r1 == null) goto L16;
        float r2 = this.N;
        int r3 = (int) (r13 * r2);
        int r4 = (int) (r14 * r2);
        if (this.P != null) goto L9;
        this.P = new com.ycloud.toolbox.gles.reader.b(r3, r4, false);
    L9:
        this.P.a(r3, r4);
        if (this.O != null) goto L12;
        this.O = new com.ycloud.toolbox.gles.utils.e(r3, r4);
    L12:
        this.O.b(r3, r4);
        if (this.Q != null) goto L15;
        this.Q = new com.ycloud.toolbox.gles.render.e();
    L15:
        this.O.a();
        this.Q.p(r12, com.ycloud.toolbox.gles.utils.b.g, r13, r14, r3, r4, true);
        byte[] r15 = this.P.e(this.O.g(), r3, r4);
        Bitmap r16 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        r16.copyPixelsFromBuffer(ByteBuffer.wrap(r15));
        r1.a(r16);
        this.O.l();
    L16:
        this.M = null;
    }

    private boolean J(boolean r10) {
        if (this.r == true) goto L43;
        float r0 = this.p;
        float r1 = this.o;
        this.p = (r0 + r1) % 360.0f;
        float r2 = 90.0f / r1;
        if (this.B >= this.D) goto L21;
        float r3 = Math.abs(this.m - this.i) / r2;
        float r4 = this.p;
        if (r4 <= 0.0f) goto L11;
        if (r4 > 90.0f) goto L11;
    L14:
        float r5 = this.i;
    L16:
        float r6 = this.j;
        if (r6 >= r5) goto L19;
        float r7 = r6 + r3;
    L20:
        this.j = r7;
        StringBuilder r8 = new StringBuilder();
        r8.append("mRotateScaleWTmp ");
        float r9 = this.j;
    L36:
        r8.append(r9);
        com.ycloud.toolbox.log.c.l("SquareFilter", r8.toString());
        if ((this.p % 90.0f) != 0.0f) goto L45;
        this.r = true;
        if (r10 == true) goto L41;
        this.q = (this.q + 90.0f) % 360.0f;
    L41:
        com.ycloud.toolbox.log.c.l("SquareFilter", "Current rotate angle " + this.q + " mRotateAngle " + this.p + " rotateVideoOriginalAngle " + r10);
        return true;
    L45:
        return false;
    L19:
        r7 = r6 - r3;
    L11:
        if (r4 > 180.0f) goto L13;
    L15:
        r5 = this.m;
        goto L16
    L13:
        if (r4 > 270.0f) goto L15;
    L21:
        float r11 = Math.abs(this.n - this.k) / r2;
        float r12 = this.p;
        if (r12 <= 0.0f) goto L26;
        if (r12 > 90.0f) goto L26;
    L29:
        float r13 = this.k;
    L31:
        float r14 = this.l;
        if (r14 >= r13) goto L34;
        float r15 = r14 + r11;
    L35:
        this.l = r15;
        r8 = new StringBuilder();
        r8.append("mRotateScaleHTmp ");
        r9 = this.l;
        goto L36
    L34:
        r15 = r14 - r11;
    L26:
        if (r12 > 180.0f) goto L28;
    L30:
        r13 = this.n;
        goto L31
    L28:
        if (r12 > 270.0f) goto L30;
    L43:
        return false;
    }

    private void K(int r5, int r6) {
        float[] r0 = YYMediaSample.TEXTURE_BUFFER;
        System.arraycopy(r0, 0, this.h, 0, r0.length);
        float r7 = r6 / r5;
        float[] r8 = this.h;
        r8[2] = r8[2] - r7;
        r8[6] = r8[6] - r7;
        this.b = p(r8);
    }

    private FloatBuffer p(float[] r3) {
        ByteBuffer r0 = ByteBuffer.allocateDirect(r3.length * 4);
        r0.order(ByteOrder.nativeOrder());
        FloatBuffer r1 = r0.asFloatBuffer();
        r1.put(r3);
        r1.position(0);
        return r1;
    }

    private void q(Bitmap r8) {
        int r3 = r8.getWidth();
        int r4 = r8.getHeight();
        if (this.K != null) goto L5;
        com.ycloud.toolbox.gles.utils.h r0 = new com.ycloud.toolbox.gles.utils.h(r3, r4);
        this.K = r0;
        r0.i(r8, false);
    L5:
        drawSquare(this.K.f(), com.ycloud.toolbox.gles.utils.b.g, r3, r4, this.x, this.y);
    }

    private void r(int r12, FloatBuffer r13, int r14, FloatBuffer r15, int r16, float[] r17) {
        if (this.R != null) goto L5;
        this.R = new com.ycloud.toolbox.gles.render.g();
    L5:
        this.R.h(r12, r13, r14, r15, r16, r17, com.ycloud.toolbox.gles.utils.b.g, false);
    }

    private void u(int r4, boolean r5) {
        if (r4 == 90) goto L9;
        if (r4 == 180) goto L9;
        if (r4 == 270) goto L9;
        return;
    L9:
        if (r5 == false) goto L14;
        if (r4 == 90) goto L12;
        if (r4 != 270) goto L14;
    L12:
        E(this.w, this.v, true);
    L14:
        if (this.u == true) goto L17;
        r4 = 360 - r4;
    L17:
        if (r5 == true) goto L19;
    L21:
        if (r4 <= 0) goto L25;
        this.r = false;
        if (J(false) == false) goto L21;
        r4 = r4 - 90;
    L25:
        this.s = true;
        return;
    L19:
        if (this.p >= r4) goto L25;
        this.r = false;
        J(true);
        goto L19
    }

    public void A(boolean r3) {
        this.u = r3;
        com.ycloud.toolbox.log.c.l("SquareFilter", " setRotateDirection " + r3);
    }

    public void C(int r3) {
        this.G = r3;
        com.ycloud.toolbox.log.c.l("SquareFilter", "setVideoRotate " + r3);
        u(r3, true);
    }

    public void D(int r2, int r3) {
        E(r2, r3, false);
    }

    public void E(int r2, int r3, boolean r4) {
        if (r4 == false) goto L4;
    L8:
        this.v = r2;
        this.w = r3;
        float r5 = r2 / r3;
        this.B = r5;
        this.C = r3 / r2;
        float r6 = this.D;
        if (r5 >= r6) goto L15;
        float r7 = r5 / r6;
        this.z = r7;
        this.m = r7;
        if (this.s == false) goto L13;
    L20:
        com.ycloud.toolbox.log.c.l("SquareFilter", "setVideoSize mVideoWidth " + this.v + " mVideoHeight " + this.w + " mInputAspect " + this.B);
        com.ycloud.toolbox.log.c.l("SquareFilter", "setVideoSize mViewWidth " + this.x + " mViewHeight " + this.y + " mOutputAspect " + this.D);
        StringBuilder r8 = new StringBuilder();
        r8.append("setVideoSize mScaleValueW ");
        r8.append(this.m);
        r8.append(" mSCaleValueH ");
        r8.append(this.n);
        com.ycloud.toolbox.log.c.l("SquareFilter", r8.toString());
        float r9 = this.C;
        float r10 = this.D;
        if (r9 >= r10) goto L23;
        float r11 = r9 / r10;
        this.i = r11;
        this.k = r11;
    L24:
        com.ycloud.toolbox.log.c.l("SquareFilter", "setVideoSize mRotateScaleW " + this.i + " mRotateScaleH " + this.k + "  mInputAspectAfterRotate " + this.C);
        return;
    L23:
        float r12 = r10 / r9;
        this.k = r12;
        this.i = r12;
        goto L24
    L13:
        if (this.p != 0.0f) goto L20;
        this.j = r7;
        goto L20
    L15:
        float r13 = r6 / r5;
        this.A = r13;
        this.n = r13;
        if (this.s == true) goto L20;
        if (this.p != 0.0f) goto L20;
        this.l = r13;
        goto L20
    L4:
        if (this.v != r2) goto L8;
        if (this.w != r3) goto L8;
    }

    public void F(int r4, int r5) {
        this.E = r4;
        this.F = r5;
        this.x = r4;
        this.y = r5;
        this.D = r4 / r5;
        E(this.v, this.w, true);
        com.ycloud.toolbox.log.c.l("SquareFilter", "setViewPortSize w " + r4 + " h " + r5);
    }

    public void G() {
        this.r = false;
        this.s = true;
    }

    public void I(com.ycloud.api.common.b r2, float r3) {
        this.M = new WeakReference(r2);
        this.N = r3;
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void destroy() {
        com.ycloud.toolbox.gles.utils.d.a("destroy start");
        super.destroy();
        com.ycloud.toolbox.gles.utils.h r0 = this.K;
        if (r0 == null) goto L5;
        r0.d();
        this.K = null;
    L5:
        Bitmap r1 = this.f865J;
        if (r1 != null) goto L8;
    L10:
        com.ycloud.toolbox.gles.reader.b r2 = this.P;
        if (r2 == null) goto L13;
        r2.b();
        this.P = null;
    L13:
        com.ycloud.toolbox.gles.utils.e r3 = this.O;
        if (r3 == null) goto L16;
        r3.d();
        this.O = null;
    L16:
        com.ycloud.toolbox.gles.render.e r4 = this.Q;
        if (r4 == null) goto L19;
        r4.a();
        this.Q = null;
    L19:
        com.ycloud.toolbox.gles.render.g r5 = this.R;
        if (r5 == null) goto L22;
        r5.a();
        this.R = null;
    L22:
        this.a = null;
        this.b = null;
        com.ycloud.toolbox.gles.utils.d.a("destroy end");
        com.ycloud.toolbox.log.c.l("SquareFilter", "destroy");
        return;
    L8:
        if (r1.isRecycled() == true) goto L10;
        this.f865J.recycle();
        this.f865J = null;
        goto L10
    }

    @Override // com.ycloud.gpuimagefilter.filter.c
    public void init(Context r3, int r4, int r5, boolean r6, int r7) {
        com.ycloud.toolbox.gles.utils.d.a("init start");
        com.ycloud.toolbox.log.c.l("SquareFilter", "init mEnableRotate " + this.t + " mUseForPlayer " + this.mUseForPlayer);
        super.init(r3, r4, r5, r6, r7);
        this.E = r4;
        this.F = r5;
        com.ycloud.toolbox.gles.utils.d.a("init end");
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.mUseForPlayer == false) goto L9;
        this.x = r4;
        this.y = r5;
        this.D = r4 / r5;
        this.a = p(YYMediaSample.CUBE);
        this.b = p(YYMediaSample.TEXTURE_BUFFER);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r11, Object r12) {
        com.ycloud.toolbox.gles.utils.d.a("SquareFilter processMediaSample start");
        D(r11.mWidth, r11.mHeight);
        if (this.r == true) goto L6;
        J(false);
    L6:
        if (this.L.get() == false) goto L9;
        com.ycloud.toolbox.log.c.l("SquareFilter", "during rotate without effect. just return.");
        return true;
    L9:
        Bitmap r13 = this.f865J;
        if (r13 == null) goto L17;
        if (this.t == false) goto L17;
        if (this.mUseForPlayer == false) goto L17;
        q(r13);
    L17:
        if (this.t == true) goto L19;
    L21:
        int r14 = this.mOutputWidth;
        int r2 = this.mOutputHeight;
    L22:
        GLES20.glViewport(0, 0, r14, r2);
        int r15 = this.I;
        float r3 = 0.0f;
        if (r15 == (-1)) goto L25;
        float r4 = Color.blue(r15);
        float r16 = Color.green(this.I);
        float r0 = Color.red(this.I);
        float r5 = Color.alpha(this.I);
        r3 = r0;
        float r1 = r4;
    L27:
        if (this.f865J != null) goto L30;
        GLES20.glClearColor(r3 / 255.0f, r16 / 255.0f, r1 / 255.0f, r5 / 255.0f);
        GLES20.glClear(16640);
    L30:
        if (this.t == false) goto L38;
        if (this.mUseForPlayer == false) goto L38;
        int r17 = r11.mWidth;
        if ((r17 % 16) == 0) goto L36;
        K(r17, r17 % 16);
    L36:
        float[] r8 = B();
        this.c = r8;
        r(r11.mTextureId, this.a, 2, this.b, 2, r8);
    L42:
        H(r11.mTextureId, r11.mWidth, r11.mHeight);
        com.ycloud.toolbox.gles.utils.d.a("processMediaSample SquareFilter end");
        return true;
    L38:
        if (r11.mShouldUpsideDown == false) goto L40;
        FloatBuffer r18 = com.ycloud.toolbox.gles.utils.b.k;
    L41:
        r(r11.mTextureId, com.ycloud.toolbox.gles.utils.b.h, 2, r18, 2, com.ycloud.toolbox.gles.utils.b.g);
        goto L42
    L40:
        r18 = com.ycloud.toolbox.gles.utils.b.j;
        goto L41
    L25:
        r16 = 0.0f;
        r1 = 0.0f;
        r5 = 0.0f;
        goto L27
    L19:
        if (this.mUseForPlayer == false) goto L21;
        r14 = this.E;
        r2 = this.F;
        goto L22
    }

    public float s() {
        com.ycloud.toolbox.log.c.l("SquareFilter", "getCurrentRotateAngle " + this.q);
        return this.q;
    }

    public RectF t() {
        RectF r0 = new RectF(0.0f, 0.0f, this.x, this.y);
        if (this.B >= this.D) goto L5;
        int r1 = this.x;
        float r2 = (r1 - (r1 * this.z)) / 2.0f;
        r0.left = r2;
        r0.top = 0.0f;
        r0.right = r1 - r2;
        float r3 = this.y;
    L6:
        r0.bottom = r3;
        return r0;
    L5:
        int r4 = this.y;
        float r5 = (r4 - (r4 * this.A)) / 2.0f;
        r0.left = 0.0f;
        r0.top = r5;
        r0.right = this.x;
        r3 = r4 - r5;
        goto L6
    }

    public void v(Bitmap r2) {
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.mUseForPlayer == false) goto L9;
        this.f865J = r2;
        com.ycloud.toolbox.log.c.l("SquareFilter", "setBackGroundBitmap OK.");
        return;
    }

    public void w(int r3) {
        if (this.t == true) goto L5;
        return;
    L5:
        if (this.mUseForPlayer == false) goto L9;
        this.I = r3;
        com.ycloud.toolbox.log.c.l("SquareFilter", "setBackGroundColor " + r3);
        return;
    }

    public void x(boolean r2) {
        this.t = r2;
        com.ycloud.toolbox.log.c.l("SquareFilter", "setEnableRotate " + this.t);
    }

    public void y(int r5) {
        com.ycloud.toolbox.log.c.l("SquareFilter", "setLastVideoRotate " + r5 + " mVideoOrignalRotateAngle " + this.G + " mRotateAngle " + this.p);
        int r0 = (int) this.p;
        float r2 = this.G;
        if (r2 == 0.0f) goto L5;
        r5 = (int) (r5 + r2);
    L5:
        if (r0 != r5) goto L8;
        com.ycloud.toolbox.log.c.l("SquareFilter", "Already rotate the target angle " + r5);
        return;
    L8:
        this.L.set(true);
        u(((r5 + 360) - r0) % 360, false);
        this.L.set(false);
    }

    public void z(int r3) {
        this.H = r3;
        com.ycloud.toolbox.log.c.l("SquareFilter", "setLayoutMode " + r3);
    }
}
