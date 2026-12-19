package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
class GmsRpc {
    private final FirebaseApp app;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final Provider<HeartBeatInfo> heartbeatInfo;
    private final Metadata metadata;
    private final Rpc rpc;
    private final Provider<UserAgentPublisher> userAgentPublisher;

    @VisibleForTesting
    GmsRpc(FirebaseApp r1, Metadata r2, Rpc r3, Provider<UserAgentPublisher> r4, Provider<HeartBeatInfo> r5, FirebaseInstallationsApi r6) {
        this.app = r1;
        this.metadata = r2;
        this.rpc = r3;
        this.userAgentPublisher = r4;
        this.heartbeatInfo = r5;
        this.firebaseInstallations = r6;
    }

    GmsRpc(FirebaseApp r8, Metadata r9, Provider<UserAgentPublisher> r10, Provider<HeartBeatInfo> r11, FirebaseInstallationsApi r12) {
        this(r8, r9, new Rpc(r8.getApplicationContext()), r10, r11, r12);
    }

    public static /* synthetic */ String a(GmsRpc r0, Task r1) {
        return r0.lambda$extractResponseWhenComplete$0(r1);
    }

    private static String base64UrlSafe(byte[] r1) {
        return Base64.encodeToString(r1, 11);
    }

    private Task<String> extractResponseWhenComplete(Task<Bundle> r3) {
        return r3.continueWith(new androidx.privacysandbox.ads.adservices.adid.c(), new t(this));
    }

    private String getHashedFirebaseAppName() {
        String r0 = this.app.getName();
        return base64UrlSafe(MessageDigest.getInstance("SHA-1").digest(r0.getBytes()));
    L5:
        return "[HASH-ERROR]";
    }

    @AnyThread
    private String handleResponse(Bundle r4) throws IOException {
        if (r4 == null) goto L20;
        String r1 = r4.getString("registration_id");
        if (r1 == null) goto L7;
        return r1;
    L7:
        String r2 = r4.getString("unregistered");
        if (r2 == null) goto L10;
        return r2;
    L10:
        String r3 = r4.getString("error");
        if ("RST".equals(r3) == true) goto L18;
        if (r3 != null) goto L14;
        Log.w("FirebaseMessaging", "Unexpected response: " + r4, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    L14:
        throw new IOException(r3);
    L18:
        throw new IOException("INSTANCE_ID_RESET");
    L20:
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean isErrorMessageForRetryableError(String r1) {
        if ("SERVICE_NOT_AVAILABLE".equals(r1) == false) goto L5;
    L10:
        return true;
    L5:
        if ("INTERNAL_SERVER_ERROR".equals(r1) == true) goto L10;
        if ("InternalServerError".equals(r1) == true) goto L10;
        return false;
    }

    private /* synthetic */ String lambda$extractResponseWhenComplete$0(Task r2) throws Exception {
        return handleResponse((Bundle) r2.getResult(IOException.class));
    }

    private void setDefaultAttributesToBundle(String r3, String r4, Bundle r5) throws ExecutionException, InterruptedException {
        r5.putString("scope", r4);
        r5.putString("sender", r3);
        r5.putString("subtype", r3);
        r5.putString("gmp_app_id", this.app.getOptions().getApplicationId());
        r5.putString("gmsv", Integer.toString(this.metadata.getGmsVersionCode()));
        r5.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        r5.putString("app_ver", this.metadata.getAppVersionCode());
        r5.putString("app_ver_name", this.metadata.getAppVersionName());
        r5.putString("firebase-app-name-hash", getHashedFirebaseAppName());
        String r6 = ((InstallationTokenResult) Tasks.await(this.firebaseInstallations.getToken(false))).getToken();     // Catch: Throwable -> L8 ExecutionException -> L10
        if (TextUtils.isEmpty(r6) == true) goto L6;
        r5.putString("Goog-Firebase-Installations-Auth", r6);     // Catch: Throwable -> L8 ExecutionException -> L10
    L19:
    L12:
        r5.putString(HiAnalyticsConstant.HaKey.BI_KEY_APPID, (String) Tasks.await(this.firebaseInstallations.getId()));
        r5.putString("cliv", "fcm-" + BuildConfig.VERSION_NAME);
        HeartBeatInfo r7 = this.heartbeatInfo.get();
        UserAgentPublisher r8 = this.userAgentPublisher.get();
        if (r7 == null) goto L22;
        if (r8 == null) goto L23;
        HeartBeatInfo.HeartBeat r9 = r7.getHeartBeatCode("fire-iid");
        if (r9 == HeartBeatInfo.HeartBeat.NONE) goto L24;
        r5.putString("Firebase-Client-Log-Type", Integer.toString(r9.getCode()));
        r5.putString("Firebase-Client", r8.getUserAgent());
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L6:
        Log.w("FirebaseMessaging", "FIS auth token is empty");     // Catch: Throwable -> L8 ExecutionException -> L10
    L8:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        goto L12
    }

    private Task<Bundle> startRpc(String r1, String r2, Bundle r3) {
        setDefaultAttributesToBundle(r1, r2, r3);     // Catch: Throwable -> L5 InterruptedException -> L7
        return this.rpc.send(r3);
    L5:
        e = move-exception;
        return Tasks.forException(e);
    }

    Task<?> deleteToken() {
        Bundle r0 = new Bundle();
        r0.putString("delete", "1");
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), "*", r0));
    }

    Task<String> getToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), "*", new Bundle()));
    }

    Task<?> subscribeToTopic(String r5, String r6) {
        Bundle r0 = new Bundle();
        r0.putString("gcm.topic", "/topics/" + r6);
        return extractResponseWhenComplete(startRpc(r5, "/topics/" + r6, r0));
    }

    Task<?> unsubscribeFromTopic(String r5, String r6) {
        Bundle r0 = new Bundle();
        r0.putString("gcm.topic", "/topics/" + r6);
        r0.putString("delete", "1");
        return extractResponseWhenComplete(startRpc(r5, "/topics/" + r6, r0));
    }
}
