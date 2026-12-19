package com.facebook.appevents.aam;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    @JvmStatic
    @NotNull
    public static final List<String> a(@NotNull View r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L18;
        return null;
    L18:
        Intrinsics.checkNotNullParameter(r6, "view");     // Catch: Throwable -> L15
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L15
        ViewGroup r3 = com.facebook.appevents.codeless.internal.d.j(r6);     // Catch: Throwable -> L15
        if (r3 == null) goto L14;
        Iterator<View> r4 = com.facebook.appevents.codeless.internal.d.b(r3).iterator();     // Catch: Throwable -> L15
    L9:
        if (r4.hasNext() == false) goto L14;
        View r5 = r4.next();     // Catch: Throwable -> L15
        if (r6 == r5) goto L9;
        r1.addAll(a.c(r5));     // Catch: Throwable -> L15
    L14:
        return r1;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final List<String> b(@NotNull View r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L39;
        return null;
    L39:
        Intrinsics.checkNotNullParameter(r8, "view");     // Catch: Throwable -> L34
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L34
        r1.add(com.facebook.appevents.codeless.internal.d.i(r8));     // Catch: Throwable -> L34
        Object r3 = r8.getTag();     // Catch: Throwable -> L34
        if (r3 == null) goto L8;
        r1.add(r3.toString());     // Catch: Throwable -> L34
    L8:
        CharSequence r4 = r8.getContentDescription();     // Catch: Throwable -> L34
        if (r4 == null) goto L38;
        r1.add(r4.toString());     // Catch: Throwable -> L34
    L38:
        if (r8.getId() == (-1)) goto L21;
        String r9 = r8.getResources().getResourceName(r8.getId());     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r9, "resourceName");     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
        Object[] r10 = new Regex("/").split(r9, 0).toArray(new String[0]);     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
        if (r10 == null) goto L20;
        String[] r11 = (String[]) r10;     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
        if (r11.length != 2) goto L21;
        r1.add(r11[1]);     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
        goto L21
    L20:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Resources.NotFoundException -> L37 Throwable -> L34
    L21:
        ArrayList r12 = new ArrayList();     // Catch: Throwable -> L34
        Iterator r2 = r1.iterator();     // Catch: Throwable -> L34
    L23:
        if (r2.hasNext() == false) goto L33;
        String r5 = (String) r2.next();     // Catch: Throwable -> L34
        if (r5.length() <= 0) goto L27;
        boolean r6 = true;
    L28:
        if (r6 == false) goto L23;
        if (r5.length() > 100) goto L23;
        String r7 = r5.toLowerCase();     // Catch: Throwable -> L34
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L34
        r12.add(r7);     // Catch: Throwable -> L34
        goto L23
    L27:
        r6 = false;
        goto L28
    L33:
        return r12;
    L34:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return null;
    }

    private final List<String> c(View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
        return null;
    L28:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L25
        if ((r5 instanceof EditText) == false) goto L9;
        return r0;
    L9:
        if ((r5 instanceof TextView) == false) goto L19;
        String r6 = ((TextView) r5).getText().toString();     // Catch: Throwable -> L25
        if (r6.length() <= 0) goto L13;
        boolean r2 = true;
    L14:
        if (r2 == true) goto L16;
    L18:
        return r0;
    L16:
        if (r6.length() >= 100) goto L18;
        String r7 = r6.toLowerCase();     // Catch: Throwable -> L25
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L25
        r0.add(r7);     // Catch: Throwable -> L25
        goto L18
    L13:
        r2 = false;
        goto L14
    L19:
        Iterator<View> r8 = com.facebook.appevents.codeless.internal.d.b(r5).iterator();     // Catch: Throwable -> L25
    L21:
        if (r8.hasNext() == false) goto L24;
        r0.addAll(c(r8.next()));     // Catch: Throwable -> L25
        goto L21
    L24:
        return r0;
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final boolean d(String r5, List<String> r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return false;
    L16:
        Iterator<String> r7 = r6.iterator();     // Catch: Throwable -> L13
    L7:
        if (r7.hasNext() == false) goto L12;
        if (h.U(r5, r7.next(), false, 2, null) == false) goto L7;
        return true;
    L12:
        return false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    @JvmStatic
    public static final boolean e(@NotNull List<String> r4, @NotNull List<String> r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L16;
        return false;
    L16:
        Intrinsics.checkNotNullParameter(r4, "indicators");     // Catch: Throwable -> L13
        Intrinsics.checkNotNullParameter(r5, "keys");     // Catch: Throwable -> L13
        Iterator<String> r6 = r4.iterator();     // Catch: Throwable -> L13
    L7:
        if (r6.hasNext() == false) goto L12;
        String r1 = r6.next();     // Catch: Throwable -> L13
        if (a.d(r1, r5) == false) goto L7;
        return true;
    L12:
        return false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return false;
    }

    @JvmStatic
    public static final boolean f(@NotNull String r3, @NotNull String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(c.class) == false) goto L10;
        return false;
    L10:
        Intrinsics.checkNotNullParameter(r3, "text");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "rule");     // Catch: Throwable -> L7
        return new Regex(r4).matches(r3);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, c.class);
        return false;
    }
}
