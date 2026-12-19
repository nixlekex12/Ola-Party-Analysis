package androidx.webkit.internal;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.WebViewFeature;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class d0 {
    public static final androidx.webkit.internal.a.b A = null;
    public static final androidx.webkit.internal.a.b B = null;
    public static final androidx.webkit.internal.a.d C = null;
    public static final androidx.webkit.internal.a.b D = null;
    public static final androidx.webkit.internal.a.b E = null;
    public static final androidx.webkit.internal.a.b F = null;
    public static final androidx.webkit.internal.a.b G = null;
    public static final androidx.webkit.internal.a.e H = null;
    public static final androidx.webkit.internal.a.e I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final androidx.webkit.internal.a.h f815J = null;
    public static final androidx.webkit.internal.a.h K = null;
    public static final androidx.webkit.internal.a.g L = null;
    public static final z.b M = null;
    public static final z.a N = null;
    public static final androidx.webkit.internal.a.h O = null;
    public static final androidx.webkit.internal.a.i P = null;
    public static final androidx.webkit.internal.a.d Q = null;
    public static final androidx.webkit.internal.a.d R = null;
    public static final androidx.webkit.internal.a.h S = null;
    public static final androidx.webkit.internal.a.d T = null;
    public static final androidx.webkit.internal.a.d U = null;
    public static final androidx.webkit.internal.a.d V = null;
    public static final androidx.webkit.internal.a.d W = null;
    public static final androidx.webkit.internal.a.d X = null;
    public static final androidx.webkit.internal.a.d Y = null;
    public static final androidx.webkit.internal.a.d Z = null;
    public static final androidx.webkit.internal.a.b a = null;

    @RestrictTo
    public static final androidx.webkit.internal.a.d a0 = null;
    public static final androidx.webkit.internal.a.b b = null;
    public static final androidx.webkit.internal.a.d b0 = null;
    public static final androidx.webkit.internal.a.e c = null;
    public static final androidx.webkit.internal.a.d c0 = null;
    public static final androidx.webkit.internal.a.c d = null;
    public static final androidx.webkit.internal.a.d d0 = null;
    public static final androidx.webkit.internal.a.f e = null;
    public static final androidx.webkit.internal.a.d e0 = null;

    @Deprecated
    public static final androidx.webkit.internal.a.f f = null;

    @RestrictTo
    public static final androidx.webkit.internal.a.d f0 = null;

    @Deprecated
    public static final androidx.webkit.internal.a.f g = null;
    public static final androidx.webkit.internal.a.f h = null;
    public static final androidx.webkit.internal.a.f i = null;
    public static final androidx.webkit.internal.a.f j = null;
    public static final androidx.webkit.internal.a.c k = null;
    public static final androidx.webkit.internal.a.c l = null;
    public static final androidx.webkit.internal.a.c m = null;
    public static final androidx.webkit.internal.a.c n = null;
    public static final androidx.webkit.internal.a.c o = null;
    public static final androidx.webkit.internal.a.c p = null;
    public static final androidx.webkit.internal.a.b q = null;
    public static final androidx.webkit.internal.a.b r = null;
    public static final androidx.webkit.internal.a.c s = null;
    public static final androidx.webkit.internal.a.f t = null;
    public static final androidx.webkit.internal.a.c u = null;
    public static final androidx.webkit.internal.a.b v = null;
    public static final androidx.webkit.internal.a.b w = null;
    public static final androidx.webkit.internal.a.f x = null;
    public static final androidx.webkit.internal.a.f y = null;
    public static final androidx.webkit.internal.a.f z = null;

    class a extends androidx.webkit.internal.a.i {
        private final Pattern d;

        a(String r1, String r2) {
            super(r1, r2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // androidx.webkit.internal.a
        public boolean c() {
            boolean r0 = super.c();
            if (r0 == true) goto L5;
        L16:
            return r0;
        L5:
            if (Build.VERSION.SDK_INT >= 29) goto L16;
            PackageInfo r1 = androidx.webkit.c.c();
            if (r1 != null) goto L10;
            return false;
        L10:
            Matcher r2 = this.d.matcher(r1.versionName);
            if (r2.find() == true) goto L13;
            return false;
        L13:
            if (Integer.parseInt(r1.versionName.substring(r2.start(), r2.end())) < 105) goto L18;
            return true;
        L18:
            return false;
        }
    }

    class b extends androidx.webkit.internal.a.d {
        b(String r1, String r2) {
            super(r1, r2);
        }

        @Override // androidx.webkit.internal.a
        public boolean c() {
            if (super.c() == true) goto L6;
            return false;
        L6:
            if (WebViewFeature.a("MULTI_PROCESS") == true) goto L8;
            return false;
        L8:
            return androidx.webkit.c.g();
        }
    }

    static {
        a = new androidx.webkit.internal.a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
        b = new androidx.webkit.internal.a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
        c = new androidx.webkit.internal.a.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
        d = new androidx.webkit.internal.a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
        e = new androidx.webkit.internal.a.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");
        f = new androidx.webkit.internal.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");
        g = new androidx.webkit.internal.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
        h = new androidx.webkit.internal.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
        i = new androidx.webkit.internal.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
        j = new androidx.webkit.internal.a.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
        k = new androidx.webkit.internal.a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
        l = new androidx.webkit.internal.a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
        m = new androidx.webkit.internal.a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
        n = new androidx.webkit.internal.a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
        o = new androidx.webkit.internal.a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
        p = new androidx.webkit.internal.a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
        q = new androidx.webkit.internal.a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
        r = new androidx.webkit.internal.a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
        s = new androidx.webkit.internal.a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
        t = new androidx.webkit.internal.a.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
        u = new androidx.webkit.internal.a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
        v = new androidx.webkit.internal.a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
        w = new androidx.webkit.internal.a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
        x = new androidx.webkit.internal.a.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
        y = new androidx.webkit.internal.a.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
        z = new androidx.webkit.internal.a.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
        A = new androidx.webkit.internal.a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
        B = new androidx.webkit.internal.a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
        C = new androidx.webkit.internal.a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
        D = new androidx.webkit.internal.a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
        E = new androidx.webkit.internal.a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
        F = new androidx.webkit.internal.a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
        G = new androidx.webkit.internal.a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
        H = new androidx.webkit.internal.a.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
        I = new androidx.webkit.internal.a.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
        f815J = new androidx.webkit.internal.a.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
        K = new androidx.webkit.internal.a.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
        L = new androidx.webkit.internal.a.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
        M = new z.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
        N = new z.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
        O = new androidx.webkit.internal.a.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
        P = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        Q = new androidx.webkit.internal.a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
        R = new androidx.webkit.internal.a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
        S = new androidx.webkit.internal.a.h("FORCE_DARK", "FORCE_DARK");
        T = new androidx.webkit.internal.a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
        U = new androidx.webkit.internal.a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
        V = new androidx.webkit.internal.a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
        W = new androidx.webkit.internal.a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
        X = new androidx.webkit.internal.a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
        Y = new androidx.webkit.internal.a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
        Z = new androidx.webkit.internal.a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");
        a0 = new androidx.webkit.internal.a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
        b0 = new androidx.webkit.internal.a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");
        c0 = new b("MULTI_PROFILE", "MULTI_PROFILE");
        d0 = new androidx.webkit.internal.a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
        e0 = new androidx.webkit.internal.a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
        f0 = new androidx.webkit.internal.a.d("MUTE_AUDIO", "MUTE_AUDIO");
    }

    @NonNull
    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(@NonNull String r1) {
        return c(r1, androidx.webkit.internal.a.d());
    }

    @VisibleForTesting
    public static <T extends w> boolean c(@NonNull String r3, @NonNull Collection<T> r4) {
        HashSet r0 = new HashSet();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        T r1 = r5.next();
        if (r1.a().equals(r3) == false) goto L4;
        r0.add(r1);
        goto L4
    L9:
        if (r0.isEmpty() == true) goto L20;
        Iterator r6 = r0.iterator();
    L12:
        if (r6.hasNext() == false) goto L17;
        if (((w) r6.next()).isSupported() == false) goto L12;
        return true;
    L17:
        return false;
    L20:
        throw new RuntimeException("Unknown feature " + r3);
    }
}
