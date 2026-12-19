package com.inmobi.media;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import com.applovin.impl.q90;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {

    @NotNull
    public static final kotlin.j a = null;

    public static final class a extends Lambda implements Function0<JSONObject> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public JSONObject invoke() {
            JSONObject r0 = new JSONObject();
            r0.put("left", 0);
            r0.put("top", 0);
            r0.put("right", 0);
            return r0.put("bottom", 0);
        }
    }

    static {
        a = kotlin.k.b(a.a);
    }

    public static final JSONObject a() {
        return (JSONObject) a.getValue();
    }

    @NotNull
    public static final JSONObject a(@NotNull WindowInsets r18) {
        Intrinsics.checkNotNullParameter(r18, "<this>");
        Intrinsics.checkNotNullParameter(r18, "<this>");
        u3 r2 = u3.a;
        if (r2.D() == false) goto L6;
        Insets r3 = androidx.core.view.v3.a(r18, WindowInsetsCompat.Type.d());
        Intrinsics.checkNotNullExpressionValue(r3, "this.getInsets(\n        …ystemGestures()\n        )");
        JSONObject r10 = new JSONObject();
        r10.put("left", r2.a(r3.left));
        r10.put("top", r2.a(r3.top));
        r10.put("right", r2.a(r3.right));
        JSONObject r4 = r10.put("bottom", r2.a(r3.bottom));
        Intrinsics.checkNotNullExpressionValue(r4, "{\n        val insets = t…rtToDp())\n        }\n    }");
    L10:
        Intrinsics.checkNotNullParameter(r18, "<this>");
        int r11 = 0;
        if (r2.D() == false) goto L14;
        Insets r5 = androidx.core.view.v3.a(r18, WindowInsetsCompat.Type.a());
        Intrinsics.checkNotNullExpressionValue(r5, "this.getInsets(\n        …displayCutout()\n        )");
        JSONObject r12 = new JSONObject();
        r12.put("left", r2.a(r5.left));
        r12.put("top", r2.a(r5.top));
        r12.put("right", r2.a(r5.right));
        JSONObject r6 = r12.put("bottom", r2.a(r5.bottom));
        Intrinsics.checkNotNullExpressionValue(r6, "{\n        val insets = t…rtToDp())\n        }\n    }");
    L34:
        Intrinsics.checkNotNullParameter(r18, "<this>");
        if (r2.E() == false) goto L50;
        RoundedCorner r1 = uf.a(r18, 3);
        RoundedCorner r7 = uf.a(r18, 0);
        RoundedCorner r13 = uf.a(r18, 1);
        RoundedCorner r0 = uf.a(r18, 2);
        if (r1 != null) goto L39;
        int r8 = 0;
    L40:
        if (r7 != null) goto L42;
        int r9 = 0;
    L43:
        if (r13 != null) goto L45;
        int r14 = 0;
    L46:
        if (r0 == null) goto L49;
        r11 = (int) (((double) q90.a(r0)) * Math.sin(Math.toRadians(45.0d)));
    L49:
        int r15 = Math.max(r8, r9);
        int r16 = Math.max(r11, r14);
        int r17 = Math.max(r9, r14);
        int r19 = Math.max(r8, r11);
        JSONObject r110 = new JSONObject();
        r110.put("left", r2.a(r15));
        r110.put("top", r2.a(r17));
        r110.put("right", r2.a(r16));
        JSONObject r20 = r110.put("bottom", r2.a(r19));
        Intrinsics.checkNotNullExpressionValue(r20, "area");
    L51:
        Intrinsics.checkNotNullParameter(r4, "area");
        Intrinsics.checkNotNullParameter(r6, "display");
        Intrinsics.checkNotNullParameter(r20, "roundedCorner");
        int r21 = Math.max(r4.optInt("left"), Math.max(r6.optInt("left"), r20.optInt("left")));
        int r22 = Math.max(r4.optInt("right"), Math.max(r6.optInt("right"), r20.optInt("right")));
        int r23 = Math.max(r4.optInt("top"), Math.max(r6.optInt("top"), r20.optInt("top")));
        int r24 = Math.max(r4.optInt("bottom"), Math.max(r6.optInt("bottom"), r20.optInt("bottom")));
        JSONObject r25 = new JSONObject();
        r25.put("left", r21);
        r25.put("top", r23);
        r25.put("right", r22);
        JSONObject r26 = r25.put("bottom", r24);
        Intrinsics.checkNotNullExpressionValue(r26, "finalSafeArea");
        return r26;
    L45:
        r14 = (int) (((double) q90.a(r13)) * Math.sin(Math.toRadians(45.0d)));
        goto L46
    L42:
        r9 = (int) (((double) q90.a(r7)) * Math.sin(Math.toRadians(45.0d)));
        goto L43
    L39:
        r8 = (int) (((double) q90.a(r1)) * Math.sin(Math.toRadians(45.0d)));
        goto L40
    L50:
        r20 = a();
        Intrinsics.checkNotNullExpressionValue(r20, "defaultJSONObjectInsets");
        goto L51
    L14:
        if (r2.B() == false) goto L32;
        JSONObject r27 = new JSONObject();
        DisplayCutout r111 = androidx.core.view.p3.a(r18);
        if (r111 != null) goto L18;
        int r112 = 0;
    L19:
        r27.put("left", r2.a(r112));
        DisplayCutout r113 = androidx.core.view.p3.a(r18);
        if (r113 != null) goto L22;
        int r114 = 0;
    L23:
        r27.put("top", r2.a(r114));
        DisplayCutout r115 = androidx.core.view.p3.a(r18);
        if (r115 != null) goto L26;
        int r116 = 0;
    L27:
        r27.put("right", r2.a(r116));
        DisplayCutout r117 = androidx.core.view.p3.a(r18);
        if (r117 != null) goto L30;
        int r118 = 0;
    L31:
        JSONObject r28 = r27.put("bottom", r2.a(r118));
        Intrinsics.checkNotNullExpressionValue(r28, "JSONObject().run {\n     …: 0).convertToDp())\n    }");
    L33:
        Intrinsics.checkNotNullExpressionValue(r28, "{\n        if (DeviceInfo…ectInsets\n        }\n    }");
        r6 = r28;
        goto L34
    L30:
        r118 = androidx.core.view.l.a(r117);
        goto L31
    L26:
        r116 = androidx.core.view.o.a(r115);
        goto L27
    L22:
        r114 = androidx.core.view.n.a(r113);
        goto L23
    L18:
        r112 = androidx.core.view.m.a(r111);
        goto L19
    L32:
        r28 = a();
        goto L33
    L6:
        if (r2.C() == false) goto L8;
        JSONObject r29 = new JSONObject();
        r29.put("left", r2.a(androidx.core.view.r3.a(r18).left));
        r29.put("top", r2.a(androidx.core.view.r3.a(r18).top));
        r29.put("right", r2.a(androidx.core.view.r3.a(r18).right));
        r4 = r29.put("bottom", r2.a(androidx.core.view.r3.a(r18).bottom));
        Intrinsics.checkNotNullExpressionValue(r4, "JSONObject().run {\n     …ttom.convertToDp())\n    }");
    L9:
        Intrinsics.checkNotNullExpressionValue(r4, "{\n        if (DeviceInfo…ectInsets\n        }\n    }");
        goto L10
    L8:
        r4 = a();
        goto L9
    }
}
