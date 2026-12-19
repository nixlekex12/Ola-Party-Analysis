package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.h;
import androidx.core.os.b;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import com.live.party.R;
import java.util.Locale;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zac {

    @GuardedBy
    private static final h zaa = null;

    @Nullable
    @GuardedBy
    private static Locale zab;

    static {
        zaa = new h();
    }

    public static String zaa(Context r2) {
        String r0 = r2.getPackageName();
        return Wrappers.packageManager(r2).getApplicationLabel(r0).toString();
    L5:
        String r3 = r2.getApplicationInfo().name;
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return r0;
    L8:
        return r3;
    }

    public static String zab(Context r1) {
        return r1.getResources().getString(R.string.common_google_play_services_notification_channel_name);
    }

    @NonNull
    public static String zac(Context r1, int r2) {
        Resources r3 = r1.getResources();
        if (r2 != 1) goto L5;
        int r4 = R.string.common_google_play_services_install_button;
    L10:
        return r3.getString(r4);
    L5:
        if (r2 != 2) goto L7;
        r4 = R.string.common_google_play_services_update_button;
        goto L10
    L7:
        if (r2 == 3) goto L11;
        r4 = android.R.string.ok;
        goto L10
    L11:
        r4 = R.string.common_google_play_services_enable_button;
        goto L10
    }

    @NonNull
    public static String zad(Context r5, int r6) {
        Resources r0 = r5.getResources();
        String r1 = zaa(r5);
        if (r6 == 1) goto L42;
        if (r6 == 2) goto L36;
        if (r6 == 3) goto L34;
        if (r6 == 5) goto L32;
        if (r6 == 7) goto L30;
        if (r6 == 9) goto L28;
        if (r6 == 20) goto L26;
        switch(r6) {
            case 16: goto L24;
            case 17: goto L22;
            case 18: goto L20;
            default: goto L18;
        };
    L18:
        return r0.getString(R.string.common_google_play_services_unknown_issue, new Object[]{r1});
    L20:
        return r0.getString(R.string.common_google_play_services_updating_text, new Object[]{r1});
    L22:
        return zah(r5, "common_google_play_services_sign_in_failed_text", r1);
    L24:
        return zah(r5, "common_google_play_services_api_unavailable_text", r1);
    L26:
        return zah(r5, "common_google_play_services_restricted_profile_text", r1);
    L28:
        return r0.getString(R.string.common_google_play_services_unsupported_text, new Object[]{r1});
    L30:
        return zah(r5, "common_google_play_services_network_error_text", r1);
    L32:
        return zah(r5, "common_google_play_services_invalid_account_text", r1);
    L34:
        return r0.getString(R.string.common_google_play_services_enable_text, new Object[]{r1});
    L36:
        if (DeviceProperties.isWearableWithoutPlayStore(r5) == false) goto L40;
        return r0.getString(R.string.common_google_play_services_wear_update_text);
    L40:
        return r0.getString(R.string.common_google_play_services_update_text, new Object[]{r1});
    L42:
        return r0.getString(R.string.common_google_play_services_install_text, new Object[]{r1});
    }

    @NonNull
    public static String zae(Context r1, int r2) {
        if (r2 == 6) goto L10;
        if (r2 == 19) goto L10;
        return zad(r1, r2);
    L10:
        return zah(r1, "common_google_play_services_resolution_required_text", zaa(r1));
    }

    @NonNull
    public static String zaf(Context r1, int r2) {
        if (r2 != 6) goto L5;
        String r3 = zai(r1, "common_google_play_services_resolution_required_title");
    L6:
        if (r3 == null) goto L8;
        return r3;
    L8:
        return r1.getResources().getString(R.string.common_google_play_services_notification_ticker);
    L5:
        r3 = zag(r1, r2);
        goto L6
    }

    @Nullable
    public static String zag(Context r3, int r4) {
        Resources r0 = r3.getResources();
        switch(r4) {
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L20;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L4;
            case 13: goto L4;
            case 14: goto L4;
            case 15: goto L4;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L20;
            case 19: goto L4;
            case 20: goto L7;
            default: goto L4;
        };
    L4:
        String r5 = "Unexpected error code " + r4;
    L5:
        Log.e("GoogleApiAvailability", r5);
        return null;
    L7:
        Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
        return zai(r3, "common_google_play_services_restricted_profile_title");
    L9:
        Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
        return zai(r3, "common_google_play_services_sign_in_failed_title");
    L11:
        r5 = "One of the API components you attempted to connect to is not available.";
        goto L5
    L12:
        r5 = "The application is not licensed to the user.";
        goto L5
    L13:
        r5 = "Developer error occurred. Please see logs for detailed information";
        goto L5
    L14:
        r5 = "Google Play services is invalid. Cannot recover.";
        goto L5
    L15:
        r5 = "Internal error occurred. Please see logs for detailed information";
        goto L5
    L16:
        Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
        return zai(r3, "common_google_play_services_network_error_title");
    L18:
        Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
        return zai(r3, "common_google_play_services_invalid_account_title");
    L20:
        return null;
    L22:
        return r0.getString(R.string.common_google_play_services_enable_title);
    L24:
        return r0.getString(R.string.common_google_play_services_update_title);
    L26:
        return r0.getString(R.string.common_google_play_services_install_title);
    }

    private static String zah(Context r2, String r3, String r4) {
        Resources r0 = r2.getResources();
        String r5 = zai(r2, r3);
        if (r5 != null) goto L6;
        r5 = r0.getString(R.string.common_google_play_services_unknown_issue);
    L6:
        return String.format(r0.getConfiguration().locale, r5, new Object[]{r4});
    }

    @Nullable
    private static String zai(Context r4, String r5) {
        h r0 = zaa;
        monitor-enter(r0);
        Locale r1 = b.a(r4.getResources().getConfiguration()).c(0);     // Catch: Throwable -> L28
        if (r1.equals(zab) == true) goto L7;
        r0.clear();     // Catch: Throwable -> L28
        zab = r1;     // Catch: Throwable -> L28
    L7:
        String r2 = (String) r0.get(r5);     // Catch: Throwable -> L28
        if (r2 == null) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L28
        return r2;
    L11:
        Resources r6 = GooglePlayServicesUtil.getRemoteResource(r4);     // Catch: Throwable -> L28
        if (r6 != null) goto L15;
        monitor-exit(r0);     // Catch: Throwable -> L28
        return null;
    L15:
        int r3 = r6.getIdentifier(r5, "string", "com.google.android.gms");     // Catch: Throwable -> L28
        if (r3 != 0) goto L20;
        Log.w("GoogleApiAvailability", "Missing resource: " + r5);     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return null;
    L20:
        String r7 = r6.getString(r3);     // Catch: Throwable -> L28
        if (TextUtils.isEmpty(r7) == false) goto L25;
        Log.w("GoogleApiAvailability", "Got empty resource: " + r5);     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return null;
    L25:
        r0.put(r5, r7);     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return r7;
    L28:
        th = move-exception;
        throw th;
    }
}
