package com.appsflyer;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.appsflyer.internal.AFa1dSDK;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyerProperties {
    private static final AppsFlyerProperties values = null;
    public String AFInAppEventParameterName;
    public boolean AFInAppEventType;
    private final Map<String, Object> AFKeystoreWrapper;
    private boolean valueOf;

    public static final enum EmailsCryptType extends Enum<EmailsCryptType> {
        private static final /* synthetic */ EmailsCryptType[] AFInAppEventType = null;
        public static final EmailsCryptType NONE = null;
        public static final EmailsCryptType SHA256 = null;
        private final int valueOf;

        static {
            EmailsCryptType r0 = new EmailsCryptType("NONE", 0, 0);
            NONE = r0;
            EmailsCryptType r1 = new EmailsCryptType("SHA256", 1, 3);
            SHA256 = r1;
            AFInAppEventType = new EmailsCryptType[]{r0, r1};
        }

        private EmailsCryptType(String r1, int r2, int r3) {
            super(r1, r2);
            this.valueOf = r3;
        }

        public static EmailsCryptType valueOf(String r1) {
            return (EmailsCryptType) Enum.valueOf(EmailsCryptType.class, r1);
        }

        public static EmailsCryptType[] values() {
            return (EmailsCryptType[]) AFInAppEventType.clone();
        }

        public final int getValue() {
            return this.valueOf;
        }
    }

    static {
        values = new AppsFlyerProperties();
    }

    private AppsFlyerProperties() {
        this.AFKeystoreWrapper = new HashMap();
        this.valueOf = false;
    }

    public static AppsFlyerProperties getInstance() {
        return values;
    }

    private boolean valueOf() {
        return this.valueOf;
    }

    public final boolean AFInAppEventType() {
        return this.AFInAppEventType;
    }

    public boolean getBoolean(String r1, boolean r2) {
        String r3 = getString(r1);
        if (r3 != null) goto L6;
        return r2;
    L6:
        return Boolean.parseBoolean(r3);
    }

    public int getInt(String r1, int r2) {
        String r3 = getString(r1);
        if (r3 != null) goto L6;
        return r2;
    L6:
        return Integer.parseInt(r3);
    }

    public long getLong(String r1, long r2) {
        String r3 = getString(r1);
        if (r3 != null) goto L6;
        return r2;
    L6:
        return Long.parseLong(r3);
    }

    public synchronized Object getObject(String r2) {
        monitor-enter(this);
        Object r3 = this.AFKeystoreWrapper.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public String getReferrer(Context r3) {
        String r0 = this.AFInAppEventParameterName;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (getString("AF_REFERRER") == null) goto L10;
        return getString("AF_REFERRER");
    L10:
        if (r3 != null) goto L13;
        return null;
    L13:
        return AFa1dSDK.AFInAppEventParameterName(r3).getString("referrer", null);
    }

    @Nullable
    public synchronized String getString(String r2) {
        monitor-enter(this);
        String r3 = (String) this.AFKeystoreWrapper.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isEnableLog() {
        AFLogger.LogLevel r0 = AFLogger.LogLevel.NONE;
        if (getInt("logLevel", r0.getLevel()) <= r0.getLevel()) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isLogsDisabledCompletely() {
        return getBoolean("disableLogs", false);
    }

    public boolean isOtherSdkStringDisabled() {
        return getBoolean("disableOtherSdk", false);
    }

    public synchronized void loadProperties(Context r6) {
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L4:
        if (valueOf() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        SharedPreferences r7 = AFa1dSDK.AFInAppEventParameterName(r6);     // Catch: Throwable -> L27
        String r0 = r7.getString("savedProperties", null);     // Catch: Throwable -> L27
        if (r0 == null) goto L25;
        AFLogger.afDebugLog("Loading properties..");     // Catch: Throwable -> L27
        JSONObject r1 = new JSONObject(r0);     // Catch: JSONException -> L22 Throwable -> L27
        Iterator<String> r2 = r1.keys();     // Catch: JSONException -> L22 Throwable -> L27
    L12:
        if (r2.hasNext() == false) goto L16;
        String r3 = r2.next();     // Catch: JSONException -> L22 Throwable -> L27
        if (this.AFKeystoreWrapper.get(r3) != null) goto L12;
        this.AFKeystoreWrapper.put(r3, r1.getString(r3));     // Catch: JSONException -> L22 Throwable -> L27
        goto L12
    L16:
        String[] r4 = {"AppsFlyerKey", "custom_host", "custom_host_prefix"};     // Catch: JSONException -> L22 Throwable -> L27
        int r5 = 0;
    L18:
        if (r5 >= 3) goto L20;
        String r8 = r4[r5];     // Catch: JSONException -> L22 Throwable -> L27
        this.AFKeystoreWrapper.remove(r8);     // Catch: JSONException -> L22 Throwable -> L27
        r5 = r5 + 1;     // Catch: JSONException -> L22 Throwable -> L27
        goto L18
    L20:
        saveProperties(r7);     // Catch: JSONException -> L22 Throwable -> L27
        this.valueOf = true;     // Catch: JSONException -> L22 Throwable -> L27
    L24:
        StringBuilder r9 = new StringBuilder("Done loading properties: ");     // Catch: Throwable -> L27
        r9.append(this.valueOf);     // Catch: Throwable -> L27
        AFLogger.afDebugLog(r9.toString());     // Catch: Throwable -> L27
        goto L25
    L22:
        e = move-exception;
        AFLogger.afErrorLog("Failed loading properties", e);     // Catch: Throwable -> L27
    L25:
        monitor-exit(this);
    }

    public synchronized void remove(String r2) {
        monitor-enter(this);
        this.AFKeystoreWrapper.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void saveProperties(SharedPreferences r4) {
        monitor-enter(this);
        this.AFKeystoreWrapper.remove("AppsFlyerKey");     // Catch: Throwable -> L6
        r4.edit().putString("savedProperties", new JSONObject(this.AFKeystoreWrapper).toString()).apply();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void set(String r2, int r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(r2, Integer.toString(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void set(String r2, long r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(r2, Long.toString(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void set(String r2, String r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void set(String r2, boolean r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(r2, Boolean.toString(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void set(String r2, String[] r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void setCustomData(String r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put("additionalCustomData", r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void setUserEmails(String r3) {
        monitor-enter(this);
        this.AFKeystoreWrapper.put("userEmails", r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
