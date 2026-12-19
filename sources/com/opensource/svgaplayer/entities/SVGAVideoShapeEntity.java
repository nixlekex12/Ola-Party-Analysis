package com.opensource.svgaplayer.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class SVGAVideoShapeEntity {

    @NotNull
    private Type a;

    @Nullable
    private Map<String, ? extends Object> b;

    @Nullable
    private a c;

    @Nullable
    private Matrix d;

    @Nullable
    private Path e;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ellipse = null;
        public static final Type keep = null;
        public static final Type rect = null;
        public static final Type shape = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{shape, rect, ellipse, keep};
        }

        static {
            shape = new Type("shape", 0);
            rect = new Type("rect", 1);
            ellipse = new Type("ellipse", 2);
            keep = new Type("keep", 3);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public static final class a {
        private int a;
        private int b;
        private float c;

        @NotNull
        private String d;

        @NotNull
        private String e;
        private int f;

        @NotNull
        private float[] g;

        public a() {
            this.d = "butt";
            this.e = "miter";
            this.g = new float[0];
        }

        public final int a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final float[] c() {
            return this.g;
        }

        @NotNull
        public final String d() {
            return this.e;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.b;
        }

        public final float g() {
            return this.c;
        }

        public final void h(int r1) {
            this.a = r1;
        }

        public final void i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.d = r2;
        }

        public final void j(@NotNull float[] r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.g = r2;
        }

        public final void k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.e = r2;
        }

        public final void l(int r1) {
            this.f = r1;
        }

        public final void m(int r1) {
            this.b = r1;
        }

        public final void n(float r1) {
            this.c = r1;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;
        public static final /* synthetic */ int[] c = null;

        static {
            int[] r0 = new int[ShapeEntity.ShapeType.values().length];
            r0[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L42:
            r0[ShapeEntity.ShapeType.RECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L56:
            r0[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L44:
            r0[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L10:
            a = r0;
            int[] r1 = new int[ShapeEntity.ShapeStyle.LineCap.values().length];
            r1[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L26
        L48:
            r1[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L27
        L34:
            r1[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L28
        L46:
            r1[ShapeEntity.ShapeStyle.LineCap.UNRECOGNIZED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L29
        L15:
            b = r1;
            int[] r2 = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];
            r2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L30
        L40:
            r2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L31
        L50:
            r2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;     // Catch: NoSuchFieldError -> L32
        L38:
            r2[ShapeEntity.ShapeStyle.LineJoin.UNRECOGNIZED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L33
        L20:
            c = r2;
        }
    }

    public SVGAVideoShapeEntity(@NotNull ShapeEntity r2) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        this.a = Type.shape;
        p(r2);
        j(r2);
        l(r2);
        n(r2);
    }

    public SVGAVideoShapeEntity(@NotNull JSONObject r2) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        this.a = Type.shape;
        q(r2);
        k(r2);
        m(r2);
        o(r2);
    }

    private final float b(ShapeEntity.ShapeStyle.RGBAColor r2) {
        Float r3 = r2.a;
        Intrinsics.checkNotNullExpressionValue(r3, "color.a");
        if (r3.floatValue() > 1.0f) goto L6;
        return 255.0f;
    L6:
        return 1.0f;
    }

    private final float c(JSONArray r5) {
        if (r5.optDouble(3) > 1.0d) goto L5;
        return 255.0f;
    L5:
        return 1.0f;
    }

    private final float d(ShapeEntity.ShapeStyle.RGBAColor r4) {
        Float r0 = r4.r;
        float r1 = 0.0f;
        if (r0 != null) goto L5;
        float r2 = 0.0f;
    L7:
        if (r2 > 1.0f) goto L22;
        Float r3 = r4.g;
        if (r3 != null) goto L11;
        float r5 = 0.0f;
    L13:
        if (r5 > 1.0f) goto L23;
        Float r6 = r4.b;
        if (r6 == null) goto L19;
        r1 = r6.floatValue();
    L19:
        if (r1 > 1.0f) goto L24;
        return 255.0f;
    L24:
        return 1.0f;
    L23:
        return 1.0f;
    L11:
        r5 = r3.floatValue();
        goto L13
    L22:
        return 1.0f;
    L5:
        r2 = r0.floatValue();
        goto L7
    }

    private final float e(JSONArray r6) {
        if (r6.optDouble(0) <= 1.0d) goto L5;
    L9:
        return 1.0f;
    L5:
        if (r6.optDouble(1) > 1.0d) goto L9;
        if (r6.optDouble(2) > 1.0d) goto L9;
        return 255.0f;
    }

    private final void j(ShapeEntity r10) {
        HashMap r0 = new HashMap();
        ShapeEntity.ShapeArgs r1 = r10.shape;
        if (r1 == null) goto L7;
        String r2 = r1.d;
        if (r2 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue(r2, "d");
        r0.put("d", r2);
    L7:
        ShapeEntity.EllipseArgs r3 = r10.ellipse;
        float r6 = 0.0f;
        if (r3 == null) goto L26;
        Float r7 = r3.x;
        if (r7 != null) goto L12;
        float r8 = 0.0f;
    L13:
        r0.put("x", Float.valueOf(r8));
        Float r9 = r3.y;
        if (r9 != null) goto L16;
        float r11 = 0.0f;
    L17:
        r0.put("y", Float.valueOf(r11));
        Float r12 = r3.radiusX;
        if (r12 != null) goto L20;
        float r13 = 0.0f;
    L21:
        r0.put("radiusX", Float.valueOf(r13));
        Float r4 = r3.radiusY;
        if (r4 != null) goto L24;
        float r5 = 0.0f;
    L25:
        r0.put("radiusY", Float.valueOf(r5));
        goto L26
    L24:
        Intrinsics.checkNotNullExpressionValue(r4, "it.radiusY ?: 0.0f");
        r5 = r4.floatValue();
        goto L25
    L20:
        Intrinsics.checkNotNullExpressionValue(r12, "it.radiusX ?: 0.0f");
        r13 = r12.floatValue();
        goto L21
    L16:
        Intrinsics.checkNotNullExpressionValue(r9, "it.y ?: 0.0f");
        r11 = r9.floatValue();
        goto L17
    L12:
        Intrinsics.checkNotNullExpressionValue(r7, "it.x ?: 0.0f");
        r8 = r7.floatValue();
    L26:
        ShapeEntity.RectArgs r14 = r10.rect;
        if (r14 == null) goto L49;
        Float r15 = r14.x;
        if (r15 != null) goto L31;
        float r16 = 0.0f;
    L32:
        r0.put("x", Float.valueOf(r16));
        Float r17 = r14.y;
        if (r17 != null) goto L35;
        float r18 = 0.0f;
    L36:
        r0.put("y", Float.valueOf(r18));
        Float r19 = r14.width;
        if (r19 != null) goto L39;
        float r20 = 0.0f;
    L40:
        r0.put("width", Float.valueOf(r20));
        Float r21 = r14.height;
        if (r21 != null) goto L43;
        float r22 = 0.0f;
    L44:
        r0.put("height", Float.valueOf(r22));
        Float r110 = r14.cornerRadius;
        if (r110 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue(r110, "it.cornerRadius ?: 0.0f");
        r6 = r110.floatValue();
    L48:
        r0.put("cornerRadius", Float.valueOf(r6));
        goto L49
    L43:
        Intrinsics.checkNotNullExpressionValue(r21, "it.height ?: 0.0f");
        r22 = r21.floatValue();
        goto L44
    L39:
        Intrinsics.checkNotNullExpressionValue(r19, "it.width ?: 0.0f");
        r20 = r19.floatValue();
        goto L40
    L35:
        Intrinsics.checkNotNullExpressionValue(r17, "it.y ?: 0.0f");
        r18 = r17.floatValue();
        goto L36
    L31:
        Intrinsics.checkNotNullExpressionValue(r15, "it.x ?: 0.0f");
        r16 = r15.floatValue();
    L49:
        this.b = r0;
    }

    private final void k(JSONObject r6) {
        HashMap r0 = new HashMap();
        JSONObject r7 = r6.optJSONObject("args");
        if (r7 == null) goto L17;
        Iterator<String> r1 = r7.keys();
        Intrinsics.checkNotNullExpressionValue(r1, "values.keys()");
    L6:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        Object r3 = r7.get(r2);
        if (r3 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r3, "get(key)");
        r0.put(r2, r3);
        goto L6
    L10:
        this.b = r0;
        return;
    }

    private final void l(ShapeEntity r10) {
        ShapeEntity.ShapeStyle r11 = r10.styles;
        if (r11 == null) goto L92;
        a r0 = new a();
        ShapeEntity.ShapeStyle.RGBAColor r1 = r11.fill;
        float r2 = 0.0f;
        if (r1 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r1, "fill");
        float r3 = d(r1);
        float r4 = b(r1);
        Float r5 = r1.a;
        if (r5 == null) goto L9;
        float r6 = r5.floatValue();
    L10:
        int r7 = (int) (r6 * r4);
        Float r8 = r1.r;
        if (r8 == null) goto L13;
        float r9 = r8.floatValue();
    L14:
        int r12 = (int) (r9 * r3);
        Float r13 = r1.g;
        if (r13 == null) goto L17;
        float r14 = r13.floatValue();
    L18:
        int r15 = (int) (r14 * r3);
        Float r16 = r1.b;
        if (r16 == null) goto L21;
        float r17 = r16.floatValue();
    L22:
        r0.h(Color.argb(r7, r12, r15, (int) (r17 * r3)));
        goto L23
    L21:
        r17 = 0.0f;
        goto L22
    L17:
        r14 = 0.0f;
        goto L18
    L13:
        r9 = 0.0f;
        goto L14
    L9:
        r6 = 0.0f;
    L23:
        ShapeEntity.ShapeStyle.RGBAColor r18 = r11.stroke;
        if (r18 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue(r18, "stroke");
        float r19 = d(r18);
        float r20 = b(r18);
        Float r21 = r18.a;
        if (r21 == null) goto L28;
        float r22 = r21.floatValue();
    L29:
        int r23 = (int) (r22 * r20);
        Float r24 = r18.r;
        if (r24 == null) goto L32;
        float r25 = r24.floatValue();
    L33:
        int r26 = (int) (r25 * r19);
        Float r27 = r18.g;
        if (r27 == null) goto L36;
        float r28 = r27.floatValue();
    L37:
        int r29 = (int) (r28 * r19);
        Float r30 = r18.b;
        if (r30 == null) goto L40;
        float r31 = r30.floatValue();
    L41:
        r0.m(Color.argb(r23, r26, r29, (int) (r31 * r19)));
        goto L42
    L40:
        r31 = 0.0f;
        goto L41
    L36:
        r28 = 0.0f;
        goto L37
    L32:
        r25 = 0.0f;
        goto L33
    L28:
        r22 = 0.0f;
    L42:
        Float r32 = r11.strokeWidth;
        if (r32 != null) goto L45;
        float r33 = 0.0f;
    L46:
        r0.n(r33);
        ShapeEntity.ShapeStyle.LineCap r34 = r11.lineCap;
        if (r34 == null) goto L62;
        Intrinsics.checkNotNullExpressionValue(r34, "lineCap");
        int r35 = b.b[r34.ordinal()];
        if (r35 == 1) goto L61;
        if (r35 == 2) goto L60;
        if (r35 == 3) goto L59;
        if (r35 != 4) goto L62;
        if (com.opensource.svgaplayer.d.l() == false) goto L61;
        throw new IllegalArgumentException("Unrecognized lineCap");
    L59:
        r0.i("square");
        goto L62
    L60:
        r0.i("round");
    L61:
        r0.i("butt");
    L62:
        ShapeEntity.ShapeStyle.LineJoin r36 = r11.lineJoin;
        if (r36 == null) goto L78;
        Intrinsics.checkNotNullExpressionValue(r36, "lineJoin");
        int r37 = b.c[r36.ordinal()];
        if (r37 == 1) goto L77;
        if (r37 == 2) goto L76;
        if (r37 == 3) goto L75;
        if (r37 != 4) goto L78;
        if (com.opensource.svgaplayer.d.l() == false) goto L77;
        throw new IllegalArgumentException("Unrecognized lineJoin");
    L75:
        r0.k("round");
        goto L78
    L76:
        r0.k("miter");
    L77:
        r0.k("bevel");
    L78:
        Float r38 = r11.miterLimit;
        if (r38 == null) goto L81;
        r2 = r38.floatValue();
    L81:
        r0.l((int) r2);
        r0.j(new float[3]);
        Float r39 = r11.lineDashI;
        if (r39 == null) goto L84;
        Intrinsics.checkNotNullExpressionValue(r39, "lineDashI");
        float r40 = r39.floatValue();
        r0.c()[0] = r40;
    L84:
        Float r41 = r11.lineDashII;
        if (r41 == null) goto L87;
        Intrinsics.checkNotNullExpressionValue(r41, "lineDashII");
        float r42 = r41.floatValue();
        r0.c()[1] = r42;
    L87:
        Float r110 = r11.lineDashIII;
        if (r110 == null) goto L90;
        Intrinsics.checkNotNullExpressionValue(r110, "lineDashIII");
        float r111 = r110.floatValue();
        r0.c()[2] = r111;
    L90:
        this.c = r0;
        return;
    L45:
        Intrinsics.checkNotNullExpressionValue(r32, "it.strokeWidth ?: 0.0f");
        r33 = r32.floatValue();
        goto L46
    }

    private final void m(JSONObject r18) {
        JSONObject r1 = r18.optJSONObject("styles");
        if (r1 == null) goto L22;
        a r2 = new a();
        JSONArray r3 = r1.optJSONArray("fill");
        int r8 = 0;
        if (r3 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r3, "optJSONArray(\"fill\")");
        if (r3.length() != 4) goto L9;
        float r9 = e(r3);
        double r13 = r9;
        r2.h(Color.argb((int) (r3.optDouble(3) * ((double) c(r3))), (int) (r3.optDouble(0) * r13), (int) (r3.optDouble(1) * r13), (int) (r3.optDouble(2) * r13)));
    L9:
        JSONArray r4 = r1.optJSONArray("stroke");
        if (r4 == null) goto L14;
        Intrinsics.checkNotNullExpressionValue(r4, "optJSONArray(\"stroke\")");
        if (r4.length() != 4) goto L14;
        float r6 = e(r4);
        double r11 = r6;
        r2.m(Color.argb((int) (r4.optDouble(3) * ((double) c(r4))), (int) (r4.optDouble(0) * r11), (int) (r4.optDouble(1) * r11), (int) (r4.optDouble(2) * r11)));
    L14:
        r2.n((float) r1.optDouble("strokeWidth", 0.0d));
        String r5 = r1.optString("lineCap", "butt");
        Intrinsics.checkNotNullExpressionValue(r5, "it.optString(\"lineCap\", \"butt\")");
        r2.i(r5);
        String r7 = r1.optString("lineJoin", "miter");
        Intrinsics.checkNotNullExpressionValue(r7, "it.optString(\"lineJoin\", \"miter\")");
        r2.k(r7);
        r2.l(r1.optInt("miterLimit", 0));
        JSONArray r10 = r1.optJSONArray("lineDash");
        if (r10 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r10, "optJSONArray(\"lineDash\")");
        r2.j(new float[r10.length()]);
        int r12 = r10.length();
    L17:
        if (r8 >= r12) goto L19;
        r2.c()[r8] = (float) r10.optDouble(r8, 0.0d);
        r8 = r8 + 1;
    L19:
        this.c = r2;
        return;
    }

    private final void n(ShapeEntity r11) {
        Transform r12 = r11.transform;
        if (r12 == null) goto L30;
        Matrix r0 = new Matrix();
        float[] r1 = new float[9];
        Float r2 = r12.a;
        if (r2 != null) goto L7;
        float r3 = 1.0f;
    L8:
        Float r4 = r12.b;
        if (r4 != null) goto L11;
        float r5 = 0.0f;
    L12:
        Float r6 = r12.c;
        if (r6 != null) goto L15;
        float r7 = 0.0f;
    L16:
        Float r8 = r12.d;
        if (r8 != null) goto L19;
        float r9 = 1.0f;
    L20:
        Float r10 = r12.tx;
        if (r10 != null) goto L23;
        float r13 = 0.0f;
    L24:
        Float r14 = r12.ty;
        if (r14 != null) goto L27;
        float r15 = 0.0f;
    L28:
        r1[0] = r3;
        r1[1] = r7;
        r1[2] = r13;
        r1[3] = r5;
        r1[4] = r9;
        r1[5] = r15;
        r1[6] = 0.0f;
        r1[7] = 0.0f;
        r1[8] = 1.0f;
        r0.setValues(r1);
        this.d = r0;
        return;
    L27:
        Intrinsics.checkNotNullExpressionValue(r14, "it.ty ?: 0.0f");
        r15 = r14.floatValue();
        goto L28
    L23:
        Intrinsics.checkNotNullExpressionValue(r10, "it.tx ?: 0.0f");
        r13 = r10.floatValue();
        goto L24
    L19:
        Intrinsics.checkNotNullExpressionValue(r8, "it.d ?: 1.0f");
        r9 = r8.floatValue();
        goto L20
    L15:
        Intrinsics.checkNotNullExpressionValue(r6, "it.c ?: 0.0f");
        r7 = r6.floatValue();
        goto L16
    L11:
        Intrinsics.checkNotNullExpressionValue(r4, "it.b ?: 0.0f");
        r5 = r4.floatValue();
        goto L12
    L7:
        Intrinsics.checkNotNullExpressionValue(r2, "it.a ?: 1.0f");
        r3 = r2.floatValue();
        goto L8
    }

    private final void o(JSONObject r17) {
        JSONObject r0 = r17.optJSONObject("transform");
        if (r0 == null) goto L6;
        Matrix r1 = new Matrix();
        double r6 = r0.optDouble("a", 1.0d);
        double r10 = r0.optDouble("b", 0.0d);
        double r12 = r0.optDouble("c", 0.0d);
        double r3 = r0.optDouble("d", 1.0d);
        r1.setValues(new float[]{(float) r6, (float) r12, (float) r0.optDouble("tx", 0.0d), (float) r10, (float) r3, (float) r0.optDouble("ty", 0.0d), 0.0f, 0.0f, 1.0f});
        this.d = r1;
        return;
    }

    private final void p(ShapeEntity r2) {
        ShapeEntity.ShapeType r3 = r2.type;
        if (r3 == null) goto L19;
        int r4 = b.a[r3.ordinal()];
        if (r4 != 1) goto L7;
    L16:
        Type r5 = Type.shape;
    L17:
        this.a = r5;
        return;
    L7:
        if (r4 != 2) goto L9;
        r5 = Type.rect;
        goto L17
    L9:
        if (r4 != 3) goto L11;
        r5 = Type.ellipse;
        goto L17
    L11:
        if (r4 != 4) goto L16;
        r5 = Type.keep;
        goto L17
    }

    private final void q(JSONObject r3) {
        String r4 = r3.optString("type");
        if (r4 != null) goto L5;
        return;
    L5:
        if (h.z(r4, "shape", true) == false) goto L9;
        Type r5 = Type.shape;
    L7:
        this.a = r5;
        return;
    L9:
        if (h.z(r4, "rect", true) == false) goto L12;
        r5 = Type.rect;
        goto L7
    L12:
        if (h.z(r4, "ellipse", true) == false) goto L15;
        r5 = Type.ellipse;
        goto L7
    L15:
        if (h.z(r4, "keep", true) == false) goto L19;
        r5 = Type.keep;
        goto L7
    }

    public final void a() {
        if (this.e == null) goto L5;
        return;
    L5:
        d.a().reset();
        Type r0 = this.a;
        Number r2 = null;
        String r3 = null;
        Number r4 = null;
        if (r0 != Type.shape) goto L17;
        Map<String, ? extends Object> r1 = this.b;
        if (r1 == null) goto L10;
        Object r5 = r1.get("d");
    L12:
        if ((r5 instanceof String) == false) goto L14;
        r3 = (String) r5;
    L14:
        if (r3 == null) goto L110;
        new com.opensource.svgaplayer.entities.b(r3).a(d.a());
    L110:
        Path r6 = new Path();
        this.e = r6;
        r6.set(d.a());
        return;
    L10:
        r5 = null;
        goto L12
    L17:
        if (r0 != Type.ellipse) goto L59;
        Map<String, ? extends Object> r7 = this.b;
        if (r7 == null) goto L21;
        Object r8 = r7.get("x");
    L23:
        if ((r8 instanceof Number) == false) goto L25;
        Number r9 = (Number) r8;
    L26:
        if (r9 != null) goto L28;
        return;
    L28:
        Map<String, ? extends Object> r10 = this.b;
        if (r10 == null) goto L31;
        Object r11 = r10.get("y");
    L33:
        if ((r11 instanceof Number) == false) goto L35;
        Number r12 = (Number) r11;
    L36:
        if (r12 != null) goto L38;
        return;
    L38:
        Map<String, ? extends Object> r13 = this.b;
        if (r13 == null) goto L41;
        Object r14 = r13.get("radiusX");
    L43:
        if ((r14 instanceof Number) == false) goto L45;
        Number r15 = (Number) r14;
    L46:
        if (r15 != null) goto L48;
        return;
    L48:
        Map<String, ? extends Object> r16 = this.b;
        if (r16 == null) goto L51;
        Object r17 = r16.get("radiusY");
    L53:
        if ((r17 instanceof Number) == false) goto L55;
        r4 = (Number) r17;
    L55:
        if (r4 != null) goto L57;
        return;
    L57:
        float r18 = r9.floatValue();
        float r19 = r12.floatValue();
        float r20 = r15.floatValue();
        float r21 = r4.floatValue();
        d.a().addOval(new RectF(r18 - r20, r19 - r21, r18 + r20, r19 + r21), Path.Direction.CW);
        goto L110
    L51:
        r17 = null;
        goto L53
    L45:
        r15 = null;
        goto L46
    L41:
        r14 = null;
        goto L43
    L35:
        r12 = null;
        goto L36
    L31:
        r11 = null;
        goto L33
    L25:
        r9 = null;
        goto L26
    L21:
        r8 = null;
        goto L23
    L59:
        if (r0 != Type.rect) goto L110;
        Map<String, ? extends Object> r22 = this.b;
        if (r22 == null) goto L63;
        Object r23 = r22.get("x");
    L65:
        if ((r23 instanceof Number) == false) goto L67;
        Number r24 = (Number) r23;
    L68:
        if (r24 != null) goto L70;
        return;
    L70:
        Map<String, ? extends Object> r25 = this.b;
        if (r25 == null) goto L73;
        Object r26 = r25.get("y");
    L75:
        if ((r26 instanceof Number) == false) goto L77;
        Number r27 = (Number) r26;
    L78:
        if (r27 != null) goto L80;
        return;
    L80:
        Map<String, ? extends Object> r28 = this.b;
        if (r28 == null) goto L83;
        Object r29 = r28.get("width");
    L85:
        if ((r29 instanceof Number) == false) goto L87;
        Number r30 = (Number) r29;
    L88:
        if (r30 != null) goto L90;
        return;
    L90:
        Map<String, ? extends Object> r31 = this.b;
        if (r31 == null) goto L93;
        Object r32 = r31.get("height");
    L95:
        if ((r32 instanceof Number) == false) goto L97;
        Number r33 = (Number) r32;
    L98:
        if (r33 != null) goto L100;
        return;
    L100:
        Map<String, ? extends Object> r34 = this.b;
        if (r34 == null) goto L103;
        Object r35 = r34.get("cornerRadius");
    L105:
        if ((r35 instanceof Number) == false) goto L107;
        r2 = (Number) r35;
    L107:
        if (r2 != null) goto L109;
        return;
    L109:
        float r36 = r24.floatValue();
        float r37 = r27.floatValue();
        float r38 = r30.floatValue();
        float r39 = r33.floatValue();
        float r40 = r2.floatValue();
        d.a().addRoundRect(new RectF(r36, r37, r38 + r36, r39 + r37), r40, r40, Path.Direction.CW);
        goto L110
    L103:
        r35 = null;
        goto L105
    L97:
        r33 = null;
        goto L98
    L93:
        r32 = null;
        goto L95
    L87:
        r30 = null;
        goto L88
    L83:
        r29 = null;
        goto L85
    L77:
        r27 = null;
        goto L78
    L73:
        r26 = null;
        goto L75
    L67:
        r24 = null;
        goto L68
    L63:
        r23 = null;
        goto L65
    }

    @Nullable
    public final Path f() {
        return this.e;
    }

    @Nullable
    public final a g() {
        return this.c;
    }

    @Nullable
    public final Matrix h() {
        return this.d;
    }

    public final boolean i() {
        if (this.a != Type.keep) goto L5;
        return true;
    L5:
        return false;
    }
}
