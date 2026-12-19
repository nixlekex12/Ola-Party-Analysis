package com.opensource.svgaplayer.entities;

import android.graphics.Matrix;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.Layout;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class f {
    private double a;

    @NotNull
    private com.opensource.svgaplayer.utils.e b;

    @NotNull
    private Matrix c;

    @Nullable
    private b d;

    @NotNull
    private List<SVGAVideoShapeEntity> e;

    public f(@NotNull FrameEntity r13) {
        Intrinsics.checkNotNullParameter(r13, "obj");
        this.b = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, 0.0d, 0.0d);
        this.c = new Matrix();
        this.e = r.m();
        Float r0 = r13.alpha;
        if (r0 == null) goto L5;
        float r1 = r0.floatValue();
    L6:
        this.a = r1;
        Layout r2 = r13.layout;
        if (r2 == null) goto L25;
        Float r3 = r2.x;
        if (r3 == null) goto L11;
        float r4 = r3.floatValue();
    L12:
        double r5 = r4;
        Float r6 = r2.y;
        if (r6 == null) goto L15;
        float r7 = r6.floatValue();
    L16:
        double r8 = r7;
        Float r9 = r2.width;
        if (r9 == null) goto L19;
        float r10 = r9.floatValue();
    L20:
        double r11 = r10;
        Float r12 = r2.height;
        if (r12 == null) goto L23;
        float r14 = r12.floatValue();
    L24:
        this.b = new com.opensource.svgaplayer.utils.e(r5, r8, r11, r14);
        goto L25
    L23:
        r14 = 0.0f;
        goto L24
    L19:
        r10 = 0.0f;
        goto L20
    L15:
        r7 = 0.0f;
        goto L16
    L11:
        r4 = 0.0f;
    L25:
        Transform r15 = r13.transform;
        boolean r16 = true;
        if (r15 == null) goto L52;
        float[] r17 = new float[9];
        Float r18 = r15.a;
        if (r18 != null) goto L30;
        float r19 = 1.0f;
    L31:
        Float r20 = r15.b;
        if (r20 != null) goto L34;
        float r21 = 0.0f;
    L35:
        Float r22 = r15.c;
        if (r22 != null) goto L38;
        float r23 = 0.0f;
    L39:
        Float r24 = r15.d;
        if (r24 != null) goto L42;
        float r25 = 1.0f;
    L43:
        Float r110 = r15.tx;
        if (r110 != null) goto L46;
        float r111 = 0.0f;
    L47:
        Float r26 = r15.ty;
        if (r26 != null) goto L50;
        float r27 = 0.0f;
    L51:
        r17[0] = r19;
        r17[1] = r23;
        r17[2] = r111;
        r17[3] = r21;
        r17[4] = r25;
        r17[5] = r27;
        r17[6] = 0.0f;
        r17[7] = 0.0f;
        r17[8] = 1.0f;
        this.c.setValues(r17);
        goto L52
    L50:
        Intrinsics.checkNotNullExpressionValue(r26, "it.ty ?: 0.0f");
        r27 = r26.floatValue();
        goto L51
    L46:
        Intrinsics.checkNotNullExpressionValue(r110, "it.tx ?: 0.0f");
        r111 = r110.floatValue();
        goto L47
    L42:
        Intrinsics.checkNotNullExpressionValue(r24, "it.d ?: 1.0f");
        r25 = r24.floatValue();
        goto L43
    L38:
        Intrinsics.checkNotNullExpressionValue(r22, "it.c ?: 0.0f");
        r23 = r22.floatValue();
        goto L39
    L34:
        Intrinsics.checkNotNullExpressionValue(r20, "it.b ?: 0.0f");
        r21 = r20.floatValue();
        goto L35
    L30:
        Intrinsics.checkNotNullExpressionValue(r18, "it.a ?: 1.0f");
        r19 = r18.floatValue();
    L52:
        String r28 = r13.clipPath;
        if (r28 != null) goto L55;
    L63:
        List<ShapeEntity> r112 = r13.shapes;
        Intrinsics.checkNotNullExpressionValue(r112, "obj.shapes");
        ArrayList r29 = new ArrayList(r.w(r112, 10));
        Iterator<T> r113 = r112.iterator();
    L65:
        if (r113.hasNext() == false) goto L67;
        ShapeEntity r30 = (ShapeEntity) r113.next();
        Intrinsics.checkNotNullExpressionValue(r30, "it");
        r29.add(new SVGAVideoShapeEntity(r30));
        goto L65
    L67:
        this.e = r29;
        return;
    L55:
        if (r28.length() > 0) goto L58;
        r16 = false;
    L58:
        if (r16 == true) goto L61;
        r28 = null;
    L61:
        if (r28 == null) goto L63;
        this.d = new b(r28);
        goto L63
    L5:
        r1 = 0.0f;
        goto L6
    }

    public f(@NotNull JSONObject r16) {
        f r0 = this;
        Intrinsics.checkNotNullParameter(r16, "obj");
        r0.b = new com.opensource.svgaplayer.utils.e(0.0d, 0.0d, 0.0d, 0.0d);
        r0.c = new Matrix();
        r0.e = r.m();
        r0.a = r16.optDouble("alpha", 0.0d);
        JSONObject r2 = r16.optJSONObject("layout");
        if (r2 == null) goto L5;
        r0.b = new com.opensource.svgaplayer.utils.e(r2.optDouble("x", 0.0d), r2.optDouble("y", 0.0d), r2.optDouble("width", 0.0d), r2.optDouble("height", 0.0d));
    L5:
        JSONObject r3 = r16.optJSONObject("transform");
        if (r3 == null) goto L8;
        double r11 = r3.optDouble("a", 1.0d);
        double r13 = r3.optDouble("b", 0.0d);
        double r5 = r3.optDouble("c", 0.0d);
        double r8 = r3.optDouble("d", 1.0d);
        float r4 = (float) r5;
        boolean r6 = true;
        float[] r7 = {(float) r11, r4, (float) r3.optDouble("tx", 0.0d), (float) r13, (float) r8, (float) r3.optDouble("ty", 0.0d), 0.0f, 0.0f, 1.0f};
        r0 = this;
        r0.c.setValues(r7);
    L9:
        String r1 = r16.optString("clipPath");
        if (r1 != null) goto L12;
    L17:
        JSONArray r9 = r16.optJSONArray("shapes");
        if (r9 == null) goto L30;
        ArrayList r10 = new ArrayList();
        int r12 = r9.length();
        int r14 = 0;
    L20:
        if (r14 >= r12) goto L25;
        JSONObject r15 = r9.optJSONObject(r14);
        if (r15 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r15, "optJSONObject(i)");
        r10.add(new SVGAVideoShapeEntity(r15));
    L24:
        r14 = r14 + 1;
        goto L20
    L25:
        r0.e = r.U0(r10);
        return;
    L30:
        return;
    L12:
        if (r1.length() > 0) goto L15;
        r6 = false;
    L15:
        if (r6 == false) goto L17;
        r0.d = new b(r1);
        goto L17
    L8:
        r6 = true;
        goto L9
    }

    public final double a() {
        return this.a;
    }

    @NotNull
    public final com.opensource.svgaplayer.utils.e b() {
        return this.b;
    }

    @Nullable
    public final b c() {
        return this.d;
    }

    @NotNull
    public final List<SVGAVideoShapeEntity> d() {
        return this.e;
    }

    @NotNull
    public final Matrix e() {
        return this.c;
    }

    public final void f(@NotNull List<SVGAVideoShapeEntity> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }
}
