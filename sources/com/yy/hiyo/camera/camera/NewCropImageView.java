package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class NewCropImageView extends RecycleImageView {
    private static t M;
    private Matrix A;
    private Matrix B;
    private PointF C;
    private PointF D;
    private PointF E;
    private PointF F;
    private int G;
    private float H;
    private float I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f923J;
    private boolean K;
    private boolean L;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private float t;
    private Style u;
    private Paint v;
    private Path w;
    private RectF x;
    private int y;
    private int z;

    public static final enum Style extends Enum<Style> {
        private static final /* synthetic */ Style[] $VALUES = null;
        public static final Style CIRCLE = null;
        public static final Style RECTANGLE = null;

        static {
            Style r0 = new Style("RECTANGLE", 0);
            RECTANGLE = r0;
            Style r1 = new Style("CIRCLE", 1);
            CIRCLE = r1;
            $VALUES = new Style[]{r0, r1};
        }

        private Style(String r1, int r2) {
            super(r1, r2);
        }

        public static Style valueOf(String r1) {
            return (Style) Enum.valueOf(Style.class, r1);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }
    }

    class a implements Runnable {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ Bitmap.CompressFormat b;
        final /* synthetic */ File c;
        final /* synthetic */ NewCropImageView d;

        a(NewCropImageView r1, Bitmap r2, Bitmap.CompressFormat r3, File r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            NewCropImageView.n(this.d, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ NewCropImageView b;

        b(NewCropImageView r1, File r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NewCropImageView.o() == null) goto L6;
            NewCropImageView.o().b(this.a);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ NewCropImageView b;

        c(NewCropImageView r1, File r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NewCropImageView.o() == null) goto L6;
            NewCropImageView.o().a(this.a);
            return;
        }
    }

    public NewCropImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NewCropImageView(Context r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.m = -1358954496;
        this.n = Color.parseColor("#ffffff");
        this.o = w0.d(2.0f);
        this.p = Color.parseColor("#80FFFFFF");
        this.q = w0.d(1.0f);
        this.t = 1.0f;
        this.u = Style.RECTANGLE;
        this.v = new Paint();
        this.w = new Path();
        this.x = new RectF();
        this.A = new Matrix();
        this.B = new Matrix();
        this.C = new PointF();
        this.D = new PointF();
        this.E = new PointF();
        this.F = new PointF();
        this.G = 0;
        this.H = 1.0f;
        this.I = 4.0f;
        this.f923J = false;
        this.K = false;
        this.L = false;
        setScaleType(ImageView.ScaleType.MATRIX);
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.cropRatio});
        float r1 = r7.getFloat(0, -1.0f);
        if (r1 != (-1.0f)) goto L9;
        String r8 = r7.getString(0);
        if (r8 == null) goto L10;
        String[] r9 = r8.split(":");
        this.t = Float.parseFloat(r9[0]) / Float.parseFloat(r9[1]);     // Catch: Exception -> L12
    L10:
        r7.recycle();
        return;
    L9:
        this.t = r1;
        goto L10
    }

    private float A(PointF r3, PointF r4) {
        return z(r3.x, r3.y, r4.x, r4.y);
    }

    private RectF getImageMatrixRect() {
        RectF r0 = new RectF();
        r0.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        this.A.mapRect(r0);
        return r0;
    }

    static /* synthetic */ void n(NewCropImageView r0, Bitmap r1, Bitmap.CompressFormat r2, File r3) {
        r0.y(r1, r2, r3);
    }

    static /* synthetic */ t o() {
        return M;
    }

    private void p(Canvas r7) {
        Style r0 = Style.RECTANGLE;
        Style r1 = this.u;
        if (r0 != r1) goto L7;
        this.w.addRect(this.x, Path.Direction.CCW);
    L5:
        r7.save();
        r7.clipRect(0, 0, getWidth(), getHeight());
        r7.clipPath(this.w, Region.Op.DIFFERENCE);
        r7.drawColor(this.m);
        r7.restore();
        return;
    L7:
        if (Style.CIRCLE != r1) goto L10;
        RectF r2 = this.x;
        float r3 = Math.min((r2.right - r2.left) / 2.0f, (r2.bottom - r2.top) / 2.0f);
        Path r4 = this.w;
        PointF r5 = this.F;
        r4.addCircle(r5.x, r5.y, r3, Path.Direction.CCW);
        goto L5
    }

    private void q() {
        float[] r0 = new float[9];
        this.A.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        float r2 = t(this.y, this.z, this.r, this.s, true);
        float r3 = 4.0f * r2;
        this.I = r3;
        if (r1 >= r2) goto L6;
        float r4 = r2 / r1;
        this.A.postScale(r4, r4);
        return;
    L6:
        if (r1 <= r3) goto L10;
        float r5 = r3 / r1;
        this.A.postScale(r5, r5);
        return;
    }

    private void r() {
        float r3 = 0.0f;
        RectF r0 = new RectF(0.0f, 0.0f, this.y, this.z);
        this.A.mapRect(r0);
        float r1 = r0.left;
        RectF r2 = this.x;
        float r4 = r2.left;
        if (r1 <= r4) goto L5;
    L4:
        float r5 = (-r1) + r4;
    L9:
        float r6 = r0.top;
        float r7 = r2.top;
        if (r6 <= r7) goto L12;
        r3 = (-r6) + r7;
    L15:
        com.yy.base.logger.m.l("NewCropImageView", "fixTranslation, imageRect:%s, matrix:%s", new Object[]{r0, this.A});
        this.A.postTranslate(r5, r3);
        return;
    L12:
        float r8 = r0.bottom;
        float r9 = r2.bottom;
        if (r8 >= r9) goto L15;
        r3 = (-r8) + r9;
        goto L15
    L5:
        r1 = r0.right;
        r4 = r2.right;
        if (r1 < r4) goto L4;
        r5 = 0.0f;
        goto L9
    }

    private float t(int r1, int r2, int r3, int r4, boolean r5) {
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

    private void u() {
        Drawable r0 = getDrawable();
        if (this.f923J == false) goto L22;
        if (r0 == null) goto L23;
        this.G = 0;
        this.A = getImageMatrix();
        this.y = r0.getIntrinsicWidth();
        this.z = r0.getIntrinsicHeight();
        int r5 = getWidth();
        int r6 = getHeight();
        this.F = new PointF(r5 / 2, r6 / 2);
        int r1 = getWidth();
        int r2 = getHeight();
        if (r1 == 0) goto L15;
        if (r2 == 0) goto L15;
        int r3 = w0.d(40.0f);
        float r4 = r1;
        float r7 = this.t;
        if (r4 >= (r2 * r7)) goto L12;
        int r8 = r1 - r3;
        int r9 = (int) ((r8 * 1.0f) / r7);
    L13:
        this.r = r8;
        this.s = r9;
        goto L15
    L12:
        r9 = r2 - r3;
        r8 = (int) (r9 * r7);
    L15:
        if (this.u != Style.CIRCLE) goto L17;
        int r10 = Math.min(this.r, this.s);
        this.r = r10;
        this.s = r10;
    L17:
        RectF r11 = this.x;
        PointF r12 = this.F;
        float r13 = r12.x;
        int r14 = this.r;
        r11.left = r13 - (r14 / 2);
        r11.right = r13 + (r14 / 2);
        float r15 = r12.y;
        int r16 = this.s;
        r11.top = r15 - (r16 / 2);
        r11.bottom = r15 + (r16 / 2);
        float r17 = t(this.y, this.z, r14, r16, true);
        this.I = 4.0f * r17;
        float r18 = t(this.y, this.z, r5, r6, false);
        if (r18 <= r17) goto L20;
        r17 = r18;
    L20:
        this.A.setScale(r17, r17, this.y / 2, this.z / 2);
        float[] r19 = new float[9];
        this.A.getValues(r19);
        PointF r20 = this.F;
        this.A.postTranslate(r20.x - (r19[2] + ((this.y * r19[0]) / 2.0f)), r20.y - (r19[5] + ((this.z * r19[4]) / 2.0f)));
        setImageMatrix(this.A);
        invalidate();
        com.yy.base.logger.m.l("NewCropImageView", "initImage, mFocusRect:%s, matrix:%s", new Object[]{this.x, this.A});
        return;
    L23:
        return;
    }

    private Bitmap v(Bitmap r6, RectF r7, RectF r8, int r9, int r10) {
        if (r8 == null) goto L29;
        if (r6 == null) goto L36;
        float r1 = r8.width() / r6.getWidth();
        int r2 = (int) ((r7.left - r8.left) / r1);
        int r11 = (int) ((r7.top - r8.top) / r1);
        int r3 = (int) (r7.width() / r1);
        int r12 = (int) (r7.height() / r1);
        if (r2 >= 0) goto L9;
        r2 = 0;
    L9:
        if (r11 >= 0) goto L12;
        r11 = 0;
    L12:
        if ((r2 + r3) <= r6.getWidth()) goto L15;
        r3 = r6.getWidth() - r2;
    L15:
        if ((r11 + r12) <= r6.getHeight()) goto L31;
        r12 = r6.getHeight() - r11;
    L31:
        Bitmap r13 = com.yy.base.memoryrecycle.b.c(r6, r2, r11, r3, r12);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        if (r9 != r3) goto L20;
        if (r10 != r12) goto L20;
        return r13;
    L20:
        r6 = com.yy.base.memoryrecycle.b.f(r13, r9, r10, true);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        if (this.u != Style.CIRCLE) goto L34;
        int r14 = Math.min(r9, r10);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        int r15 = r14 / 2;     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        Bitmap r16 = com.yy.base.memoryrecycle.b.a(r14, r14, Bitmap.Config.ARGB_8888);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        Canvas r4 = new Canvas(r16);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        Shader.TileMode r5 = Shader.TileMode.CLAMP;     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        BitmapShader r17 = new BitmapShader(r6, r5, r5);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        Paint r18 = new Paint();     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        r18.setShader(r17);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        r4.drawCircle(r9 / 2.0f, r10 / 2.0f, r15, r18);     // Catch: IllegalArgumentException -> L24 Throwable -> L26
        return r16;
    L34:
        return r6;
    L26:
        e = move-exception;
        com.yy.base.logger.m.e("NewCropImageView", e);
        return r6;
    L36:
        return null;
    L29:
        return null;
    }

    private float w() {
        float[] r0 = new float[9];
        this.A.getValues(r0);
        float r1 = Math.abs(r0[0]) + Math.abs(r0[1]);
        return this.I / r1;
    }

    private void y(Bitmap r4, Bitmap.CompressFormat r5, File r6) {
        OutputStream r0 = null;
        r0 = getContext().getContentResolver().openOutputStream(Uri.fromFile(r6));     // Catch: Throwable -> L10 IOException -> L12
        if (r0 == null) goto L6;
        r4.compress(r5, 100, r0);     // Catch: Throwable -> L10 IOException -> L12
    L6:
        com.yy.base.taskexecutor.u.W(new b(this, r6));     // Catch: Throwable -> L10 IOException -> L12
        if (r0 == null) goto L19;
        r0.close();     // Catch: IOException -> L17
    L19:
        this.K = false;
        r4.recycle();
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        com.yy.base.taskexecutor.u.W(new c(this, r6));     // Catch: Throwable -> L10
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

    private float z(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r3;
        float r6 = r2 - r4;
        return (float) Math.sqrt((r5 * r5) + (r6 * r6));
    }

    public float getCropRatio() {
        return this.t;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r11) {
        super.onDraw(r11);
        p(r11);
        this.v.setColor(this.n);
        this.v.setStyle(Paint.Style.STROKE);
        this.v.setStrokeWidth(this.o);
        this.v.setAntiAlias(true);
        r11.drawPath(this.w, this.v);
        this.w.reset();
        this.v.setColor(this.p);
        this.v.setStrokeWidth(this.q);
        int r0 = this.r;
        RectF r2 = this.x;
        float r3 = r2.left;
        r11.drawLine((r0 / 3) + r3, r2.top, (r0 / 3) + r3, r2.bottom, this.v);
        int r1 = this.r;
        RectF r4 = this.x;
        float r5 = r4.left;
        r11.drawLine(((r1 / 3) * 2) + r5, r4.top, ((r1 / 3) * 2) + r5, r4.bottom, this.v);
        RectF r6 = this.x;
        float r7 = r6.left;
        int r8 = this.s;
        float r9 = r6.top;
        r11.drawLine(r7, (r8 / 3) + r9, r6.right, (r8 / 3) + r9, this.v);
        RectF r10 = this.x;
        float r12 = r10.left;
        int r13 = this.s;
        float r14 = r10.top;
        r11.drawLine(r12, ((r13 / 3) * 2) + r14, r10.right, ((r13 / 3) * 2) + r14, this.v);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.f923J = true;
        u();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r8) {
        if (this.K == true) goto L57;
        if (getDrawable() == null) goto L57;
        int r0 = r8.getAction() & 255;
        if (r0 != 0) goto L10;
        this.B.set(this.A);
        this.C.set(r8.getX(), r8.getY());
        this.D.set(r8.getX(), r8.getY());
        this.G = 1;
    L54:
        ViewCompat.o0(this);
        return true;
    L10:
        if (r0 != 1) goto L12;
    L52:
        this.G = 0;
        goto L54
    L12:
        if (r0 != 2) goto L14;
        int r1 = this.G;
        if (r1 != 1) goto L31;
        this.A.set(this.B);
        this.A.postTranslate(r8.getX() - this.C.x, r8.getY() - this.C.y);
    L30:
        r();
        setImageMatrix(this.A);
        goto L54
    L31:
        if (r1 != 2) goto L54;
        if (r8.getPointerCount() < 2) goto L54;
        float r9 = z(r8.getX(0), r8.getY(0), r8.getX(1), r8.getY(1));
        if (r9 <= 10.0f) goto L54;
        this.A.set(this.B);
        float r10 = Math.min(r9 / this.H, w());
        if (r10 >= 1.0f) goto L50;
        RectF r2 = new RectF(0.0f, 0.0f, this.y, this.z);
        this.A.mapRect(r2);
        float r3 = r2.left;
        RectF r4 = this.x;
        if (r3 < r4.left) goto L45;
        if (r2.right <= r4.right) goto L54;
    L45:
        if (r2.top < r4.top) goto L50;
        if (r2.bottom <= r4.bottom) goto L54;
    L50:
        if (r10 == 0.0f) goto L54;
        Matrix r5 = this.A;
        PointF r6 = this.E;
        r5.postScale(r10, r10, r6.x, r6.y);
        q();
        goto L30
    L14:
        if (r0 == 5) goto L19;
        if (r0 == 6) goto L52;
    L19:
        if (r8.getActionIndex() > 1) goto L54;
        if (r8.getPointerCount() < 2) goto L54;
        this.C.set(r8.getX(0), r8.getY(0));
        this.D.set(r8.getX(1), r8.getY(1));
        PointF r11 = this.E;
        PointF r7 = this.C;
        float r12 = r7.x;
        PointF r13 = this.D;
        r11.set((r12 + r13.x) / 2.0f, (r7.y + r13.y) / 2.0f);
        this.H = A(this.C, this.D);
        this.B.set(this.A);
        if (this.H <= 10.0f) goto L54;
        this.G = 2;
    L57:
        return super.onTouchEvent(r8);
    }

    public Bitmap s(int r8, int r9) {
        if (r8 <= 0) goto L9;
        if (r9 >= 0) goto L5;
        return null;
    L5:
        if ((getDrawable() instanceof BitmapDrawable) == true) goto L8;
        return null;
    L8:
        return v(((BitmapDrawable) getDrawable()).getBitmap(), this.x, getImageMatrixRect(), r8, r9);
    L9:
        return null;
    }

    public void setCropRatio(float r1) {
        this.t = r1;
        u();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        u();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        super.setImageDrawable(r1);
        u();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        u();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri r1) {
        super.setImageURI(r1);
        u();
    }

    public void setOnBitmapSaveCompleteListener(t r1) {
        M = r1;
    }

    public void x(int r6, int r7) {
        if (this.K == false) goto L5;
        return;
    L5:
        this.K = true;
        Bitmap r8 = s(r6, r7);
        Bitmap.CompressFormat r9 = Bitmap.CompressFormat.JPEG;
        if (this.u != Style.CIRCLE) goto L8;
        r9 = Bitmap.CompressFormat.PNG;
        String r0 = ".png";
    L9:
        com.yy.base.taskexecutor.u.q(new a(this, r8, r9, w1.b0(getContext(), com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis() + r0)));
        return;
    L8:
        r0 = ".jpg";
        goto L9
    }
}
