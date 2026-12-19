package com.facebook.appevents.codeless;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.RestrictTo;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.codeless.internal.EventBinding;
import com.facebook.w;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class b {

    @NotNull
    public static final b a = null;

    @Metadata
    public static final class a implements View.OnClickListener {

        @NotNull
        private EventBinding a;

        @NotNull
        private WeakReference<View> b;

        @NotNull
        private WeakReference<View> c;

        @Nullable
        private View.OnClickListener d;
        private boolean f;

        public a(@NotNull EventBinding r2, @NotNull View r3, @NotNull View r4) {
            Intrinsics.checkNotNullParameter(r2, "mapping");
            Intrinsics.checkNotNullParameter(r3, "rootView");
            Intrinsics.checkNotNullParameter(r4, "hostView");
            this.a = r2;
            this.b = new WeakReference(r4);
            this.c = new WeakReference(r3);
            this.d = com.facebook.appevents.codeless.internal.d.g(r4);
            this.f = true;
        }

        public final boolean a() {
            return this.f;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View r3) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L25;
            return;
        L25:
        L20:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return;
        L6:
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
            return;
        L23:
            Intrinsics.checkNotNullParameter(r3, "view");     // Catch: Throwable -> L17
            View.OnClickListener r0 = this.d;     // Catch: Throwable -> L17
            if (r0 == null) goto L12;
            r0.onClick(r3);     // Catch: Throwable -> L17
        L12:
            View r4 = this.c.get();     // Catch: Throwable -> L17
            View r1 = this.b.get();     // Catch: Throwable -> L17
            if (r4 == null) goto L27;
            if (r1 == null) goto L28;
            b r2 = b.a;     // Catch: Throwable -> L17
            b.d(this.a, r4, r1);     // Catch: Throwable -> L17
            return;
        L28:
            return;
        L27:
            return;
        L17:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L20
        }
    }

    /* JADX INFO: renamed from: com.facebook.appevents.codeless.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0315b implements AdapterView.OnItemClickListener {

        @NotNull
        private EventBinding a;

        @NotNull
        private WeakReference<AdapterView<?>> b;

        @NotNull
        private WeakReference<View> c;

        @Nullable
        private AdapterView.OnItemClickListener d;
        private boolean f;

        public C0315b(@NotNull EventBinding r2, @NotNull View r3, @NotNull AdapterView<?> r4) {
            Intrinsics.checkNotNullParameter(r2, "mapping");
            Intrinsics.checkNotNullParameter(r3, "rootView");
            Intrinsics.checkNotNullParameter(r4, "hostView");
            this.a = r2;
            this.b = new WeakReference(r4);
            this.c = new WeakReference(r3);
            this.d = r4.getOnItemClickListener();
            this.f = true;
        }

        public final boolean a() {
            return this.f;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(@Nullable AdapterView<?> r8, @NotNull View r9, int r10, long r11) {
            Intrinsics.checkNotNullParameter(r9, "view");
            AdapterView.OnItemClickListener r1 = this.d;
            if (r1 == null) goto L6;
            r1.onItemClick(r8, r9, r10, r11);
        L6:
            View r12 = this.c.get();
            AdapterView<?> r13 = this.b.get();
            if (r12 == null) goto L11;
            if (r13 == null) goto L12;
            b r14 = b.a;
            b.d(this.a, r12, r13);
            return;
        L12:
            return;
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void a(String r0, Bundle r1) {
        e(r0, r1);
    }

    @JvmStatic
    @NotNull
    public static final a b(@NotNull EventBinding r3, @NotNull View r4, @NotNull View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r3, "mapping");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "rootView");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "hostView");     // Catch: Throwable -> L7
        return new a(r3, r4, r5);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final C0315b c(@NotNull EventBinding r3, @NotNull View r4, @NotNull AdapterView<?> r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r3, "mapping");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "rootView");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "hostView");     // Catch: Throwable -> L7
        return new C0315b(r3, r4, r5);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }

    @JvmStatic
    public static final void d(@NotNull EventBinding r3, @NotNull View r4, @NotNull View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r3, "mapping");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "rootView");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "hostView");     // Catch: Throwable -> L7
        final String r1 = r3.b();     // Catch: Throwable -> L7
        final Bundle r6 = g.f.b(r3, r4, r5);     // Catch: Throwable -> L7
        a.f(r6);     // Catch: Throwable -> L7
        w.u().execute(new com.facebook.appevents.codeless.a(r1, r6));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    private static final void e(String r3, Bundle r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r3, "$eventName");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "$parameters");     // Catch: Throwable -> L7
        Context r1 = w.l();     // Catch: Throwable -> L7
        AppEventsLogger.b.f(r1).c(r3, r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
    }

    public final void f(@NotNull Bundle r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        Intrinsics.checkNotNullParameter(r4, "parameters");     // Catch: Throwable -> L10
        String r1 = r4.getString("_valueToSum");     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        r4.putDouble("_valueToSum", com.facebook.appevents.internal.g.g(r1));     // Catch: Throwable -> L10
    L8:
        r4.putString("_is_fb_codeless", "1");     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
