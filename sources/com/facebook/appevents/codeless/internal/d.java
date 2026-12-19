package com.facebook.appevents.codeless.internal;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.annotation.RestrictTo;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class d {

    @NotNull
    public static final d a = null;
    private static final String b = null;

    @NotNull
    private static WeakReference<View> c;

    @Nullable
    private static Method d;

    static {
        a = new d();
        b = d.class.getCanonicalName();
        c = new WeakReference(null);
    }

    private d() {
    }

    @JvmStatic
    @Nullable
    public static final View a(@Nullable View r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L5;
        return null;
    L5:
        if (r3 == null) goto L15;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        goto L15
    L7:
        if (a.q(r3) == true) goto L8;
        Object r4 = r3.getParent();     // Catch: Throwable -> L13
        if ((r4 instanceof View) == false) goto L15;
        r3 = (View) r4;     // Catch: Throwable -> L13
        goto L5
    L8:
        return r3;
    L15:
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<View> b(@Nullable View r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L17;
        return null;
    L17:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L14
        if ((r7 instanceof ViewGroup) == false) goto L13;
        int r3 = ((ViewGroup) r7).getChildCount();     // Catch: Throwable -> L14
        int r4 = 0;
        if (r3 <= 0) goto L13;
    L9:
        int r5 = r4 + 1;     // Catch: Throwable -> L14
        r1.add(((ViewGroup) r7).getChildAt(r4));     // Catch: Throwable -> L14
        if (r5 >= r3) goto L13;
        r4 = r5;
    L13:
        return r1;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    @JvmStatic
    public static final int c(@NotNull View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L49;
        return 0;
    L49:
        Intrinsics.checkNotNullParameter(r5, "view");     // Catch: Throwable -> L46
        if ((r5 instanceof ImageView) == false) goto L8;
        int r1 = 2;
    L10:
        if (r5.isClickable() == false) goto L13;
        r1 = r1 | 32;     // Catch: Throwable -> L46
    L13:
        if (o(r5) == false) goto L16;
        r1 = r1 | 512;     // Catch: Throwable -> L46
    L16:
        if ((r5 instanceof TextView) == false) goto L29;
        int r2 = (r1 | Segment.SHARE_MINIMUM) | 1;     // Catch: Throwable -> L46
        if ((r5 instanceof Button) == false) goto L26;
        r2 = r2 | 4;     // Catch: Throwable -> L46
        if ((r5 instanceof Switch) == false) goto L23;
        r2 = r2 | Segment.SIZE;     // Catch: Throwable -> L46
        goto L26
    L23:
        if ((r5 instanceof CheckBox) == false) goto L26;
        r2 = r2 | 32768;     // Catch: Throwable -> L46
    L26:
        if ((r5 instanceof EditText) == true) goto L51;
        return r2;
    L51:
        return r2 | 2048;
    L29:
        if ((r5 instanceof Spinner) == true) goto L45;
        if ((r5 instanceof DatePicker) == true) goto L45;
        if ((r5 instanceof RatingBar) == false) goto L37;
        return r1 | 65536;
    L37:
        if ((r5 instanceof RadioGroup) == false) goto L40;
        return r1 | 16384;
    L40:
        if ((r5 instanceof ViewGroup) == true) goto L42;
        return r1;
    L42:
        if (a.p(r5, c.get()) == true) goto L56;
        return r1;
    L56:
        return r1 | 64;
    L45:
        return r1 | 4096;
    L8:
        r1 = 0;
    L46:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return 0;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject d(@NotNull View r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L23;
        return null;
    L23:
        Intrinsics.checkNotNullParameter(r7, "view");     // Catch: Throwable -> L20
        if (Intrinsics.c(r7.getClass().getName(), "com.facebook.react.ReactRootView") == false) goto L8;
        c = new WeakReference(r7);     // Catch: Throwable -> L20
    L8:
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L20
        s(r7, r1);     // Catch: JSONException -> L17 Throwable -> L20
        JSONArray r3 = new JSONArray();     // Catch: JSONException -> L17 Throwable -> L20
        List<View> r8 = b(r7);     // Catch: JSONException -> L17 Throwable -> L20
        int r4 = 0;
        int r5 = r8.size() - 1;     // Catch: JSONException -> L17 Throwable -> L20
        if (r5 < 0) goto L15;
    L11:
        int r6 = r4 + 1;     // Catch: JSONException -> L17 Throwable -> L20
        r3.put(d(r8.get(r4)));     // Catch: JSONException -> L17 Throwable -> L20
        if (r6 > r5) goto L15;
        r4 = r6;
    L15:
        r1.put("childviews", r3);     // Catch: JSONException -> L17 Throwable -> L20
    L19:
        return r1;
    L17:
        e = move-exception;
        Log.e(b, "Failed to create JSONObject for view.", e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    private final JSONObject e(View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return null;
    L14:
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L11
        r0.put("top", r5.getTop());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put("left", r5.getLeft());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put("width", r5.getWidth());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put("height", r5.getHeight());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put("scrollx", r5.getScrollX());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put("scrolly", r5.getScrollY());     // Catch: JSONException -> L8 Throwable -> L11
        r0.put(RemoteMessageConst.Notification.VISIBILITY, r5.getVisibility());     // Catch: JSONException -> L8 Throwable -> L11
    L10:
        return r0;
    L8:
        e = move-exception;
        Log.e(b, "Failed to create JSONObject for dimension.", e);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final Class<?> f(String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return null;
    L11:
        goto L14
    L13:
        return Class.forName(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L14:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final View.OnClickListener g(@Nullable View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L23;
        return null;
    L23:
        Field r1 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");     // Catch: Throwable -> L19 Throwable -> L22
        if (r1 == null) goto L8;
        r1.setAccessible(true);     // Catch: Throwable -> L19 Throwable -> L22
    L8:
        Object r6 = r1.get(r5);     // Catch: Throwable -> L19 Throwable -> L22
        if (r6 != null) goto L11;
        return null;
    L11:
        Field r2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");     // Catch: Throwable -> L19 Throwable -> L22
        if (r2 == null) goto L18;
        r2.setAccessible(true);     // Catch: Throwable -> L19 Throwable -> L22
        Object r7 = r2.get(r6);     // Catch: Throwable -> L19 Throwable -> L22
        if (r7 == null) goto L17;
        return (View.OnClickListener) r7;
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");     // Catch: Throwable -> L19 Throwable -> L22
    L18:
        return null;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
    L21:
        return null;
    }

    @JvmStatic
    @Nullable
    public static final View.OnTouchListener h(@Nullable View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L33;
        return null;
    L33:
        Field r1 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
        if (r1 == null) goto L8;
        r1.setAccessible(true);     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
    L8:
        Object r6 = r1.get(r5);     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
        if (r6 != null) goto L11;
        return null;
    L11:
        Field r2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
        if (r2 == null) goto L18;
        r2.setAccessible(true);     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
        Object r7 = r2.get(r6);     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
        if (r7 == null) goto L17;
        return (View.OnTouchListener) r7;
    L17:
        throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");     // Catch: Throwable -> L19 IllegalAccessException -> L21 ClassNotFoundException -> L24 NoSuchFieldException -> L26
    L18:
        return null;
    L21:
        e = e;
        z0 r3 = z0.a;     // Catch: Throwable -> L19
        String r4 = b;     // Catch: Throwable -> L19
    L23:
        z0.k0(r4, e);     // Catch: Throwable -> L19
        return null;
    L24:
        e = e;
        z0 r8 = z0.a;     // Catch: Throwable -> L19
        r4 = b;     // Catch: Throwable -> L19
    L26:
        e = e;
        z0 r9 = z0.a;     // Catch: Throwable -> L19
        r4 = b;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String i(@Nullable View r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L25;
        return null;
    L25:
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    L6:
        if ((r3 instanceof EditText) == false) goto L10;
        TextView r4 = (EditText) r3;     // Catch: Throwable -> L22
    L8:
        CharSequence r5 = r4.getHint();     // Catch: Throwable -> L22
    L15:
        if (r5 == null) goto L27;
        String r6 = r5.toString();     // Catch: Throwable -> L22
        if (r6 != null) goto L21;
        return "";
    L21:
        return r6;
    L27:
        return "";
    L10:
        if ((r3 instanceof TextView) == false) goto L13;
        r4 = (TextView) r3;     // Catch: Throwable -> L22
        goto L8
    L13:
        r5 = null;
        goto L15
    }

    @JvmStatic
    @Nullable
    public static final ViewGroup j(@Nullable View r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L5;
        return null;
    L5:
        if (r3 != null) goto L15;
        return null;
    L15:
        ViewParent r4 = r3.getParent();     // Catch: Throwable -> L12
        if ((r4 instanceof ViewGroup) == false) goto L17;
        return (ViewGroup) r4;
    L17:
        return null;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String k(@Nullable View r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L57;
        return null;
    L57:
    L54:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return null;
    L6:
        if ((r11 instanceof TextView) == false) goto L15;
        CharSequence r1 = ((TextView) r11).getText();     // Catch: Throwable -> L54
        if ((r11 instanceof Switch) == false) goto L47;
        if (((Switch) r11).isChecked() == false) goto L12;
        String r12 = "1";
    L13:
        r1 = r12;
        goto L47
    L12:
        r12 = "0";
    L47:
        if (r1 == null) goto L61;
        String r0 = r1.toString();     // Catch: Throwable -> L54
        if (r0 != null) goto L53;
        return "";
    L53:
        return r0;
    L61:
        return "";
    L15:
        if ((r11 instanceof Spinner) == false) goto L22;
        if (((Spinner) r11).getCount() <= 0) goto L45;
        Object r13 = ((Spinner) r11).getSelectedItem();     // Catch: Throwable -> L54
        if (r13 == null) goto L45;
        r1 = r13.toString();     // Catch: Throwable -> L54
    L45:
        r1 = null;
        goto L47
    L22:
        int r6 = 0;
        if ((r11 instanceof DatePicker) == false) goto L27;
        int r2 = ((DatePicker) r11).getYear();     // Catch: Throwable -> L54
        int r7 = ((DatePicker) r11).getMonth();     // Catch: Throwable -> L54
        int r14 = ((DatePicker) r11).getDayOfMonth();     // Catch: Throwable -> L54
        d0 r8 = d0.a;     // Catch: Throwable -> L54
        r1 = String.format("%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r2), Integer.valueOf(r7), Integer.valueOf(r14)}, 3));     // Catch: Throwable -> L54
    L25:
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L54
        goto L47
    L27:
        if ((r11 instanceof TimePicker) == false) goto L30;
        Integer r3 = ((TimePicker) r11).getCurrentHour();     // Catch: Throwable -> L54
        Intrinsics.checkNotNullExpressionValue(r3, "view.currentHour");     // Catch: Throwable -> L54
        int r4 = r3.intValue();     // Catch: Throwable -> L54
        Integer r15 = ((TimePicker) r11).getCurrentMinute();     // Catch: Throwable -> L54
        Intrinsics.checkNotNullExpressionValue(r15, "view.currentMinute");     // Catch: Throwable -> L54
        int r16 = r15.intValue();     // Catch: Throwable -> L54
        d0 r9 = d0.a;     // Catch: Throwable -> L54
        r1 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(r4), Integer.valueOf(r16)}, 2));     // Catch: Throwable -> L54
        goto L25
    L30:
        if ((r11 instanceof RadioGroup) == false) goto L42;
        int r5 = ((RadioGroup) r11).getCheckedRadioButtonId();     // Catch: Throwable -> L54
        int r10 = ((RadioGroup) r11).getChildCount();     // Catch: Throwable -> L54
        if (r10 <= 0) goto L45;
    L33:
        int r17 = r6 + 1;     // Catch: Throwable -> L54
        View r18 = ((RadioGroup) r11).getChildAt(r6);     // Catch: Throwable -> L54
        if (r18.getId() == r5) goto L36;
    L38:
        if (r17 >= r10) goto L45;
        r6 = r17;
        goto L33
    L36:
        if ((r18 instanceof RadioButton) == false) goto L38;
        r1 = ((RadioButton) r18).getText();     // Catch: Throwable -> L54
        goto L47
    L42:
        if ((r11 instanceof RatingBar) == false) goto L45;
        r1 = String.valueOf(((RatingBar) r11).getRating());     // Catch: Throwable -> L54
        goto L47
    }

    private final View l(float[] r5, View r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L38;
        return null;
    L38:
        n();     // Catch: Throwable -> L35
        Method r0 = d;     // Catch: Throwable -> L35
        if (r0 == null) goto L34;
        if (r6 == null) goto L34;
        if (r0 == null) goto L29;
        Object r7 = r0.invoke(null, new Object[]{r5, r6});     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
        if (r7 == null) goto L23;
        View r8 = (View) r7;     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
        if (r8.getId() <= 0) goto L34;
        Object r9 = r8.getParent();     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
        if (r9 == null) goto L21;
        return (View) r9;
    L21:
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
    L23:
        throw new NullPointerException("null cannot be cast to non-null type android.view.View");     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
    L29:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: InvocationTargetException -> L24 IllegalAccessException -> L26 Throwable -> L35
    L26:
        e = e;
        z0 r10 = z0.a;     // Catch: Throwable -> L35
        String r11 = b;     // Catch: Throwable -> L35
    L31:
        z0.k0(r11, e);     // Catch: Throwable -> L35
    L24:
        e = e;
        z0 r12 = z0.a;     // Catch: Throwable -> L35
        r11 = b;     // Catch: Throwable -> L35
    L34:
        return null;
    L35:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final float[] m(View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L11;
        return null;
    L11:
        int[] r2 = new int[2];     // Catch: Throwable -> L8
        r5.getLocationOnScreen(r2);     // Catch: Throwable -> L8
        return new float[]{r2[0], r2[1]};
    L8:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final void n() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (d == null) goto L24;
        return;
    L24:
        Method r0 = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", new Class[]{float[].class, ViewGroup.class});     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L16 Throwable -> L20
        d = r0;     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L16 Throwable -> L20
        if (r0 == null) goto L12;
        r0.setAccessible(true);     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L16 Throwable -> L20
        return;
    L12:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: NoSuchMethodException -> L13 ClassNotFoundException -> L16 Throwable -> L20
    L16:
        e = e;
        z0 r1 = z0.a;     // Catch: Throwable -> L20
        String r2 = b;     // Catch: Throwable -> L20
    L15:
        z0.k0(r2, e);     // Catch: Throwable -> L20
        return;
    L13:
        e = e;
        z0 r3 = z0.a;     // Catch: Throwable -> L20
        r2 = b;     // Catch: Throwable -> L20
        goto L15
    }

    @JvmStatic
    private static final boolean o(View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L22;
        return false;
    L22:
        ViewParent r6 = r5.getParent();     // Catch: Throwable -> L19
        if ((r6 instanceof AdapterView) == false) goto L8;
        return true;
    L8:
        d r1 = a;     // Catch: Throwable -> L19
        Class<?> r4 = r1.f("android.support.v4.view.NestedScrollingChild");     // Catch: Throwable -> L19
        if (r4 != null) goto L11;
    L13:
        Class<?> r2 = r1.f("androidx.core.view.NestedScrollingChild");     // Catch: Throwable -> L19
        if (r2 == null) goto L24;
        if (r2.isInstance(r6) == false) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L11:
        if (r4.isInstance(r6) == false) goto L13;
        return true;
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
        return false;
    }

    private final boolean q(View r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return false;
    L10:
        return Intrinsics.c(r3.getClass().getName(), "com.facebook.react.ReactRootView");
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @JvmStatic
    public static final void r(@NotNull View r5, @Nullable View.OnClickListener r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L31;
        return;
    L31:
        Intrinsics.checkNotNullParameter(r5, "view");     // Catch: Throwable -> L27
        Object r1 = null;
        Field r2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");     // Catch: Throwable -> L11 Exception -> L30 Throwable -> L27
        Field r3 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");     // Catch: Throwable -> L10 Exception -> L30 Throwable -> L27
    L13:
        if (r2 == null) goto L25;
        if (r3 == null) goto L25;
        r2.setAccessible(true);     // Catch: Exception -> L30 Throwable -> L27
        r3.setAccessible(true);     // Catch: Exception -> L30 Throwable -> L27
        r2.setAccessible(true);     // Catch: IllegalAccessException -> L20 Exception -> L30 Throwable -> L27
        r1 = r2.get(r5);     // Catch: IllegalAccessException -> L20 Exception -> L30 Throwable -> L27
    L21:
        if (r1 != null) goto L24;
        r5.setOnClickListener(r6);     // Catch: Exception -> L30 Throwable -> L27
        return;
    L24:
        r3.set(r1, r6);     // Catch: Exception -> L30 Throwable -> L27
        return;
    L25:
        r5.setOnClickListener(r6);     // Catch: Exception -> L30 Throwable -> L27
        return;
    L12:
        r3 = null;
    L11:
        r2 = null;
        goto L12
    L39:
        return;
    L27:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
    }

    @JvmStatic
    public static final void s(@NotNull View r8, @NotNull JSONObject r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(d.class) == false) goto L24;
        return;
    L24:
        Intrinsics.checkNotNullParameter(r8, "view");     // Catch: Throwable -> L21
        Intrinsics.checkNotNullParameter(r9, "json");     // Catch: Throwable -> L21
        String r1 = k(r8);     // Catch: JSONException -> L18 Throwable -> L21
        String r2 = i(r8);     // Catch: JSONException -> L18 Throwable -> L21
        Object r3 = r8.getTag();     // Catch: JSONException -> L18 Throwable -> L21
        CharSequence r4 = r8.getContentDescription();     // Catch: JSONException -> L18 Throwable -> L21
        r9.put("classname", r8.getClass().getCanonicalName());     // Catch: JSONException -> L18 Throwable -> L21
        r9.put("classtypebitmask", c(r8));     // Catch: JSONException -> L18 Throwable -> L21
        r9.put("id", r8.getId());     // Catch: JSONException -> L18 Throwable -> L21
        if (b.g(r8) == true) goto L10;
        r9.put("text", z0.k(z0.I0(r1), ""));     // Catch: JSONException -> L18 Throwable -> L21
    L11:
        r9.put("hint", z0.k(z0.I0(r2), ""));     // Catch: JSONException -> L18 Throwable -> L21
        if (r3 == null) goto L14;
        r9.put(RemoteMessageConst.Notification.TAG, z0.k(z0.I0(r3.toString()), ""));     // Catch: JSONException -> L18 Throwable -> L21
    L14:
        if (r4 == null) goto L16;
        r9.put("description", z0.k(z0.I0(r4.toString()), ""));     // Catch: JSONException -> L18 Throwable -> L21
    L16:
        r9.put("dimension", a.e(r8));     // Catch: JSONException -> L18 Throwable -> L21
    L27:
        return;
    L10:
        r9.put("text", "");     // Catch: JSONException -> L18 Throwable -> L21
        r9.put("is_user_input", true);     // Catch: JSONException -> L18 Throwable -> L21
    L18:
        e = move-exception;
        z0 r10 = z0.a;     // Catch: Throwable -> L21
        z0.k0(b, e);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, d.class);
    }

    public final boolean p(@NotNull View r4, @Nullable View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return false;
    L16:
        Intrinsics.checkNotNullParameter(r4, "view");     // Catch: Throwable -> L13
        if (Intrinsics.c(r4.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") == false) goto L18;
        View r6 = l(m(r4), r5);     // Catch: Throwable -> L13
        if (r6 == null) goto L19;
        if (r6.getId() != r4.getId()) goto L20;
        return true;
    L20:
        return false;
    L19:
        return false;
    L18:
        return false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
