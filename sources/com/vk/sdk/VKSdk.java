package com.vk.sdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.vk.sdk.api.VKRequest;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class VKSdk {
    public static final /* synthetic */ int a = 0;
    private static Handler handler;
    private static ArrayList<String> requestedPermissions;
    private static String sCurrentApiVersion;
    private static int sCurrentAppId;
    private static volatile LoginState sCurrentLoginState;
    private static boolean sIsCustomInitialize;
    private static final List<com.vk.sdk.b> sVKTokenListeners = null;
    private static VKSdk vkSdk;
    private final Context applicationContext;

    public static final enum LoginState extends Enum<LoginState> {
        private static final /* synthetic */ LoginState[] $VALUES = null;
        public static final LoginState LoggedIn = null;
        public static final LoginState LoggedOut = null;
        public static final LoginState Pending = null;
        public static final LoginState Unknown = null;

        static {
            LoginState r0 = new LoginState(ChangedBindAccount.PayPlatform.UNKNOWN, 0);
            Unknown = r0;
            LoginState r1 = new LoginState("LoggedOut", 1);
            LoggedOut = r1;
            LoginState r3 = new LoginState("Pending", 2);
            Pending = r3;
            LoginState r5 = new LoginState("LoggedIn", 3);
            LoggedIn = r5;
            $VALUES = new LoginState[]{r0, r1, r3, r5};
        }

        private LoginState(String r1, int r2) {
            super(r1, r2);
        }

        public static LoginState valueOf(String r1) {
            return (LoginState) Enum.valueOf(LoginState.class, r1);
        }

        public static LoginState[] values() {
            return (LoginState[]) $VALUES.clone();
        }
    }

    static class a implements Runnable {
        final /* synthetic */ com.vk.sdk.a a;
        final /* synthetic */ com.vk.sdk.a b;

        a(com.vk.sdk.a r1, com.vk.sdk.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = VKSdk.access$000().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.vk.sdk.b) r0.next()).a(this.a, this.b);
            goto L4
        }
    }

    static class b extends VKRequest.d {
        final /* synthetic */ Context a;
        final /* synthetic */ com.vk.sdk.c b;
        final /* synthetic */ Context c;

        b(Context r1, com.vk.sdk.c r2, Context r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void b(com.vk.sdk.api.e r2) {
            VKSdk.access$100(this.a, this.b);
        }

        @Override // com.vk.sdk.api.VKRequest.d
        public void c(com.vk.sdk.api.c r2) {
            if (r2 == null) goto L8;
            com.vk.sdk.api.c r3 = r2.b;
            if (r3 == null) goto L8;
            if (r3.d != 5) goto L8;
            VKSdk.access$200(this.c);
        L8:
            VKSdk.access$100(this.a, this.b);
        }
    }

    private static class c {
        public com.vk.sdk.a a;
        public com.vk.sdk.a b;
        public com.vk.sdk.api.c c;

        public c(com.vk.sdk.a r1) {
            this.a = r1;
        }

        public c(com.vk.sdk.a r1, com.vk.sdk.a r2) {
            this.a = r2;
            this.b = r1;
        }

        public c(com.vk.sdk.api.c r1) {
            this.c = r1;
        }
    }

    static {
        handler = new Handler(Looper.getMainLooper());
        sCurrentAppId = 0;
        vkSdk = null;
        sIsCustomInitialize = false;
        sVKTokenListeners = new CopyOnWriteArrayList();
    }

    private VKSdk(Context r1) {
        this.applicationContext = r1;
    }

    static /* synthetic */ List access$000() {
        return sVKTokenListeners;
    }

    static /* synthetic */ void access$100(Context r0, com.vk.sdk.c r1) {
        updateLoginState(r0, r1);
    }

    static /* synthetic */ void access$200(Context r0) {
        onAccessTokenIsInvalid(r0);
    }

    static void addVKTokenTracker(com.vk.sdk.b r1) {
        sVKTokenListeners.add(r1);
    }

    private static c checkAndSetToken(@NonNull Context r3, @Nullable Map<String, String> r4) {
        if (r4 == null) goto L6;
        ArrayList<String> r0 = requestedPermissions;
        if (r0 == null) goto L6;
        r4.put("scope", TextUtils.join(",", r0));
    L6:
        com.vk.sdk.a r1 = com.vk.sdk.a.i(r4);
        if (r1 != null) goto L9;
    L17:
        if (r4 != null) goto L19;
    L26:
        com.vk.sdk.api.c r5 = new com.vk.sdk.api.c(r4);
        if (r5.f == null) goto L29;
    L30:
        r5 = new com.vk.sdk.api.c(-102);
    L32:
        return new c(r5);
    L29:
        if (r5.g == null) goto L32;
    L19:
        if (r4.containsKey("success") == false) goto L26;
        com.vk.sdk.a r6 = com.vk.sdk.a.b();
        if (r1 != null) goto L25;
        r1 = com.vk.sdk.a.b();
    L25:
        return new c(r6, r1);
    L9:
        if (r1.a == null) goto L17;
        com.vk.sdk.a r7 = com.vk.sdk.a.b();
        if (r7 == null) goto L15;
        com.vk.sdk.a r2 = r7.a(r1);
        com.vk.sdk.a.e(r3, r7.a(r1));
        notifyVKTokenChanged(r7, r2);
        return new c(r7, r1);
    L15:
        com.vk.sdk.a.e(r3, r1);
        notifyVKTokenChanged(r7, r1);
        return new c(r1);
    }

    public static VKSdk customInitialize(Context r3, int r4, String r5) {
        if (r4 != 0) goto L6;
        r4 = getIntFromPref(r3, "VK_SDK_APP_ID_PLEASE_DONT_TOUCH");
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L8;
        r5 = getStringFromPref(r3, "VK_SDK_APP_VERSION_PLEASE_DONT_TOUCH", "5.21");
    L8:
        if (r4 == 0) goto L17;
        sIsCustomInitialize = true;
        VKSdk r6 = initialize(r3, r4, r5);
        int r7 = sCurrentAppId;
        if (r7 == 0) goto L12;
        storeIntToPref(r3, "VK_SDK_APP_ID_PLEASE_DONT_TOUCH", r7);
    L12:
        String r8 = sCurrentApiVersion;
        if (r8 == null) goto L15;
        storeStringToPref(r3, "VK_SDK_APP_VERSION_PLEASE_DONT_TOUCH", r8);
    L15:
        return r6;
    L17:
        throw new RuntimeException("your_app_id is 0");
    }

    private static void forceLoginState(LoginState r0, com.vk.sdk.c<LoginState> r1) {
        sCurrentLoginState = r0;
        if (r1 == null) goto L6;
        r1.onResult(sCurrentLoginState);
        return;
    }

    public static com.vk.sdk.a getAccessToken() {
        return com.vk.sdk.a.b();
    }

    public static String getApiVersion() {
        return sCurrentApiVersion;
    }

    private static int getIntFromPref(@NonNull Context r1, @NonNull String r2) {
        return PreferenceManager.getDefaultSharedPreferences(r1).getInt(r2, 0);
    }

    private static Integer getIntResByName(Context r3, String r4) {
        int r5 = r3.getResources().getIdentifier(r4, "integer", r3.getPackageName());
        return Integer.valueOf(r3.getResources().getInteger(r5));
    L6:
        return 0;
    }

    private static String getStringFromPref(@NonNull Context r0, @NonNull String r1, String r2) {
        return PreferenceManager.getDefaultSharedPreferences(r0).getString(r1, r2);
    }

    private static String getStringResByName(Context r3, String r4, String r5) {
        String r6 = r3.getString(r3.getResources().getIdentifier(r4, "string", r3.getPackageName()));     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r6) == false) goto L7;
        return r5;
    L7:
        return r6;
    L12:
        return r5;
    }

    static int getsCurrentAppId() {
        return sCurrentAppId;
    }

    private static boolean hasInStack(@NonNull Class<?> r4, @NonNull String r5) {
        StackTraceElement[] r0 = Thread.currentThread().getStackTrace();
        int r1 = r0.length - 2;
    L3:
        if (r1 < 0) goto L10;
        StackTraceElement r2 = r0[r1];
        Class.forName(r2.getClassName()).asSubclass(r4);     // Catch: Throwable -> L12
        if (r5.equals(r2.getMethodName()) == false) goto L9;
        return true;
    L9:
        r1 = r1 - 1;
        goto L3
    L10:
        return false;
    }

    public static VKSdk initialize(Context r3) {
        if (sCurrentAppId == 0) goto L7;
        return vkSdk;
    L7:
        if ((r3 instanceof Application) == true) goto L14;
        if (r3 != null) goto L12;
        throw new NullPointerException("Application context cannot be null");
    L12:
        throw new RuntimeException("VKSdk.initialize(Context) must be call from Application#onCreate()");
    L14:
        if (hasInStack(Application.class, "onCreate") == false) goto L22;
        int r0 = getIntResByName(r3, "com_vk_sdk_AppId").intValue();
        if (r0 == 0) goto L20;
        return initialize(r3, r0, getStringResByName(r3, "com_vk_sdk_ApiVersion", "5.21"));
    L20:
        throw new RuntimeException("String <integer name=\"com_vk_sdk_AppId\">your_app_id</integer> did not find in your resources.xml");
    L22:
        throw new RuntimeException("VKSdk.initialize(Context) must be call from Application#onCreate()");
    }

    private static synchronized VKSdk initialize(Context r2, int r3, String r4) {
        monitor-enter(VKSdk.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (sCurrentAppId != 0) goto L10;
        vkSdk = new VKSdk(r2);     // Catch: Throwable -> L13
        sCurrentAppId = r3;     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r4) == false) goto L9;
        r4 = "5.21";
    L9:
        sCurrentApiVersion = r4;     // Catch: Throwable -> L13
        sCurrentLoginState = LoginState.Unknown;     // Catch: Throwable -> L13
        wakeUpSession(r2);     // Catch: Throwable -> L13
    L10:
        VKSdk r5 = vkSdk;     // Catch: Throwable -> L13
        monitor-exit(VKSdk.class);
        return r5;
    }

    public static boolean isCustomInitialize() {
        return sIsCustomInitialize;
    }

    public static boolean isLoggedIn() {
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.c() == true) goto L7;
        return true;
    }

    public static void login(@NonNull Activity r0, String... r1) {
        ArrayList<String> r2 = preparingScopeList(r1);
        requestedPermissions = r2;
        VKServiceActivity.h(r0, r2);
    }

    public static void login(@NonNull Fragment r0, String... r1) {
        ArrayList<String> r2 = preparingScopeList(r1);
        requestedPermissions = r2;
        VKServiceActivity.i(r0, r2);
    }

    @SuppressLint({"NewApi"})
    public static void logout() {
        Context r0 = e.a();
        CookieManager.getInstance().removeAllCookies(null);
        com.vk.sdk.a.e(e.a(), null);
        updateLoginState(r0);
    }

    public static void notifySdkAboutApiError(com.vk.sdk.api.c r1) {
        if (r1.d != 5) goto L6;
        onAccessTokenIsInvalid(e.a());
        return;
    }

    static void notifyVKTokenChanged(com.vk.sdk.a r2, com.vk.sdk.a r3) {
        handler.post(new a(r2, r3));
    }

    private static void onAccessTokenIsInvalid(@NonNull Context r1) {
        com.vk.sdk.a r2 = com.vk.sdk.a.e(r1, null);
        if (r2 == null) goto L6;
        notifyVKTokenChanged(r2, null);
        return;
    }

    public static boolean onActivityResult(int r1, int r2, @Nullable Intent r3, @NonNull com.vk.sdk.c<com.vk.sdk.a> r4) {
        if (r1 == VKServiceActivity.VKServiceType.Authorization.getOuterCode()) goto L5;
        return false;
    L5:
        if (r2 != (-1)) goto L7;
        r4.onResult(com.vk.sdk.a.b());
        return true;
    L7:
        if (r2 != 0) goto L18;
        long r5 = 0;
        if (r3 == null) goto L12;
        r5 = r3.getLongExtra("vk_extra_error_id", 0);
    L12:
        r4.a((com.vk.sdk.api.c) d.getRegisteredObject(r5));
        return true;
    L18:
        return true;
    }

    @NonNull
    private static ArrayList<String> preparingScopeList(String... r2) {
        if (r2 != null) goto L4;
        r2 = new String[0];
    L4:
        ArrayList<String> r0 = new ArrayList(Arrays.asList(r2));
        if (r0.contains("offline") == true) goto L7;
        r0.add("offline");
    L7:
        return r0;
    }

    static boolean processActivityResult(@NonNull Context r4, int r5, @Nullable Intent r6, @Nullable com.vk.sdk.c<com.vk.sdk.a> r7) {
        if (r5 != (-1)) goto L32;
        if (r6 == null) goto L32;
        if (r6.hasExtra("extra-token-data") == false) goto L10;
        Map r8 = com.vk.sdk.util.c.a(r6.getStringExtra("extra-token-data"));
    L16:
        c r9 = checkAndSetToken(r4, r8);
        com.vk.sdk.api.c r0 = r9.c;
        if (r0 == null) goto L21;
        if (r7 == null) goto L21;
        r7.a(r0);
    L30:
        requestedPermissions = null;
        updateLoginState(r4);
        return true;
    L21:
        if (r9.a == null) goto L30;
        if (r9.b == null) goto L27;
        VKRequest r10 = VKRequest.s(r6.getLongExtra("extra-validation-request", 0));
        if (r10 == null) goto L28;
        r10.unregisterObject();
        r10.w();
    L28:
        if (r7 == null) goto L30;
        r7.onResult(r9.a);
        goto L30
    L27:
        trackVisitor(null);
        goto L28
    L10:
        if (r6.getExtras() == null) goto L15;
        r8 = new HashMap();
        Iterator<String> r1 = r6.getExtras().keySet().iterator();
    L13:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();
        r8.put(r2, String.valueOf(r6.getExtras().get(r2)));
        goto L13
    L15:
        r8 = null;
    L32:
        if (r7 == null) goto L34;
        r7.a(new com.vk.sdk.api.c(-102));
    L34:
        updateLoginState(r4);
        return false;
    }

    static void removeVKTokenTracker(com.vk.sdk.b r1) {
        sVKTokenListeners.remove(r1);
    }

    private static void storeIntToPref(@NonNull Context r0, @NonNull String r1, int r2) {
        SharedPreferences.Editor r3 = PreferenceManager.getDefaultSharedPreferences(r0).edit();
        r3.putInt(r1, r2);
        r3.apply();
    }

    private static void storeStringToPref(@NonNull Context r0, @NonNull String r1, String r2) {
        SharedPreferences.Editor r3 = PreferenceManager.getDefaultSharedPreferences(r0).edit();
        r3.putString(r1, r2);
        r3.apply();
    }

    private static void trackVisitor(VKRequest.d r2) {
        VKRequest r0 = new VKRequest("stats.trackVisitor");
        r0.p = 0;
        r0.k(r2);
    }

    private static void updateLoginState(Context r1) {
        updateLoginState(r1, null);
    }

    private static void updateLoginState(Context r0, com.vk.sdk.c<LoginState> r1) {
        e.c(r0);
        if (com.vk.sdk.a.b() == null) goto L5;
        LoginState r2 = LoginState.LoggedIn;
    L6:
        forceLoginState(r2, r1);
        return;
    L5:
        r2 = LoginState.LoggedOut;
        goto L6
    }

    public static boolean wakeUpSession(@NonNull Context r1) {
        return wakeUpSession(r1, null);
    }

    public static boolean wakeUpSession(@NonNull Context r3, com.vk.sdk.c<LoginState> r4) {
        Context r0 = r3.getApplicationContext();
        e.c(r0);
        com.vk.sdk.a r1 = com.vk.sdk.a.b();
        if (r1 != null) goto L5;
    L10:
        updateLoginState(r3, r4);
        return false;
    L5:
        if (r1.a == null) goto L10;
        if (r1.c() == true) goto L10;
        forceLoginState(LoginState.Pending, r4);
        trackVisitor(new b(r3, r4, r0));
        return true;
    }
}
