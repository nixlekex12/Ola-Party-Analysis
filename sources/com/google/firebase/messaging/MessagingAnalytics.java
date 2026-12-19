package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class MessagingAnalytics {
    public MessagingAnalytics() {
    }

    static boolean deliveryMetricsExportToBigQueryEnabled() {
        FirebaseApp.getInstance();     // Catch: IllegalStateException -> L19
        Context r2 = FirebaseApp.getInstance().getApplicationContext();
        SharedPreferences r3 = r2.getSharedPreferences("com.google.firebase.messaging", 0);
        if (r3.contains("export_to_big_query") == true) goto L7;
        PackageManager r4 = r2.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L21
        if (r4 == null) goto L18;
        ApplicationInfo r5 = r4.getApplicationInfo(r2.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L21
        if (r5 == null) goto L18;
        Bundle r6 = r5.metaData;     // Catch: PackageManager.NameNotFoundException -> L21
        if (r6 == null) goto L18;
        if (r6.containsKey("delivery_metrics_exported_to_big_query_enabled") == false) goto L18;
        return r5.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
    L18:
        return false;
    L7:
        return r3.getBoolean("export_to_big_query", false);
    L19:
        Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
        return false;
    }

    static MessagingClientEvent eventToProto(MessagingClientEvent.Event r4, Intent r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Bundle r6 = r5.getExtras();
        if (r6 != null) goto L8;
        r6 = Bundle.EMPTY;
    L8:
        MessagingClientEvent.Builder r7 = MessagingClientEvent.newBuilder().setTtl(getTtl(r6)).setEvent(r4).setInstanceId(getInstanceId(r6)).setPackageName(getPackageName()).setSdkPlatform(MessagingClientEvent.SDKPlatform.ANDROID).setMessageType(getMessageTypeForFirelog(r6));
        String r0 = getMessageId(r6);
        if (r0 == null) goto L11;
        r7.setMessageId(r0);
    L11:
        String r1 = getTopic(r6);
        if (r1 == null) goto L14;
        r7.setTopic(r1);
    L14:
        String r2 = getCollapseKey(r6);
        if (r2 == null) goto L17;
        r7.setCollapseKey(r2);
    L17:
        String r3 = getMessageLabel(r6);
        if (r3 == null) goto L20;
        r7.setAnalyticsLabel(r3);
    L20:
        String r8 = getComposerLabel(r6);
        if (r8 == null) goto L23;
        r7.setComposerLabel(r8);
    L23:
        long r9 = getProjectNumber(r6);
        if (r9 <= 0) goto L27;
        r7.setProjectNumber(r9);
    L27:
        return r7.build();
    }

    @Nullable
    static String getCollapseKey(Bundle r1) {
        return r1.getString("collapse_key");
    }

    @Nullable
    static String getComposerId(Bundle r1) {
        return r1.getString("google.c.a.c_id");
    }

    @Nullable
    static String getComposerLabel(Bundle r1) {
        return r1.getString("google.c.a.c_l");
    }

    @NonNull
    static String getInstanceId(Bundle r1) {
        String r2 = r1.getString("google.to");
        if (TextUtils.isEmpty(r2) == true) goto L12;
        return r2;
    L12:
        return (String) Tasks.await(FirebaseInstallations.getInstance(FirebaseApp.getInstance()).getId());
    L7:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Nullable
    static String getMessageChannel(Bundle r1) {
        return r1.getString("google.c.a.m_c");
    }

    @Nullable
    static String getMessageId(Bundle r1) {
        String r0 = r1.getString("google.message_id");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1.getString("message_id");
    }

    @Nullable
    static String getMessageLabel(Bundle r1) {
        return r1.getString("google.c.a.m_l");
    }

    @NonNull
    private static int getMessagePriority(String r1) {
        if ("high".equals(r1) == false) goto L7;
        return 1;
    L7:
        if ("normal".equals(r1) == false) goto L10;
        return 2;
    L10:
        return 0;
    }

    static int getMessagePriorityForFirelog(Bundle r1) {
        int r2 = getPriority(r1);
        if (r2 != 2) goto L7;
        return 5;
    L7:
        if (r2 != 1) goto L10;
        return 10;
    L10:
        return 0;
    }

    @Nullable
    static String getMessageTime(Bundle r1) {
        return r1.getString("google.c.a.ts");
    }

    @NonNull
    static MessagingClientEvent.MessageType getMessageTypeForFirelog(Bundle r0) {
        if (r0 == null) goto L7;
        if (NotificationParams.isNotification(r0) == false) goto L7;
        return MessagingClientEvent.MessageType.DISPLAY_NOTIFICATION;
    L7:
        return MessagingClientEvent.MessageType.DATA_MESSAGE;
    }

    @NonNull
    static String getMessageTypeForScion(Bundle r0) {
        if (r0 != null) goto L4;
    L6:
        return RemoteMessageConst.DATA;
    L4:
        if (NotificationParams.isNotification(r0) == false) goto L6;
        return "display";
    }

    @NonNull
    static String getPackageName() {
        return FirebaseApp.getInstance().getApplicationContext().getPackageName();
    }

    @NonNull
    static int getPriority(Bundle r2) {
        String r0 = r2.getString("google.delivered_priority");
        if (r0 != null) goto L10;
        if ("1".equals(r2.getString("google.priority_reduced")) == false) goto L8;
        return 2;
    L8:
        r0 = r2.getString("google.priority");
    L10:
        return getMessagePriority(r0);
    }

    @Nullable
    static long getProjectNumber(Bundle r6) {
        if (r6.containsKey("google.c.sender.id") == true) goto L29;
    L8:
        FirebaseApp r7 = FirebaseApp.getInstance();
        String r0 = r7.getOptions().getGcmSenderId();
        if (r0 != null) goto L32;
    L14:
        String r8 = r7.getOptions().getApplicationId();
        if (r8.startsWith("1:") == false) goto L17;
        String[] r9 = r8.split(":");
        if (r9.length >= 2) goto L23;
        return 0;
    L23:
        String r10 = r9[1];
        if (r10.isEmpty() == false) goto L27;
        return 0;
    L27:
        return Long.parseLong(r10);
    L17:
        return Long.parseLong(r8);
    L18:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing app ID", e);
        return 0;
    L32:
        return Long.parseLong(r0);
    L12:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing sender ID", e);
        goto L14
    L29:
        return Long.parseLong(r6.getString("google.c.sender.id"));
    L6:
        e = move-exception;
        Log.w("FirebaseMessaging", "error parsing project number", e);
        goto L8
    }

    @Nullable
    static String getTopic(Bundle r1) {
        String r2 = r1.getString(RemoteMessageConst.FROM);
        if (r2 != null) goto L5;
    L7:
        return null;
    L5:
        if (r2.startsWith("/topics/") == false) goto L7;
        return r2;
    }

    @NonNull
    static int getTtl(Bundle r2) {
        Object r3 = r2.get("google.ttl");
        if ((r3 instanceof Integer) == false) goto L7;
        return ((Integer) r3).intValue();
    L7:
        if ((r3 instanceof String) == false) goto L15;
        return Integer.parseInt((String) r3);
    L10:
        Log.w("FirebaseMessaging", "Invalid TTL: " + r3);
        return 0;
    L15:
        return 0;
    }

    @Nullable
    static String getUseDeviceTime(Bundle r2) {
        if (r2.containsKey("google.c.a.udt") == true) goto L5;
        return null;
    L5:
        return r2.getString("google.c.a.udt");
    }

    private static boolean isDirectBootMessage(Intent r1) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(r1.getAction());
    }

    public static void logNotificationDismiss(Intent r1) {
        logToScion("_nd", r1.getExtras());
    }

    public static void logNotificationForeground(Intent r1) {
        logToScion("_nf", r1.getExtras());
    }

    public static void logNotificationOpen(Bundle r1) {
        setUserPropertyIfRequired(r1);
        logToScion("_no", r1);
    }

    public static void logNotificationReceived(Intent r2) {
        if (shouldUploadScionMetrics(r2) == false) goto L6;
        logToScion("_nr", r2.getExtras());
    L6:
        if (shouldUploadFirelogAnalytics(r2) == false) goto L9;
        logToFirelog(MessagingClientEvent.Event.MESSAGE_DELIVERED, r2, FirebaseMessaging.getTransportFactory());
        return;
    }

    private static void logToFirelog(MessagingClientEvent.Event r4, Intent r5, @Nullable TransportFactory r6) {
        if (r6 != null) goto L6;
        Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
        return;
    L6:
        MessagingClientEvent r7 = eventToProto(r4, r5);
        if (r7 != null) goto L14;
        return;
    L14:
        r6.getTransport("FCM_CLIENT_EVENT_LOGGING", MessagingClientEventExtension.class, Encoding.of("proto"), new v()).send(Event.ofData(MessagingClientEventExtension.newBuilder().setMessagingClientEvent(r7).build()));     // Catch: RuntimeException -> L11
        return;
    L11:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e);
    }

    @VisibleForTesting
    static void logToScion(String r4, Bundle r5) {
        FirebaseApp.getInstance();     // Catch: IllegalStateException -> L43
        if (r5 != null) goto L6;
        r5 = new Bundle();
    L6:
        Bundle r1 = new Bundle();
        String r2 = getComposerId(r5);
        if (r2 == null) goto L9;
        r1.putString("_nmid", r2);
    L9:
        String r3 = getComposerLabel(r5);
        if (r3 == null) goto L12;
        r1.putString("_nmn", r3);
    L12:
        String r6 = getMessageLabel(r5);
        if (TextUtils.isEmpty(r6) == true) goto L15;
        r1.putString("label", r6);
    L15:
        String r7 = getMessageChannel(r5);
        if (TextUtils.isEmpty(r7) == true) goto L18;
        r1.putString("message_channel", r7);
    L18:
        String r8 = getTopic(r5);
        if (r8 == null) goto L21;
        r1.putString("_nt", r8);
    L21:
        String r9 = getMessageTime(r5);
        if (r9 != null) goto L49;
    L27:
        String r10 = getUseDeviceTime(r5);
        if (r10 != null) goto L45;
    L33:
        String r11 = getMessageTypeForScion(r5);
        if ("_nr".equals(r4) == false) goto L36;
    L37:
        r1.putString("_nmc", r11);
    L38:
        Log.isLoggable("FirebaseMessaging", 3);
        AnalyticsConnector r12 = (AnalyticsConnector) FirebaseApp.getInstance().get(AnalyticsConnector.class);
        if (r12 == null) goto L41;
        r12.logEvent("fcm", r4, r1);
        return;
    L41:
        Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        return;
    L36:
        if ("_nf".equals(r4) == false) goto L38;
    L45:
        r1.putInt("_ndt", Integer.parseInt(r10));     // Catch: NumberFormatException -> L31
    L31:
        e = move-exception;
        Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e);
        goto L33
    L49:
        r1.putInt("_nmt", Integer.parseInt(r9));     // Catch: NumberFormatException -> L25
    L25:
        e = move-exception;
        Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
    L43:
        Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
    }

    static void setDeliveryMetricsExportToBigQuery(boolean r3) {
        FirebaseApp.getInstance().getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", r3).apply();
    }

    private static void setUserPropertyIfRequired(Bundle r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if ("1".equals(r5.getString("google.c.a.tc")) == false) goto L10;
        AnalyticsConnector r0 = (AnalyticsConnector) FirebaseApp.getInstance().get(AnalyticsConnector.class);
        Log.isLoggable("FirebaseMessaging", 3);
        if (r0 == null) goto L9;
        String r6 = r5.getString("google.c.a.c_id");
        r0.setUserProperty("fcm", "_ln", r6);
        Bundle r2 = new Bundle();
        r2.putString("source", "Firebase");
        r2.putString("medium", RemoteMessageConst.NOTIFICATION);
        r2.putString("campaign", r6);
        r0.logEvent("fcm", "_cmp", r2);
        return;
    L9:
        Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
        return;
    L10:
        Log.isLoggable("FirebaseMessaging", 3);
    }

    public static boolean shouldUploadFirelogAnalytics(Intent r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (isDirectBootMessage(r0) == false) goto L7;
        return false;
    L7:
        return deliveryMetricsExportToBigQueryEnabled();
    }

    public static boolean shouldUploadScionMetrics(Intent r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (isDirectBootMessage(r1) == false) goto L7;
        return false;
    L7:
        return shouldUploadScionMetrics(r1.getExtras());
    }

    public static boolean shouldUploadScionMetrics(Bundle r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return "1".equals(r1.getString("google.c.a.e"));
    }
}
