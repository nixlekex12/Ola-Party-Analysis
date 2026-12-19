package com.facebook.applinks;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.a1;
import com.facebook.internal.z0;
import com.facebook.w;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String g = "com.facebook.applinks.a";
    public static final /* synthetic */ int h = 0;

    @Nullable
    private String a;

    @Nullable
    private Uri b;

    @Nullable
    private JSONObject c;

    @Nullable
    private Bundle d;

    @Nullable
    private String e;

    @Nullable
    private JSONObject f;

    /* JADX INFO: renamed from: com.facebook.applinks.a$a, reason: collision with other inner class name */
    class RunnableC0324a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        RunnableC0324a(Context r1, String r2, b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return;
        L10:
            a.a(this.a, this.b, this.c);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }
    }

    public interface b {
        void a(@Nullable a r1);
    }

    static {
    }

    private a() {
    }

    static /* synthetic */ void a(Context r0, String r1, b r2) {
        e(r0, r1, r2);
    }

    @Nullable
    private static a b(String r12) {
        if (r12 != null) goto L35;
        return null;
    L35:
        JSONObject r9 = new JSONObject(r12);     // Catch: FacebookException -> L30 Throwable -> L32
        String r13 = r9.getString("version");     // Catch: FacebookException -> L30 Throwable -> L32
        if (r9.getJSONObject("bridge_args").getString("method").equals("applink") == true) goto L8;
    L34:
        return null;
    L8:
        if (r13.equals("2") == false) goto L34;
        a r14 = new a();     // Catch: FacebookException -> L30 Throwable -> L32
        JSONObject r10 = r9.getJSONObject("method_args");     // Catch: FacebookException -> L30 Throwable -> L32
        r14.c = r10;     // Catch: FacebookException -> L30 Throwable -> L32
        if (r10.has("ref") == false) goto L14;
        String r3 = r14.c.getString("ref");     // Catch: FacebookException -> L30 Throwable -> L32
    L12:
        r14.a = r3;     // Catch: FacebookException -> L30 Throwable -> L32
    L19:
        if (r14.c.has("target_url") == false) goto L22;
        Uri r4 = Uri.parse(r14.c.getString("target_url"));     // Catch: FacebookException -> L30 Throwable -> L32
        r14.b = r4;     // Catch: FacebookException -> L30 Throwable -> L32
        r14.f = f(r4);     // Catch: FacebookException -> L30 Throwable -> L32
    L22:
        if (r14.c.has("extras") == false) goto L28;
        JSONObject r2 = r14.c.getJSONObject("extras");     // Catch: FacebookException -> L30 Throwable -> L32
        if (r2.has("deeplink_context") == false) goto L28;
        JSONObject r1 = r2.getJSONObject("deeplink_context");     // Catch: FacebookException -> L30 Throwable -> L32
        if (r1.has("promo_code") == false) goto L28;
        r14.e = r1.getString("promo_code");     // Catch: FacebookException -> L30 Throwable -> L32
    L28:
        r14.d = h(r14.c);     // Catch: FacebookException -> L30 Throwable -> L32
        return r14;
    L14:
        if (r14.c.has("referer_data") == false) goto L19;
        JSONObject r5 = r14.c.getJSONObject("referer_data");     // Catch: FacebookException -> L30 Throwable -> L32
        if (r5.has("fb_ref") == false) goto L19;
        r3 = r5.getString("fb_ref");     // Catch: FacebookException -> L30 Throwable -> L32
    L32:
        e = move-exception;
        z0.m0(g, "Unable to parse AppLink JSON", e);
        goto L34
    }

    public static void c(Context r1, b r2) {
        d(r1, null, r2);
    }

    public static void d(Context r2, String r3, b r4) {
        a1.m(r2, "context");
        a1.m(r4, "completionHandler");
        if (r3 != null) goto L5;
        r3 = z0.K(r2);
    L5:
        a1.m(r3, "applicationId");
        Context r5 = r2.getApplicationContext();
        w.u().execute(new RunnableC0324a(r5, r3, r4));
    }

    private static void e(Context r7, String r8, b r9) {
        JSONObject r0 = new JSONObject();
        r0.put("event", "DEFERRED_APP_LINK");     // Catch: JSONException -> L46
        z0.F0(r0, com.facebook.internal.b.k(r7), AppEventsLogger.b(r7), w.A(r7), r7);     // Catch: JSONException -> L46
        z0.G0(r0, w.l());     // Catch: JSONException -> L46
        r0.put("application_package_name", r7.getPackageName());     // Catch: JSONException -> L46
        Object[] r10 = {r8};
        a r11 = null;
        JSONObject r12 = GraphRequest.D(null, String.format("%s/activities", r10), r0, null).k().c();     // Catch: Exception -> L43
        if (r12 == null) goto L44;
        String r1 = r12.optString("applink_args");     // Catch: Exception -> L43
        long r4 = r12.optLong("click_time", -1);     // Catch: Exception -> L43
        String r2 = r12.optString("applink_class");     // Catch: Exception -> L43
        String r13 = r12.optString("applink_url");     // Catch: Exception -> L43
        if (TextUtils.isEmpty(r1) == true) goto L44;
        r11 = b(r1);     // Catch: Exception -> L43
        if (r11 == null) goto L44;
        if (r4 != (-1)) goto L49;
    L22:
        if (r2 != null) goto L55;
    L32:
        if (r13 == null) goto L44;
        JSONObject r3 = r11.c;     // Catch: JSONException -> L41 Exception -> L43
        if (r3 == null) goto L37;
        r3.put("com.facebook.platform.APPLINK_NATIVE_URL", r13);     // Catch: JSONException -> L41 Exception -> L43
    L37:
        Bundle r5 = r11.d;     // Catch: JSONException -> L41 Exception -> L43
        if (r5 == null) goto L44;
        r5.putString("com.facebook.platform.APPLINK_NATIVE_URL", r13);     // Catch: JSONException -> L41 Exception -> L43
    L41:
        z0.l0(g, "Unable to put app link URL in AppLinkData.arguments");     // Catch: Exception -> L43
        goto L44
    L55:
        JSONObject r6 = r11.c;     // Catch: JSONException -> L31 Exception -> L43
        if (r6 == null) goto L27;
        r6.put("com.facebook.platform.APPLINK_NATIVE_CLASS", r2);     // Catch: JSONException -> L31 Exception -> L43
    L27:
        Bundle r14 = r11.d;     // Catch: JSONException -> L31 Exception -> L43
        if (r14 == null) goto L32;
        r14.putString("com.facebook.platform.APPLINK_NATIVE_CLASS", r2);     // Catch: JSONException -> L31 Exception -> L43
    L31:
        z0.l0(g, "Unable to put app link class name in AppLinkData.arguments");     // Catch: Exception -> L43
        goto L32
    L49:
        JSONObject r15 = r11.c;     // Catch: JSONException -> L21 Exception -> L43
        if (r15 == null) goto L17;
        r15.put("com.facebook.platform.APPLINK_TAP_TIME_UTC", r4);     // Catch: JSONException -> L21 Exception -> L43
    L17:
        Bundle r16 = r11.d;     // Catch: JSONException -> L21 Exception -> L43
        if (r16 == null) goto L22;
        r16.putString("com.facebook.platform.APPLINK_TAP_TIME_UTC", Long.toString(r4));     // Catch: JSONException -> L21 Exception -> L43
    L21:
        z0.l0(g, "Unable to put tap time in AppLinkData.arguments");     // Catch: Exception -> L43
    L44:
        r9.a(r11);
        return;
    L43:
        z0.l0(g, "Unable to fetch deferred applink from server");
    L46:
        e = move-exception;
        throw new FacebookException("An error occurred while preparing deferred app link", e);
    }

    @Nullable
    private static JSONObject f(@Nullable Uri r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L5;
        return null;
    L5:
        if (r3 != null) goto L18;
        return null;
    L18:
        String r4 = r3.getQueryParameter("al_applink_data");     // Catch: Throwable -> L13
        if (r4 != null) goto L16;
        return null;
    L16:
        return new JSONObject(r4);
    L12:
        return null;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    private static Bundle h(JSONObject r7) throws JSONException {
        Bundle r0 = new Bundle();
        Iterator<String> r1 = r7.keys();
    L4:
        if (r1.hasNext() == false) goto L30;
        String r2 = r1.next();
        Object r3 = r7.get(r2);
        if ((r3 instanceof JSONObject) == true) goto L7;
        if ((r3 instanceof JSONArray) == true) goto L10;
        r0.putString(r2, r3.toString());
        goto L4
    L10:
        JSONArray r4 = (JSONArray) r3;
        int r5 = 0;
        if (r4.length() == 0) goto L12;
        Object r6 = r4.get(0);
        if ((r6 instanceof JSONObject) == true) goto L15;
        if ((r6 instanceof JSONArray) == true) goto L28;
        String[] r8 = new String[r4.length()];
    L24:
        if (r5 >= r4.length()) goto L26;
        r8[r5] = r4.get(r5).toString();
        r5 = r5 + 1;
        goto L24
    L26:
        r0.putStringArray(r2, r8);
        goto L4
    L28:
        throw new FacebookException("Nested arrays are not supported.");
    L15:
        Bundle[] r9 = new Bundle[r4.length()];
    L17:
        if (r5 >= r4.length()) goto L19;
        r9[r5] = h(r4.getJSONObject(r5));
        r5 = r5 + 1;
        goto L17
    L19:
        r0.putParcelableArray(r2, r9);
        goto L4
    L12:
        r0.putStringArray(r2, new String[0]);
        goto L4
    L7:
        r0.putBundle(r2, h((JSONObject) r3));
        goto L4
    L30:
        return r0;
    }

    @Nullable
    public Uri g() {
        return this.b;
    }
}
