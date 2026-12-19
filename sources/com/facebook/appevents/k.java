package com.facebook.appevents;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.unification.sdk.InitializationStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class k {

    @NotNull
    public static final k a = null;
    private static final String b = null;
    private static final int c = 0;

    @NotNull
    private static volatile c d;
    private static final ScheduledExecutorService e = null;

    @Nullable
    private static ScheduledFuture<?> f;

    @NotNull
    private static final Runnable g = null;

    static {
        a = new k();
        b = k.class.getName();
        c = 100;
        d = new c();
        e = com.yy.base.taskexecutor.hook.a.j("\u200bcom.facebook.appevents.AppEventQueue", "com.facebook.appevents.AppEventQueue#<clinit>");
        g = new f();
    }

    private k() {
    }

    public static /* synthetic */ void a() {
        t();
    }

    public static /* synthetic */ void b() {
        o();
    }

    public static /* synthetic */ void c(AccessTokenAppIdPair r0, AppEvent r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void d(AccessTokenAppIdPair r0, GraphRequest r1, d0 r2, b0 r3, GraphResponse r4) {
        j(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void e(FlushReason r0) {
        m(r0);
    }

    public static /* synthetic */ void f(AccessTokenAppIdPair r0, d0 r1) {
        r(r0, r1);
    }

    @JvmStatic
    public static final void g(@NotNull final AccessTokenAppIdPair r3, @NotNull final AppEvent r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r3, "accessTokenAppId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "appEvent");     // Catch: Throwable -> L7
        e.execute(new e(r3, r4));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    private static final void h(AccessTokenAppIdPair r4, AppEvent r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r4, "$accessTokenAppId");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r5, "$appEvent");     // Catch: Throwable -> L14
        d.a(r4, r5);     // Catch: Throwable -> L14
        if (AppEventsLogger.b.c() == AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) goto L11;
        if (d.d() <= c) goto L11;
        n(FlushReason.EVENT_THRESHOLD);     // Catch: Throwable -> L14
        return;
    L11:
        if (f != null) goto L19;
        f = e.schedule(g, 15, TimeUnit.SECONDS);     // Catch: Throwable -> L14
        return;
    L19:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    @Nullable
    public static final GraphRequest i(@NotNull final AccessTokenAppIdPair r9, @NotNull final d0 r10, boolean r11, @NotNull final b0 r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L25;
        return null;
    L25:
        Intrinsics.checkNotNullParameter(r9, "accessTokenAppId");     // Catch: Throwable -> L22
        Intrinsics.checkNotNullParameter(r10, "appEvents");     // Catch: Throwable -> L22
        Intrinsics.checkNotNullParameter(r12, "flushState");     // Catch: Throwable -> L22
        String r1 = r9.getApplicationId();     // Catch: Throwable -> L22
        boolean r3 = false;
        com.facebook.internal.t r4 = FetchedAppSettingsManager.q(r1, false);     // Catch: Throwable -> L22
        GraphRequest.c r5 = GraphRequest.n;     // Catch: Throwable -> L22
        kotlin.jvm.internal.d0 r6 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L22
        String r2 = String.format("%s/activities", Arrays.copyOf(new Object[]{r1}, 1));     // Catch: Throwable -> L22
        Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L22
        final GraphRequest r7 = r5.A(null, r2, null, null);     // Catch: Throwable -> L22
        r7.G(true);     // Catch: Throwable -> L22
        Bundle r8 = r7.u();     // Catch: Throwable -> L22
        if (r8 != null) goto L8;
        r8 = new Bundle();     // Catch: Throwable -> L22
    L8:
        r8.putString("access_token", r9.getAccessTokenString());     // Catch: Throwable -> L22
        String r13 = c0.b.e();     // Catch: Throwable -> L22
        if (r13 == null) goto L11;
        r8.putString(RemoteMessageConst.DEVICE_TOKEN, r13);     // Catch: Throwable -> L22
    L11:
        String r14 = o.c.k();     // Catch: Throwable -> L22
        if (r14 == null) goto L14;
        r8.putString("install_referrer", r14);     // Catch: Throwable -> L22
    L14:
        r7.J(r8);     // Catch: Throwable -> L22
        if (r4 == null) goto L17;
        r3 = r4.t();     // Catch: Throwable -> L22
    L17:
        int r15 = r10.e(r7, com.facebook.w.l(), r3, r11);     // Catch: Throwable -> L22
        if (r15 != 0) goto L20;
        return null;
    L20:
        r12.c(r12.a() + r15);     // Catch: Throwable -> L22
        r7.F(new g(r9, r7, r10, r12));     // Catch: Throwable -> L22
        return r7;
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
        return null;
    }

    private static final void j(AccessTokenAppIdPair r2, GraphRequest r3, d0 r4, b0 r5, GraphResponse r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "$accessTokenAppId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "$postRequest");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "$appEvents");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "$flushState");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r6, "response");     // Catch: Throwable -> L7
        q(r2, r3, r6, r4, r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    @NotNull
    public static final List<GraphRequest> k(@NotNull c r7, @NotNull b0 r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L21;
        return null;
    L21:
        Intrinsics.checkNotNullParameter(r7, "appEventCollection");     // Catch: Throwable -> L18
        Intrinsics.checkNotNullParameter(r8, "flushResults");     // Catch: Throwable -> L18
        boolean r1 = com.facebook.w.A(com.facebook.w.l());     // Catch: Throwable -> L18
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L18
        Iterator<AccessTokenAppIdPair> r4 = r7.f().iterator();     // Catch: Throwable -> L18
    L7:
        if (r4.hasNext() == false) goto L17;
        AccessTokenAppIdPair r5 = r4.next();     // Catch: Throwable -> L18
        d0 r6 = r7.c(r5);     // Catch: Throwable -> L18
        if (r6 == null) goto L16;
        GraphRequest r9 = i(r5, r6, r1, r8);     // Catch: Throwable -> L18
        if (r9 == null) goto L7;
        r3.add(r9);     // Catch: Throwable -> L18
        if (com.facebook.appevents.cloudbridge.b.a.f() == false) goto L7;
        AppEventsConversionsAPITransformerWebRequests.l(r9);     // Catch: Throwable -> L18
        goto L7
    L16:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: Throwable -> L18
    L17:
        return r3;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
        return null;
    }

    @JvmStatic
    public static final void l(@NotNull final FlushReason r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r3, "reason");     // Catch: Throwable -> L7
        e.execute(new h(r3));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    private static final void m(FlushReason r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "$reason");     // Catch: Throwable -> L7
        n(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    public static final void n(@NotNull FlushReason r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L18;
        return;
    L18:
        Intrinsics.checkNotNullParameter(r4, "reason");     // Catch: Throwable -> L13
        PersistedEvents r1 = d.a();     // Catch: Throwable -> L13
        d.b(r1);     // Catch: Throwable -> L13
        b0 r5 = u(r4, d);     // Catch: Exception -> L10 Throwable -> L13
        if (r5 == null) goto L19;
        Intent r2 = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");     // Catch: Throwable -> L13
        r2.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", r5.a());     // Catch: Throwable -> L13
        r2.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", r5.b());     // Catch: Throwable -> L13
        androidx.localbroadcastmanager.content.a.b(com.facebook.w.l()).d(r2);     // Catch: Throwable -> L13
        return;
    L19:
        return;
    L10:
        e = move-exception;
        Log.w(b, "Caught unexpected exception while flushing app events: ", e);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    private static final void o() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L13;
        return;
    L13:
        f = null;     // Catch: Throwable -> L10
        if (AppEventsLogger.b.c() == AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) goto L15;
        n(FlushReason.TIMER);     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    @NotNull
    public static final Set<AccessTokenAppIdPair> p() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return null;
    L10:
        return d.f();
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
        return null;
    }

    @JvmStatic
    public static final void q(@NotNull final AccessTokenAppIdPair r16, @NotNull GraphRequest r17, @NotNull GraphResponse r18, @NotNull final d0 r19, @NotNull b0 r20) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L35;
        return;
    L35:
        Intrinsics.checkNotNullParameter(r16, "accessTokenAppId");     // Catch: Throwable -> L30
        Intrinsics.checkNotNullParameter(r17, "request");     // Catch: Throwable -> L30
        Intrinsics.checkNotNullParameter(r18, "response");     // Catch: Throwable -> L30
        Intrinsics.checkNotNullParameter(r19, "appEvents");     // Catch: Throwable -> L30
        Intrinsics.checkNotNullParameter(r20, "flushState");     // Catch: Throwable -> L30
        FacebookRequestError r4 = r18.b();     // Catch: Throwable -> L30
        String r7 = InitializationStatus.SUCCESS;
        FlushResult r8 = FlushResult.SUCCESS;     // Catch: Throwable -> L30
        boolean r10 = true;
        if (r4 != null) goto L8;
    L11:
        com.facebook.w r6 = com.facebook.w.a;     // Catch: Throwable -> L30
        if (com.facebook.w.J(LoggingBehavior.APP_EVENTS) == true) goto L33;
    L18:
        if (r4 != null) goto L21;
        r10 = false;
    L21:
        r19.b(r10);     // Catch: Throwable -> L30
        FlushResult r5 = FlushResult.NO_CONNECTIVITY;     // Catch: Throwable -> L30
        if (r8 != r5) goto L25;
        com.facebook.w.u().execute(new j(r16, r19));     // Catch: Throwable -> L30
    L25:
        if (r8 != FlushResult.SUCCESS) goto L27;
        return;
    L27:
        if (r20.b() == r5) goto L38;
        r20.d(r8);     // Catch: Throwable -> L30
        return;
    L38:
        return;
    L33:
        String r9 = new JSONArray((String) r17.w()).toString(2);     // Catch: JSONException -> L16 Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            val jsonArray = JSONArray(eventsJsonString)\n            jsonArray.toString(2)\n          }");     // Catch: JSONException -> L16 Throwable -> L30
    L17:
        n0.a r12 = n0.e;     // Catch: Throwable -> L30
        LoggingBehavior r13 = LoggingBehavior.APP_EVENTS;     // Catch: Throwable -> L30
        String r14 = b;     // Catch: Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");     // Catch: Throwable -> L30
        r12.c(r13, r14, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", new Object[]{String.valueOf(r17.q()), r7, r9});     // Catch: Throwable -> L30
    L16:
        r9 = "<Can't encode events for debug logging>";
        goto L17
    L8:
        if (r4.getErrorCode() != (-1)) goto L10;
        r7 = "Failed: No Connectivity";
        r8 = FlushResult.NO_CONNECTIVITY;     // Catch: Throwable -> L30
        goto L11
    L10:
        kotlin.jvm.internal.d0 r11 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L30
        r7 = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{r18.toString(), r4.toString()}, 2));     // Catch: Throwable -> L30
        Intrinsics.checkNotNullExpressionValue(r7, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L30
        r8 = FlushResult.SERVER_ERROR;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    private static final void r(AccessTokenAppIdPair r2, d0 r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "$accessTokenAppId");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "$appEvents");     // Catch: Throwable -> L7
        l.a(r2, r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    public static final void s() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        e.execute(new i());     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    private static final void t() {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L10;
        return;
    L10:
        l r1 = l.a;     // Catch: Throwable -> L7
        l.b(d);     // Catch: Throwable -> L7
        d = new c();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
    }

    @JvmStatic
    @VisibleForTesting
    @Nullable
    public static final b0 u(@NotNull FlushReason r11, @NotNull c r12) {
        if (com.facebook.internal.instrument.crashshield.a.d(k.class) == false) goto L17;
        return null;
    L17:
        Intrinsics.checkNotNullParameter(r11, "reason");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r12, "appEventCollection");     // Catch: Throwable -> L14
        b0 r1 = new b0();     // Catch: Throwable -> L14
        List<GraphRequest> r13 = k(r12, r1);     // Catch: Throwable -> L14
        if ((!r13.isEmpty()) == false) goto L13;
        n0.a r3 = n0.e;     // Catch: Throwable -> L14
        LoggingBehavior r5 = LoggingBehavior.APP_EVENTS;     // Catch: Throwable -> L14
        String r6 = b;     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L14
        r3.c(r5, r6, "Flushing %d events due to %s.", new Object[]{Integer.valueOf(r1.a()), r11.toString()});     // Catch: Throwable -> L14
        Iterator<GraphRequest> r14 = r13.iterator();     // Catch: Throwable -> L14
    L9:
        if (r14.hasNext() == false) goto L12;
        r14.next().k();     // Catch: Throwable -> L14
        goto L9
    L12:
        return r1;
    L13:
        return null;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, k.class);
        return null;
    }
}
