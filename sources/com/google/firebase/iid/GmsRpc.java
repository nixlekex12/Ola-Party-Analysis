package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.common.annotation.KeepForSdk;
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
@KeepForSdk
public class GmsRpc {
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

    public GmsRpc(FirebaseApp r8, Metadata r9, Provider<UserAgentPublisher> r10, Provider<HeartBeatInfo> r11, FirebaseInstallationsApi r12) {
        this(r8, r9, new Rpc(r8.getApplicationContext()), r10, r11, r12);
    }

    private static String base64UrlSafe(byte[] r1) {
        return Base64.encodeToString(r1, 11);
    }

    private Task<String> extractResponseWhenComplete(Task<Bundle> r3) {
        return r3.continueWith(FirebaseIidExecutors.directExecutor(), new GmsRpc$$Lambda$0(this));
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
        String r5 = String.valueOf(r4);
        StringBuilder r6 = new StringBuilder(r5.length() + 21);
        r6.append("Unexpected response: ");
        r6.append(r5);
        Log.w("FirebaseInstanceId", r6.toString(), new Throwable());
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
        return true;
    L5:
        if ("INTERNAL_SERVER_ERROR".equals(r1) == false) goto L7;
        return true;
    L7:
        if ("InternalServerError".equals(r1) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private Bundle setDefaultAttributesToBundle(String r3, String r4, String r5, Bundle r6) {
        r6.putString("scope", r5);
        r6.putString("sender", r4);
        r6.putString("subtype", r4);
        r6.putString(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r3);
        r6.putString("gmp_app_id", this.app.getOptions().getApplicationId());
        r6.putString("gmsv", Integer.toString(this.metadata.getGmsVersionCode()));
        r6.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        r6.putString("app_ver", this.metadata.getAppVersionCode());
        r6.putString("app_ver_name", this.metadata.getAppVersionName());
        r6.putString("firebase-app-name-hash", getHashedFirebaseAppName());
        String r7 = ((InstallationTokenResult) Tasks.await(this.firebaseInstallations.getToken(false))).getToken();     // Catch: Throwable -> L8 ExecutionException -> L10
        if (TextUtils.isEmpty(r7) == true) goto L6;
        r6.putString("Goog-Firebase-Installations-Auth", r7);     // Catch: Throwable -> L8 ExecutionException -> L10
    L19:
    L12:
        r6.putString("cliv", "fiid-21.1.0");
        HeartBeatInfo r8 = this.heartbeatInfo.get();
        UserAgentPublisher r9 = this.userAgentPublisher.get();
        if (r8 == null) goto L18;
        if (r9 == null) goto L18;
        HeartBeatInfo.HeartBeat r10 = r8.getHeartBeatCode("fire-iid");
        if (r10 == HeartBeatInfo.HeartBeat.NONE) goto L18;
        r6.putString("Firebase-Client-Log-Type", Integer.toString(r10.getCode()));
        r6.putString("Firebase-Client", r9.getUserAgent());
    L18:
        return r6;
    L6:
        Log.w("FirebaseInstanceId", "FIS auth token is empty");     // Catch: Throwable -> L8 ExecutionException -> L10
    L8:
        e = move-exception;
        Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e);
        goto L12
    }

    private Task<Bundle> startRpc(String r1, String r2, String r3, Bundle r4) {
        setDefaultAttributesToBundle(r1, r2, r3, r4);
        return this.rpc.send(r4);
    }

    public Task<?> deleteInstanceId(String r4) {
        Bundle r0 = new Bundle();
        r0.putString("iid-operation", "delete");
        r0.putString("delete", "1");
        return extractResponseWhenComplete(startRpc(r4, "*", "*", r0));
    }

    public Task<?> deleteToken(String r4, String r5, String r6) {
        Bundle r0 = new Bundle();
        r0.putString("delete", "1");
        return extractResponseWhenComplete(startRpc(r4, r5, r6, r0));
    }

    public Task<String> getToken(String r2, String r3, String r4) {
        return extractResponseWhenComplete(startRpc(r2, r3, r4, new Bundle()));
    }

    final /* synthetic */ String lambda$extractResponseWhenComplete$0$GmsRpc(Task r2) throws Exception {
        return handleResponse((Bundle) r2.getResult(IOException.class));
    }

    @KeepForSdk
    public Task<?> subscribeToTopic(String r5, String r6, String r7) {
        Bundle r0 = new Bundle();
        String r1 = String.valueOf(r7);
        if (r1.length() == 0) goto L5;
        String r2 = "/topics/".concat(r1);
    L6:
        r0.putString("gcm.topic", r2);
        String r8 = String.valueOf(r7);
        if (r8.length() == 0) goto L9;
        String r9 = "/topics/".concat(r8);
    L11:
        return extractResponseWhenComplete(startRpc(r5, r6, r9, r0));
    L9:
        r9 = new String("/topics/");
        goto L11
    L5:
        r2 = new String("/topics/");
        goto L6
    }

    @KeepForSdk
    public Task<?> unsubscribeFromTopic(String r5, String r6, String r7) {
        Bundle r0 = new Bundle();
        String r1 = String.valueOf(r7);
        if (r1.length() == 0) goto L5;
        String r2 = "/topics/".concat(r1);
    L6:
        r0.putString("gcm.topic", r2);
        r0.putString("delete", "1");
        String r8 = String.valueOf(r7);
        if (r8.length() == 0) goto L9;
        String r9 = "/topics/".concat(r8);
    L11:
        return extractResponseWhenComplete(startRpc(r5, r6, r9, r0));
    L9:
        r9 = new String("/topics/");
        goto L11
    L5:
        r2 = new String("/topics/");
        goto L6
    }
}
