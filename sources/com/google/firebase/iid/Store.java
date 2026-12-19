package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.core.content.ContextCompat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Store {
    final Context context;
    final SharedPreferences store;

    @GuardedBy
    private final Map<String, Long> subtypeCreationTimes;

    static class Token {
        private static final long REFRESH_PERIOD_MILLIS = 0;
        final String appVersion;
        final long timestamp;
        final String token;

        static {
            REFRESH_PERIOD_MILLIS = TimeUnit.DAYS.toMillis(7);
        }

        private Token(String r1, String r2, long r3) {
            this.token = r1;
            this.appVersion = r2;
            this.timestamp = r3;
        }

        static String encode(String r2, String r3, long r4) {
            JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
            r0.put("token", r2);     // Catch: JSONException -> L4
            r0.put("appVersion", r3);     // Catch: JSONException -> L4
            r0.put("timestamp", r4);     // Catch: JSONException -> L4
            return r0.toString();
        L4:
            e = move-exception;
            String r5 = String.valueOf(e);
            StringBuilder r6 = new StringBuilder(r5.length() + 24);
            r6.append("Failed to encode token: ");
            r6.append(r5);
            Log.w("FirebaseInstanceId", r6.toString());
            return null;
        }

        static String getTokenOrNull(@Nullable Token r0) {
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.token;
        }

        static Token parse(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L6;
            return null;
        L6:
            if (r6.startsWith("{") == false) goto L13;
            JSONObject r0 = new JSONObject(r6);     // Catch: JSONException -> L9
            return new Token(r0.getString("token"), r0.getString("appVersion"), r0.getLong("timestamp"));
        L9:
            e = move-exception;
            String r7 = String.valueOf(e);
            StringBuilder r2 = new StringBuilder(r7.length() + 23);
            r2.append("Failed to parse token: ");
            r2.append(r7);
            Log.w("FirebaseInstanceId", r2.toString());
            return null;
        L13:
            return new Token(r6, null, 0);
        }

        boolean needsRefresh(String r7) {
            if (System.currentTimeMillis() <= (this.timestamp + REFRESH_PERIOD_MILLIS)) goto L5;
            return true;
        L5:
            if (r7.equals(this.appVersion) == false) goto L11;
            return false;
        L11:
            return true;
        }
    }

    public Store(Context r3) {
        this.subtypeCreationTimes = new a();
        this.context = r3;
        this.store = r3.getSharedPreferences("com.google.android.gms.appid", 0);
        checkForRestore("com.google.android.gms.appid-no-backup");
    }

    private void checkForRestore(String r4) {
        File r1 = new File(ContextCompat.getNoBackupFilesDir(this.context), "com.google.android.gms.appid-no-backup");
        if (r1.exists() == false) goto L18;
        return;
    L18:
    L11:
        e = move-exception;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L22;
        String r5 = String.valueOf(e.getMessage());
        if (r5.length() == 0) goto L23;
        "Error creating file in no backup dir: ".concat(r5);
        return;
    L23:
        return;
    L22:
        return;
    L6:
        if (r1.createNewFile() == true) goto L8;
        return;
    L8:
        if (isEmpty() == true) goto L21;
        Log.i("FirebaseInstanceId", "App restored, clearing state");     // Catch: IOException -> L11
        deleteAll();     // Catch: IOException -> L11
        return;
    }

    static String createSubtypeInfoKey(String r1, String r2) {
        StringBuilder r0 = new StringBuilder(String.valueOf(r1).length() + 6);
        r0.append(r1);
        r0.append("|S|cre");
        return r0.toString();
    }

    private String createTokenKey(String r5, String r6, String r7) {
        int r0 = String.valueOf(r5).length();
        int r1 = String.valueOf(r6).length();
        int r2 = (r0 + 4) + r1;
        StringBuilder r3 = new StringBuilder(r2 + String.valueOf(r7).length());
        r3.append(r5);
        r3.append("|T|");
        r3.append(r6);
        r3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r3.append(r7);
        return r3.toString();
    }

    private long getCreationTimeFromSharedPreferences(String r3) {
        String r4 = this.store.getString(createSubtypeInfoKey(r3, "cre"), null);
        if (r4 != null) goto L9;
        return 0;
    L9:
        return Long.parseLong(r4);
    L11:
        return 0;
    }

    private long writeCreationTimeToSharedPreferences(String r6) {
        long r0 = System.currentTimeMillis();
        String r3 = createSubtypeInfoKey(r6, "cre");
        if (this.store.contains(r3) == true) goto L7;
        SharedPreferences.Editor r4 = this.store.edit();
        r4.putString(createSubtypeInfoKey(r6, "cre"), String.valueOf(r0));
        r4.commit();
        return r0;
    L7:
        return getCreationTimeFromSharedPreferences(r6);
    }

    public synchronized void deleteAll() {
        monitor-enter(this);
        this.subtypeCreationTimes.clear();     // Catch: Throwable -> L6
        this.store.edit().clear().commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void deleteToken(String r1, String r2, String r3) {
        monitor-enter(this);
        String r4 = createTokenKey(r1, r2, r3);     // Catch: Throwable -> L6
        SharedPreferences.Editor r5 = this.store.edit();     // Catch: Throwable -> L6
        r5.remove(r4);     // Catch: Throwable -> L6
        r5.commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long getCreationTime(String r3) {
        monitor-enter(this);
        Long r0 = this.subtypeCreationTimes.get(r3);     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        long r1 = r0.longValue();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L8:
        long r2 = getCreationTimeFromSharedPreferences(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized Token getToken(String r2, String r3, String r4) {
        monitor-enter(this);
        Token r5 = Token.parse(this.store.getString(createTokenKey(r2, r3, r4), null));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isEmpty() {
        monitor-enter(this);
        boolean r0 = this.store.getAll().isEmpty();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void saveToken(String r3, String r4, String r5, String r6, String r7) {
        monitor-enter(this);
        String r8 = Token.encode(r6, r7, System.currentTimeMillis());     // Catch: Throwable -> L10
        if (r8 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        SharedPreferences.Editor r9 = this.store.edit();     // Catch: Throwable -> L10
        r9.putString(createTokenKey(r3, r4, r5), r8);     // Catch: Throwable -> L10
        r9.commit();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized long setCreationTime(String r5) {
        monitor-enter(this);
        long r0 = writeCreationTimeToSharedPreferences(r5);     // Catch: Throwable -> L6
        this.subtypeCreationTimes.put(r5, Long.valueOf(r0));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
