package com.facebook.appevents.codeless;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.internal.k0;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import com.facebook.w;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final String f = null;

    @Nullable
    private static l g;

    @NotNull
    private final Handler a;

    @NotNull
    private final WeakReference<Activity> b;

    @Nullable
    private Timer c;

    @Nullable
    private String d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(GraphResponse r0) {
            c(r0);
        }

        private static final void c(GraphResponse r3) {
            Intrinsics.checkNotNullParameter(r3, "it");
            n0.e.b(LoggingBehavior.APP_EVENTS, l.d(), "App index sent to FB!");
        }

        @JvmStatic
        @RestrictTo
        @Nullable
        public final GraphRequest b(@Nullable String r7, @Nullable AccessToken r8, @Nullable String r9, @NotNull String r10) {
            Intrinsics.checkNotNullParameter(r10, "requestType");
            if (r7 != null) goto L5;
            return null;
        L5:
            GraphRequest.c r1 = GraphRequest.n;
            d0 r2 = d0.a;
            String r11 = String.format(Locale.US, "%s/app_indexing", Arrays.copyOf(new Object[]{r9}, 1));
            Intrinsics.checkNotNullExpressionValue(r11, "java.lang.String.format(locale, format, *args)");
            GraphRequest r12 = r1.A(r8, r11, null, null);
            Bundle r13 = r12.u();
            if (r13 != null) goto L8;
            r13 = new Bundle();
        L8:
            r13.putString("tree", r7);
            r13.putString("app_version", com.facebook.appevents.internal.g.d());
            r13.putString("platform", "android");
            r13.putString("request_type", r10);
            if (Intrinsics.c(r10, "app_indexing") == false) goto L11;
            r13.putString("device_session_id", e.g());
        L11:
            r12.J(r13);
            r12.F(new k());
            return r12;
        }
    }

    @Metadata
    private static final class b implements Callable<String> {

        @NotNull
        private final WeakReference<View> a;

        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "rootView");
            this.a = new WeakReference(r2);
        }

        @NotNull
        public String a() {
            View r0 = this.a.get();
            if (r0 != null) goto L5;
            return "";
        L5:
            if (r0.getWidth() != 0) goto L7;
            return "";
        L7:
            if (r0.getHeight() == 0) goto L14;
            Bitmap r1 = Bitmap.createBitmap(r0.getWidth(), r0.getHeight(), Bitmap.Config.RGB_565);
            r0.draw(new Canvas(r1));
            ByteArrayOutputStream r2 = new ByteArrayOutputStream();
            r1.compress(Bitmap.CompressFormat.JPEG, 10, r2);
            String r3 = Base64.encodeToString(r2.toByteArray(), 2);
            Intrinsics.checkNotNullExpressionValue(r3, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
            return r3;
        L14:
            return "";
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ String call() {
            return a();
        }
    }

    @Metadata
    public static final class c extends TimerTask {
        final /* synthetic */ l a;

        c(l r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Activity r0 = (Activity) l.c(this.a).get();     // Catch: Exception -> L26
            View r1 = com.facebook.appevents.internal.g.e(r0);     // Catch: Exception -> L26
            if (r0 == null) goto L25;
            if (r1 == null) goto L34;
            String r2 = r0.getClass().getSimpleName();     // Catch: Exception -> L26
            if (e.h() == true) goto L10;
            return;
        L10:
            if (k0.b() == false) goto L13;
            com.facebook.appevents.codeless.internal.c.a();     // Catch: Exception -> L26
            return;
        L13:
            FutureTask r3 = new FutureTask(new b(r1));     // Catch: Exception -> L26
            l.e(this.a).post(r3);     // Catch: Exception -> L26
            String r4 = "";
            r4 = (String) r3.get(1, TimeUnit.SECONDS);     // Catch: Exception -> L17
        L19:
            JSONObject r5 = new JSONObject();     // Catch: Exception -> L26
            r5.put("screenname", r2);     // Catch: JSONException -> L22 Exception -> L26
            r5.put("screenshot", r4);     // Catch: JSONException -> L22 Exception -> L26
            JSONArray r6 = new JSONArray();     // Catch: JSONException -> L22 Exception -> L26
            r6.put(com.facebook.appevents.codeless.internal.d.d(r1));     // Catch: JSONException -> L22 Exception -> L26
            r5.put("view", r6);     // Catch: JSONException -> L22 Exception -> L26
        L23:
            String r7 = r5.toString();     // Catch: Exception -> L26
            Intrinsics.checkNotNullExpressionValue(r7, "viewTree.toString()");     // Catch: Exception -> L26
            l.f(this.a, r7);     // Catch: Exception -> L26
            return;
        L22:
            Log.e(l.d(), "Failed to create JSONObject");     // Catch: Exception -> L26
            goto L23
        L17:
            e = move-exception;
            Log.e(l.d(), "Failed to take screenshot.", e);     // Catch: Exception -> L26
            goto L19
        L34:
            return;
        L25:
            return;
        L26:
            e = move-exception;
            Log.e(l.d(), "UI Component tree indexing failure!", e);
        }
    }

    static {
        e = new a(null);
        String r0 = l.class.getCanonicalName();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        f = r0;
    }

    public l(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        this.b = new WeakReference(r2);
        this.d = null;
        this.a = new Handler(Looper.getMainLooper());
        g = this;
    }

    public static /* synthetic */ void a(String r0, l r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(l r0, TimerTask r1) {
        i(r0, r1);
    }

    public static final /* synthetic */ WeakReference c(l r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return null;
    L10:
        return r3.b;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
        return null;
    }

    public static final /* synthetic */ String d() {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return null;
    L10:
        return f;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
        return null;
    }

    public static final /* synthetic */ Handler e(l r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return null;
    L10:
        return r3.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
        return null;
    }

    public static final /* synthetic */ void f(l r2, String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return;
    L10:
        r2.j(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
    }

    private static final void i(l r8, TimerTask r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L18;
        return;
    L18:
        Intrinsics.checkNotNullParameter(r8, "this$0");     // Catch: Throwable -> L15
        Intrinsics.checkNotNullParameter(r9, "$indexingTask");     // Catch: Throwable -> L15
        Timer r1 = r8.c;     // Catch: Exception -> L12 Throwable -> L15
        if (r1 == null) goto L10;
        r1.cancel();     // Catch: Exception -> L12 Throwable -> L15
    L10:
        r8.d = null;     // Catch: Exception -> L12 Throwable -> L15
        com.yy.base.taskexecutor.hook.h r2 = new com.yy.base.taskexecutor.hook.h("\u200bcom.facebook.appevents.codeless.ViewIndexer", "com.facebook.appevents.codeless.ViewIndexer#schedule$lambda-0");     // Catch: Exception -> L12 Throwable -> L15
        r2.scheduleAtFixedRate(r9, 0, 1000);     // Catch: Exception -> L12 Throwable -> L15
        r8.c = r2;     // Catch: Exception -> L12 Throwable -> L15
    L21:
        return;
    L12:
        e = move-exception;
        Log.e(f, "Error scheduling indexing job", e);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
    }

    private final void j(final String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        w.u().execute(new j(r3, this));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void k(String r6, l r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L15;
        return;
    L15:
        Intrinsics.checkNotNullParameter(r6, "$tree");     // Catch: Throwable -> L12
        Intrinsics.checkNotNullParameter(r7, "this$0");     // Catch: Throwable -> L12
        String r1 = z0.o0(r6);     // Catch: Throwable -> L12
        AccessToken r2 = AccessToken.Companion.i();     // Catch: Throwable -> L12
        if (r1 != null) goto L8;
    L10:
        r7.g(e.b(r6, r2, w.m(), "app_indexing"), r1);     // Catch: Throwable -> L12
        return;
    L8:
        if (Intrinsics.c(r1, r7.d) == false) goto L10;
        return;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
    }

    public final void g(@Nullable GraphRequest r6, @Nullable String r7) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return;
    L5:
        if (r6 != null) goto L24;
        return;
    L24:
        GraphResponse r8 = r6.k();     // Catch: Throwable -> L21
        JSONObject r1 = r8.c();     // Catch: JSONException -> L18 Throwable -> L21
        if (r1 != null) goto L11;
        Log.e(f, Intrinsics.o("Error sending UI component tree to Facebook: ", r8.b()));     // Catch: JSONException -> L18 Throwable -> L21
        return;
    L11:
        if (Intrinsics.c("true", r1.optString("success")) == false) goto L14;
        n0.e.b(LoggingBehavior.APP_EVENTS, f, "Successfully send UI component tree to server");     // Catch: JSONException -> L18 Throwable -> L21
        this.d = r7;     // Catch: JSONException -> L18 Throwable -> L21
    L14:
        if (r1.has("is_app_indexing_enabled") == false) goto L26;
        e.n(r1.getBoolean("is_app_indexing_enabled"));     // Catch: JSONException -> L18 Throwable -> L21
        return;
    L26:
        return;
    L18:
        e = move-exception;
        Log.e(f, "Error decoding server response.", e);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void h() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return;
    L14:
        final c r0 = new c(this);     // Catch: Throwable -> L11
        w.u().execute(new i(this, r0));     // Catch: RejectedExecutionException -> L8 Throwable -> L11
    L17:
        return;
    L8:
        e = move-exception;
        Log.e(f, "Error scheduling indexing job", e);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void l() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
        return;
    L22:
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (this.b.get() != null) goto L20;
        return;
    L20:
        Timer r0 = this.c;     // Catch: Exception -> L14 Throwable -> L17
        if (r0 == null) goto L12;
        r0.cancel();     // Catch: Exception -> L14 Throwable -> L17
    L12:
        this.c = null;     // Catch: Exception -> L14 Throwable -> L17
    L24:
        return;
    L14:
        e = move-exception;
        Log.e(f, "Error unscheduling indexing job", e);     // Catch: Throwable -> L17
    }
}
