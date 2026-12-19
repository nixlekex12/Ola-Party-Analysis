package com.facebook.appevents.suggestedevents;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.appevents.c0;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.z0;
import com.facebook.w;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class j implements View.OnClickListener {

    @NotNull
    public static final a f = null;

    @NotNull
    private static final Set<Integer> g = null;

    @Nullable
    private final View.OnClickListener a;

    @NotNull
    private final WeakReference<View> b;

    @NotNull
    private final WeakReference<View> c;

    @NotNull
    private final String d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(String r0, String r1) {
            g(r0, r1);
        }

        public static final /* synthetic */ void b(a r0, String r1, String r2, float[] r3) {
            r0.e(r1, r2, r3);
        }

        public static final /* synthetic */ boolean c(a r0, String r1, String r2) {
            return r0.f(r1, r2);
        }

        private final void e(String r2, String r3, float[] r4) {
            if (e.f(r2) == false) goto L6;
            new c0(w.l()).e(r2, r3);
            return;
        L6:
            if (e.e(r2) == false) goto L10;
            h(r2, r3, r4);
            return;
        }

        private final boolean f(String r2, final String r3) {
            final String r4 = b.d(r2);
            if (r4 != null) goto L7;
            return false;
        L7:
            if (Intrinsics.c(r4, "other") == true) goto L11;
            z0 r0 = z0.a;
            z0.E0(new i(r4, r3));
            return true;
        L11:
            return true;
        }

        private static final void g(String r2, String r3) {
            Intrinsics.checkNotNullParameter(r2, "$queriedEvent");
            Intrinsics.checkNotNullParameter(r3, "$buttonText");
            j.f.e(r2, r3, new float[0]);
        }

        private final void h(String r7, String r8, float[] r9) {
            Bundle r0 = new Bundle();
            r0.putString("event_name", r7);     // Catch: JSONException -> L8
            JSONObject r10 = new JSONObject();     // Catch: JSONException -> L8
            StringBuilder r1 = new StringBuilder();     // Catch: JSONException -> L8
            int r2 = r9.length;     // Catch: JSONException -> L8
            int r4 = 0;
        L4:
            if (r4 >= r2) goto L6;
            float r5 = r9[r4];     // Catch: JSONException -> L8
            r4 = r4 + 1;     // Catch: JSONException -> L8
            r1.append(r5);     // Catch: JSONException -> L8
            r1.append(",");     // Catch: JSONException -> L8
            goto L4
        L6:
            r10.put("dense", r1.toString());     // Catch: JSONException -> L8
            r10.put("button_text", r8);     // Catch: JSONException -> L8
            r0.putString("metadata", r10.toString());     // Catch: JSONException -> L8
            GraphRequest.c r11 = GraphRequest.n;     // Catch: JSONException -> L8
            d0 r12 = d0.a;     // Catch: JSONException -> L8
            String r13 = String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{w.m()}, 1));     // Catch: JSONException -> L8
            Intrinsics.checkNotNullExpressionValue(r13, "java.lang.String.format(locale, format, *args)");     // Catch: JSONException -> L8
            GraphRequest r14 = r11.A(null, r13, null, null);     // Catch: JSONException -> L8
            r14.J(r0);     // Catch: JSONException -> L8
            r14.k();     // Catch: JSONException -> L8
            return;
        }

        @JvmStatic
        public final void d(@NotNull View r4, @NotNull View r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r4, "hostView");
            Intrinsics.checkNotNullParameter(r5, "rootView");
            Intrinsics.checkNotNullParameter(r6, "activityName");
            int r0 = r4.hashCode();
            if (j.b().contains(Integer.valueOf(r0)) == true) goto L6;
            com.facebook.appevents.codeless.internal.d r1 = com.facebook.appevents.codeless.internal.d.a;
            com.facebook.appevents.codeless.internal.d.r(r4, new j(r4, r5, r6, null));
            j.b().add(Integer.valueOf(r0));
            return;
        }
    }

    static {
        f = new a(null);
        g = new HashSet();
    }

    private j(View r7, View r8, String r9) {
        this.a = com.facebook.appevents.codeless.internal.d.g(r7);
        this.b = new WeakReference(r8);
        this.c = new WeakReference(r7);
        if (r9 == null) goto L7;
        String r0 = r9.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r0, "(this as java.lang.String).toLowerCase()");
        this.d = kotlin.text.h.J(r0, "activity", "", false, 4, null);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public /* synthetic */ j(View r1, View r2, String r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(JSONObject r0, String r1, j r2, String r3) {
        d(r0, r1, r2, r3);
    }

    public static final /* synthetic */ Set b() {
        if (com.facebook.internal.instrument.crashshield.a.d(j.class) == false) goto L10;
        return null;
    L10:
        return g;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, j.class);
        return null;
    }

    private final void c(final String r2, final String r3, final JSONObject r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        z0 r0 = z0.a;     // Catch: Throwable -> L7
        z0.E0(new h(r4, r3, this, r2));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void d(JSONObject r4, String r5, j r6, String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(j.class) == false) goto L24;
        return;
    L24:
        Intrinsics.checkNotNullParameter(r4, "$viewData");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r5, "$buttonText");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r6, "this$0");     // Catch: Throwable -> L20
        Intrinsics.checkNotNullParameter(r7, "$pathID");     // Catch: Throwable -> L20
        z0 r0 = z0.a;     // Catch: Exception -> L23 Throwable -> L20
        String r1 = z0.v(w.l());     // Catch: Exception -> L23 Throwable -> L20
        if (r1 == null) goto L18;
        String r2 = r1.toLowerCase();     // Catch: Exception -> L23 Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase()");     // Catch: Exception -> L23 Throwable -> L20
        float[] r8 = com.facebook.appevents.suggestedevents.a.a(r4, r2);     // Catch: Exception -> L23 Throwable -> L20
        String r9 = com.facebook.appevents.suggestedevents.a.c(r5, r6.d, r2);     // Catch: Exception -> L23 Throwable -> L20
        if (r8 != null) goto L11;
        return;
    L11:
        ModelManager r3 = ModelManager.a;     // Catch: Exception -> L23 Throwable -> L20
        String[] r10 = ModelManager.q(ModelManager.Task.MTML_APP_EVENT_PREDICTION, new float[][]{r8}, new String[]{r9});     // Catch: Exception -> L23 Throwable -> L20
        if (r10 != null) goto L14;
        return;
    L14:
        String r11 = r10[0];     // Catch: Exception -> L23 Throwable -> L20
        b.a(r7, r11);     // Catch: Exception -> L23 Throwable -> L20
        if (Intrinsics.c(r11, "other") == true) goto L19;
        a.b(f, r11, r5, r8);     // Catch: Exception -> L23 Throwable -> L20
        return;
    L19:
        return;
    L18:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L23 Throwable -> L20
    L27:
        return;
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, j.class);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
        View r0 = this.b.get();     // Catch: Throwable -> L17
        View r1 = this.c.get();     // Catch: Throwable -> L17
        if (r0 == null) goto L24;
        if (r1 == null) goto L25;
        String r2 = c.d(r1);     // Catch: Exception -> L20 Throwable -> L17
        String r3 = b.b(r1, r2);     // Catch: Exception -> L20 Throwable -> L17
        if (r3 != null) goto L13;
        return;
    L13:
        if (a.c(f, r3, r2) == false) goto L15;
        return;
    L15:
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L20 Throwable -> L17
        r4.put("view", c.b(r0, r1));     // Catch: Exception -> L20 Throwable -> L17
        r4.put("screenname", this.d);     // Catch: Exception -> L20 Throwable -> L17
        c(r3, r2, r4);     // Catch: Exception -> L20 Throwable -> L17
        return;
    L26:
        return;
    L25:
        return;
    L24:
        return;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return;
    L20:
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return;
    L21:
        Intrinsics.checkNotNullParameter(r2, "view");     // Catch: Throwable -> L14
        View.OnClickListener r0 = this.a;     // Catch: Throwable -> L14
        if (r0 == null) goto L12;
        r0.onClick(r2);     // Catch: Throwable -> L14
    L12:
        e();     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L17
    }
}
