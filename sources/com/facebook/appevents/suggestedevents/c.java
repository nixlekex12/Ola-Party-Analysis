package com.facebook.appevents.suggestedevents;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final List<Class<? extends View>> b = null;

    static {
        a = new c();
        b = r.p(new Class[]{Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class});
    }

    private c() {
    }

    @JvmStatic
    @NotNull
    public static final List<View> a(@NotNull View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L23;
        return null;
    L23:
        Intrinsics.checkNotNullParameter(r5, "view");     // Catch: Throwable -> L20
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L20
        Iterator<Class<? extends View>> r3 = b.iterator();     // Catch: Throwable -> L20
    L7:
        if (r3.hasNext() == false) goto L12;
        if (r3.next().isInstance(r5) == false) goto L7;
        return r1;
    L12:
        if (r5.isClickable() == false) goto L14;
        r1.add(r5);     // Catch: Throwable -> L20
    L14:
        Iterator<View> r6 = com.facebook.appevents.codeless.internal.d.b(r5).iterator();     // Catch: Throwable -> L20
    L15:
        if (r6.hasNext() == false) goto L19;
        r1.addAll(a(r6.next()));     // Catch: Throwable -> L20
        goto L15
    L19:
        return r1;
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject b(@NotNull View r5, @NotNull View r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L20;
        return null;
    L20:
        Intrinsics.checkNotNullParameter(r5, "view");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r6, "clickedView");     // Catch: Throwable -> L14
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L14
        if (r5 == r6) goto L18;
    L8:
        e(r5, r1);     // Catch: JSONException -> L17 Throwable -> L14
        JSONArray r3 = new JSONArray();     // Catch: JSONException -> L17 Throwable -> L14
        Iterator<View> r7 = com.facebook.appevents.codeless.internal.d.b(r5).iterator();     // Catch: JSONException -> L17 Throwable -> L14
    L10:
        if (r7.hasNext() == false) goto L12;
        r3.put(b(r7.next(), r6));     // Catch: JSONException -> L17 Throwable -> L14
        goto L10
    L12:
        r1.put("childviews", r3);     // Catch: JSONException -> L17 Throwable -> L14
    L13:
        return r1;
        goto L13
    L18:
        r1.put("is_interacted", true);     // Catch: JSONException -> L17 Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    private final List<String> c(View r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return null;
    L20:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L17
        Iterator<View> r7 = com.facebook.appevents.codeless.internal.d.b(r6).iterator();     // Catch: Throwable -> L17
    L6:
        if (r7.hasNext() == false) goto L16;
        View r2 = r7.next();     // Catch: Throwable -> L17
        String r3 = com.facebook.appevents.codeless.internal.d.k(r2);     // Catch: Throwable -> L17
        if (r3.length() <= 0) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L14;
        r0.add(r3);     // Catch: Throwable -> L17
    L14:
        r0.addAll(c(r2));     // Catch: Throwable -> L17
        goto L6
    L11:
        r4 = false;
        goto L12
    L16:
        return r0;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String d(@NotNull View r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L16;
        return null;
    L16:
        Intrinsics.checkNotNullParameter(r4, "hostView");     // Catch: Throwable -> L13
        String r1 = com.facebook.appevents.codeless.internal.d.k(r4);     // Catch: Throwable -> L13
        if (r1.length() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return r1;
    L11:
        String r5 = TextUtils.join(" ", a.c(r4));     // Catch: Throwable -> L13
        Intrinsics.checkNotNullExpressionValue(r5, "join(\" \", childrenText)");     // Catch: Throwable -> L13
        return r5;
    L8:
        r3 = false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    public static final void e(@NotNull View r6, @NotNull JSONObject r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L28;
        return;
    L28:
        Intrinsics.checkNotNullParameter(r6, "view");     // Catch: Throwable -> L22
        Intrinsics.checkNotNullParameter(r7, "json");     // Catch: Throwable -> L22
        String r1 = com.facebook.appevents.codeless.internal.d.k(r6);     // Catch: JSONException -> L25 Throwable -> L22
        String r2 = com.facebook.appevents.codeless.internal.d.i(r6);     // Catch: JSONException -> L25 Throwable -> L22
        r7.put("classname", r6.getClass().getSimpleName());     // Catch: JSONException -> L25 Throwable -> L22
        r7.put("classtypebitmask", com.facebook.appevents.codeless.internal.d.c(r6));     // Catch: JSONException -> L25 Throwable -> L22
        boolean r4 = true;
        if (r1.length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L13;
        r7.put("text", r1);     // Catch: JSONException -> L25 Throwable -> L22
    L13:
        if (r2.length() > 0) goto L16;
        r4 = false;
    L16:
        if (r4 == false) goto L19;
        r7.put("hint", r2);     // Catch: JSONException -> L25 Throwable -> L22
    L19:
        if ((r6 instanceof EditText) == false) goto L29;
        r7.put("inputtype", ((EditText) r6).getInputType());     // Catch: JSONException -> L25 Throwable -> L22
        return;
        goto L30
    L29:
        return;
    L9:
        r3 = false;
    L30:
        return;
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
    }
}
