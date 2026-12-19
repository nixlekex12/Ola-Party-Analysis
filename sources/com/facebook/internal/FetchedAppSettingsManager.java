package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.GraphRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FetchedAppSettingsManager {

    @NotNull
    public static final FetchedAppSettingsManager a = null;
    private static final String b = null;

    @NotNull
    private static final List<String> c = null;

    @NotNull
    private static final Map<String, t> d = null;

    @NotNull
    private static final AtomicReference<FetchAppSettingState> e = null;

    @NotNull
    private static final ConcurrentLinkedQueue<a> f = null;
    private static boolean g;

    @Nullable
    private static JSONArray h;

    @Metadata
    public static final enum FetchAppSettingState extends Enum<FetchAppSettingState> {
        private static final /* synthetic */ FetchAppSettingState[] $VALUES = null;
        public static final FetchAppSettingState ERROR = null;
        public static final FetchAppSettingState LOADING = null;
        public static final FetchAppSettingState NOT_LOADED = null;
        public static final FetchAppSettingState SUCCESS = null;

        private static final /* synthetic */ FetchAppSettingState[] $values() {
            return new FetchAppSettingState[]{NOT_LOADED, LOADING, SUCCESS, ERROR};
        }

        static {
            NOT_LOADED = new FetchAppSettingState("NOT_LOADED", 0);
            LOADING = new FetchAppSettingState("LOADING", 1);
            SUCCESS = new FetchAppSettingState("SUCCESS", 2);
            ERROR = new FetchAppSettingState("ERROR", 3);
            $VALUES = $values();
        }

        private FetchAppSettingState(String r1, int r2) {
            super(r1, r2);
        }

        public static FetchAppSettingState valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (FetchAppSettingState) Enum.valueOf(FetchAppSettingState.class, r1);
        }

        public static FetchAppSettingState[] values() {
            FetchAppSettingState[] r0 = $VALUES;
            return (FetchAppSettingState[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public interface a {
        void a(@Nullable t r1);

        void onError();
    }

    static {
        a = new FetchedAppSettingsManager();
        b = FetchedAppSettingsManager.class.getSimpleName();
        c = kotlin.collections.r.p(new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled"});
        d = new ConcurrentHashMap();
        e = new AtomicReference(FetchAppSettingState.NOT_LOADED);
        f = new ConcurrentLinkedQueue();
    }

    private FetchedAppSettingsManager() {
    }

    public static /* synthetic */ void a(Context r0, String r1, String r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void b(a r0) {
        o(r0);
    }

    public static /* synthetic */ void c(a r0, t r1) {
        p(r0, r1);
    }

    @JvmStatic
    public static final void d(@NotNull a r1) {
        Intrinsics.checkNotNullParameter(r1, "callback");
        f.add(r1);
        h();
    }

    private final JSONObject e(String r4) {
        Bundle r5 = new Bundle();
        ArrayList r0 = new ArrayList();
        r0.addAll(c);
        r5.putString("fields", TextUtils.join(",", r0));
        GraphRequest r1 = GraphRequest.n.x(null, "app", null);
        r1.G(true);
        r1.J(r5);
        JSONObject r6 = r1.k().d();
        if (r6 == null) goto L5;
        return r6;
    L5:
        return new JSONObject();
    }

    @JvmStatic
    @Nullable
    public static final t f(@Nullable String r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return d.get(r1);
    }

    @JvmStatic
    @Nullable
    public static final Map<String, Boolean> g() {
        Context r0 = com.facebook.w.l();
        String r1 = com.facebook.w.m();
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
        String r3 = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{r1}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");
        String r4 = r0.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(r3, null);
        if (z0.e0(r4) == true) goto L15;
        if (r4 == null) goto L14;
        JSONObject r5 = new JSONObject(r4);     // Catch: JSONException -> L7
    L9:
        if (r5 == null) goto L15;
        return a.l(r5);
    L7:
        e = move-exception;
        z0.k0("FacebookSDK", e);
        r5 = null;
        goto L9
    L14:
        throw new IllegalStateException("Required value was null.".toString());
    L15:
        return null;
    }

    @JvmStatic
    public static final void h() {
        final Context r0 = com.facebook.w.l();
        final String r1 = com.facebook.w.m();
        if (z0.e0(r1) == false) goto L7;
        e.set(FetchAppSettingState.ERROR);
        a.n();
        return;
    L7:
        if (d.containsKey(r1) == false) goto L10;
        e.set(FetchAppSettingState.SUCCESS);
        a.n();
        return;
    L10:
        AtomicReference<FetchAppSettingState> r2 = e;
        FetchAppSettingState r3 = FetchAppSettingState.NOT_LOADED;
        FetchAppSettingState r4 = FetchAppSettingState.LOADING;
        if (u.a(r2, r3, r4) == false) goto L13;
    L16:
        boolean r5 = true;
    L17:
        if (r5 == true) goto L20;
        a.n();
        return;
    L20:
        kotlin.jvm.internal.d0 r6 = kotlin.jvm.internal.d0.a;
        final String r7 = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{r1}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "java.lang.String.format(format, *args)");
        com.facebook.w.u().execute(new v(r0, r7, r1));
        return;
    L13:
        if (u.a(r2, FetchAppSettingState.ERROR, r4) == true) goto L16;
        r5 = false;
        goto L17
    }

    private static final void i(Context r3, String r4, String r5) {
        Intrinsics.checkNotNullParameter(r3, "$context");
        Intrinsics.checkNotNullParameter(r4, "$settingsKey");
        Intrinsics.checkNotNullParameter(r5, "$applicationId");
        SharedPreferences r6 = r3.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        t r0 = null;
        String r1 = r6.getString(r4, null);
        if (z0.e0(r1) == true) goto L13;
        if (r1 == null) goto L12;
        JSONObject r2 = new JSONObject(r1);     // Catch: JSONException -> L7
    L9:
        if (r2 == null) goto L13;
        r0 = a.j(r5, r2);
    L7:
        e = move-exception;
        z0.k0("FacebookSDK", e);
        r2 = null;
        goto L9
    L12:
        throw new IllegalStateException("Required value was null.".toString());
    L13:
        FetchedAppSettingsManager r7 = a;
        JSONObject r8 = r7.e(r5);
        if (r8 == null) goto L17;
        r7.j(r5, r8);
        r6.edit().putString(r4, r8.toString()).apply();
    L17:
        if (r0 == null) goto L24;
        String r9 = r0.o();
        if (g == true) goto L24;
        if (r9 == null) goto L24;
        if (r9.length() <= 0) goto L24;
        g = true;
        Log.w(b, r9);
    L24:
        s.m(r5, true);
        com.facebook.appevents.internal.h.d();
        AtomicReference<FetchAppSettingState> r10 = e;
        if (d.containsKey(r5) == false) goto L27;
        FetchAppSettingState r11 = FetchAppSettingState.SUCCESS;
    L28:
        r10.set(r11);
        r7.n();
        return;
    L27:
        r11 = FetchAppSettingState.ERROR;
        goto L28
    }

    private final Map<String, Map<String, t.b>> k(JSONObject r7) {
        HashMap r0 = new HashMap();
        if (r7 == null) goto L18;
        JSONArray r8 = r7.optJSONArray(RemoteMessageConst.DATA);
        if (r8 == null) goto L18;
        int r1 = 0;
        int r2 = r8.length();
        if (r2 <= 0) goto L18;
    L8:
        int r3 = r1 + 1;
        t.b.a r4 = t.b.e;
        JSONObject r5 = r8.optJSONObject(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "dialogConfigData.optJSONObject(i)");
        t.b r6 = r4.a(r5);
        if (r6 == null) goto L15;
        String r9 = r6.a();
        Map r10 = (Map) r0.get(r9);
        if (r10 != null) goto L14;
        r10 = new HashMap();
        r0.put(r9, r10);
    L14:
        r10.put(r6.b(), r6);
    L15:
        if (r3 >= r2) goto L18;
        r1 = r3;
    L18:
        return r0;
    }

    private final Map<String, Boolean> l(JSONObject r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        HashMap r1 = new HashMap();
        if (r6.isNull("auto_log_app_events_default") == true) goto L12;
        r1.put("auto_log_app_events_default", Boolean.valueOf(r6.getBoolean("auto_log_app_events_default")));     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        z0.k0("FacebookSDK", e);
    L12:
        if (r6.isNull("auto_log_app_events_enabled") == true) goto L18;
        r1.put("auto_log_app_events_enabled", Boolean.valueOf(r6.getBoolean("auto_log_app_events_enabled")));     // Catch: JSONException -> L15
    L15:
        e = move-exception;
        z0.k0("FacebookSDK", e);
    L18:
        if (r1.isEmpty() == false) goto L21;
        return null;
    L21:
        return r1;
    }

    private final JSONArray m(JSONObject r1, String r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return r1.optJSONArray(r2);
    }

    private final synchronized void n() {
        monitor-enter(this);
        FetchAppSettingState r0 = e.get();     // Catch: Throwable -> L24
        if (FetchAppSettingState.NOT_LOADED != r0) goto L6;
    L22:
        monitor-exit(this);
        return;
    L6:
        if (FetchAppSettingState.LOADING == r0) goto L22;
        String r1 = com.facebook.w.m();     // Catch: Throwable -> L24
        final t r2 = d.get(r1);     // Catch: Throwable -> L24
        Handler r3 = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L24
        if (FetchAppSettingState.ERROR != r0) goto L16;
    L10:
        ConcurrentLinkedQueue<a> r4 = f;     // Catch: Throwable -> L24
        if (r4.isEmpty() == true) goto L14;
        final a r5 = r4.poll();     // Catch: Throwable -> L24
        r3.post(new w(r5));     // Catch: Throwable -> L24
        goto L10
    L14:
        monitor-exit(this);
        return;
    L16:
        ConcurrentLinkedQueue<a> r6 = f;     // Catch: Throwable -> L24
        if (r6.isEmpty() == true) goto L20;
        final a r7 = r6.poll();     // Catch: Throwable -> L24
        r3.post(new x(r7, r2));     // Catch: Throwable -> L24
        goto L16
    L20:
        monitor-exit(this);
        return;
    L24:
        th = move-exception;
        throw th;
    }

    private static final void o(a r0) {
        r0.onError();
    }

    private static final void p(a r0, t r1) {
        r0.a(r1);
    }

    @JvmStatic
    @Nullable
    public static final t q(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "applicationId");
        if (r3 == true) goto L8;
        Map<String, t> r4 = d;
        if (r4.containsKey(r2) == false) goto L8;
        return r4.get(r2);
    L8:
        FetchedAppSettingsManager r5 = a;
        JSONObject r0 = r5.e(r2);
        if (r0 != null) goto L12;
        return null;
    L12:
        t r1 = r5.j(r2, r0);
        if (Intrinsics.c(r2, com.facebook.w.m()) == false) goto L15;
        e.set(FetchAppSettingState.SUCCESS);
        r5.n();
    L15:
        return r1;
    }

    @NotNull
    public final t j(@NotNull String r33, @NotNull JSONObject r34) {
        Intrinsics.checkNotNullParameter(r33, "applicationId");
        Intrinsics.checkNotNullParameter(r34, "settingsJSON");
        JSONArray r3 = r34.optJSONArray("android_sdk_error_categories");
        m.a r4 = m.g;
        m r5 = r4.a(r3);
        if (r5 != null) goto L5;
        r5 = r4.b();
    L5:
        m r12 = r5;
        int r6 = r34.optInt("app_events_feature_bitmask", 0);
        if ((r6 & 8) == 0) goto L8;
        boolean r11 = true;
    L10:
        if ((r6 & 16) == 0) goto L12;
        boolean r15 = true;
    L14:
        if ((r6 & 32) == 0) goto L16;
        boolean r16 = true;
    L18:
        if ((r6 & 256) == 0) goto L20;
        boolean r19 = true;
    L22:
        if ((r6 & 16384) == 0) goto L24;
        boolean r20 = true;
    L25:
        JSONArray r17 = r34.optJSONArray("auto_event_mapping_android");
        h = r17;
        if (r17 != null) goto L28;
    L34:
        boolean r7 = r34.optBoolean("supports_implicit_sdk_logging", false);
        String r8 = r34.optString("gdpv4_nux_content", "");
        Intrinsics.checkNotNullExpressionValue(r8, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        boolean r9 = r34.optBoolean("gdpv4_nux_enabled", false);
        int r10 = r34.optInt("app_events_session_timeout", com.facebook.appevents.internal.i.a());
        EnumSet<SmartLoginOption> r13 = SmartLoginOption.Companion.a(r34.optLong("seamless_login"));
        Map<String, Map<String, t.b>> r14 = k(r34.optJSONObject("android_dialog_configs"));
        String r18 = r34.optString("smart_login_bookmark_icon_url");
        Intrinsics.checkNotNullExpressionValue(r18, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String r1 = r34.optString("smart_login_menu_icon_url");
        Intrinsics.checkNotNullExpressionValue(r1, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String r2 = r34.optString("sdk_update_message");
        Intrinsics.checkNotNullExpressionValue(r2, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        t r21 = new t(r7, r8, r9, r10, r13, r14, r11, r12, r18, r1, r15, r16, r17, r2, r19, r20, r34.optString("aam_rules"), r34.optString("suggested_events_setting"), r34.optString("restrictive_data_filter_params"), m(r34.optJSONObject("protected_mode_rules"), "standard_params"), m(r34.optJSONObject("protected_mode_rules"), "maca_rules"), l(r34), m(r34.optJSONObject("protected_mode_rules"), "blocklist_events"), m(r34.optJSONObject("protected_mode_rules"), "redacted_events"), m(r34.optJSONObject("protected_mode_rules"), "sensitive_params"));
        d.put(r33, r21);
        return r21;
    L28:
        if (k0.b() == false) goto L34;
        com.facebook.appevents.codeless.internal.c r22 = com.facebook.appevents.codeless.internal.c.a;
        if (r17 != null) goto L32;
        String r23 = null;
    L33:
        com.facebook.appevents.codeless.internal.c.c(r23);
        goto L34
    L32:
        r23 = r17.toString();
        goto L33
    L24:
        r20 = false;
        goto L25
    L20:
        r19 = false;
        goto L22
    L16:
        r16 = false;
        goto L18
    L12:
        r15 = false;
        goto L14
    L8:
        r11 = false;
        goto L10
    }
}
