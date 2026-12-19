package com.opensource.svgaplayer.drawer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.SoundPool;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.bitmap.h;
import com.opensource.svgaplayer.d;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity;
import com.opensource.svgaplayer.x;
import com.opensource.svgaplayer.z;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class b extends com.opensource.svgaplayer.drawer.a {

    @NotNull
    private final SVGADynamicEntity d;

    @NotNull
    private final C0597b e;

    @NotNull
    private final HashMap<String, Bitmap> f;

    @NotNull
    private final a g;

    @Nullable
    private Boolean[] h;

    @Nullable
    private Boolean[] i;

    @NotNull
    private final float[] j;

    @SourceDebugExtension
    public static final class a {
        private int a;
        private int b;

        @NotNull
        private final HashMap<SVGAVideoShapeEntity, Path> c;

        public a() {
            this.c = new HashMap();
        }

        @NotNull
        public final Path a(@NotNull SVGAVideoShapeEntity r3) {
            Intrinsics.checkNotNullParameter(r3, "shape");
            if (this.c.containsKey(r3) == true) goto L8;
            Path r0 = new Path();
            Path r1 = r3.f();
            if (r1 == null) goto L7;
            r0.set(r1);
        L7:
            this.c.put(r3, r0);
        L8:
            Path r4 = this.c.get(r3);
            Intrinsics.e(r4);
            return r4;
        }

        public final void b(@NotNull Canvas r3) {
            Intrinsics.checkNotNullParameter(r3, "canvas");
            if (this.a == r3.getWidth()) goto L5;
        L6:
            this.c.clear();
        L7:
            this.a = r3.getWidth();
            this.b = r3.getHeight();
            return;
        L5:
            if (this.b == r3.getHeight()) goto L7;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.opensource.svgaplayer.drawer.b$b, reason: collision with other inner class name */
    public static final class C0597b {

        @NotNull
        private final Paint a;

        @NotNull
        private final Path b;

        @NotNull
        private final Path c;

        @NotNull
        private final Matrix d;

        @NotNull
        private final Matrix e;

        @NotNull
        private final Paint f;

        @Nullable
        private Canvas g;

        @Nullable
        private Bitmap h;

        public C0597b() {
            this.a = new Paint();
            this.b = new Path();
            this.c = new Path();
            this.d = new Matrix();
            this.e = new Matrix();
            this.f = new Paint();
        }

        @NotNull
        public final Canvas a(int r2, int r3) {
            if (this.g != null) goto L6;
            this.h = h.a(r2, r3, Bitmap.Config.ALPHA_8);
        L6:
            if (this.h == null) goto L8;
            Bitmap r4 = this.h;
            Intrinsics.e(r4);
            return new Canvas(r4);
        L8:
            return new Canvas();
        }

        @NotNull
        public final Paint b() {
            this.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.f;
        }

        @NotNull
        public final Matrix c() {
            this.d.reset();
            return this.d;
        }

        @NotNull
        public final Matrix d() {
            this.e.reset();
            return this.e;
        }

        @NotNull
        public final Bitmap e() {
            Bitmap r0 = this.h;
            Intrinsics.f(r0, "null cannot be cast to non-null type android.graphics.Bitmap");
            return r0;
        }

        @NotNull
        public final Paint f() {
            this.a.reset();
            return this.a;
        }

        @NotNull
        public final Path g() {
            this.b.reset();
            return this.b;
        }

        @NotNull
        public final Path h() {
            this.c.reset();
            return this.c;
        }
    }

    public b(@NotNull z r2, @NotNull SVGADynamicEntity r3) {
        Intrinsics.checkNotNullParameter(r2, "videoItem");
        Intrinsics.checkNotNullParameter(r3, "dynamicItem");
        super(r2);
        this.d = r3;
        this.e = new C0597b();
        this.f = new HashMap();
        this.g = new a();
        this.j = new float[16];
    }

    private final void f(com.opensource.svgaplayer.drawer.a.C0596a r5, Canvas r6, int r7) {
        String r0 = r5.b();
        if (r0 != null) goto L5;
        return;
    L5:
        Function2<Canvas, Integer, Boolean> r1 = this.d.d().get(r0);
        if (r1 == null) goto L8;
        Matrix r2 = o(r5.a().e());
        r6.save();
        r6.concat(r2);
        r1.invoke(r6, Integer.valueOf(r7));
        r6.restore();
    L8:
        o<Canvas, Integer, Integer, Integer, Boolean> r3 = this.d.e().get(r0);
        if (r3 == null) goto L12;
        Matrix r4 = o(r5.a().e());
        r6.save();
        r6.concat(r4);
        r3.invoke(r6, Integer.valueOf(r7), Integer.valueOf((int) r5.a().b().b()), Integer.valueOf((int) r5.a().b().a()));
        r6.restore();
        return;
    }

    private final void g(com.opensource.svgaplayer.drawer.a.C0596a r15, Canvas r16) {
        String r8 = r15.b();
        if (r8 != null) goto L6;
        return;
    L6:
        if (Intrinsics.c(this.d.f().get(r8), Boolean.TRUE) == false) goto L9;
        return;
    L9:
        if (kotlin.text.h.y(r8, ".matte", false, 2, null) == false) goto L11;
        String r0 = r8.substring(0, r8.length() - 6);
        Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
    L12:
        Bitmap r2 = this.d.h().get(r0);
        if (r2 != null) goto L17;
        r2 = c().p(r0);
        if (r2 != null) goto L17;
        return;
    L17:
        Matrix r5 = o(r15.a().e());
        Paint r7 = this.e.f();
        r7.setAntiAlias(c().n());
        r7.setFilterBitmap(c().n());
        r7.setAlpha((int) (r15.a().a() * ((double) 255)));
        if (r15.a().c() == null) goto L26;
        com.opensource.svgaplayer.entities.b r9 = r15.a().c();
        if (r9 != null) goto L22;
        return;
    L22:
        r16.save();
        Path r10 = this.e.g();
        r9.a(r10);
        r10.transform(r5);
        r16.clipPath(r10);
        r5.preScale((float) (r15.a().b().b() / ((double) r2.getWidth())), (float) (r15.a().b().a() / ((double) r2.getHeight())));
        if (r2.isRecycled() == true) goto L25;
        r16.drawBitmap(r2, r5, r7);
    L25:
        r16.restore();
    L29:
        com.opensource.svgaplayer.b r11 = this.d.g().get(r8);
        if (r11 == null) goto L32;
        float[] r12 = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        r5.getValues(r12);
        r11.a(r8, (int) r12[2], (int) r12[5], (int) ((r2.getWidth() * r12[0]) + r12[2]), (int) ((r2.getHeight() * r12[4]) + r12[5]));
    L32:
        j(r16, r2, r15, r5, c().q(r0));
        return;
    L26:
        r5.preScale((float) (r15.a().b().b() / ((double) r2.getWidth())), (float) (r15.a().b().a() / ((double) r2.getHeight())));
        if (r2.isRecycled() == true) goto L29;
        r16.drawBitmap(r2, r5, r7);
        goto L29
    L11:
        r0 = r8;
        goto L12
    }

    private final void h(com.opensource.svgaplayer.drawer.a.C0596a r17, Canvas r18) {
        Matrix r2 = o(r17.a().e());
        Iterator<T> r3 = r17.a().d().iterator();
    L4:
        if (r3.hasNext() == false) goto L95;
        SVGAVideoShapeEntity r4 = (SVGAVideoShapeEntity) r3.next();
        r4.a();
        if (r4.f() == null) goto L4;
        Paint r5 = this.e.f();
        r5.reset();
        r5.setAntiAlias(c().n());
        double r9 = 255;
        r5.setAlpha((int) (r17.a().a() * r9));
        Path r6 = this.e.g();
        r6.reset();
        r6.addPath(this.g.a(r4));
        Matrix r7 = this.e.d();
        r7.reset();
        Matrix r11 = r4.h();
        if (r11 == null) goto L10;
        r7.postConcat(r11);
    L10:
        r7.postConcat(r2);
        r6.transform(r7);
        SVGAVideoShapeEntity.a r8 = r4.g();
        if (r8 == null) goto L26;
        int r10 = r8.a();
        if (r10 == 0) goto L26;
        r5.setStyle(Paint.Style.FILL);
        r5.setColor(r10);
        int r12 = Math.min(255, Math.max(0, (int) (r17.a().a() * r9)));
        if (r12 == 255) goto L18;
        r5.setAlpha(r12);
    L18:
        if (r17.a().c() == null) goto L20;
        r18.save();
    L20:
        com.opensource.svgaplayer.entities.b r13 = r17.a().c();
        if (r13 == null) goto L23;
        Path r14 = this.e.h();
        r13.a(r14);
        r14.transform(r2);
        r18.clipPath(r14);
    L23:
        r18.drawPath(r6, r5);
        if (r17.a().c() == null) goto L26;
        r18.restore();
    L26:
        SVGAVideoShapeEntity.a r15 = r4.g();
        if (r15 == null) goto L4;
        if (r15.g() <= 0.0f) goto L4;
        r5.setAlpha((int) (r17.a().a() * r9));
        r5.setStyle(Paint.Style.STROKE);
        SVGAVideoShapeEntity.a r16 = r4.g();
        if (r16 == null) goto L35;
        r5.setColor(r16.f());
        int r19 = Math.min(255, Math.max(0, (int) (r17.a().a() * r9)));
        if (r19 == 255) goto L35;
        r5.setAlpha(r19);
    L35:
        float r20 = m(r2);
        SVGAVideoShapeEntity.a r21 = r4.g();
        if (r21 == null) goto L38;
        r5.setStrokeWidth(r21.g() * r20);
    L38:
        SVGAVideoShapeEntity.a r22 = r4.g();
        if (r22 == null) goto L52;
        String r23 = r22.b();
        if (r23 == null) goto L52;
        if (kotlin.text.h.z(r23, "butt", true) == false) goto L47;
        Paint.Cap r24 = Paint.Cap.BUTT;
    L45:
        r5.setStrokeCap(r24);
        goto L52
    L47:
        if (kotlin.text.h.z(r23, "round", true) == false) goto L50;
        r24 = Paint.Cap.ROUND;
        goto L45
    L50:
        if (kotlin.text.h.z(r23, "square", true) == false) goto L52;
        r24 = Paint.Cap.SQUARE;
    L52:
        SVGAVideoShapeEntity.a r25 = r4.g();
        if (r25 == null) goto L66;
        String r26 = r25.d();
        if (r26 == null) goto L66;
        if (kotlin.text.h.z(r26, "miter", true) == false) goto L61;
        Paint.Join r27 = Paint.Join.MITER;
    L59:
        r5.setStrokeJoin(r27);
        goto L66
    L61:
        if (kotlin.text.h.z(r26, "round", true) == false) goto L64;
        r27 = Paint.Join.ROUND;
        goto L59
    L64:
        if (kotlin.text.h.z(r26, "bevel", true) == false) goto L66;
        r27 = Paint.Join.BEVEL;
    L66:
        SVGAVideoShapeEntity.a r28 = r4.g();
        if (r28 == null) goto L69;
        r5.setStrokeMiter(r28.e() * r20);
    L69:
        SVGAVideoShapeEntity.a r29 = r4.g();
        if (r29 == null) goto L87;
        float[] r30 = r29.c();
        if (r30 == null) goto L87;
        if (r30.length != 3) goto L87;
        if (r30[0] <= 0.0f) goto L78;
    L79:
        float[] r110 = new float[2];
        float r111 = r30[0];
        if (r111 >= 1.0f) goto L82;
        r111 = 1.0f;
    L82:
        r110[0] = r111 * r20;
        float r112 = r30[1];
        if (r112 >= 0.1f) goto L85;
        r112 = 0.1f;
    L85:
        r110[1] = r112 * r20;
        r5.setPathEffect(new DashPathEffect(r110, r30[2] * r20));
        goto L87
    L78:
        if (r30[1] > 0.0f) goto L79;
    L87:
        if (r17.a().c() == null) goto L89;
        r18.save();
    L89:
        com.opensource.svgaplayer.entities.b r31 = r17.a().c();
        if (r31 == null) goto L92;
        Path r32 = this.e.h();
        r31.a(r32);
        r32.transform(r2);
        r18.clipPath(r32);
    L92:
        r18.drawPath(r6, r5);
        if (r17.a().c() == null) goto L4;
        r18.restore();
        goto L4
    }

    private final void i(com.opensource.svgaplayer.drawer.a.C0596a r1, Canvas r2, int r3) {
        g(r1, r2);
        h(r1, r2);
        f(r1, r2, r3);
    }

    private final void j(Canvas r21, Bitmap r22, com.opensource.svgaplayer.drawer.a.C0596a r23, Matrix r24, int r25) {
        if (this.d.m() == false) goto L5;
        this.f.clear();
        this.d.s(false);
    L5:
        String r4 = r23.b();
        if (r4 != null) goto L8;
        return;
    L8:
        Bitmap r6 = null;
        int r7 = r22.getWidth();
        int r8 = r22.getHeight();
        if (r25 <= 1) goto L11;
        r7 = r22.getWidth() * r25;
        r8 = r22.getHeight() * r25;
    L11:
        String r3 = this.d.j().get(r4);
        if (r3 == null) goto L21;
        TextPaint r10 = this.d.k().get(r4);
        if (r10 == null) goto L21;
        r6 = this.f.get(r4);
        if (r6 != null) goto L21;
        r6 = h.a(r7, r8, Bitmap.Config.ARGB_8888);
        if (r6 == null) goto L21;
        Rect r11 = new Rect(0, 0, r7, r8);
        Canvas r12 = new Canvas(r6);
        r10.setAntiAlias(true);
        Paint.FontMetrics r13 = r10.getFontMetrics();
        float r9 = 2;
        r12.drawText(r3, r11.centerX(), (r11.centerY() - (r13.top / r9)) - (r13.bottom / r9), r10);
        Bitmap r5 = this.f.put(r4, r6);
    L21:
        BoringLayout r14 = this.d.c().get(r4);
        if (r14 == null) goto L29;
        r6 = this.f.get(r4);
        if (r6 != null) goto L29;
        r14.getPaint().setAntiAlias(true);
        r6 = h.a(r7, r8, Bitmap.Config.ARGB_8888);
        if (r6 == null) goto L29;
        Canvas r15 = new Canvas(r6);
        r15.translate(0.0f, (r8 - r14.getHeight()) / 2);
        r14.draw(r15);
        Bitmap r16 = this.f.put(r4, r6);
    L29:
        StaticLayout r17 = this.d.i().get(r4);
        if (r17 == null) goto L45;
        r6 = this.f.get(r4);
        if (r6 != null) goto L45;
        r17.getPaint().setAntiAlias(true);
        if (Build.VERSION.SDK_INT >= 23) goto L54;
        CharSequence r18 = r17.getText();
        int r19 = r17.getText().length();
        TextPaint r110 = r17.getPaint();
        Layout.Alignment r111 = r17.getAlignment();
        float r112 = r17.getSpacingMultiplier();
        float r113 = r17.getSpacingAdd();
        int r20 = 2;
        StaticLayout r26 = new StaticLayout(r18, 0, r19, r110, r7, r111, r112, r113, false);
    L41:
        Intrinsics.checkNotNullExpressionValue(r26, "if (Build.VERSION.SDK_IN… false)\n                }");
        Bitmap r27 = h.a(r7, r8, Bitmap.Config.ARGB_8888);
        if (r27 == null) goto L44;
        Canvas r114 = new Canvas(r27);
        r114.translate(0.0f, (r8 - r26.getHeight()) / r20);
        r26.draw(r114);
        Bitmap r28 = this.f.put(r4, r27);
    L44:
        r6 = r27;
        goto L45
    L54:
        Field r29 = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");     // Catch: Exception -> L38
        r29.setAccessible(true);     // Catch: Exception -> L38
        int r30 = r29.getInt(r17);     // Catch: Exception -> L38
    L39:
        r26 = d1.a(com.google.android.material.internal.a.a(c1.a(v0.a(u0.a(r17.getText(), 0, r17.getText().length(), r17.getPaint(), r7), r17.getAlignment()), r30), TextUtils.TruncateAt.END));
        r20 = 2;
    L38:
        r30 = Integer.MAX_VALUE;
    L45:
        if (r6 == null) goto L56;
        Paint r31 = this.e.f();
        r31.setAntiAlias(c().n());
        r31.setAlpha((int) (r23.a().a() * ((double) 255)));
        if (r23.a().c() == null) goto L52;
        com.opensource.svgaplayer.entities.b r32 = r23.a().c();
        if (r32 == null) goto L58;
        r21.save();
        r21.concat(r24);
        r21.clipRect(0, 0, r7, r8);
        Shader.TileMode r33 = Shader.TileMode.REPEAT;
        r31.setShader(new BitmapShader(r6, r33, r33));
        Path r2 = this.e.g();
        r32.a(r2);
        r21.drawPath(r2, r31);
        r21.restore();
        return;
    L58:
        return;
    L52:
        r31.setFilterBitmap(c().n());
        r21.drawBitmap(r6, r24, r31);
        return;
    }

    private final boolean k(int r11, List<com.opensource.svgaplayer.drawer.a.C0596a> r12) {
        if (this.h != null) goto L38;
        int r0 = r12.size();
        Boolean[] r2 = new Boolean[r0];
        int r3 = 0;
    L5:
        if (r3 >= r0) goto L7;
        r2[r3] = Boolean.FALSE;
        r3 = r3 + 1;
        goto L5
    L7:
        Iterator<T> r1 = r12.iterator();
        int r4 = 0;
    L9:
        if (r1.hasNext() == false) goto L37;
        Object r5 = r1.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L13;
        r.v();
    L13:
        com.opensource.svgaplayer.drawer.a.C0596a r7 = (com.opensource.svgaplayer.drawer.a.C0596a) r5;
        String r8 = r7.b();
        if (r8 != null) goto L16;
    L18:
        String r9 = r7.c();
        if (r9 == null) goto L36;
        if (r9.length() <= 0) goto L36;
        com.opensource.svgaplayer.drawer.a.C0596a r10 = r12.get(r4 - 1);
        if (r10 == null) goto L36;
        String r13 = r10.c();
        if (r13 != null) goto L27;
    L30:
        boolean r14 = true;
    L31:
        if (r14 == false) goto L34;
        r2[r4] = Boolean.TRUE;
        goto L36
    L34:
        if (Intrinsics.c(r10.c(), r7.c()) == true) goto L36;
        r2[r4] = Boolean.TRUE;
        goto L36
    L27:
        if (r13.length() == 0) goto L30;
        r14 = false;
    L36:
        r4 = r6;
        goto L9
    L16:
        if (kotlin.text.h.y(r8, ".matte", false, 2, null) == false) goto L18;
    L37:
        this.h = r2;
    L38:
        Boolean[] r15 = this.h;
        if (r15 != null) goto L41;
        return false;
    L41:
        return r15[r11].booleanValue();
    }

    private final boolean l(int r11, List<com.opensource.svgaplayer.drawer.a.C0596a> r12) {
        if (this.i != null) goto L40;
        int r0 = r12.size();
        Boolean[] r2 = new Boolean[r0];
        int r3 = 0;
    L5:
        if (r3 >= r0) goto L7;
        r2[r3] = Boolean.FALSE;
        r3 = r3 + 1;
        goto L5
    L7:
        Iterator<T> r1 = r12.iterator();
        int r4 = 0;
    L9:
        if (r1.hasNext() == false) goto L39;
        Object r5 = r1.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L13;
        r.v();
    L13:
        com.opensource.svgaplayer.drawer.a.C0596a r7 = (com.opensource.svgaplayer.drawer.a.C0596a) r5;
        String r8 = r7.b();
        if (r8 != null) goto L16;
    L18:
        String r9 = r7.c();
        if (r9 == null) goto L38;
        if (r9.length() <= 0) goto L38;
        boolean r10 = true;
        if (r4 != (r12.size() - 1)) goto L25;
        r2[r4] = Boolean.TRUE;
        goto L38
    L25:
        com.opensource.svgaplayer.drawer.a.C0596a r13 = r12.get(r6);
        if (r13 == null) goto L38;
        String r14 = r13.c();
        if (r14 != null) goto L30;
    L33:
        if (r10 == false) goto L36;
        r2[r4] = Boolean.TRUE;
        goto L38
    L36:
        if (Intrinsics.c(r13.c(), r7.c()) == true) goto L38;
        r2[r4] = Boolean.TRUE;
        goto L38
    L30:
        if (r14.length() == 0) goto L33;
        r10 = false;
    L38:
        r4 = r6;
        goto L9
    L16:
        if (kotlin.text.h.y(r8, ".matte", false, 2, null) == false) goto L18;
    L39:
        this.i = r2;
    L40:
        Boolean[] r15 = this.i;
        if (r15 != null) goto L43;
        return false;
    L43:
        return r15[r11].booleanValue();
    }

    private final float m(Matrix r19) {
        r19.getValues(this.j);
        float[] r1 = this.j;
        boolean r2 = false;
        float r3 = r1[0];
        if (r3 != 0.0f) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L8;
        return 0.0f;
    L8:
        double r7 = r3;
        double r8 = r1[3];
        double r10 = r1[1];
        double r12 = r1[4];
        if ((r7 * r12) != (r8 * r10)) goto L11;
        r2 = true;
    L11:
        if (r2 == false) goto L13;
        return 0.0f;
    L13:
        double r4 = Math.sqrt((r7 * r7) + (r8 * r8));
        double r9 = r7 / r4;
        double r11 = r8 / r4;
        double r5 = (r9 * r10) + (r11 * r12);
        double r13 = r10 - (r9 * r5);
        double r14 = r12 - (r5 * r11);
        double r15 = Math.sqrt((r13 * r13) + (r14 * r14));
        if ((r9 * (r14 / r15)) >= (r11 * (r13 / r15))) goto L17;
        r4 = -r4;
    L17:
        if (b().a() == false) goto L19;
        float r16 = (float) r4;
    L21:
        return Math.abs(r16);
    L19:
        r16 = (float) r15;
        goto L21
    L5:
        r6 = false;
        goto L6
    }

    private final void n(int r11) {
        Iterator<T> r0 = c().o().iterator();
    L4:
        if (r0.hasNext() == false) goto L29;
        com.opensource.svgaplayer.entities.a r1 = (com.opensource.svgaplayer.entities.a) r0.next();
        if (r1.d() != r11) goto L19;
        x r2 = x.a;
        if (r2.g() == false) goto L13;
        Integer r3 = r1.c();
        if (r3 == null) goto L19;
        int r4 = r2.i(r3.intValue());
    L12:
        r1.e(Integer.valueOf(r4));
        goto L19
    L13:
        SoundPool r5 = c().y();
        if (r5 == null) goto L19;
        Integer r6 = r1.c();
        if (r6 == null) goto L19;
        r4 = r5.play(r6.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
    L19:
        if (r1.a() > r11) goto L4;
        Integer r7 = r1.b();
        if (r7 == null) goto L28;
        int r8 = r7.intValue();
        x r9 = x.a;
        if (r9.g() == false) goto L25;
        r9.m(r8);
        goto L28
    L25:
        SoundPool r10 = c().y();
        if (r10 == null) goto L28;
        r10.stop(r8);
    L28:
        r1.e(null);
        goto L4
    }

    private final Matrix o(Matrix r4) {
        Matrix r0 = this.e.c();
        r0.postScale(b().b(), b().c());
        r0.postTranslate(b().d(), b().e());
        r0.preConcat(r4);
        return r0;
    }

    @Override // com.opensource.svgaplayer.drawer.a
    public void a(@NotNull Canvas r24, int r25, @NotNull ImageView.ScaleType r26) {
        Intrinsics.checkNotNullParameter(r24, "canvas");
        Intrinsics.checkNotNullParameter(r26, "scaleType");
        super.a(r24, r25, r26);
        if (d.l() == true) goto L5;
    L7:
        long r1 = 0;
    L8:
        long r9 = r1;
        n(r25);
        this.g.b(r24);
        List<com.opensource.svgaplayer.drawer.a.C0596a> r11 = e(r25);
        if (r11.size() > 0) goto L11;
        return;
    L11:
        LinkedHashMap r12 = new LinkedHashMap();
        Object r13 = null;
        this.h = null;
        this.i = null;
        boolean r14 = false;
        String r2 = r11.get(0).b();
        int r15 = 2;
        String r6 = ".matte";
        if (r2 == null) goto L14;
        boolean r16 = kotlin.text.h.y(r2, ".matte", false, 2, null);
    L15:
        Iterator<T> r17 = r11.iterator();
        int r3 = -1;
        int r4 = 0;
    L17:
        if (r17.hasNext() == false) goto L42;
        Object r5 = r17.next();
        int r18 = r4 + 1;
        if (r4 >= 0) goto L21;
        r.v();
    L21:
        com.opensource.svgaplayer.drawer.a.C0596a r7 = (com.opensource.svgaplayer.drawer.a.C0596a) r5;
        String r8 = r7.b();
        if (r8 == null) goto L30;
        if (r16 == true) goto L25;
        i(r7, r24, r25);
    L28:
        r6 = r6;
    L41:
        r4 = r18;
        r6 = r6;
        r13 = null;
        r14 = false;
        r15 = 2;
        goto L17
    L25:
        if (kotlin.text.h.y(r8, r6, r14, r15, r13) == false) goto L30;
        r12.put(r8, r7);
    L30:
        if (k(r4, r11) == false) goto L32;
        int r19 = -1;
        r3 = r24.saveLayer(0.0f, 0.0f, r24.getWidth(), r24.getHeight(), null);
    L33:
        i(r7, r24, r25);
        if (l(r4, r11) == false) goto L41;
        com.opensource.svgaplayer.drawer.a.C0596a r10 = (com.opensource.svgaplayer.drawer.a.C0596a) r12.get(r7.c());
        if (r10 == null) goto L41;
        i(r10, this.e.a(r24.getWidth(), r24.getHeight()), r25);
        r24.drawBitmap(this.e.e(), 0.0f, 0.0f, this.e.b());
        if (r3 == r19) goto L40;
        r24.restoreToCount(r3);
        goto L41
    L40:
        r24.restore();
        goto L41
    L32:
        r19 = -1;
        goto L33
    L42:
        d(r11);
        if (d.l() == true) goto L45;
        return;
    L45:
        if (d.a.p() == false) goto L57;
        com.opensource.svgaplayer.trace.d r20 = c().x();
        if (r20 == null) goto L58;
        r20.f("draw#" + r25 + "#Frame", (float) com.opensource.svgaplayer.trace.a.a(r9));
        return;
    L58:
        return;
    L57:
        return;
    L14:
        r16 = false;
        goto L15
    L5:
        if (d.a.p() == false) goto L7;
        r1 = com.opensource.svgaplayer.trace.a.b();
        goto L8
    }
}
