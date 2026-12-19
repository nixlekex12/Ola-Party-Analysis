package com.google.firebase.installations.local;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class IidStore {
    private static final String[] ALLOWABLE_SCOPES = null;
    private final String defaultSenderId;

    @GuardedBy
    private final SharedPreferences iidPrefs;

    static {
        ALLOWABLE_SCOPES = new String[]{"*", FirebaseMessaging.INSTANCE_ID_SCOPE, "GCM", ""};
    }

    @VisibleForTesting
    public IidStore(@NonNull SharedPreferences r1, @Nullable String r2) {
        this.iidPrefs = r1;
        this.defaultSenderId = r2;
    }

    public IidStore(@NonNull FirebaseApp r4) {
        this.iidPrefs = r4.getApplicationContext().getSharedPreferences("com.google.android.gms.appid", 0);
        this.defaultSenderId = getDefaultSenderId(r4);
    }

    private String createTokenKey(@NonNull String r3, @NonNull String r4) {
        return "|T|" + r3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r4;
    }

    private static String getDefaultSenderId(FirebaseApp r3) {
        String r0 = r3.getOptions().getGcmSenderId();
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r4 = r3.getOptions().getApplicationId();
        if (r4.startsWith("1:") == false) goto L8;
    L10:
        String[] r5 = r4.split(":");
        if (r5.length == 4) goto L13;
        return null;
    L13:
        String r6 = r5[1];
        if (r6.isEmpty() == false) goto L16;
        return null;
    L16:
        return r6;
    L8:
        if (r4.startsWith("2:") == true) goto L10;
        return r4;
    }

    @Nullable
    private static String getIdFromPublicKey(@NonNull PublicKey r3) {
        byte[] r4 = r3.getEncoded();
        byte[] r5 = MessageDigest.getInstance("SHA1").digest(r4);     // Catch: NoSuchAlgorithmException -> L5
        r5[0] = (byte) (((r5[0] & 15) + 112) & 255);     // Catch: NoSuchAlgorithmException -> L5
        return Base64.encodeToString(r5, 0, 8, 11);
    L5:
        Log.w("ContentValues", "Unexpected error, device missing required algorithms");
        return null;
    }

    private String parseIidTokenFromJson(String r2) {
        return new JSONObject(r2).getString("token");
    L4:
        return null;
    }

    @Nullable
    private PublicKey parseKey(String r3) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(r3, 8)));
    L9:
        e = move-exception;
        Log.w("ContentValues", "Invalid key stored " + e);
        return null;
    }

    @Nullable
    private String readInstanceIdFromLocalStorage() {
        SharedPreferences r0 = this.iidPrefs;
        monitor-enter(r0);
        String r1 = this.iidPrefs.getString("|S|id", null);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    private String readPublicKeyFromLocalStorageAndCalculateInstanceId() {
        SharedPreferences r0 = this.iidPrefs;
        monitor-enter(r0);
        String r1 = this.iidPrefs.getString("|S||P|", null);     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return null;
    L8:
        PublicKey r2 = parseKey(r1);     // Catch: Throwable -> L15
        if (r2 != null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return null;
    L12:
        String r3 = getIdFromPublicKey(r2);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r3;
    L15:
        th = move-exception;
        throw th;
    }

    @Nullable
    public String readIid() {
        SharedPreferences r0 = this.iidPrefs;
        monitor-enter(r0);
        String r1 = readInstanceIdFromLocalStorage();     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L8:
        String r2 = readPublicKeyFromLocalStorageAndCalculateInstanceId();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    @Nullable
    public String readToken() {
        SharedPreferences r0 = this.iidPrefs;
        monitor-enter(r0);
        String[] r1 = ALLOWABLE_SCOPES;     // Catch: Throwable -> L19
        int r2 = r1.length;     // Catch: Throwable -> L19
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L17;
        String r5 = r1[r3];     // Catch: Throwable -> L19
        String r6 = createTokenKey(this.defaultSenderId, r5);     // Catch: Throwable -> L19
        String r4 = this.iidPrefs.getString(r6, null);     // Catch: Throwable -> L19
        if (r4 == null) goto L16;
        if (r4.isEmpty() == true) goto L16;
        if (r4.startsWith("{") == false) goto L14;
        r4 = parseIidTokenFromJson(r4);     // Catch: Throwable -> L19
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r4;
    L16:
        r3 = r3 + 1;     // Catch: Throwable -> L19
        goto L6
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return null;
    L19:
        th = move-exception;
        throw th;
    }
}
