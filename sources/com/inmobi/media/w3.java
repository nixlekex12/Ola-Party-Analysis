package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import androidx.core.view.WindowInsetsCompat;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class w3 {

    @NotNull
    public static final w3 a = null;

    @NotNull
    public static final x3 b = null;

    @NotNull
    public static final a c = null;

    @Nullable
    public static String d = null;
    public static float e = -1.0f;
    public static boolean f = true;

    @Nullable
    public static JSONObject g;

    @Nullable
    public static Integer h;

    @Nullable
    public static Float i;
    public static final boolean j = false;

    public static final class a {
        public final int a;
        public final int b;

        public a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        a = new w3();
        b = new x3(0, 0, 2.0f);
        c = new a(0, 0);
        j = u3.a.x();
    }

    public w3() {
    }

    public static final void a(WindowInsets r11, Context r12) {
        Intrinsics.checkNotNullParameter(r11, "$insets");
        String r13 = zl.a(androidx.core.view.r3.a(r11));     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r13, "insets.systemGestureInsets.toString()");     // Catch: Exception -> L35
        boolean r0 = false;
        Object[] r14 = new Regex("Insets").split(r13, 0).toArray(new String[0]);     // Catch: Exception -> L35
        if (r14 == null) goto L34;
        String[] r15 = (String[]) r14;     // Catch: Exception -> L35
        StringBuffer r2 = new StringBuffer();     // Catch: Exception -> L35
        if (r15.length <= 1) goto L29;
        Object[] r16 = new Regex(",").split(new Regex("[^0-9,=a-zA-Z]*").replace(r15[1], ""), 0).toArray(new String[0]);     // Catch: Exception -> L35
        if (r16 == null) goto L27;
        String[] r17 = (String[]) r16;     // Catch: Exception -> L35
        r2.append("{");     // Catch: Exception -> L35
        int r3 = r17.length - 1;     // Catch: Exception -> L35
        if (r3 < 0) goto L25;
        int r5 = 0;
    L13:
        int r6 = r5 + 1;     // Catch: Exception -> L35
        Object[] r7 = new Regex(ContainerUtils.KEY_VALUE_DELIMITER).split(r17[r5], 0).toArray(new String[0]);     // Catch: Exception -> L35
        if (r7 == null) goto L24;
        String[] r8 = (String[]) r7;     // Catch: Exception -> L35
        if (r8.length != 2) goto L20;
        r2.append('\"' + r8[0] + '\"');     // Catch: Exception -> L35
        r2.append(":");     // Catch: Exception -> L35
        r2.append(b(Integer.parseInt(r8[1])));     // Catch: Exception -> L35
        if (r5 >= (r17.length - 1)) goto L20;
        r2.append(", ");     // Catch: Exception -> L35
    L20:
        if (r6 > r3) goto L25;
        r5 = r6;
        goto L13
    L24:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L35
    L25:
        r2.append("}");     // Catch: Exception -> L35
        goto L29
    L27:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L35
    L29:
        if (r2.length() <= 0) goto L31;
        r0 = true;
    L31:
        if (r0 == false) goto L40;
        d = r2.toString();     // Catch: Exception -> L35
        t6.a r18 = t6.b;     // Catch: Exception -> L35
        Intrinsics.e(r12);     // Catch: Exception -> L35
        r18.a(r12, "display_info_store").b("gesture_margin", r2.toString());     // Catch: Exception -> L35
        return;
    L40:
        return;
    L34:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Exception -> L35
    L35:
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
    }

    public static final void a(Integer r2, Context r3) {
        Intrinsics.checkNotNullParameter(r3, "$context");
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("navBarType cached - ", r2);
        h = r2;
        t6 r4 = t6.b.a(r3, "display_info_store");
        if (r2 != null) goto L5;
        int r5 = -1;
    L6:
        r4.b("nav_bar_type", r5);
        return;
    L5:
        r5 = r2.intValue();
        goto L6
    }

    public static final void a(Map r4, Context r5) {
        Intrinsics.checkNotNullParameter(r4, "$value");
        Intrinsics.checkNotNullParameter(r5, "$context");
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("safe Area cached - ", r4);
        if (g != null) goto L5;
        g = new JSONObject();
    L5:
        Iterator r0 = r4.keySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        int r1 = ((Number) r0.next()).intValue();
        JSONObject r2 = g;
        if (r2 == null) goto L7;
        r2.put(String.valueOf(r1), r4.get(Integer.valueOf(r1)));
        goto L7
    L12:
        t6 r6 = t6.b.a(r5, "display_info_store");
        JSONObject r7 = g;
        if (r7 != null) goto L15;
        String r8 = null;
    L16:
        r6.b("safe_area", r8);
        return;
    L15:
        r8 = r7.toString();
        goto L16
    }

    @JvmStatic
    public static final int b(int r1) {
        return kotlin.math.a.b(r1 / a.b());
    L5:
        return 0;
    }

    @Deprecated
    @JvmStatic
    @RequiresApi
    public static final void b(@Nullable Context r2) {
        if (f == false) goto L6;
        return;
    L6:
        if ((r2 instanceof Activity) == true) goto L8;
        return;
    L8:
        Window r0 = ((Activity) r2).getWindow();
        if (r0 != null) goto L11;
        return;
    L11:
        WindowInsets r1 = androidx.core.view.g1.a(r0.getDecorView());
        if (r1 != null) goto L14;
        return;
    L14:
        a.a(r2, r1);
    }

    public final int a(int r2) {
        return (int) (r2 * b());
    }

    public final int a(@NotNull WindowInsets r4) {
        Intrinsics.checkNotNullParameter(r4, "insets");
        int r1 = 1;
        if (u3.a.D() == false) goto L27;
        va r0 = wa.a(a.h());
        Insets r5 = androidx.core.view.v3.a(r4, WindowInsetsCompat.Type.d());
        Intrinsics.checkNotNullExpressionValue(r5, "insets.getInsets(WindowI…at.Type.systemGestures())");
        int r2 = r0.ordinal();
        if (r2 == 0) goto L24;
        if (r2 == 1) goto L19;
        if (r2 == 2) goto L24;
        if (r2 != 3) goto L17;
        if (r5.right == 0) goto L14;
    L28:
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("getNavigationBarTypeByInsets - ", Integer.valueOf(r1));
        return r1;
    L14:
        if (r5.bottom != 0) goto L28;
    L17:
        throw new NoWhenBranchMatchedException();
    L19:
        if (r5.left != 0) goto L28;
        if (r5.bottom != 0) goto L28;
    L24:
        if (r5.left != 0) goto L28;
        if (r5.right != 0) goto L28;
    L27:
        r1 = 0;
        goto L28
    }

    public final Display a(Context r3) {
        if (u3.a.w() == false) goto L11;
        Object r4 = r3.getSystemService("display");
        if ((r4 instanceof DisplayManager) == false) goto L7;
        DisplayManager r5 = (DisplayManager) r4;
    L8:
        if (r5 != null) goto L19;
        return null;
    L19:
        return r5.getDisplay(0);
    L7:
        r5 = null;
        goto L8
    L11:
        Object r6 = r3.getSystemService("window");
        if ((r6 instanceof WindowManager) == false) goto L14;
        WindowManager r7 = (WindowManager) r6;
    L15:
        if (r7 != null) goto L18;
        return null;
    L18:
        return r7.getDefaultDisplay();
    L14:
        r7 = null;
        goto L15
    }

    public final String a() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return "0x0";
    L5:
        Display r1 = a(r0);
        if (r1 != null) goto L8;
        return "0x0";
    L8:
        DisplayMetrics r2 = new DisplayMetrics();
        r1.getMetrics(r2);
        int r3 = r2.widthPixels;
        int r4 = r2.heightPixels;
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        r5.append('x');
        r5.append(r4);
        return r5.toString();
    }

    @Deprecated
    @RequiresApi
    public final void a(@Nullable final Context r2, @NotNull final WindowInsets r3) {
        Intrinsics.checkNotNullParameter(r3, "insets");
        if (f == false) goto L5;
        return;
    L5:
        vc.a(new cm(r3, r2));
    }

    public final void a(@Nullable final Integer r3) {
        final Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        vc.a(new bm(r3, r0));
    }

    public final void a(@NotNull final Map<Integer, ? extends JSONObject> r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        final Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        vc.a(new am(r3, r0));
    }

    public final float b() {
        boolean r1 = true;
        if (e != (-1.0f)) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L21;
        Context r2 = vc.d();
        if (r2 != null) goto L10;
        return 2.0f;
    L10:
        Display r3 = a(r2);
        if (r3 != null) goto L13;
        return 2.0f;
    L13:
        DisplayMetrics r4 = new DisplayMetrics();
        r3.getMetrics(r4);
        float r5 = r4.density;
        if (r5 == 0.0f) goto L17;
        r1 = false;
    L17:
        if (r1 == false) goto L19;
        return 2.0f;
    L19:
        e = r5;
    L21:
        return e;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final Map<String, String> c() {
        HashMap r0 = new HashMap();
        r0.put("d-device-screen-density", String.valueOf(b()));     // Catch: Exception -> L9
        x3 r2 = d();     // Catch: Exception -> L9
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L9
        r3.append(r2.a);     // Catch: Exception -> L9
        r3.append('X');     // Catch: Exception -> L9
        r3.append(r2.b);     // Catch: Exception -> L9
        r0.put("d-device-screen-size", r3.toString());     // Catch: Exception -> L9
        r0.put("d-density-dependent-screen-size", a());     // Catch: Exception -> L9
        r0.put("d-orientation", String.valueOf(h()));     // Catch: Exception -> L9
        Float r4 = i;     // Catch: Exception -> L9
        if (r4 != null) goto L6;
        float r5 = 37.0f;
    L7:
        r0.put("d-textsize", String.valueOf(r5));     // Catch: Exception -> L9
    L11:
        return r0;
    L6:
        r5 = r4.floatValue();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        Intrinsics.o("SDK encountered unexpected error in getting display info; ", e.getMessage());
        goto L11
    }

    @NotNull
    public final x3 d() {
        Context r0 = vc.d();
        if (r0 == null) goto L5;
        Display r1 = a(r0);
        if (r1 == null) goto L9;
        DisplayMetrics r2 = new DisplayMetrics();
        r1.getMetrics(r2);
        float r3 = r2.density;
        return new x3((int) (r2.widthPixels / r3), (int) (r2.heightPixels / r3), r3);
    L9:
        return b;
    L5:
        return b;
    }

    @Nullable
    public final String e() {
        String r1 = null;
        if (f == false) goto L5;
        return null;
    L5:
        String r0 = d;
        if (r0 == null) goto L8;
        return r0;
    L8:
        Context r2 = vc.d();
        if (r2 == null) goto L12;
        r1 = t6.b.a(r2, "display_info_store").a("gesture_margin", null);
    L12:
        d = r1;
        return r1;
    }

    @Nullable
    public final Integer f() {
        return h;
    }

    @Nullable
    public final Integer g() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return null;
    L5:
        int r1 = Settings.Secure.getInt(r0.getContentResolver(), "navigation_mode", -1);
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L14;
        if (r1 == 2) goto L15;
        return null;
    L15:
        return 1;
    L14:
        return 0;
    }

    public final byte h() {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return 1;
    L5:
        Display r1 = a(r0);
        if (r1 != null) goto L8;
        return 1;
    L8:
        int r2 = r1.getRotation();
        if (r2 != 0) goto L11;
        return 1;
    L11:
        if (r2 != 1) goto L13;
        return 3;
    L13:
        if (r2 == 2) goto L19;
        if (r2 == 3) goto L17;
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        return 1;
    L17:
        return 4;
    L19:
        return 2;
    }

    @NotNull
    public final x3 i() {
        Context r0 = vc.d();
        if (r0 == null) goto L5;
        Display r1 = a(r0);
        if (r1 == null) goto L9;
        DisplayMetrics r2 = new DisplayMetrics();
        r1.getRealMetrics(r2);
        float r3 = r2.density;
        return new x3((int) (r2.widthPixels / r3), (int) (r2.heightPixels / r3), r3);
    L9:
        return b;
    L5:
        return b;
    }
}
