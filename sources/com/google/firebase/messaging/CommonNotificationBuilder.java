package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.j0;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.concurrent.atomic.AtomicInteger;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public final class CommonNotificationBuilder {
    private static final AtomicInteger requestCodeProvider = null;

    public static class DisplayNotificationInfo {
        public final int id;
        public final NotificationCompat.d notificationBuilder;
        public final String tag;

        DisplayNotificationInfo(NotificationCompat.d r1, String r2, int r3) {
            this.notificationBuilder = r1;
            this.tag = r2;
            this.id = r3;
        }
    }

    static {
        requestCodeProvider = new AtomicInteger((int) SystemClock.elapsedRealtime());
    }

    private CommonNotificationBuilder() {
    }

    @Nullable
    private static PendingIntent createContentIntent(Context r0, NotificationParams r1, String r2, PackageManager r3) {
        Intent r4 = createTargetIntent(r2, r1, r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        r4.addFlags(67108864);
        r4.putExtras(r1.paramsWithReservedKeysRemoved());
        if (shouldUploadMetrics(r1) == false) goto L10;
        r4.putExtra("gcm.n.analytics_data", r1.paramsForAnalyticsIntent());
    L10:
        return PendingIntent.getActivity(r0, generatePendingIntentRequestCode(), r4, getPendingIntentFlags(1073741824));
    }

    @Nullable
    private static PendingIntent createDeleteIntent(Context r2, Context r3, NotificationParams r4) {
        if (shouldUploadMetrics(r4) == true) goto L7;
        return null;
    L7:
        return createMessagingPendingIntent(r2, r3, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(r4.paramsForAnalyticsIntent()));
    }

    private static PendingIntent createMessagingPendingIntent(Context r4, Context r5, Intent r6) {
        return PendingIntent.getBroadcast(r4, generatePendingIntentRequestCode(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(r5, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", r6), getPendingIntentFlags(1073741824));
    }

    public static DisplayNotificationInfo createNotificationInfo(Context r5, Context r6, NotificationParams r7, String r8, Bundle r9) {
        String r0 = r6.getPackageName();
        Resources r1 = r6.getResources();
        PackageManager r2 = r6.getPackageManager();
        NotificationCompat.d r3 = new NotificationCompat.d(r6, r8);
        String r10 = r7.getPossiblyLocalizedString(r1, r0, "gcm.n.title");
        if (TextUtils.isEmpty(r10) == true) goto L5;
        r3.r(r10);
    L5:
        String r11 = r7.getPossiblyLocalizedString(r1, r0, "gcm.n.body");
        if (TextUtils.isEmpty(r11) == true) goto L8;
        r3.q(r11);
        r3.K(new NotificationCompat.b().q(r11));
    L8:
        r3.I(getSmallIcon(r2, r1, r0, r7.getString("gcm.n.icon"), r9));
        Uri r12 = getSound(r0, r7, r1);
        if (r12 == null) goto L11;
        r3.J(r12);
    L11:
        r3.p(createContentIntent(r5, r7, r0, r2));
        PendingIntent r13 = createDeleteIntent(r5, r6, r7);
        if (r13 == null) goto L14;
        r3.w(r13);
    L14:
        Integer r14 = getColor(r6, r7.getString("gcm.n.color"), r9);
        if (r14 == null) goto L17;
        r3.o(r14.intValue());
    L17:
        r3.l(!r7.getBoolean("gcm.n.sticky"));
        r3.C(r7.getBoolean("gcm.n.local_only"));
        String r15 = r7.getString("gcm.n.ticker");
        if (r15 == null) goto L20;
        r3.L(r15);
    L20:
        Integer r16 = r7.getNotificationPriority();
        if (r16 == null) goto L23;
        r3.F(r16.intValue());
    L23:
        Integer r17 = r7.getVisibility();
        if (r17 == null) goto L26;
        r3.N(r17.intValue());
    L26:
        Integer r18 = r7.getNotificationCount();
        if (r18 == null) goto L29;
        r3.D(r18.intValue());
    L29:
        Long r19 = r7.getLong("gcm.n.event_time");
        if (r19 == null) goto L32;
        r3.H(true);
        r3.O(r19.longValue());
    L32:
        long[] r20 = r7.getVibrateTimings();
        if (r20 == null) goto L35;
        r3.M(r20);
    L35:
        int[] r21 = r7.getLightSettings();
        if (r21 == null) goto L38;
        r3.B(r21[0], r21[1], r21[2]);
    L38:
        r3.v(getConsolidatedDefaults(r7));
        return new DisplayNotificationInfo(r3, getTag(r7), 0);
    }

    static DisplayNotificationInfo createNotificationInfo(Context r2, NotificationParams r3) {
        Bundle r0 = getManifestMetadata(r2.getPackageManager(), r2.getPackageName());
        return createNotificationInfo(r2, r2, r3, getOrCreateChannel(r2, r3.getNotificationChannelId(), r0), r0);
    }

    private static Intent createTargetIntent(String r2, NotificationParams r3, PackageManager r4) {
        String r0 = r3.getString("gcm.n.click_action");
        if (TextUtils.isEmpty(r0) == true) goto L6;
        Intent r5 = new Intent(r0);
        r5.setPackage(r2);
        r5.setFlags(268435456);
        return r5;
    L6:
        Uri r6 = r3.getLink();
        if (r6 == null) goto L10;
        Intent r7 = new Intent("android.intent.action.VIEW");
        r7.setPackage(r2);
        r7.setData(r6);
        return r7;
    L10:
        Intent r8 = r4.getLaunchIntentForPackage(r2);
        if (r8 != null) goto L13;
        Log.w("FirebaseMessaging", "No activity found to launch app");
    L13:
        return r8;
    }

    private static int generatePendingIntentRequestCode() {
        return requestCodeProvider.incrementAndGet();
    }

    private static Integer getColor(Context r3, String r4, Bundle r5) {
        if (TextUtils.isEmpty(r4) == false) goto L16;
    L7:
        int r6 = r5.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (r6 == 0) goto L18;
        return Integer.valueOf(ContextCompat.getColor(r3, r6));
    L11:
        Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
        return null;
    L18:
        return null;
    L16:
        return Integer.valueOf(Color.parseColor(r4));
    L6:
        Log.w("FirebaseMessaging", "Color is invalid: " + r4 + ". Notification will use default color.");
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int getConsolidatedDefaults(NotificationParams r2) {
        boolean r0 = r2.getBoolean("gcm.n.default_sound");
        ?? r1 = r0;
        if (r2.getBoolean("gcm.n.default_vibrate_timings") == false) goto L6;
        r1 = (r0 ? 1 : 0) | 2;
    L6:
        if (r2.getBoolean("gcm.n.default_light_settings") == true) goto L8;
        return r1;
    L8:
        return r1 | 4;
    }

    private static Bundle getManifestMetadata(PackageManager r1, String r2) {
        ApplicationInfo r3 = r1.getApplicationInfo(r2, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L8
        if (r3 == null) goto L11;
        Bundle r4 = r3.metaData;     // Catch: PackageManager.NameNotFoundException -> L8
        if (r4 == null) goto L11;
        return r4;
    L11:
        return Bundle.EMPTY;
    L8:
        e = move-exception;
        Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        goto L11
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    @VisibleForTesting
    public static String getOrCreateChannel(Context r5, String r6, Bundle r7) {
        if (Build.VERSION.SDK_INT >= 26) goto L30;
        return null;
    L30:
        if (r5.getPackageManager().getApplicationInfo(r5.getPackageName(), 0).targetSdkVersion >= 26) goto L8;
        return null;
    L8:
        NotificationManager r0 = (NotificationManager) j0.a(r5, NotificationManager.class);
        if (TextUtils.isEmpty(r6) == false) goto L11;
    L14:
        String r8 = r7.getString("com.google.firebase.messaging.default_notification_channel_id");
        if (TextUtils.isEmpty(r8) == false) goto L17;
        String r9 = "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.";
    L21:
        Log.w("FirebaseMessaging", r9);
        if (androidx.browser.trusted.d.a(r0, "fcm_fallback_notification_channel") != null) goto L28;
        int r10 = r5.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", r5.getPackageName());
        if (r10 != 0) goto L26;
        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
        String r11 = "Misc";
    L27:
        androidx.browser.trusted.c.a(r0, new NotificationChannel("fcm_fallback_notification_channel", r11, 3));
        goto L28
    L26:
        r11 = r5.getString(r10);
    L28:
        return "fcm_fallback_notification_channel";
    L17:
        if (androidx.browser.trusted.d.a(r0, r8) == null) goto L19;
        return r8;
    L19:
        r9 = "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.";
        goto L21
    L11:
        if (androidx.browser.trusted.d.a(r0, r6) == null) goto L13;
        return r6;
    L13:
        Log.w("FirebaseMessaging", "Notification Channel requested (" + r6 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
    L29:
        return null;
    }

    private static int getPendingIntentFlags(int r2) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return r2;
    L5:
        return r2 | 67108864;
    }

    private static int getSmallIcon(PackageManager r3, Resources r4, String r5, String r6, Bundle r7) {
        if (TextUtils.isEmpty(r6) == true) goto L15;
        int r0 = r4.getIdentifier(r6, "drawable", r5);
        if (r0 != 0) goto L7;
    L9:
        int r1 = r4.getIdentifier(r6, "mipmap", r5);
        if (r1 != 0) goto L12;
    L14:
        Log.w("FirebaseMessaging", "Icon resource " + r6 + " not found. Notification will use default icon.");
        goto L15
    L12:
        if (isValidIcon(r4, r1) == false) goto L14;
        return r1;
    L7:
        if (isValidIcon(r4, r0) == false) goto L9;
        return r0;
    L15:
        int r8 = r7.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (r8 != 0) goto L18;
    L28:
        r8 = r3.getApplicationInfo(r5, 0).icon;     // Catch: PackageManager.NameNotFoundException -> L21
    L23:
        if (r8 != 0) goto L25;
    L26:
        return R.drawable.sym_def_app_icon;
    L25:
        if (isValidIcon(r4, r8) == false) goto L26;
        return r8;
    L21:
        e = move-exception;
        Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        goto L23
    L18:
        if (isValidIcon(r4, r8) == true) goto L23;
        goto L23
    }

    private static Uri getSound(String r1, NotificationParams r2, Resources r3) {
        String r4 = r2.getSoundResourceName();
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return null;
    L7:
        if ("default".equals(r4) == true) goto L13;
        if (r3.getIdentifier(r4, "raw", r1) == 0) goto L13;
        return Uri.parse("android.resource://" + r1 + "/raw/" + r4);
    L13:
        return RingtoneManager.getDefaultUri(2);
    }

    private static String getTag(NotificationParams r2) {
        String r3 = r2.getString("gcm.n.tag");
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static boolean isValidIcon(Resources r4, int r5) {
        if (Build.VERSION.SDK_INT == 26) goto L13;
        return true;
    L13:
    L11:
        Log.e("FirebaseMessaging", "Couldn't find resource " + r5 + ", treating it as an invalid icon");
        return false;
    L7:
        if ((r4.getDrawable(r5, null) instanceof AdaptiveIconDrawable) == false) goto L10;
        Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + r5);     // Catch: Resources.NotFoundException -> L11
        return false;
    L10:
        return true;
    }

    static boolean shouldUploadMetrics(@NonNull NotificationParams r1) {
        return r1.getBoolean("google.c.a.e");
    }
}
