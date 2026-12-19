package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.res.m;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.vectordrawable.graphics.drawable.g {
    static final PorterDuff.Mode l = null;
    private C0093h b;
    private PorterDuffColorFilter c;
    private ColorFilter d;
    private boolean f;
    private boolean g;
    private Drawable.ConstantState h;
    private final float[] i;
    private final Matrix j;
    private final Rect k;

    static /* synthetic */ class a {
    }

    private static class b extends f {
        b() {
        }

        b(b r1) {
            super(r1);
        }

        private void f(TypedArray r4, XmlPullParser r5) {
            String r1 = r4.getString(0);
            if (r1 == null) goto L5;
            this.b = r1;
        L5:
            String r2 = r4.getString(1);
            if (r2 == null) goto L8;
            this.a = androidx.core.graphics.h.d(r2);
        L8:
            this.c = m.g(r4, r5, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public boolean c() {
            return true;
        }

        public void e(Resources r2, AttributeSet r3, Resources.Theme r4, XmlPullParser r5) {
            if (m.j(r5, "pathData") == true) goto L5;
            return;
        L5:
            TypedArray r6 = m.k(r2, r4, r3, androidx.vectordrawable.graphics.drawable.a.d);
            f(r6, r5);
            r6.recycle();
        }
    }

    private static class c extends f {
        private int[] e;
        androidx.core.content.res.d f;
        float g;
        androidx.core.content.res.d h;
        float i;
        float j;
        float k;
        float l;
        float m;
        Paint.Cap n;
        Paint.Join o;
        float p;

        c() {
            this.i = 1.0f;
            this.j = 1.0f;
            this.l = 1.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        c(c r2) {
            super(r2);
            this.i = 1.0f;
            this.j = 1.0f;
            this.l = 1.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.e = r2.e;
            this.f = r2.f;
            this.g = r2.g;
            this.i = r2.i;
            this.h = r2.h;
            this.c = r2.c;
            this.j = r2.j;
            this.k = r2.k;
            this.l = r2.l;
            this.m = r2.m;
            this.n = r2.n;
            this.o = r2.o;
            this.p = r2.p;
        }

        private Paint.Cap e(int r2, Paint.Cap r3) {
            if (r2 == 0) goto L13;
            if (r2 == 1) goto L11;
            if (r2 == 2) goto L9;
            return r3;
        L9:
            return Paint.Cap.SQUARE;
        L11:
            return Paint.Cap.ROUND;
        L13:
            return Paint.Cap.BUTT;
        }

        private Paint.Join f(int r2, Paint.Join r3) {
            if (r2 == 0) goto L13;
            if (r2 == 1) goto L11;
            if (r2 == 2) goto L9;
            return r3;
        L9:
            return Paint.Join.BEVEL;
        L11:
            return Paint.Join.ROUND;
        L13:
            return Paint.Join.MITER;
        }

        private void h(TypedArray r8, XmlPullParser r9, Resources.Theme r10) {
            this.e = null;
            if (m.j(r9, "pathData") == true) goto L5;
            return;
        L5:
            String r0 = r8.getString(0);
            if (r0 == null) goto L8;
            this.b = r0;
        L8:
            String r1 = r8.getString(2);
            if (r1 == null) goto L11;
            this.a = androidx.core.graphics.h.d(r1);
        L11:
            this.h = m.e(r8, r9, r10, "fillColor", 1, 0);
            this.j = m.f(r8, r9, "fillAlpha", 12, this.j);
            this.n = e(m.g(r8, r9, "strokeLineCap", 8, -1), this.n);
            this.o = f(m.g(r8, r9, "strokeLineJoin", 9, -1), this.o);
            this.p = m.f(r8, r9, "strokeMiterLimit", 10, this.p);
            this.f = m.e(r8, r9, r10, "strokeColor", 3, 0);
            this.i = m.f(r8, r9, "strokeAlpha", 11, this.i);
            this.g = m.f(r8, r9, "strokeWidth", 4, this.g);
            this.l = m.f(r8, r9, "trimPathEnd", 6, this.l);
            this.m = m.f(r8, r9, "trimPathOffset", 7, this.m);
            this.k = m.f(r8, r9, "trimPathStart", 5, this.k);
            this.c = m.g(r8, r9, "fillType", 13, this.c);
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            if (this.h.i() == false) goto L5;
        L8:
            return true;
        L5:
            if (this.f.i() == true) goto L8;
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] r3) {
            boolean r0 = this.h.j(r3);
            return this.f.j(r3) | r0;
        }

        public void g(Resources r2, AttributeSet r3, Resources.Theme r4, XmlPullParser r5) {
            TypedArray r6 = m.k(r2, r4, r3, androidx.vectordrawable.graphics.drawable.a.c);
            h(r6, r5, r4);
            r6.recycle();
        }

        float getFillAlpha() {
            return this.j;
        }

        @ColorInt
        int getFillColor() {
            return this.h.e();
        }

        float getStrokeAlpha() {
            return this.i;
        }

        @ColorInt
        int getStrokeColor() {
            return this.f.e();
        }

        float getStrokeWidth() {
            return this.g;
        }

        float getTrimPathEnd() {
            return this.l;
        }

        float getTrimPathOffset() {
            return this.m;
        }

        float getTrimPathStart() {
            return this.k;
        }

        void setFillAlpha(float r1) {
            this.j = r1;
        }

        void setFillColor(int r2) {
            this.h.k(r2);
        }

        void setStrokeAlpha(float r1) {
            this.i = r1;
        }

        void setStrokeColor(int r2) {
            this.f.k(r2);
        }

        void setStrokeWidth(float r1) {
            this.g = r1;
        }

        void setTrimPathEnd(float r1) {
            this.l = r1;
        }

        void setTrimPathOffset(float r1) {
            this.m = r1;
        }

        void setTrimPathStart(float r1) {
            this.k = r1;
        }
    }

    private static class d extends e {
        final Matrix a;
        final ArrayList<e> b;
        float c;
        private float d;
        private float e;
        private float f;
        private float g;
        private float h;
        private float i;
        final Matrix j;
        int k;
        private int[] l;
        private String m;

        public d() {
            super(null);
            this.a = new Matrix();
            this.b = new ArrayList();
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }

        public d(d r5, androidx.collection.a<String, Object> r6) {
            super(null);
            this.a = new Matrix();
            this.b = new ArrayList();
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix r1 = new Matrix();
            this.j = r1;
            this.m = null;
            this.c = r5.c;
            this.d = r5.d;
            this.e = r5.e;
            this.f = r5.f;
            this.g = r5.g;
            this.h = r5.h;
            this.i = r5.i;
            this.l = r5.l;
            String r0 = r5.m;
            this.m = r0;
            this.k = r5.k;
            if (r0 == null) goto L5;
            r6.put(r0, this);
        L5:
            r1.set(r5.j);
            ArrayList<e> r7 = r5.b;
            int r2 = 0;
        L7:
            if (r2 >= r7.size()) goto L23;
            e r3 = r7.get(r2);
            if ((r3 instanceof d) == false) goto L12;
            this.b.add(new d((d) r3, r6));
        L20:
            r2 = r2 + 1;
            goto L7
        L12:
            if ((r3 instanceof c) == false) goto L15;
            f r4 = new c((c) r3);
        L17:
            this.b.add(r4);
            String r8 = r4.b;
            if (r8 == null) goto L20;
            r6.put(r8, r4);
            goto L20
        L15:
            if ((r3 instanceof b) == false) goto L22;
            r4 = new b((b) r3);
            goto L17
        L22:
            throw new IllegalStateException("Unknown object in the tree!");
        }

        private void d() {
            this.j.reset();
            this.j.postTranslate(-this.d, -this.e);
            this.j.postScale(this.f, this.g);
            this.j.postRotate(this.c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.d, this.i + this.e);
        }

        private void e(TypedArray r4, XmlPullParser r5) {
            this.l = null;
            this.c = m.f(r4, r5, "rotation", 5, this.c);
            this.d = r4.getFloat(1, this.d);
            this.e = r4.getFloat(2, this.e);
            this.f = m.f(r4, r5, "scaleX", 3, this.f);
            this.g = m.f(r4, r5, "scaleY", 4, this.g);
            this.h = m.f(r4, r5, "translateX", 6, this.h);
            this.i = m.f(r4, r5, "translateY", 7, this.i);
            String r6 = r4.getString(0);
            if (r6 == null) goto L5;
            this.m = r6;
        L5:
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            int r1 = 0;
        L4:
            if (r1 >= this.b.size()) goto L10;
            if (this.b.get(r1).a() == true) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return true;
        L10:
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] r4) {
            int r0 = 0;
            boolean r1 = false;
        L4:
            if (r0 >= this.b.size()) goto L6;
            r1 = r1 | this.b.get(r0).b(r4);
            r0 = r0 + 1;
            goto L4
        L6:
            return r1;
        }

        public void c(Resources r2, AttributeSet r3, Resources.Theme r4, XmlPullParser r5) {
            TypedArray r6 = m.k(r2, r4, r3, androidx.vectordrawable.graphics.drawable.a.b);
            e(r6, r5);
            r6.recycle();
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.d;
        }

        public float getPivotY() {
            return this.e;
        }

        public float getRotation() {
            return this.c;
        }

        public float getScaleX() {
            return this.f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float r2) {
            if (r2 == this.d) goto L6;
            this.d = r2;
            d();
            return;
        }

        public void setPivotY(float r2) {
            if (r2 == this.e) goto L6;
            this.e = r2;
            d();
            return;
        }

        public void setRotation(float r2) {
            if (r2 == this.c) goto L6;
            this.c = r2;
            d();
            return;
        }

        public void setScaleX(float r2) {
            if (r2 == this.f) goto L6;
            this.f = r2;
            d();
            return;
        }

        public void setScaleY(float r2) {
            if (r2 == this.g) goto L6;
            this.g = r2;
            d();
            return;
        }

        public void setTranslateX(float r2) {
            if (r2 == this.h) goto L6;
            this.h = r2;
            d();
            return;
        }

        public void setTranslateY(float r2) {
            if (r2 == this.i) goto L6;
            this.i = r2;
            d();
            return;
        }
    }

    private static abstract class e {
        private e() {
        }

        /* synthetic */ e(a r1) {
            this();
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] r1) {
            return false;
        }
    }

    private static abstract class f extends e {
        protected androidx.core.graphics.h.b[] a;
        String b;
        int c;
        int d;

        public f() {
            super(null);
        }

        public f(f r2) {
            super(null);
            this.b = r2.b;
            this.d = r2.d;
            this.a = androidx.core.graphics.h.f(r2.a);
        }

        public boolean c() {
            return false;
        }

        public void d(Path r2) {
            r2.reset();
            androidx.core.graphics.h.b[] r0 = this.a;
            if (r0 == null) goto L6;
            androidx.core.graphics.h.b.e(r0, r2);
            return;
        }

        public androidx.core.graphics.h.b[] getPathData() {
            return this.a;
        }

        public String getPathName() {
            return this.b;
        }

        public void setPathData(androidx.core.graphics.h.b[] r2) {
            if (androidx.core.graphics.h.b(this.a, r2) == true) goto L5;
            this.a = androidx.core.graphics.h.f(r2);
            return;
        L5:
            androidx.core.graphics.h.j(this.a, r2);
        }
    }

    private static class g {
        private static final Matrix q = null;
        private final Path a;
        private final Path b;
        private final Matrix c;
        Paint d;
        Paint e;
        private PathMeasure f;
        private int g;
        final d h;
        float i;
        float j;
        float k;
        float l;
        int m;
        String n;
        Boolean o;
        final androidx.collection.a<String, Object> p;

        static {
            q = new Matrix();
        }

        public g() {
            this.c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new androidx.collection.a();
            this.h = new d();
            this.a = new Path();
            this.b = new Path();
        }

        public g(g r4) {
            this.c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            androidx.collection.a<String, Object> r0 = new androidx.collection.a();
            this.p = r0;
            this.h = new d(r4.h, r0);
            this.a = new Path(r4.a);
            this.b = new Path(r4.b);
            this.i = r4.i;
            this.j = r4.j;
            this.k = r4.k;
            this.l = r4.l;
            this.g = r4.g;
            this.m = r4.m;
            this.n = r4.n;
            String r1 = r4.n;
            if (r1 == null) goto L5;
            r0.put(r1, this);
        L5:
            this.o = r4.o;
        }

        private static float a(float r0, float r1, float r2, float r3) {
            return (r0 * r3) - (r1 * r2);
        }

        private void c(d r10, Matrix r11, Canvas r12, int r13, int r14, ColorFilter r15) {
            r10.a.set(r11);
            r10.a.preConcat(r10.j);
            r12.save();
            int r16 = 0;
        L4:
            if (r16 >= r10.b.size()) goto L12;
            e r0 = r10.b.get(r16);
            if ((r0 instanceof d) == false) goto L9;
            c((d) r0, r10.a, r12, r13, r14, r15);
        L11:
            r16 = r16 + 1;
            goto L4
        L9:
            if ((r0 instanceof f) == false) goto L11;
            d(r10, (f) r0, r12, r13, r14, r15);
            goto L11
        L12:
            r12.restore();
        }

        private void d(d r8, f r9, Canvas r10, int r11, int r12, ColorFilter r13) {
            float r14 = r11 / this.k;
            float r15 = r12 / this.l;
            float r0 = Math.min(r14, r15);
            Matrix r16 = r8.a;
            this.c.set(r16);
            this.c.postScale(r14, r15);
            float r17 = e(r16);
            if (r17 != 0.0f) goto L5;
            return;
        L5:
            r9.d(this.a);
            Path r18 = this.a;
            this.b.reset();
            if (r9.c() == false) goto L12;
            Path r19 = this.b;
            if (r9.c != 0) goto L10;
            Path.FillType r20 = Path.FillType.WINDING;
        L11:
            r19.setFillType(r20);
            this.b.addPath(r18, this.c);
            r10.clipPath(this.b);
            return;
        L10:
            r20 = Path.FillType.EVEN_ODD;
            goto L11
        L12:
            c r21 = (c) r9;
            float r1 = r21.k;
            if (r1 == 0.0f) goto L15;
        L16:
            float r4 = r21.m;
            float r2 = (r1 + r4) % 1.0f;
            float r5 = (r21.l + r4) % 1.0f;
            if (this.f != null) goto L19;
            this.f = new PathMeasure();
        L19:
            this.f.setPath(this.a, false);
            float r3 = this.f.getLength();
            float r6 = r2 * r3;
            float r7 = r5 * r3;
            r18.reset();
            if (r6 <= r7) goto L22;
            this.f.getSegment(r6, r3, r18, true);
            this.f.getSegment(0.0f, r7, r18, true);
        L23:
            r18.rLineTo(0.0f, 0.0f);
        L24:
            this.b.addPath(r18, this.c);
            if (r21.h.l() == false) goto L39;
            androidx.core.content.res.d r110 = r21.h;
            if (this.e != null) goto L29;
            Paint r22 = new Paint(1);
            this.e = r22;
            r22.setStyle(Paint.Style.FILL);
        L29:
            Paint r23 = this.e;
            if (r110.h() == false) goto L32;
            Shader r111 = r110.f();
            r111.setLocalMatrix(this.c);
            r23.setShader(r111);
            r23.setAlpha(Math.round(r21.j * 255.0f));
        L33:
            r23.setColorFilter(r13);
            Path r112 = this.b;
            if (r21.c != 0) goto L36;
            Path.FillType r24 = Path.FillType.WINDING;
        L37:
            r112.setFillType(r24);
            r10.drawPath(this.b, r23);
            goto L39
        L36:
            r24 = Path.FillType.EVEN_ODD;
            goto L37
        L32:
            r23.setShader(null);
            r23.setAlpha(255);
            r23.setColor(h.a(r110.e(), r21.j));
        L39:
            if (r21.f.l() == false) goto L56;
            androidx.core.content.res.d r113 = r21.f;
            if (this.d != null) goto L43;
            Paint r25 = new Paint(1);
            this.d = r25;
            r25.setStyle(Paint.Style.STROKE);
        L43:
            Paint r26 = this.d;
            Paint.Join r27 = r21.o;
            if (r27 == null) goto L46;
            r26.setStrokeJoin(r27);
        L46:
            Paint.Cap r28 = r21.n;
            if (r28 == null) goto L49;
            r26.setStrokeCap(r28);
        L49:
            r26.setStrokeMiter(r21.p);
            if (r113.h() == false) goto L52;
            Shader r114 = r113.f();
            r114.setLocalMatrix(this.c);
            r26.setShader(r114);
            r26.setAlpha(Math.round(r21.i * 255.0f));
        L53:
            r26.setColorFilter(r13);
            r26.setStrokeWidth(r21.g * (r0 * r17));
            r10.drawPath(this.b, r26);
            return;
        L52:
            r26.setShader(null);
            r26.setAlpha(255);
            r26.setColor(h.a(r113.e(), r21.i));
            goto L53
        L56:
            return;
        L22:
            this.f.getSegment(r6, r7, r18, true);
            goto L23
        L15:
            if (r21.l == 1.0f) goto L24;
            goto L16
        }

        private float e(Matrix r10) {
            float[] r0 = {0.0f, 1.0f, 1.0f, 0.0f};
            r10.mapVectors(r0);
            float r1 = (float) Math.hypot(r0[0], r0[1]);
            float r4 = (float) Math.hypot(r0[2], r0[3]);
            float r11 = a(r0[0], r0[1], r0[2], r0[3]);
            float r2 = Math.max(r1, r4);
            if (r2 > 0.0f) goto L5;
            return 0.0f;
        L5:
            return Math.abs(r11) / r2;
        }

        public void b(Canvas r8, int r9, int r10, ColorFilter r11) {
            c(this.h, q, r8, r9, r10, r11);
        }

        public boolean f() {
            if (this.o != null) goto L6;
            this.o = Boolean.valueOf(this.h.a());
        L6:
            return this.o.booleanValue();
        }

        public boolean g(int[] r2) {
            return this.h.b(r2);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float r2) {
            setRootAlpha((int) (r2 * 255.0f));
        }

        public void setRootAlpha(int r1) {
            this.m = r1;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.h$h, reason: collision with other inner class name */
    private static class C0093h extends Drawable.ConstantState {
        int a;
        g b;
        ColorStateList c;
        PorterDuff.Mode d;
        boolean e;
        Bitmap f;
        ColorStateList g;
        PorterDuff.Mode h;
        int i;
        boolean j;
        boolean k;
        Paint l;

        public C0093h() {
            this.d = h.l;
            this.b = new g();
        }

        public C0093h(C0093h r4) {
            this.d = h.l;
            if (r4 == null) goto L12;
            this.a = r4.a;
            g r0 = new g(r4.b);
            this.b = r0;
            if (r4.b.e == null) goto L8;
            r0.e = new Paint(r4.b.e);
        L8:
            if (r4.b.d == null) goto L10;
            g r1 = this.b;
            r1.d = new Paint(r4.b.d);
        L10:
            this.c = r4.c;
            this.d = r4.d;
            this.e = r4.e;
            return;
        }

        public boolean a(int r2, int r3) {
            if (r2 == this.f.getWidth()) goto L5;
            return false;
        L5:
            if (r3 != this.f.getHeight()) goto L10;
            return true;
        L10:
            return false;
        }

        public boolean b() {
            if (this.k == false) goto L5;
            return false;
        L5:
            if (this.g == this.c) goto L7;
            return false;
        L7:
            if (this.h == this.d) goto L9;
            return false;
        L9:
            if (this.j == this.e) goto L11;
            return false;
        L11:
            if (this.i != this.b.getRootAlpha()) goto L19;
            return true;
        L19:
            return false;
        }

        public void c(int r2, int r3) {
            if (this.f != null) goto L5;
        L6:
            this.f = Bitmap.createBitmap(r2, r3, Bitmap.Config.ARGB_8888);
            this.k = true;
            return;
        L5:
            if (a(r2, r3) == false) goto L6;
        }

        public void d(Canvas r3, ColorFilter r4, Rect r5) {
            Paint r6 = e(r4);
            r3.drawBitmap(this.f, null, r5, r6);
        }

        public Paint e(ColorFilter r3) {
            if (f() == true) goto L8;
            if (r3 != null) goto L8;
            return null;
        L8:
            if (this.l != null) goto L10;
            Paint r0 = new Paint();
            this.l = r0;
            r0.setFilterBitmap(true);
        L10:
            this.l.setAlpha(this.b.getRootAlpha());
            this.l.setColorFilter(r3);
            return this.l;
        }

        public boolean f() {
            if (this.b.getRootAlpha() >= 255) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean g() {
            return this.b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a;
        }

        public boolean h(int[] r2) {
            boolean r3 = this.b.g(r2);
            this.k |= r3;
            return r3;
        }

        public void i() {
            this.g = this.c;
            this.h = this.d;
            this.i = this.b.getRootAlpha();
            this.j = this.e;
            this.k = false;
        }

        public void j(int r4, int r5) {
            this.f.eraseColor(0);
            Canvas r0 = new Canvas(this.f);
            this.b.b(r0, r4, r5, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return new h(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable(Resources r1) {
            return new h(this);
        }
    }

    @RequiresApi
    private static class i extends Drawable.ConstantState {
        private final Drawable.ConstantState a;

        public i(Drawable.ConstantState r1) {
            this.a = r1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h r0 = new h();
            r0.a = (VectorDrawable) this.a.newDrawable();
            return r0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3) {
            h r0 = new h();
            r0.a = (VectorDrawable) this.a.newDrawable(r3);
            return r0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources r3, Resources.Theme r4) {
            h r0 = new h();
            r0.a = (VectorDrawable) this.a.newDrawable(r3, r4);
            return r0;
        }
    }

    static {
        l = PorterDuff.Mode.SRC_IN;
    }

    h() {
        this.g = true;
        this.i = new float[9];
        this.j = new Matrix();
        this.k = new Rect();
        this.b = new C0093h();
    }

    h(@NonNull C0093h r3) {
        this.g = true;
        this.i = new float[9];
        this.j = new Matrix();
        this.k = new Rect();
        this.b = r3;
        this.c = j(this.c, r3.c, r3.d);
    }

    static int a(int r2, float r3) {
        return (r2 & 16777215) | (((int) (Color.alpha(r2) * r3)) << 24);
    }

    @Nullable
    public static h b(@NonNull Resources r6, @DrawableRes int r7, @Nullable Resources.Theme r8) {
        if (Build.VERSION.SDK_INT < 24) goto L22;
        h r0 = new h();
        r0.a = androidx.core.content.res.g.e(r6, r7, r8);
        r0.h = new i(r0.a.getConstantState());
        return r0;
    L22:
        XmlResourceParser r9 = r6.getXml(r7);     // Catch: Throwable -> L17 XmlPullParserException -> L19
        AttributeSet r2 = Xml.asAttributeSet(r9);     // Catch: Throwable -> L17 XmlPullParserException -> L19
    L7:
        int r3 = r9.next();     // Catch: Throwable -> L17 XmlPullParserException -> L19
        if (r3 == 2) goto L12;
        if (r3 != 1) goto L7;
    L12:
        if (r3 != 2) goto L16;
        return c(r6, r9, r2, r8);
    L16:
        throw new XmlPullParserException("No start tag found");     // Catch: Throwable -> L17 XmlPullParserException -> L19
    L17:
        e = move-exception;
        Log.e("VectorDrawableCompat", "parser error", e);
        return null;
    }

    public static h c(Resources r1, XmlPullParser r2, AttributeSet r3, Resources.Theme r4) throws XmlPullParserException, IOException {
        h r0 = new h();
        r0.inflate(r1, r2, r3, r4);
        return r0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void e(Resources r11, XmlPullParser r12, AttributeSet r13, Resources.Theme r14) throws XmlPullParserException, IOException {
        C0093h r0 = this.b;
        g r1 = r0.b;
        ArrayDeque r2 = new ArrayDeque();
        r2.push(r1.h);
        int r3 = r12.getEventType();
        int r4 = r12.getDepth() + 1;
        boolean r6 = true;
    L3:
        if (r3 == 1) goto L33;
        if (r12.getDepth() >= r4) goto L8;
        if (r3 == 3) goto L33;
    L8:
        if (r3 != 2) goto L28;
        String r5 = r12.getName();
        d r7 = (d) r2.peek();
        if ("path".equals(r5) == false) goto L16;
        c r8 = new c();
        r8.g(r11, r13, r14, r12);
        r7.b.add(r8);
        if (r8.getPathName() == null) goto L14;
        r1.p.put(r8.getPathName(), r8);
    L14:
        r6 = false;
        f r9 = r8;
    L20:
        int r10 = r0.a;
        int r15 = r9.d;
    L21:
        r0.a = r15 | r10;
    L32:
        r3 = r12.next();
        goto L3
    L16:
        if ("clip-path".equals(r5) == false) goto L23;
        b r16 = new b();
        r16.e(r11, r13, r14, r12);
        r7.b.add(r16);
        String r17 = r16.getPathName();
        r9 = r16;
        if (r17 == null) goto L20;
        r1.p.put(r16.getPathName(), r16);
        r9 = r16;
        goto L20
    L23:
        if ("group".equals(r5) == false) goto L32;
        d r18 = new d();
        r18.c(r11, r13, r14, r12);
        r7.b.add(r18);
        r2.push(r18);
        if (r18.getGroupName() == null) goto L27;
        r1.p.put(r18.getGroupName(), r18);
    L27:
        r10 = r0.a;
        r15 = r18.k;
        goto L21
    L28:
        if (r3 != 3) goto L32;
        if ("group".equals(r12.getName()) == false) goto L32;
        r2.pop();
    L33:
        if (r6 == true) goto L36;
        return;
    L36:
        throw new XmlPullParserException("no path defined");
    }

    private boolean f() {
        if (isAutoMirrored() == true) goto L5;
    L7:
        return false;
    L5:
        if (androidx.core.graphics.drawable.a.f(this) != 1) goto L7;
        return true;
    }

    private static PorterDuff.Mode g(int r1, PorterDuff.Mode r2) {
        if (r1 == 3) goto L21;
        if (r1 == 5) goto L19;
        if (r1 == 9) goto L17;
        switch(r1) {
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            default: goto L9;
        };
    L9:
        return r2;
    L11:
        return PorterDuff.Mode.ADD;
    L13:
        return PorterDuff.Mode.SCREEN;
    L15:
        return PorterDuff.Mode.MULTIPLY;
    L17:
        return PorterDuff.Mode.SRC_ATOP;
    L19:
        return PorterDuff.Mode.SRC_IN;
    L21:
        return PorterDuff.Mode.SRC_OVER;
    }

    private void i(TypedArray r6, XmlPullParser r7, Resources.Theme r8) throws XmlPullParserException {
        C0093h r0 = this.b;
        g r1 = r0.b;
        r0.d = g(m.g(r6, r7, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList r9 = m.c(r6, r7, r8, "tint", 1);
        if (r9 == null) goto L5;
        r0.c = r9;
    L5:
        r0.e = m.a(r6, r7, "autoMirrored", 5, r0.e);
        r1.k = m.f(r6, r7, "viewportWidth", 7, r1.k);
        float r10 = m.f(r6, r7, "viewportHeight", 8, r1.l);
        r1.l = r10;
        if (r1.k <= 0.0f) goto L24;
        if (r10 <= 0.0f) goto L22;
        r1.i = r6.getDimension(3, r1.i);
        float r11 = r6.getDimension(2, r1.j);
        r1.j = r11;
        if (r1.i <= 0.0f) goto L20;
        if (r11 <= 0.0f) goto L18;
        r1.setAlpha(m.f(r6, r7, "alpha", 4, r1.getAlpha()));
        String r12 = r6.getString(0);
        if (r12 == null) goto L25;
        r1.n = r12;
        r1.p.put(r12, r1);
        return;
    L25:
        return;
    L18:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires height > 0");
    L20:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires width > 0");
    L22:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    L24:
        throw new XmlPullParserException(r6.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme r1) {
        super.applyTheme(r1);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        androidx.core.graphics.drawable.a.b(r0);
        return false;
    L7:
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    Object d(String r2) {
        return this.b.b.p.get(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r10) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.draw(r10);
        return;
    L6:
        copyBounds(this.k);
        if (this.k.width() > 0) goto L9;
        return;
    L9:
        if (this.k.height() <= 0) goto L36;
        ColorFilter r1 = this.d;
        if (r1 != null) goto L14;
        r1 = this.c;
    L14:
        r10.getMatrix(this.j);
        this.j.getValues(this.i);
        float r2 = Math.abs(this.i[0]);
        float r3 = Math.abs(this.i[4]);
        float r4 = Math.abs(this.i[1]);
        float r5 = Math.abs(this.i[3]);
        if (r4 == 0.0f) goto L17;
    L18:
        r2 = 1.0f;
        r3 = 1.0f;
    L19:
        int r6 = (int) (this.k.width() * r2);
        int r7 = (int) (this.k.height() * r3);
        int r8 = Math.min(2048, r6);
        int r9 = Math.min(2048, r7);
        if (r8 <= 0) goto L35;
        if (r9 <= 0) goto L37;
        int r11 = r10.save();
        Rect r12 = this.k;
        r10.translate(r12.left, r12.top);
        if (f() == false) goto L26;
        r10.translate(this.k.width(), 0.0f);
        r10.scale(-1.0f, 1.0f);
    L26:
        this.k.offsetTo(0, 0);
        this.b.c(r8, r9);
        if (this.g == true) goto L30;
        this.b.j(r8, r9);
    L32:
        this.b.d(r10, r1, this.k);
        r10.restoreToCount(r11);
        return;
    L30:
        if (this.b.b() == true) goto L32;
        this.b.j(r8, r9);
        this.b.i();
        goto L32
    L37:
        return;
    L35:
        return;
    L17:
        if (r5 == 0.0f) goto L19;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.d(r0);
    L7:
        return this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getChangingConfigurations();
    L7:
        return super.getChangingConfigurations() | this.b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.e(r0);
    L7:
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.a != null) goto L5;
    L8:
        C0093h r0 = this.b;
        r0.a = getChangingConfigurations();
        return this.b;
    L5:
        if (Build.VERSION.SDK_INT < 24) goto L8;
        return new i(this.a.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getIntrinsicHeight();
    L7:
        return (int) this.b.b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.getIntrinsicWidth();
    L7:
        return (int) this.b.b.i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable r0 = this.a;
        if (r0 != null) goto L5;
        return -3;
    L5:
        return r0.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect r1) {
        return super.getPadding(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean r1) {
        this.g = r1;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources r2, XmlPullParser r3, AttributeSet r4) throws XmlPullParserException, IOException {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.inflate(r2, r3, r4);
        return;
    L6:
        inflate(r2, r3, r4, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources r3, XmlPullParser r4, AttributeSet r5, Resources.Theme r6) throws XmlPullParserException, IOException {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.g(r0, r3, r4, r5, r6);
        return;
    L6:
        C0093h r1 = this.b;
        r1.b = new g();
        TypedArray r2 = m.k(r3, r6, r5, androidx.vectordrawable.graphics.drawable.a.a);
        i(r2, r4, r6);
        r2.recycle();
        r1.a = getChangingConfigurations();
        r1.k = true;
        e(r3, r4, r5, r6);
        this.c = j(this.c, r1.c, r1.d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.invalidateSelf();
        return;
    L6:
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return androidx.core.graphics.drawable.a.h(r0);
    L7:
        return this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.isStateful();
    L7:
        if (super.isStateful() == true) goto L18;
        C0093h r1 = this.b;
        if (r1 != null) goto L11;
    L17:
        return false;
    L11:
        if (r1.g() == true) goto L18;
        ColorStateList r2 = this.b.c;
        if (r2 == null) goto L17;
        if (r2.isStateful() == false) goto L17;
    L18:
        return true;
    }

    PorterDuffColorFilter j(PorterDuffColorFilter r2, ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L7;
        if (r4 != null) goto L6;
        return null;
    L6:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L7:
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        r0.mutate();
        return this;
    L7:
        if (this.f == false) goto L9;
    L11:
        return this;
    L9:
        if (super.mutate() != this) goto L11;
        this.b = new C0093h(this.b);
        this.f = true;
        goto L11
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.setBounds(r2);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] r6) {
        Drawable r0 = this.a;
        if (r0 != null) goto L5;
        boolean r1 = false;
        C0093h r2 = this.b;
        ColorStateList r3 = r2.c;
        if (r3 == null) goto L12;
        PorterDuff.Mode r4 = r2.d;
        if (r4 == null) goto L12;
        this.c = j(this.c, r3, r4);
        invalidateSelf();
        r1 = true;
    L12:
        if (r2.g() == false) goto L17;
        if (r2.h(r6) == false) goto L17;
        invalidateSelf();
        return true;
    L17:
        return r1;
    L5:
        return r0.setState(r6);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable r2, long r3) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.scheduleSelf(r2, r3);
        return;
    L6:
        super.scheduleSelf(r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        r0.setAlpha(r2);
        return;
    L7:
        if (this.b.b.getRootAlpha() == r2) goto L10;
        this.b.b.setRootAlpha(r2);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.j(r0, r2);
        return;
    L6:
        this.b.e = r2;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int r1) {
        super.setChangingConfigurations(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int r1, PorterDuff.Mode r2) {
        super.setColorFilter(r1, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.setColorFilter(r2);
        return;
    L6:
        this.d = r2;
        invalidateSelf();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean r1) {
        super.setFilterBitmap(r1);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float r1, float r2) {
        super.setHotspot(r1, r2);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int r1, int r2, int r3, int r4) {
        super.setHotspotBounds(r1, r2, r3, r4);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] r1) {
        return super.setState(r1);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.n(r0, r2);
        return;
    L6:
        setTintList(ColorStateList.valueOf(r2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r3) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.o(r0, r3);
        return;
    L6:
        C0093h r1 = this.b;
        if (r1.c == r3) goto L10;
        r1.c = r3;
        this.c = j(this.c, r3, r1.d);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r3) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.p(r0, r3);
        return;
    L6:
        C0093h r1 = this.b;
        if (r1.d == r3) goto L10;
        r1.d = r3;
        this.c = j(this.c, r1.c, r3);
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r2, boolean r3) {
        Drawable r0 = this.a;
        if (r0 == null) goto L7;
        return r0.setVisible(r2, r3);
    L7:
        return super.setVisible(r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable r2) {
        Drawable r0 = this.a;
        if (r0 == null) goto L6;
        r0.unscheduleSelf(r2);
        return;
    L6:
        super.unscheduleSelf(r2);
    }
}
