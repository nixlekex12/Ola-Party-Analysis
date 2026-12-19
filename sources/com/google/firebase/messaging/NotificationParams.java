package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationParams {

    @NonNull
    private final Bundle data;

    public NotificationParams(@NonNull Bundle r2) {
        if (r2 == null) goto L7;
        this.data = new Bundle(r2);
        return;
    L7:
        throw new NullPointerException(RemoteMessageConst.DATA);
    }

    private static int getLightColor(String r1) {
        int r2 = Color.parseColor(r1);
        if (r2 == (-16777216)) goto L6;
        return r2;
    L6:
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean isAnalyticsKey(String r1) {
        if (r1.startsWith("google.c.a.") == false) goto L5;
    L8:
        return true;
    L5:
        if (r1.equals(RemoteMessageConst.FROM) == true) goto L8;
        return false;
    }

    public static boolean isNotification(Bundle r3) {
        if ("1".equals(r3.getString("gcm.n.e")) == false) goto L5;
    L8:
        return true;
    L5:
        if ("1".equals(r3.getString(keyWithOldPrefix("gcm.n.e"))) == true) goto L8;
        return false;
    }

    private static boolean isReservedKey(String r1) {
        if (r1.startsWith("google.c.") == false) goto L5;
    L10:
        return true;
    L5:
        if (r1.startsWith("gcm.n.") == true) goto L10;
        if (r1.startsWith("gcm.notification.") == true) goto L10;
        return false;
    }

    private static String keyWithOldPrefix(String r2) {
        if (r2.startsWith("gcm.n.") == true) goto L6;
        return r2;
    L6:
        return r2.replace("gcm.n.", "gcm.notification.");
    }

    private String normalizePrefix(String r3) {
        if (this.data.containsKey(r3) == false) goto L5;
    L9:
        return r3;
    L5:
        if (r3.startsWith("gcm.n.") == false) goto L9;
        String r0 = keyWithOldPrefix(r3);
        if (this.data.containsKey(r0) == false) goto L9;
        return r0;
    }

    private static String userFriendlyKey(String r1) {
        if (r1.startsWith("gcm.n.") == true) goto L5;
        return r1;
    L5:
        return r1.substring(6);
    }

    public boolean getBoolean(String r2) {
        String r3 = getString(r2);
        if ("1".equals(r3) == false) goto L5;
    L8:
        return true;
    L5:
        if (Boolean.parseBoolean(r3) == true) goto L8;
        return false;
    }

    public Integer getInteger(String r4) {
        String r0 = getString(r4);
        if (TextUtils.isEmpty(r0) == true) goto L11;
        return Integer.valueOf(Integer.parseInt(r0));
    L6:
        Log.w("NotificationParams", "Couldn't parse value of " + userFriendlyKey(r4) + "(" + r0 + ") into an int");
        return null;
    L11:
        return null;
    }

    @Nullable
    public JSONArray getJSONArray(String r4) {
        String r0 = getString(r4);
        if (TextUtils.isEmpty(r0) == true) goto L11;
        return new JSONArray(r0);
    L6:
        Log.w("NotificationParams", "Malformed JSON for key " + userFriendlyKey(r4) + ": " + r0 + ", falling back to default");
        return null;
    L11:
        return null;
    }

    @Nullable
    int[] getLightSettings() {
        JSONArray r3 = getJSONArray("gcm.n.light_settings");
        if (r3 != null) goto L5;
        return null;
    L5:
        int[] r6 = new int[3];
    L12:
        e = move-exception;
        String r0 = "LightSettings is invalid: " + r3 + ". " + e.getMessage() + ". Skipping setting LightSettings";
    L15:
        Log.w("NotificationParams", r0);
        return null;
    L14:
        r0 = "LightSettings is invalid: " + r3 + ". Skipping setting LightSettings";
        goto L15
    L7:
        if (r3.length() != 3) goto L11;
        r6[0] = getLightColor(r3.optString(0));     // Catch: IllegalArgumentException -> L12 JSONException -> L14
        r6[1] = r3.optInt(1);     // Catch: IllegalArgumentException -> L12 JSONException -> L14
        r6[2] = r3.optInt(2);     // Catch: IllegalArgumentException -> L12 JSONException -> L14
        return r6;
    L11:
        throw new JSONException("lightSettings don't have all three fields");     // Catch: IllegalArgumentException -> L12 JSONException -> L14
    }

    @Nullable
    public Uri getLink() {
        String r0 = getString("gcm.n.link_android");
        if (TextUtils.isEmpty(r0) == false) goto L6;
        r0 = getString("gcm.n.link");
    L6:
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return null;
    L8:
        return Uri.parse(r0);
    }

    @Nullable
    public Object[] getLocalizationArgsForKey(String r5) {
        JSONArray r6 = getJSONArray(r5 + "_loc_args");
        if (r6 != null) goto L6;
        return null;
    L6:
        int r0 = r6.length();
        String[] r1 = new String[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L9;
        r1[r2] = r6.optString(r2);
        r2 = r2 + 1;
        goto L7
    L9:
        return r1;
    }

    @Nullable
    public String getLocalizationResourceForKey(String r2) {
        return getString(r2 + "_loc_key");
    }

    @Nullable
    public String getLocalizedString(Resources r6, String r7, String r8) {
        String r0 = getLocalizationResourceForKey(r8);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return null;
    L5:
        int r9 = r6.getIdentifier(r0, "string", r7);
        if (r9 != 0) goto L9;
        Log.w("NotificationParams", userFriendlyKey(r8 + "_loc_key") + " resource not found: " + r8 + " Default value will be used.");
        return null;
    L9:
        Object[] r3 = getLocalizationArgsForKey(r8);
        if (r3 == null) goto L12;
        return r6.getString(r9, r3);
    L15:
        e = move-exception;
        Log.w("NotificationParams", "Missing format argument for " + userFriendlyKey(r8) + ": " + Arrays.toString(r3) + " Default value will be used.", e);
        return null;
    L12:
        return r6.getString(r9);
    }

    public Long getLong(String r4) {
        String r0 = getString(r4);
        if (TextUtils.isEmpty(r0) == true) goto L11;
        return Long.valueOf(Long.parseLong(r0));
    L6:
        Log.w("NotificationParams", "Couldn't parse value of " + userFriendlyKey(r4) + "(" + r0 + ") into a long");
        return null;
    L11:
        return null;
    }

    public String getNotificationChannelId() {
        return getString("gcm.n.android_channel_id");
    }

    @Nullable
    Integer getNotificationCount() {
        Integer r0 = getInteger("gcm.n.notification_count");
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.intValue() >= 0) goto L9;
        Log.w("FirebaseMessaging", "notificationCount is invalid: " + r0 + ". Skipping setting notificationCount.");
        return null;
    L9:
        return r0;
    }

    @Nullable
    Integer getNotificationPriority() {
        Integer r0 = getInteger("gcm.n.notification_priority");
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.intValue() >= (-2)) goto L8;
    L11:
        Log.w("FirebaseMessaging", "notificationPriority is invalid " + r0 + ". Skipping setting notificationPriority.");
        return null;
    L8:
        if (r0.intValue() > 2) goto L11;
        return r0;
    }

    public String getPossiblyLocalizedString(Resources r3, String r4, String r5) {
        String r0 = getString(r5);
        if (TextUtils.isEmpty(r0) == true) goto L6;
        return r0;
    L6:
        return getLocalizedString(r3, r4, r5);
    }

    @Nullable
    public String getSoundResourceName() {
        String r0 = getString("gcm.n.sound2");
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        return getString("gcm.n.sound");
    }

    public String getString(String r2) {
        return this.data.getString(normalizePrefix(r2));
    }

    @Nullable
    public long[] getVibrateTimings() {
        JSONArray r0 = getJSONArray("gcm.n.vibrate_timings");
        if (r0 != null) goto L15;
        return null;
    L15:
    L13:
        Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + r0 + ". Skipping setting vibrateTimings.");
        return null;
    L6:
        if (r0.length() <= 1) goto L12;
        int r2 = r0.length();     // Catch: Throwable -> L13
        long[] r3 = new long[r2];     // Catch: Throwable -> L13
        int r4 = 0;
    L8:
        if (r4 >= r2) goto L10;
        r3[r4] = r0.optLong(r4);     // Catch: Throwable -> L13
        r4 = r4 + 1;     // Catch: Throwable -> L13
        goto L8
    L10:
        return r3;
    L12:
        throw new JSONException("vibrateTimings have invalid length");     // Catch: Throwable -> L13
    }

    Integer getVisibility() {
        Integer r0 = getInteger("gcm.n.visibility");
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.intValue() >= (-1)) goto L8;
    L11:
        Log.w("NotificationParams", "visibility is invalid: " + r0 + ". Skipping setting visibility.");
        return null;
    L8:
        if (r0.intValue() > 1) goto L11;
        return r0;
    }

    public boolean hasImage() {
        return !TextUtils.isEmpty(getString("gcm.n.image"));
    }

    public boolean isNotification() {
        return getBoolean("gcm.n.e");
    }

    public Bundle paramsForAnalyticsIntent() {
        Bundle r0 = new Bundle(this.data);
        Iterator<String> r1 = this.data.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        if (isAnalyticsKey(r2) == true) goto L4;
        r0.remove(r2);
        goto L4
    L8:
        return r0;
    }

    public Bundle paramsWithReservedKeysRemoved() {
        Bundle r0 = new Bundle(this.data);
        Iterator<String> r1 = this.data.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        if (isReservedKey(r2) == false) goto L4;
        r0.remove(r2);
        goto L4
    L8:
        return r0;
    }
}
