package com.yy.hiyo.record.imagecrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.videorecord.v;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes9.dex */
public class ScaleCropImageView extends RecycleImageView {
    private static d P;
    private int A;
    private int B;
    private Matrix C;
    private Matrix D;
    private PointF E;
    private PointF F;
    private PointF G;
    private PointF H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f994J;
    private float K;
    private boolean L;
    private boolean M;
    private boolean N;
    private int O;
    private final float[] m;
    protected final float[] n;
    protected final float[] o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private float w;
    private Paint x;
    private Path y;
    private RectF z;

    class a implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ Bitmap.CompressFormat b;
        final /* synthetic */ File c;
        final /* synthetic */ ScaleCropImageView d;

        a(ScaleCropImageView r1, Bitmap r2, Bitmap.CompressFormat r3, File r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScaleCropImageView.n(this.d, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ ScaleCropImageView b;

        b(ScaleCropImageView r1, File r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ScaleCropImageView.o() == null) goto L6;
            ScaleCropImageView.o().X3(this.a);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ ScaleCropImageView b;

        c(ScaleCropImageView r1, File r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ScaleCropImageView.o() == null) goto L6;
            ScaleCropImageView.o().E4(this.a);
            return;
        }
    }

    public interface d {
        void E4(File r1);

        void X3(File r1);
    }

    public ScaleCropImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ScaleCropImageView(Context r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.m = new float[9];
        this.n = new float[2];
        this.o = new float[2];
        this.p = -1358954496;
        this.q = i.e("#ffffff");
        this.r = w0.d(2.0f);
        this.s = i.e("#00000000");
        this.t = w0.d(1.0f);
        this.w = 1.0f;
        this.x = new Paint();
        this.y = new Path();
        this.z = new RectF();
        this.C = new Matrix();
        this.D = new Matrix();
        this.E = new PointF();
        this.F = new PointF();
        this.G = new PointF();
        this.H = new PointF();
        this.I = 0;
        this.f994J = 1.0f;
        this.K = 4.0f;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = 0;
        setScaleType(ImageView.ScaleType.MATRIX);
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.cropRatio});
        float r1 = r7.getFloat(0, -1.0f);
        if (r1 != (-1.0f)) goto L9;
        String r8 = r7.getString(0);
        if (r8 == null) goto L10;
        String[] r9 = r8.split(":");
        this.w = Float.parseFloat(r9[0]) / Float.parseFloat(r9[1]);     // Catch: Exception -> L12
    L10:
        r7.recycle();
        return;
    L9:
        this.w = r1;
        goto L10
    }

    private void C(Bitmap r4, Bitmap.CompressFormat r5, File r6) {
        OutputStream r0 = null;
        r0 = getContext().getContentResolver().openOutputStream(Uri.fromFile(r6));     // Catch: Throwable -> L10 IOException -> L12
        if (r0 == null) goto L6;
        r4.compress(r5, 100, r0);     // Catch: Throwable -> L10 IOException -> L12
    L6:
        u.W(new b(this, r6));     // Catch: Throwable -> L10 IOException -> L12
        if (r0 == null) goto L19;
        r0.close();     // Catch: IOException -> L17
    L19:
        this.M = false;
        r4.recycle();
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        u.W(new c(this, r6));     // Catch: Throwable -> L10
        if (r0 == null) goto L19;
        r0.close();     // Catch: IOException -> L17
    L10:
        th = move-exception;
        if (r0 != null) goto L30;
    L26:
        throw th;
    L30:
        r0.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        e.printStackTrace();
        goto L26
    }

    private float D(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r3;
        float r6 = r2 - r4;
        return (float) Math.sqrt((r5 * r5) + (r6 * r6));
    }

    private float E(PointF r3, PointF r4) {
        return D(r3.x, r3.y, r4.x, r4.y);
    }

    private RectF getImageMatrixRect() {
        RectF r0 = new RectF();
        r0.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        this.C.mapRect(r0);
        return r0;
    }

    static /* synthetic */ void n(ScaleCropImageView r0, Bitmap r1, Bitmap.CompressFormat r2, File r3) {
        r0.C(r1, r2, r3);
    }

    static /* synthetic */ d o() {
        return P;
    }

    private void p(Canvas r4) {
        this.y.addRect(this.z, Path.Direction.CCW);
        r4.save();
        r4.clipRect(0, 0, getWidth(), getHeight());
        r4.clipPath(this.y, Region.Op.DIFFERENCE);
        r4.drawColor(this.p);
        r4.restore();
    }

    private void q() {
        float[] r0 = new float[9];
        this.C.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        float r2 = w(this.A, this.B, this.u, this.v, true);
        float r3 = 4.0f * r2;
        this.K = r3;
        if (r1 >= r2) goto L6;
        float r4 = r2 / r1;
        this.C.postScale(r4, r4);
        return;
    L6:
        if (r1 <= r3) goto L10;
        float r5 = r3 / r1;
        this.C.postScale(r5, r5);
        return;
    }

    private void r() {
        RectF r0 = new RectF(0.0f, 0.0f, this.A, this.B);
        this.C.mapRect(r0);
        if (Math.round(r0.width()) < Math.round(this.z.width())) goto L12;
        float r1 = r0.left;
        RectF r2 = this.z;
        float r4 = r2.left;
        if (r1 <= r4) goto L7;
        float r3 = (-r1) + r4;
    L14:
        if (Math.round(r0.height()) < Math.round(this.z.height())) goto L21;
        float r5 = r0.top;
        RectF r6 = this.z;
        float r7 = r6.top;
        if (r5 <= r7) goto L18;
        float r8 = (-r5) + r7;
    L23:
        if (r3 == 0.0f) goto L25;
    L26:
        this.C.postTranslate(r3, r8);
        return;
    L25:
        if (r8 != 0.0f) goto L26;
        return;
    L18:
        float r9 = r0.bottom;
        float r10 = r6.bottom;
        if (r9 >= r10) goto L21;
        r8 = (-r9) + r10;
    L21:
        r8 = 0.0f;
        goto L23
    L7:
        float r11 = r0.right;
        float r12 = r2.right;
        if (r11 >= r12) goto L12;
        if (r1 > r4) goto L12;
        r3 = (-r11) + r12;
    L12:
        r3 = 0.0f;
        goto L14
    }

    private float w(int r1, int r2, int r3, int r4, boolean r5) {
        float r6 = r3 / r1;
        float r7 = r4 / r2;
        if (r5 == false) goto L9;
        if (r6 <= r7) goto L10;
        return r6;
    L10:
        return r7;
    L9:
        if (r6 >= r7) goto L10;
        return r6;
    }

    private void x() {
        Drawable r0 = getDrawable();
        if (this.L == false) goto L20;
        if (r0 == null) goto L21;
        this.I = 0;
        this.C = getImageMatrix();
        this.A = r0.getIntrinsicWidth();
        this.B = r0.getIntrinsicHeight();
        int r7 = getWidth();
        int r8 = getHeight();
        this.H = new PointF(r7 / 2, r8 / 2);
        int r1 = getWidth();
        int r2 = getHeight();
        if (r1 == 0) goto L14;
        if (r2 == 0) goto L14;
        int r3 = w0.d(40.0f);
        float r4 = r1;
        float r5 = this.w;
        if (r4 >= (r2 * r5)) goto L12;
        int r6 = r1 - r3;
        int r9 = (int) ((r6 * 1.0f) / r5);
    L13:
        this.u = r6;
        this.v = r9;
        goto L14
    L12:
        r9 = r2 - r3;
        r6 = (int) (r9 * r5);
    L14:
        RectF r10 = this.z;
        PointF r11 = this.H;
        float r12 = r11.x;
        int r13 = this.u;
        r10.left = r12 - (r13 / 2);
        r10.right = r12 + (r13 / 2);
        float r14 = r11.y;
        int r15 = this.v;
        r10.top = r14 - (r15 / 2);
        r10.bottom = r14 + (r15 / 2);
        this.o[0] = r10.width() / 2.0f;
        this.o[1] = this.z.height() / 2.0f;
        float r16 = w(this.A, this.B, this.u, this.v, true);
        this.K = 4.0f * r16;
        if (this.C.isIdentity() == false) goto L17;
        float r17 = Math.max(w(this.A, this.B, r7, r8, false), r16);
        this.C.setScale(r17, r17, this.A / 2, this.B / 2);
        float[] r18 = new float[9];
        this.C.getValues(r18);
        PointF r19 = this.H;
        this.C.postTranslate(r19.x - (r18[2] + ((this.A * r18[0]) / 2.0f)), r19.y - (r18[5] + ((this.B * r18[4]) / 2.0f)));
    L18:
        setImageMatrix(this.C);
        invalidate();
        m.l("ScaleCropImageView", "initImage width=" + this.A + " " + this.B, new Object[0]);
        StringBuilder r20 = new StringBuilder();
        r20.append("minPoint width=");
        r20.append(this.H);
        m.l("ScaleCropImageView", r20.toString(), new Object[0]);
        return;
    L17:
        m.l("ScaleCropImageView", " marix is not empty", new Object[0]);
        goto L18
    L21:
        return;
    }

    private Bitmap y(Bitmap r24, RectF r25, RectF r26, int r27, int r28) {
        if (r26 == null) goto L54;
        if (r24 == null) goto L63;
        m.l("ScaleCropImageView", " CROPBITMAP ==" + r24.getWidth() + " " + r24.getHeight(), new Object[0]);
        StringBuilder r5 = new StringBuilder();
        r5.append(" focusRect ==");
        r5.append(r25);
        r5.append(" ");
        m.l("ScaleCropImageView", r5.toString(), new Object[0]);
        m.l("ScaleCropImageView", " imageMatrixRect ==" + r26 + " ", new Object[0]);
        m.l("ScaleCropImageView", " matrix ==" + u(this.C) + " ", new Object[0]);
        float r6 = u(this.C);
        float r7 = r26.width() / ((float) r24.getWidth());
        if (Math.abs(r6) > 1.0f) goto L58;
        int r8 = (int) ((r25.left - r26.left) / r7);
        int r2 = (int) ((r25.top - r26.top) / r7);
        int r9 = (int) (r25.width() / r7);
        int r0 = (int) (r25.height() / r7);
        if (r8 >= 0) goto L11;
        r8 = 0;
    L11:
        if (r2 >= 0) goto L13;
        int r10 = 0;
    L15:
        if ((r8 + r9) <= r24.getWidth()) goto L18;
        r9 = r24.getWidth() - r8;
    L18:
        if ((r10 + r0) <= r24.getHeight()) goto L60;
        r0 = r24.getHeight() - r10;
    L60:
        Matrix r11 = new Matrix();     // Catch: IllegalArgumentException -> L26 Throwable -> L28
        if (r27 != r9) goto L23;
        if (r28 != r0) goto L23;
    L24:
        return com.yy.base.memoryrecycle.b.d(r24, r8, r10, r9, r0, r11, false);
    L23:
        float r3 = (r27 * 1.0f) / r9;     // Catch: IllegalArgumentException -> L26 Throwable -> L28
        r11.setScale(r3, (r28 * 1.0f) / r0);     // Catch: IllegalArgumentException -> L26 Throwable -> L28
        m.l("ScaleCropImageView", "set scamax " + r3, new Object[0]);     // Catch: IllegalArgumentException -> L26 Throwable -> L28
    L28:
        e = move-exception;
        m.e("NewCropImageView", e);
        return r24;
    L13:
        r10 = r2;
        goto L15
    L58:
        Bitmap r12 = com.yy.base.memoryrecycle.b.d(r24, 0, 0, r24.getWidth(), r24.getHeight(), this.C, true);     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        m.l("ScaleCropImageView", "newMatrixBitmap" + r12.getWidth() + " " + r12.getHeight(), new Object[0]);     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        int r13 = (int) Math.max(0.0f, r25.left - r26.left);     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        int r4 = (int) Math.max(0.0f, r25.top - r26.top);     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        Matrix r14 = new Matrix();     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        float r15 = (float) r27;     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        if (r15 == r25.width()) goto L35;
    L36:
        r14.setScale(r15 / r25.width(), r28 / r25.height());     // Catch: IllegalArgumentException -> L48 Throwable -> L50
    L37:
        Bitmap r16 = com.yy.base.memoryrecycle.b.d(r12, r13, r4, (int) r25.width(), (int) r25.height(), r14, false);     // Catch: IllegalArgumentException -> L48 Throwable -> L50
        if (r16 != r12) goto L56;
    L46:
        m.l("ScaleCropImageView", "sizebitm==" + r16.getWidth() + " " + r16.getHeight(), new Object[0]);     // Catch: IllegalArgumentException -> L42 OutOfMemoryError -> L44
    L53:
        return r16;
    L42:
        e = e;
    L52:
        m.e("NewCropImageView", e);
    L44:
        e = e;
        goto L52
    L56:
        if (r12.isRecycled() == true) goto L46;
        r12.recycle();     // Catch: IllegalArgumentException -> L42 OutOfMemoryError -> L44
        goto L46
    L35:
        if (r28 == r25.height()) goto L37;
    L50:
        e = e;
        r16 = r24;
        goto L52
    L63:
        return null;
    L54:
        return null;
    }

    private float z() {
        float[] r0 = new float[9];
        this.C.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        return this.K / r1;
    }

    public void A(int r6, int r7) {
        if (this.M == false) goto L5;
        return;
    L5:
        this.M = true;
        u.q(new a(this, t(r6, r7), Bitmap.CompressFormat.JPEG, new File(v.a.b(), "bbs_crop_" + System.currentTimeMillis() + ".jpg")));
    }

    public void B(Point r2) {
        A(r2.x, r2.y);
    }

    public float getCropRatio() {
        return this.w;
    }

    public Matrix getCurrentMatrix() {
        return this.C;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        p(r3);
        this.x.setColor(this.q);
        this.x.setStyle(Paint.Style.STROKE);
        this.x.setStrokeWidth(this.r);
        this.x.setAntiAlias(true);
        r3.drawPath(this.y, this.x);
        this.y.reset();
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.L = true;
        x();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        if (this.M == true) goto L57;
        if (getDrawable() == null) goto L57;
        int r0 = r8.getAction() & 255;
        if (r0 != 0) goto L10;
        this.D.set(this.C);
        this.E.set(r8.getX(), r8.getY());
        this.F.set(r8.getX(), r8.getY());
        this.I = 1;
    L54:
        ViewCompat.o0(this);
        return true;
    L10:
        if (r0 != 1) goto L12;
    L52:
        this.I = 0;
        goto L54
    L12:
        if (r0 != 2) goto L14;
        int r1 = this.I;
        if (r1 != 1) goto L31;
        this.C.set(this.D);
        this.C.postTranslate(r8.getX() - this.E.x, r8.getY() - this.E.y);
    L30:
        r();
        setImageMatrix(this.C);
        goto L54
    L31:
        if (r1 != 2) goto L54;
        if (r8.getPointerCount() < 2) goto L54;
        float r9 = D(r8.getX(0), r8.getY(0), r8.getX(1), r8.getY(1));
        if (r9 <= 10.0f) goto L54;
        this.C.set(this.D);
        float r10 = Math.min(r9 / this.f994J, z());
        if (r10 >= 1.0f) goto L50;
        RectF r2 = new RectF(0.0f, 0.0f, this.A, this.B);
        this.C.mapRect(r2);
        float r3 = r2.left;
        RectF r4 = this.z;
        if (r3 < r4.left) goto L45;
        if (r2.right <= r4.right) goto L54;
    L45:
        if (r2.top < r4.top) goto L50;
        if (r2.bottom <= r4.bottom) goto L54;
    L50:
        if (r10 == 0.0f) goto L54;
        Matrix r5 = this.C;
        PointF r6 = this.G;
        r5.postScale(r10, r10, r6.x, r6.y);
        q();
        goto L30
    L14:
        if (r0 == 5) goto L19;
        if (r0 == 6) goto L52;
    L19:
        if (r8.getActionIndex() > 1) goto L54;
        if (r8.getPointerCount() < 2) goto L54;
        this.E.set(r8.getX(0), r8.getY(0));
        this.F.set(r8.getX(1), r8.getY(1));
        PointF r11 = this.G;
        PointF r7 = this.E;
        float r12 = r7.x;
        PointF r13 = this.F;
        r11.set((r12 + r13.x) / 2.0f, (r7.y + r13.y) / 2.0f);
        this.f994J = E(this.E, this.F);
        this.D.set(this.C);
        if (this.f994J <= 10.0f) goto L54;
        this.I = 2;
    L57:
        return super.onTouchEvent(r8);
    }

    public void s(Matrix r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isIdentity() == true) goto L8;
        this.C.set(r2);
        setImageMatrix(this.C);
        invalidate();
        return;
    }

    public void setCropRatio(float r1) {
        this.w = r1;
        x();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        x();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        super.setImageDrawable(r1);
        x();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        x();
    }

    public void setImageSelfRotate(int r1) {
        this.O = r1;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r1) {
        super.setImageURI(r1);
        x();
    }

    public void setMatriRatotion(int r8) {
        if (this.A > 0) goto L5;
    L7:
        m.w("ScaleCropImageView", "IMAGE NOT INIT", new Object[0]);
        return;
    L5:
        if (this.B <= 0) goto L7;
        float r0 = u(this.C);
        this.C.mapPoints(new float[2], new float[]{this.A >> 1, this.B >> 1});
        Matrix r1 = this.C;
        float r9 = r8 - r0;
        PointF r2 = this.H;
        r1.postRotate(r9, r2.x, r2.y);
        setImageMatrix(this.C);
        invalidate();
    }

    public void setOnBitmapSaveCompleteListener(d r1) {
        P = r1;
    }

    public Bitmap t(int r8, int r9) {
        if (r8 <= 0) goto L9;
        if (r9 >= 0) goto L5;
        return null;
    L5:
        if ((getDrawable() instanceof BitmapDrawable) == true) goto L8;
        return null;
    L8:
        return y(((BitmapDrawable) getDrawable()).getBitmap(), this.z, getImageMatrixRect(), r8, r9);
    L9:
        return null;
    }

    public float u(@NonNull Matrix r5) {
        return (float) (-(Math.atan2(v(r5, 1), v(r5, 0)) * 57.29577951308232d));
    }

    protected float v(@NonNull Matrix r2, @IntRange int r3) {
        r2.getValues(this.m);
        return this.m[r3];
    }
}
