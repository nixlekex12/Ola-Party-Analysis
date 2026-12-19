package com.facebook.appevents.cloudbridge;

import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.e;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;
    private static final String b = null;
    private static boolean c;

    static {
        a = new b();
        b = b.class.getCanonicalName();
    }

    private b() {
    }

    public static /* synthetic */ void a(GraphResponse r0) {
        c(r0);
    }

    @JvmStatic
    public static final void b() {
        GraphRequest r12 = new GraphRequest(null, Intrinsics.o(w.m(), "/cloudbridge_settings"), null, HttpMethod.GET, new a(), null, 32, null);     // Catch: JSONException -> L8
        n0.a r3 = n0.e;     // Catch: JSONException -> L8
        LoggingBehavior r4 = LoggingBehavior.APP_EVENTS;     // Catch: JSONException -> L8
        String r5 = b;     // Catch: JSONException -> L8
        if (r5 == null) goto L7;
        r3.c(r4, r5, " \n\nCreating Graph Request: \n=============\n%s\n\n ", new Object[]{r12});     // Catch: JSONException -> L8
        r12.l();     // Catch: JSONException -> L8
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        n0.a r6 = n0.e;
        LoggingBehavior r7 = LoggingBehavior.APP_EVENTS;
        String r8 = b;
        if (r8 == null) goto L14;
        r6.c(r7, r8, " \n\nGraph Request Exception: \n=============\n%s\n\n ", new Object[]{e.b(e)});
        return;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    private static final void c(GraphResponse r1) {
        Intrinsics.checkNotNullParameter(r1, "response");
        a.d(r1);
    }

    @JvmStatic
    @Nullable
    public static final Map<String, Object> e() {
        if (com.facebook.internal.instrument.crashshield.a.d(b.class) == false) goto L37;
        return null;
    L37:
        SharedPreferences r1 = w.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);     // Catch: Throwable -> L34
        if (r1 != null) goto L8;
        return null;
    L8:
        SettingsAPIFields r3 = SettingsAPIFields.DATASETID;     // Catch: Throwable -> L34
        String r5 = r1.getString(r3.getRawValue(), null);     // Catch: Throwable -> L34
        SettingsAPIFields r6 = SettingsAPIFields.URL;     // Catch: Throwable -> L34
        String r7 = r1.getString(r6.getRawValue(), null);     // Catch: Throwable -> L34
        SettingsAPIFields r8 = SettingsAPIFields.ACCESSKEY;     // Catch: Throwable -> L34
        String r2 = r1.getString(r8.getRawValue(), null);     // Catch: Throwable -> L34
        if (r5 != null) goto L11;
    L14:
        boolean r10 = true;
    L15:
        if (r10 == true) goto L33;
        if (r7 != null) goto L18;
    L21:
        boolean r11 = true;
    L22:
        if (r11 == true) goto L33;
        if (r2 != null) goto L25;
    L28:
        boolean r12 = true;
    L29:
        if (r12 == true) goto L33;
        LinkedHashMap r13 = new LinkedHashMap();     // Catch: Throwable -> L34
        r13.put(r6.getRawValue(), r7);     // Catch: Throwable -> L34
        r13.put(r3.getRawValue(), r5);     // Catch: Throwable -> L34
        r13.put(r8.getRawValue(), r2);     // Catch: Throwable -> L34
        n0.e.c(LoggingBehavior.APP_EVENTS, b.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", new Object[]{r5, r7, r2});     // Catch: Throwable -> L34
        return r13;
    L25:
        if (h.C(r2) == true) goto L28;
        r12 = false;
        goto L29
    L18:
        if (h.C(r7) == true) goto L21;
        r11 = false;
    L33:
        return null;
    L11:
        if (h.C(r5) == true) goto L14;
        r10 = false;
    L34:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, b.class);
        return null;
    }

    public final void d(@NotNull GraphResponse r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        boolean r4 = false;
        if (r11.b() == null) goto L12;
        n0.a r0 = n0.e;
        LoggingBehavior r1 = LoggingBehavior.APP_EVENTS;
        String r2 = b;
        if (r2 == null) goto L11;
        r0.c(r1, r2, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", new Object[]{r11.b().toString(), String.valueOf(r11.b().getException())});
        Map<String, Object> r12 = e();
        if (r12 == null) goto L53;
        URL r3 = new URL(String.valueOf(r12.get(SettingsAPIFields.URL.getRawValue())));
        AppEventsConversionsAPITransformerWebRequests r5 = AppEventsConversionsAPITransformerWebRequests.a;
        AppEventsConversionsAPITransformerWebRequests.d(String.valueOf(r12.get(SettingsAPIFields.DATASETID.getRawValue())), r3.getProtocol() + "://" + r3.getHost(), String.valueOf(r12.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
        c = true;
        return;
    L53:
        return;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    L12:
        n0.a r6 = n0.e;
        LoggingBehavior r7 = LoggingBehavior.APP_EVENTS;
        String r8 = b;
        if (r8 == null) goto L49;
        r6.c(r7, r8, " \n\nGraph Response Received: \n================\n%s\n\n ", new Object[]{r11});
        JSONObject r13 = r11.c();
        z0 r9 = z0.a;     // Catch: NullPointerException -> L42 JSONException -> L45
        if (r13 != null) goto L18;
        Object r14 = null;
    L19:
        if (r14 == null) goto L41;
        Map<String, ? extends Object> r15 = z0.o(new JSONObject((String) r.j0(z0.n((JSONArray) r14))));     // Catch: NullPointerException -> L42 JSONException -> L45
        String r10 = (String) r15.get(SettingsAPIFields.URL.getRawValue());     // Catch: NullPointerException -> L42 JSONException -> L45
        String r16 = (String) r15.get(SettingsAPIFields.DATASETID.getRawValue());     // Catch: NullPointerException -> L42 JSONException -> L45
        String r17 = (String) r15.get(SettingsAPIFields.ACCESSKEY.getRawValue());     // Catch: NullPointerException -> L42 JSONException -> L45
        if (r10 == null) goto L38;
        if (r16 == null) goto L38;
        if (r17 == null) goto L38;
        AppEventsConversionsAPITransformerWebRequests.d(r16, r10, r17);     // Catch: MalformedURLException -> L35
        g(r15);     // Catch: MalformedURLException -> L35
        SettingsAPIFields r18 = SettingsAPIFields.ENABLED;
        if (r15.get(r18.getRawValue()) == null) goto L33;
        Object r19 = r15.get(r18.getRawValue());
        if (r19 == null) goto L32;
        r4 = ((Boolean) r19).booleanValue();
        goto L33
    L32:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    L33:
        c = r4;
        return;
    L35:
        e = move-exception;
        n0.a r20 = n0.e;
        LoggingBehavior r21 = LoggingBehavior.APP_EVENTS;
        String r22 = b;
        Intrinsics.checkNotNullExpressionValue(r22, "TAG");
        r20.c(r21, r22, "CloudBridge Settings API response doesn't have valid url\n %s ", new Object[]{e.b(e)});
        return;
    L38:
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r6.b(r7, r8, "CloudBridge Settings API response doesn't have valid data");
        return;
    L41:
        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");     // Catch: NullPointerException -> L42 JSONException -> L45
    L18:
        r14 = r13.get(RemoteMessageConst.DATA);     // Catch: NullPointerException -> L42 JSONException -> L45
    L42:
        e = move-exception;
        n0.a r23 = n0.e;
        LoggingBehavior r24 = LoggingBehavior.APP_EVENTS;
        String r25 = b;
        Intrinsics.checkNotNullExpressionValue(r25, "TAG");
        r23.c(r24, r25, "CloudBridge Settings API response is not a valid json: \n%s ", new Object[]{e.b(e)});
        return;
    L45:
        e = move-exception;
        n0.a r26 = n0.e;
        LoggingBehavior r27 = LoggingBehavior.APP_EVENTS;
        String r28 = b;
        Intrinsics.checkNotNullExpressionValue(r28, "TAG");
        r26.c(r27, r28, "CloudBridge Settings API response is not a valid json: \n%s ", new Object[]{e.b(e)});
        return;
    L49:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    public final boolean f() {
        return c;
    }

    public final void g(@Nullable Map<String, ? extends Object> r9) {
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r9 != null) goto L8;
        SharedPreferences.Editor r10 = r0.edit();
        r10.clear();
        r10.apply();
        return;
    L8:
        SettingsAPIFields r1 = SettingsAPIFields.DATASETID;
        Object r3 = r9.get(r1.getRawValue());
        SettingsAPIFields r4 = SettingsAPIFields.URL;
        Object r5 = r9.get(r4.getRawValue());
        SettingsAPIFields r6 = SettingsAPIFields.ACCESSKEY;
        Object r11 = r9.get(r6.getRawValue());
        if (r3 == null) goto L15;
        if (r5 == null) goto L16;
        if (r11 == null) goto L17;
        SharedPreferences.Editor r2 = r0.edit();
        r2.putString(r1.getRawValue(), r3.toString());
        r2.putString(r4.getRawValue(), r5.toString());
        r2.putString(r6.getRawValue(), r11.toString());
        r2.apply();
        n0.e.c(LoggingBehavior.APP_EVENTS, b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", new Object[]{r3, r5, r11});
        return;
    L17:
        return;
    L16:
        return;
    }
}
