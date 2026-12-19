package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.di;
import com.xiaomi.push.dq;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ag {
    public static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile al f671a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, dq>> f672a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f673a;

    private static class a implements Callable<Bitmap> {
        private Context a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f674a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f675a;

        public a(String r1, Context r2, boolean r3) {
            this.a = r2;
            this.f674a = r1;
            this.f675a = r3;
        }

        public Bitmap a() {
            Bitmap r1 = null;
            if (TextUtils.isEmpty(this.f674a) == false) goto L5;
            com.xiaomi.channel.commonutils.logger.b.m189a("Failed get online picture/icon resource cause picUrl is empty");
            return null;
        L5:
            if (this.f674a.startsWith("http") == false) goto L10;
            ap.b r0 = ap.a(this.a, this.f674a, this.f675a);
            if (r0 != null) goto L15;
        L9:
            com.xiaomi.channel.commonutils.logger.b.m189a("Failed get online picture/icon resource");
            return r1;
        L15:
            return r0.f688a;
        L10:
            r1 = ap.a(this.a, this.f674a);
            if (r1 == null) goto L9;
            return r1;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ Bitmap call() {
            return a();
        }
    }

    public static class b {
        long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f676a;

        public b() {
        }
    }

    public static class c {
        public long a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f677a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f678a;

        public c() {
        }
    }

    static {
        f672a = new LinkedList();
        f673a = com.yy.base.taskexecutor.hook.a.b("\u200bcom.xiaomi.push.service.ag", "com.xiaomi.push.service.ag#<clinit>");
    }

    static int a(Context r2, String r3) {
        return r2.getSharedPreferences("pref_notify_type", 0).getInt(r3, Integer.MAX_VALUE);
    }

    private static int a(Context r1, String r2, String r3) {
        if (r2.equals(r1.getPackageName()) == true) goto L5;
        return 0;
    L5:
        return r1.getResources().getIdentifier(r3, "drawable", r2);
    }

    private static int a(Context r0, String r1, Map<String, String> r2, int r3) {
        Intent r4 = b(r0, r1, r2, r3);
        if (r4 == null) goto L8;
        ComponentName r5 = l.a(r0, r4);
        if (r5 != null) goto L7;
        return 0;
    L7:
        return r5.hashCode();
    L8:
        return 0;
    }

    private static int a(Map<String, String> r2) {
        if (r2 != null) goto L4;
        String r3 = null;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        return Integer.parseInt(r3);
    L13:
        return 0;
    L12:
        return 0;
    L4:
        r3 = r2.get("timeout");
        goto L6
    }

    private static Notification a(Notification r4) {
        Object r0 = com.xiaomi.push.z.a(r4, "extraNotification");
        if (r0 == null) goto L5;
        com.xiaomi.push.z.a(r0, "setCustomizedIcon", new Object[]{Boolean.TRUE});
    L5:
        return r4;
    }

    private static PendingIntent a(Context r7, dq r8, String r9, byte[] r10, int r11) {
        return a(r7, r8, r9, r10, r11, 0, a(r7, r8, r9));
    }

    private static PendingIntent a(Context r16, dq r17, String r18, byte[] r19, int r20, int r21, boolean r22) {
        if (c(r17) == false) goto L6;
        int r2 = 1000;
    L9:
        di r3 = r17.m495a();
        if (r3 == null) goto L12;
        String r4 = r3.m464a();
    L13:
        boolean r5 = m626a(r17);
        if (r3 == null) goto L34;
        if (TextUtils.isEmpty(r3.f342e) == true) goto L34;
        Intent r1 = new Intent("android.intent.action.VIEW");
        r1.setData(Uri.parse(r3.f342e));
        String r6 = new URL(r3.f342e).getProtocol();     // Catch: MalformedURLException -> L26
        if ("http".equals(r6) == false) goto L21;
    L24:
        ar.a(r16, r1);     // Catch: MalformedURLException -> L26
    L52:
    L27:
        r1.addFlags(268435456);
        r1.putExtra("messageId", r4);
        r1.putExtra("eventMessageType", r2);
        if (Build.VERSION.SDK_INT < 31) goto L32;
        return PendingIntent.getActivity(r16, 0, r1, 167772160);
    L32:
        return PendingIntent.getActivity(r16, 0, r1, 134217728);
    L21:
        if ("https".equals(r6) == true) goto L24;
        r1.setPackage(r18);     // Catch: MalformedURLException -> L26
    L26:
        com.xiaomi.channel.commonutils.logger.b.m189a("meet URL exception : " + r3.f342e);
        r1.setPackage(r18);
    L34:
        if (r5 == false) goto L36;
        Intent r9 = new Intent();
        r9.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
    L37:
        r9.putExtra("mipush_payload", r19);
        r9.putExtra("mipush_notified", true);
        r9.addCategory(String.valueOf(r20));
        r9.addCategory(String.valueOf(r4));
        r9.putExtra("notification_click_button", r21);
        r9.putExtra("messageId", r4);
        r9.putExtra("eventMessageType", r2);
        if (r5 == true) goto L46;
        if (r22 == false) goto L46;
        Intent r7 = new Intent();
        r7.setComponent(a(r18));
        r7.addFlags(276824064);
        r7.putExtra("mipush_serviceIntent", r9);
        r7.addCategory(String.valueOf(r20));
        r7.addCategory(String.valueOf(r4));
        r7.addCategory(String.valueOf(r21));
        a(r16, r7, r17, r3, r4, r21);
        if (Build.VERSION.SDK_INT < 31) goto L45;
        return PendingIntent.getActivity(r16, 0, r7, 167772160);
    L45:
        return PendingIntent.getActivity(r16, 0, r7, 134217728);
    L46:
        a(r16, r9, r17, r3, r4, r21);
        if (Build.VERSION.SDK_INT < 31) goto L51;
        return PendingIntent.getService(r16, 0, r9, 167772160);
    L51:
        return PendingIntent.getService(r16, 0, r9, 134217728);
    L36:
        r9 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r9.setComponent(new ComponentName(r18, "com.xiaomi.mipush.sdk.PushMessageHandler"));
        goto L37
    L12:
        r4 = "";
        goto L13
    L6:
        if (m626a(r17) == false) goto L8;
        r2 = 3000;
        goto L9
    L8:
        r2 = -1;
        goto L9
    }

    private static PendingIntent a(Context r9, String r10, dq r11, byte[] r12, int r13, int r14) {
        Map<String, String> r0 = r11.m495a().m465a();
        if (r0 != null) goto L5;
        return null;
    L5:
        boolean r8 = a(r9, r11, r10);
        if (r8 == true) goto L16;
        Intent r15 = m621a(r9, r10, r0, r14);
        if (r15 != null) goto L11;
        return null;
    L11:
        if (Build.VERSION.SDK_INT < 31) goto L13;
        int r16 = 167772160;
    L15:
        return PendingIntent.getActivity(r9, 0, r15, r16);
    L13:
        r16 = 134217728;
        goto L15
    L16:
        return a(r9, r11, r10, r12, r13, r14, r8);
    }

    public static ComponentName a(String r2) {
        return new ComponentName(r2, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Intent m621a(Context r11, String r12, Map<String, String> r13, int r14) {
        if (m630b(r13) == true) goto L5;
        if (r14 == 1) goto L22;
        if (r14 == 2) goto L20;
        if (r14 == 3) goto L18;
        if (r14 == 4) goto L16;
        return null;
    L16:
        return a(r11, r12, r13, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    L18:
        return a(r11, r12, r13, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
    L20:
        return a(r11, r12, r13, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
    L22:
        return a(r11, r12, r13, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
    L5:
        return a(r11, r12, r13, String.format("cust_btn_%s_ne", new Object[]{Integer.valueOf(r14)}), String.format("cust_btn_%s_iu", new Object[]{Integer.valueOf(r14)}), String.format("cust_btn_%s_ic", new Object[]{Integer.valueOf(r14)}), String.format("cust_btn_%s_wu", new Object[]{Integer.valueOf(r14)}));
    }

    private static Intent a(Context r3, String r4, Map<String, String> r5, String r6, String r7, String r8, String r9) {
        String r10 = r5.get(r6);
        if (TextUtils.isEmpty(r10) == false) goto L6;
        return null;
    L6:
        if (bd.a.equals(r10) == false) goto L12;
        Intent r11 = r3.getPackageManager().getLaunchIntentForPackage(r4);     // Catch: Exception -> L9
    L53:
        if (r11 == null) goto L69;
        r11.addFlags(268435456);
    L67:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
        goto L69
    L56:
        if (r3.getPackageManager().resolveActivity(r11, 65536) == null) goto L59;
        return r11;
    L59:
        if (Build.VERSION.SDK_INT >= 30) goto L61;
    L65:
        com.xiaomi.channel.commonutils.logger.b.m189a("not resolve activity:" + r11 + "for buttons");     // Catch: Exception -> L67
        goto L69
    L61:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r3) == true) goto L65;
        if (bd.c.equals(r10) == false) goto L65;
        return r11;
    L69:
        return null;
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
    L52:
        r11 = null;
        goto L53
    L12:
        if (bd.b.equals(r10) == false) goto L30;
        if (r5.containsKey(r7) == false) goto L27;
        String r12 = r5.get(r7);
        if (r12 == null) goto L52;
        Intent r13 = Intent.parseUri(r12, 1);     // Catch: URISyntaxException -> L23
        r13.setPackage(r4);     // Catch: URISyntaxException -> L21
    L51:
        r11 = r13;
    L21:
        e = e;
    L25:
        StringBuilder r14 = new StringBuilder();
        r14.append("Cause: ");
        String r15 = e.getMessage();
    L50:
        r14.append(r15);
        com.xiaomi.channel.commonutils.logger.b.d(r14.toString());
    L23:
        e = e;
        r13 = null;
        goto L25
    L27:
        if (r5.containsKey(r8) == false) goto L52;
        String r16 = r5.get(r8);
        Intent r17 = new Intent();
        r17.setComponent(new ComponentName(r4, r16));
        r11 = r17;
        goto L53
    L30:
        if (bd.c.equals(r10) == false) goto L52;
        String r18 = r5.get(r9);
        if (TextUtils.isEmpty(r18) == true) goto L52;
        String r19 = r18.trim();
        if (r19.startsWith("http://") == false) goto L36;
    L78:
        String r20 = new URL(r19).getProtocol();     // Catch: MalformedURLException -> L47
        if ("http".equals(r20) == false) goto L41;
    L42:
        r13 = new Intent("android.intent.action.VIEW");     // Catch: MalformedURLException -> L47
        r13.setData(Uri.parse(r19));     // Catch: MalformedURLException -> L45
        ar.a(r3, r13);     // Catch: MalformedURLException -> L45
    L45:
        e = e;
    L49:
        r14 = new StringBuilder();
        r14.append("Cause: ");
        r15 = e.getMessage();
        goto L50
    L41:
        if ("https".equals(r20) == false) goto L52;
    L47:
        e = e;
        r13 = null;
        goto L49
    L36:
        if (r19.startsWith("https://") == true) goto L78;
        r19 = "http://" + r19;
        goto L78
    }

    private static Bitmap a(Context r0, int r1) {
        return a(r0.getResources().getDrawable(r1));
    }

    private static Bitmap a(Context r2, String r3, boolean r4) {
        Future r5 = f673a.submit(new a(r3, r2, r4));
        Bitmap r6 = (Bitmap) r5.get(180, TimeUnit.SECONDS);     // Catch: Throwable -> L6 TimeoutException -> L8 Throwable -> L10 InterruptedException -> L12
        if (r6 != null) goto L18;
        r5.cancel(true);
    L18:
        return r6;
    L6:
        th = move-exception;
        r5.cancel(true);
        throw th;
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L6
        r5.cancel(true);
        r6 = null;
        goto L18
    }

    public static Bitmap a(Drawable r5) {
        if ((r5 instanceof BitmapDrawable) == true) goto L5;
        int r0 = r5.getIntrinsicWidth();
        int r1 = 1;
        if (r0 > 0) goto L10;
        r0 = 1;
    L10:
        int r2 = r5.getIntrinsicHeight();
        if (r2 <= 0) goto L13;
        r1 = r2;
    L13:
        Bitmap r3 = Bitmap.createBitmap(r0, r1, Bitmap.Config.ARGB_8888);
        Canvas r4 = new Canvas(r3);
        r5.setBounds(0, 0, r4.getWidth(), r4.getHeight());
        r5.draw(r4);
        return r3;
    L5:
        return ((BitmapDrawable) r5).getBitmap();
    }

    private static RemoteViews a(Context r9, dq r10, byte[] r11) {
        di r2 = r10.m495a();
        String r12 = a(r10);
        if (r2 != null) goto L5;
    L53:
        return null;
    L5:
        if (r2.m465a() == null) goto L53;
        Map<String, String> r3 = r2.m465a();
        String r4 = r3.get("layout_name");
        String r5 = r3.get("layout_value");
        if (TextUtils.isEmpty(r4) == true) goto L53;
        if (TextUtils.isEmpty(r5) == true) goto L53;
        Resources r13 = r9.getPackageManager().getResourcesForApplication(r12);     // Catch: PackageManager.NameNotFoundException -> L51
        int r6 = r13.getIdentifier(r4, "layout", r12);
        if (r6 != 0) goto L17;
        return null;
    L17:
        RemoteViews r7 = new RemoteViews(r12, r6);
        JSONObject r8 = new JSONObject(r5);     // Catch: JSONException -> L48
        if (r8.has("text") == false) goto L28;
        JSONObject r1 = r8.getJSONObject("text");     // Catch: JSONException -> L48
        Iterator<String> r14 = r1.keys();     // Catch: JSONException -> L48
    L23:
        if (r14.hasNext() == false) goto L28;
        String r15 = r14.next();     // Catch: JSONException -> L48
        String r16 = r1.getString(r15);     // Catch: JSONException -> L48
        int r17 = r13.getIdentifier(r15, "id", r12);     // Catch: JSONException -> L48
        if (r17 <= 0) goto L23;
        r7.setTextViewText(r17, r16);     // Catch: JSONException -> L48
    L28:
        if (r8.has("image") == false) goto L36;
        JSONObject r0 = r8.getJSONObject("image");     // Catch: JSONException -> L48
        Iterator<String> r18 = r0.keys();     // Catch: JSONException -> L48
    L31:
        if (r18.hasNext() == false) goto L36;
        String r19 = r18.next();     // Catch: JSONException -> L48
        String r20 = r0.getString(r19);     // Catch: JSONException -> L48
        int r21 = r13.getIdentifier(r19, "id", r12);     // Catch: JSONException -> L48
        int r22 = r13.getIdentifier(r20, "drawable", r12);     // Catch: JSONException -> L48
        if (r21 <= 0) goto L31;
        r7.setImageViewResource(r21, r22);     // Catch: JSONException -> L48
    L36:
        if (r8.has(CrashHianalyticsData.TIME) == false) goto L47;
        JSONObject r110 = r8.getJSONObject(CrashHianalyticsData.TIME);     // Catch: JSONException -> L48
        Iterator<String> r23 = r110.keys();     // Catch: JSONException -> L48
    L38:
        if (r23.hasNext() == false) goto L47;
        String r24 = r23.next();     // Catch: JSONException -> L48
        String r25 = r110.getString(r24);     // Catch: JSONException -> L48
        if (r25.length() != 0) goto L43;
        r25 = "yy-MM-dd hh:mm";
    L43:
        int r26 = r13.getIdentifier(r24, "id", r12);     // Catch: JSONException -> L48
        if (r26 <= 0) goto L38;
        long r27 = System.currentTimeMillis();     // Catch: JSONException -> L48
        r7.setTextViewText(r26, new SimpleDateFormat(r25).format(new Date(r27)));     // Catch: JSONException -> L48
    L47:
        return r7;
    L48:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return null;
    L51:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L53
    }

    @TargetApi(16)
    private static com.xiaomi.push.ay a(Context r9, dq r10, byte[] r11, String r12, int r13) {
        String r1 = a(r10);
        Map<String, String> r6 = r10.m495a().m465a();
        String r0 = r6.get("notification_style_type");
        if (com.xiaomi.channel.commonutils.android.f.m180a(r9) == true) goto L5;
    L7:
        com.xiaomi.push.ay r2 = null;
    L8:
        if (r2 == null) goto L11;
        r2.a(r6);
        return r2;
    L11:
        if ("2".equals(r0) == false) goto L21;
        com.xiaomi.push.ay r3 = new com.xiaomi.push.ay(r9);
        if (TextUtils.isEmpty(r6.get("notification_bigPic_uri")) == false) goto L15;
        Bitmap r14 = null;
    L16:
        if (r14 != null) goto L19;
        com.xiaomi.channel.commonutils.logger.b.m189a("can not get big picture.");
        return r3;
    L19:
        Notification.BigPictureStyle r15 = new Notification.BigPictureStyle(r3);
        r15.bigPicture(r14);
        r15.setSummaryText(r12);
        r15.bigLargeIcon(null);
        r3.setStyle(r15);
        return r3;
    L15:
        r14 = a(r9, r6.get("notification_bigPic_uri"), false);
        goto L16
    L21:
        if ("1".equals(r0) == false) goto L24;
        com.xiaomi.push.ay r4 = new com.xiaomi.push.ay(r9);
        r4.setStyle(new Notification.BigTextStyle().bigText(r12));
        return r4;
    L24:
        if ("4".equals(r0) == false) goto L35;
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L35;
        com.xiaomi.push.ax r5 = new com.xiaomi.push.ax(r9, r1);
        if (TextUtils.isEmpty(r6.get("notification_banner_image_uri")) == true) goto L31;
        r5.a(a(r9, r6.get("notification_banner_image_uri"), false));
    L31:
        if (TextUtils.isEmpty(r6.get("notification_banner_icon_uri")) == true) goto L33;
        r5.b(a(r9, r6.get("notification_banner_icon_uri"), false));
    L33:
        r5.a(r6);
        return r5;
    L35:
        if ("3".equals(r0) == false) goto L51;
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L51;
        com.xiaomi.push.az r16 = new com.xiaomi.push.az(r9, r13, r1);
        if (TextUtils.isEmpty(r6.get("notification_colorful_button_text")) == true) goto L44;
        PendingIntent r17 = a(r9, r1, r10, r11, r13, 4);
        if (r17 == null) goto L44;
        r16.a(r6.get("notification_colorful_button_text"), r17).mo347a(r6.get("notification_colorful_button_bg_color"));
    L44:
        if (TextUtils.isEmpty(r6.get("notification_colorful_bg_color")) == true) goto L47;
        r16.b(r6.get("notification_colorful_bg_color"));
    L49:
        r16.a(r6);
        return r16;
    L47:
        if (TextUtils.isEmpty(r6.get("notification_colorful_bg_image_uri")) == true) goto L49;
        r16.a(a(r9, r6.get("notification_colorful_bg_image_uri"), false));
    L51:
        return new com.xiaomi.push.ay(r9);
    L5:
        if (f671a == null) goto L7;
        r2 = f671a.a(r9, r13, r1, r6);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v29 */
    @SuppressLint({"NewApi"})
    private static b a(Context r26, dq r27, byte[] r28, RemoteViews r29, PendingIntent r30, int r31) {
        b r8 = new b();
        di r9 = r27.m495a();
        String r10 = a(r27);
        Map<String, String> r11 = r9.m465a();
        String[] r12 = a(r26, r9);
        if (r29 == null) goto L6;
        com.xiaomi.push.ay r1 = new com.xiaomi.push.ay(r26);
        r1.a(r29);
    L5:
        com.xiaomi.push.ay r4 = r1;
        a(r4, r26, r27.b(), r27, r28, r31);
        r4.setContentTitle(r12[0]);
        r4.setContentText(r12[1]);
        long r3 = System.currentTimeMillis();
        r4.setWhen(r3);
        String r0 = a(r11, "notification_show_when");
        if (TextUtils.isEmpty(r0) == true) goto L14;
        r4.setShowWhen(Boolean.parseBoolean(r0));
    L17:
        r4.setContentIntent(r30);
        a(r26, r10, r4, r11);
        int r2 = Build.VERSION.SDK_INT;
        if (r2 >= 23) goto L20;
    L31:
        String r5 = a(r11, "__dynamic_icon_uri");
        if (Boolean.parseBoolean(a(r11, "__adiom")) == false) goto L34;
    L37:
        boolean r6 = true;
    L39:
        if (TextUtils.isEmpty(r5) == true) goto L50;
        if (r6 == false) goto L50;
        if (r5.startsWith("http") == false) goto L47;
        ap.b r7 = ap.a(r26, r5, true);
        if (r7 == null) goto L46;
        Bitmap r13 = r7.f688a;
        r8.a = r7.a;
    L48:
        if (r13 == null) goto L50;
        r4.setLargeIcon(r13);
        boolean r14 = true;
    L51:
        if (r11 != null) goto L53;
        Bitmap r15 = null;
    L54:
        if (r15 == null) goto L57;
        r4.setLargeIcon(r15);
    L57:
        if (r11 != null) goto L59;
    L74:
        String r16 = null;
        boolean r17 = false;
    L75:
        boolean r18 = false;
    L76:
        r4.setAutoCancel(true);
        long r19 = System.currentTimeMillis();
        if (r11 == null) goto L82;
        if (r11.containsKey(RemoteMessageConst.Notification.TICKER) == false) goto L82;
        r4.setTicker(r11.get(RemoteMessageConst.Notification.TICKER));
    L82:
        if ((r19 - a) <= 10000) goto L97;
        a = r19;
        int r110 = r9.f329a;
        if (m629b(r26, r10) == false) goto L86;
        r110 = a(r26, r10);
    L86:
        r4.setDefaults(r110);
        if (r11 != null) goto L89;
    L96:
        String r32 = "com.xiaomi.xmsf";
        boolean r210 = r14;
        b r111 = r8;
    L98:
        String r20 = "0";
        if (r11 == null) goto L132;
        if (r2 < 26) goto L132;
        aq r112 = aq.a(r26, r10);
        int r21 = a(r11);
        if (r21 <= 0) goto L105;
        com.xiaomi.push.z.a(r4, "setTimeoutAfter", new Object[]{Long.valueOf(r21 * 1000)});
    L105:
        am.a(r9);
        String r113 = r11.get("channel_id");
        if (TextUtils.isEmpty(r113) == true) goto L108;
    L109:
        String r22 = a(r26, r10, r11);
        int r23 = b(r11);
        int r24 = r9.f329a;
        String r25 = r11.get("channel_description");
        String r211 = r11.get("sound_uri");
        String r212 = r11.get("channel_perm");
        br.a(r26, r11, r4, r3);
        com.xiaomi.push.z.a(r4, "setChannelId", new Object[]{am.a(r112, r113, r22, r25, r24, r23, r211, r212)});
        if (r110 != (-100)) goto L115;
        if (ar.a(r11) == false) goto L115;
        ar.a(r4, r17);
    L115:
        if ("pulldown".equals(ar.a(r11)) == false) goto L122;
        if (ar.a(r11) == false) goto L122;
        if (Objects.equals(r11.get("pull_down_pop_type"), r20) == false) goto L122;
        ar.a(r4, r17);
    L122:
        if ("tts".equals(ar.a(r11)) == true) goto L124;
    L126:
        String r33 = r11.get("background_color");
        if (TextUtils.isEmpty(r33) == false) goto L174;
    L137:
        if (r16 == null) goto L142;
        if (r18 == true) goto L140;
        r16 = an.a().a(r26, r4, r16);
    L140:
        com.xiaomi.push.z.a(r4, "setGroup", new Object[]{r16});
    L142:
        if (com.xiaomi.channel.commonutils.android.f.m182b() == true) goto L144;
    L146:
        Notification r34 = r4.getNotification();
        if (r210 == true) goto L149;
    L151:
        if (r11 != null) goto L153;
    L172:
        b r35 = r111;
        r35.f676a = r34;
        return r35;
    L153:
        if (r34.extras != null) goto L156;
        r34.extras = new Bundle();
    L156:
        if (TextUtils.isEmpty(r11.get("enable_keyguard")) == true) goto L159;
        ar.b(r34, Boolean.parseBoolean(r11.get("enable_keyguard")));
    L159:
        if (TextUtils.isEmpty(r11.get("enable_float")) == true) goto L162;
        ar.a(r34, Boolean.parseBoolean(r11.get("enable_float")));
    L162:
        if (TextUtils.isEmpty(r11.get("float_small_win")) == false) goto L164;
    L168:
        int r36 = com.xiaomi.channel.commonutils.android.k.a(r11.get("section_is_prr"), -1);
        int r37 = com.xiaomi.channel.commonutils.android.k.a(r11.get("section_prr_cl"), -1);
        if (r36 < 0) goto L172;
        if (r37 < 0) goto L172;
        ar.a(r34, r36, r37);
        goto L172
    L164:
        if (r20.equals(r11.get("float_small_win")) == false) goto L168;
        if (com.xiaomi.channel.commonutils.android.a.c(r26, r10) == false) goto L168;
        ar.a(r34, false);
        goto L168
    L149:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L151;
        a(r34);
        goto L151
    L144:
        if (r32.equals(r26.getPackageName()) == false) goto L146;
        com.xiaomi.push.z.a("miui.util.NotificationHelper", "setTargetPkg", new Object[]{r26, r4, a(r27)});
        goto L146
    L174:
        int r38 = Integer.parseInt(r33);     // Catch: Exception -> L130
        r4.setOngoing(true);     // Catch: Exception -> L130
        r4.setColor(r38);     // Catch: Exception -> L130
        com.xiaomi.push.z.a(r4, "setColorized", new Object[]{Boolean.TRUE});     // Catch: Exception -> L130
    L130:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L137
    L124:
        if (ar.a(r11) == false) goto L126;
        ar.a(r4, r17);
        goto L126
    L108:
        if (r26.getApplicationInfo().targetSdkVersion < 26) goto L126;
    L132:
        r20 = "0";
        if (r11 == null) goto L137;
        if (r2 >= 26) goto L137;
        com.xiaomi.push.z.a(r4, "setPriority", new Object[]{Integer.valueOf(c(r11))});
        goto L137
    L89:
        if ((r110 & 1) == 0) goto L96;
        r111 = r8;
        String r39 = r11.get("sound_uri");
        if (TextUtils.isEmpty(r39) == true) goto L95;
        r210 = r14;
        StringBuilder r40 = new StringBuilder();
        r32 = "com.xiaomi.xmsf";
        r40.append("android.resource://");
        r40.append(r10);
        if (r39.startsWith(r40.toString()) == false) goto L98;
        r4.setDefaults(r110 ^ 1);
        r4.setSound(Uri.parse(r39));
        goto L98
    L95:
        r32 = "com.xiaomi.xmsf";
        r210 = r14;
        goto L98
    L97:
        r32 = "com.xiaomi.xmsf";
        r210 = r14;
        r111 = r8;
        r110 = -100;
        goto L98
    L59:
        if (r2 < 24) goto L74;
        String r41 = r11.get("notification_group");
        r17 = Boolean.parseBoolean(r11.get("notification_is_summary"));
        boolean r114 = Boolean.parseBoolean(r11.get("notification_group_disable_default"));
        if (TextUtils.isEmpty(r41) == true) goto L63;
    L66:
        String r213 = r41;
        com.xiaomi.push.z.a(r4, "setGroupSummary", new Object[]{Boolean.valueOf(r17)});
        String r42 = r11.get("notification_style_type");
        if ("com.xiaomi.xmsf".equals(r26.getPackageName()) == true) goto L69;
    L73:
        r16 = r213;
        goto L75
    L69:
        if ("4".equals(r42) == false) goto L71;
    L72:
        r16 = a(r27) + "_custom_" + r3;
        r18 = true;
        goto L76
    L71:
        if ("3".equals(r42) == false) goto L73;
    L63:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L65;
        if (r114 == true) goto L66;
    L65:
        r41 = a(r27);
        goto L66
    L53:
        r15 = a(r26, r11.get("notification_large_icon_uri"), true);
        goto L54
    L46:
        r13 = null;
        goto L48
    L47:
        r13 = ap.a(r26, r5);
    L50:
        r14 = false;
        goto L51
    L34:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L37;
        r6 = false;
        goto L39
    L20:
        if (r11 != null) goto L22;
        int r43 = 1;
        Bitmap r115 = null;
    L23:
        if (r115 == null) goto L28;
        Object[] r44 = new Object[r43];
        r44[0] = r115;
        Object r45 = com.xiaomi.push.z.a("android.graphics.drawable.Icon", "createWithBitmap", r44);
        if (r45 == null) goto L27;
        Object[] r46 = new Object[r43];
        r46[0] = r45;
        com.xiaomi.push.z.a(r4, "setSmallIcon", r46);
        Bundle r47 = new Bundle();
        r47.putBoolean("miui.isGrayscaleIcon", r43);
        r4.a(r47);
    L30:
        r4.mo347a(a(r11, "notification_small_icon_color"));
        goto L31
    L27:
        StringBuilder r48 = new StringBuilder();
        r48.append("failed te get small icon with url:");
        String r49 = r11.get("notification_small_icon_uri");
    L29:
        r48.append(r49);
        com.xiaomi.channel.commonutils.logger.b.m189a(r48.toString());
        goto L30
    L28:
        r48 = new StringBuilder();
        r48.append("failed to get small icon url:");
        r49 = a(r11, "notification_small_icon_uri");
        goto L29
    L22:
        r43 = 1;
        r115 = a(r26, r11.get("notification_small_icon_uri"), true);
        goto L23
    L14:
        if (Build.VERSION.SDK_INT < 24) goto L17;
        r4.setShowWhen(true);
        goto L17
    L6:
        if (r11 != null) goto L8;
    L10:
        r1 = new com.xiaomi.push.ay(r26);
        goto L5
    L8:
        if (r11.containsKey("notification_style_type") == false) goto L10;
        r1 = a(r26, r27, r28, r12[1], r31);
        goto L5
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static c m622a(Context r19, dq r20, byte[] r21) {
        c r9 = new c();
        com.xiaomi.channel.commonutils.android.a.b r0 = com.xiaomi.channel.commonutils.android.a.a(r19, a(r20), true);
        di r11 = r20.m495a();
        if (r11 == null) goto L5;
        int r1 = r11.c();
        Map<String, String> r14 = r11.m465a();
    L6:
        int r15 = com.xiaomi.channel.commonutils.android.k.b(a(r20), r1);
        if (com.xiaomi.channel.commonutils.android.f.m180a(r19) == false) goto L14;
        if (r0 != com.xiaomi.channel.commonutils.android.a.b.c) goto L14;
        String r2 = "Do not notify because user block " + a(r20) + "‘s notification";
    L11:
        com.xiaomi.channel.commonutils.logger.b.m189a(r2);
        return r9;
    L14:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r19) == true) goto L16;
    L20:
        RemoteViews r6 = a(r19, r20, r21);
        PendingIntent r3 = a(r19, r20, r20.b(), r21, r15);
        if (r3 != null) goto L23;
        r2 = "The click PendingIntent is null. ";
        goto L11
    L23:
        b r4 = a(r19, r20, r21, r6, r3, r15);
        r9.a = r4.a;
        r9.f677a = a(r20);
        Notification r5 = r4.f676a;
        String[] r7 = a(r19, r11);
        r5.getClass().getMethod("setLatestEventInfo", new Class[]{Context.class, CharSequence.class, CharSequence.class, PendingIntent.class}).invoke(r5, new Object[]{r19, r7[0], r7[1], r3});     // Catch: InvocationTargetException -> L26 IllegalArgumentException -> L28 IllegalAccessException -> L30 NoSuchMethodException -> L32
    L35:
        Map<String, String> r8 = r11.m465a();
        if (r8 != null) goto L38;
    L40:
        long r10 = System.currentTimeMillis();
        if ((r10 - a) <= 10000) goto L54;
        a = r10;
        int r12 = r11.f329a;
        if (m629b(r19, a(r20)) == false) goto L45;
        r12 = a(r19, a(r20));
    L45:
        r5.defaults = r12;
        if (r8 == null) goto L54;
        if ((r12 & 1) == 0) goto L54;
        String r13 = r8.get("sound_uri");
        if (TextUtils.isEmpty(r13) == true) goto L54;
        if (r13.startsWith("android.resource://" + a(r20)) == false) goto L54;
        r5.defaults = r12 ^ 1;
        r5.sound = Uri.parse(r13);
    L54:
        r5.flags |= 16;
        if (r6 == null) goto L58;
        r5.contentView = r6;
    L58:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L77;
        if (TextUtils.isEmpty(r11.m464a()) == true) goto L62;
        r5.extras.putString("message_id", r11.m464a());
    L62:
        r5.extras.putString("local_paid", r20.m496a());
        ar.a(r14, r5.extras, "msg_busi_type");
        ar.a(r14, r5.extras, "disable_notification_flags");
        if (r11.m470b() != null) goto L65;
        String r16 = null;
    L67:
        if (TextUtils.isEmpty(r16) == true) goto L69;
        r5.extras.putString("score_info", r16);
    L69:
        r5.extras.putString("pushUid", a(r11.f333a, "n_stats_expose"));
        int r17 = -1;
        if (c(r20) == false) goto L73;
        r17 = 1000;
    L75:
        r5.extras.putString("eventMessageType", String.valueOf(r17));
        r5.extras.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, a(r20));
        goto L77
    L73:
        if (m626a(r20) == false) goto L75;
        r17 = 3000;
        goto L75
    L65:
        r16 = r11.m470b().get("score_info");
    L77:
        if (r11.m465a() != null) goto L79;
        String r18 = null;
    L81:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L87;
        if (r18 == null) goto L87;
        ar.a(r5, Integer.parseInt(r18));     // Catch: NumberFormatException -> L85
    L85:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. " + e);
    L87:
        String r22 = a(r20);
        ar.m647a(r5, r22);
        aq r23 = aq.a(r19, r22);
        if (com.xiaomi.channel.commonutils.android.f.m180a(r19) == false) goto L93;
        if (f671a == null) goto L93;
        f671a.a(r20, r11.m465a(), r15, r5);
    L93:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r19) == true) goto L95;
    L99:
        r23.a(r15, r5);
        r9.f678a = true;
    L101:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L106;
        if (com.xiaomi.channel.commonutils.android.f.m180a(r19) == false) goto L106;
        an.a().a(r19, r15, r5);
        br.m670a(r19, r22, r15, r11.m464a(), r5);
    L106:
        if (Build.VERSION.SDK_INT >= 26) goto L112;
        String r24 = r11.m464a();
        com.xiaomi.push.o r25 = com.xiaomi.push.o.a(r19);
        int r26 = a(r11.m465a());
        if (r26 <= 0) goto L112;
        if (TextUtils.isEmpty(r24) == true) goto L112;
        String r27 = "n_timeout_" + r24;
        r25.m585a(r27);
        r25.b(new ah(r27, r23, r15), r26);
    L112:
        Pair<Integer, dq> r28 = new Pair(Integer.valueOf(r15), r20);
        LinkedList<Pair<Integer, dq>> r29 = f672a;
        monitor-enter(r29);
        r29.add(r28);     // Catch: Throwable -> L119
        if (r29.size() <= 100) goto L117;
        r29.remove();     // Catch: Throwable -> L119
    L117:
        monitor-exit(r29);     // Catch: Throwable -> L119
        return r9;
    L119:
        th = move-exception;
        throw th;
    L95:
        if (f671a == null) goto L99;
        if (f671a.a(r11.m465a(), r15, r5) == false) goto L99;
        com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
        goto L101
    L79:
        r18 = r11.m465a().get("message_count");
        goto L81
    L38:
        if (r8.containsKey(RemoteMessageConst.Notification.TICKER) == false) goto L40;
        r5.tickerText = r8.get(RemoteMessageConst.Notification.TICKER);
        goto L40
    L30:
        e = e;
        StringBuilder r30 = new StringBuilder();
        String r31 = "meet illegal access error. ";
    L34:
        r30.append(r31);
        r30.append(e);
        com.xiaomi.channel.commonutils.logger.b.d(r30.toString());
    L28:
        e = e;
        r30 = new StringBuilder();
        r31 = "meet illegal argument error. ";
    L32:
        e = e;
        r30 = new StringBuilder();
        r31 = "meet no such method error. ";
    L26:
        e = e;
        r30 = new StringBuilder();
        r31 = "meet invocation target error. ";
        goto L34
    L16:
        if (f671a == null) goto L20;
        if (f671a.m631a(r19, r15, a(r20), r14) == false) goto L20;
        r2 = "Do not notify because card notification is canceled or sequence incorrect";
        goto L11
    L5:
        r1 = 0;
        r14 = null;
        goto L6
    }

    private static String a(Context r2, String r3, Map<String, String> r4) {
        if (r4 == null) goto L8;
        if (TextUtils.isEmpty(r4.get("channel_name")) == true) goto L8;
        return r4.get("channel_name");
    L8:
        return com.xiaomi.channel.commonutils.android.a.m169b(r2, r3);
    }

    public static String a(dq r2) {
        if ("com.xiaomi.xmsf".equals(r2.f423b) == false) goto L12;
        di r0 = r2.m495a();
        if (r0 == null) goto L12;
        if (r0.m465a() == null) goto L12;
        String r1 = r0.m465a().get("miui_package_name");
        if (TextUtils.isEmpty(r1) == true) goto L12;
        return r1;
    L12:
        return r2.f423b;
    }

    public static String a(Map<String, String> r3, int r4) {
        if (r4 != 0) goto L6;
        String r5 = "notify_effect";
    L20:
        if (r3 == null) goto L24;
        if (r5 != null) goto L23;
        return null;
    L23:
        return r3.get(r5);
    L24:
        return null;
    L6:
        if (m630b(r3) == false) goto L8;
        r5 = String.format("cust_btn_%s_ne", new Object[]{Integer.valueOf(r4)});
        goto L20
    L8:
        if (r4 != 1) goto L11;
        r5 = "notification_style_button_left_notify_effect";
        goto L20
    L11:
        if (r4 != 2) goto L14;
        r5 = "notification_style_button_mid_notify_effect";
        goto L20
    L14:
        if (r4 != 3) goto L17;
        r5 = "notification_style_button_right_notify_effect";
        goto L20
    L17:
        if (r4 != 4) goto L19;
        r5 = "notification_colorful_button_notify_effect";
        goto L20
    L19:
        r5 = null;
        goto L20
    }

    private static String a(Map<String, String> r0, String r1) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get(r1);
    }

    private static void a(Context r2, Intent r3, dq r4, di r5, String r6, int r7) {
        if (r4 == null) goto L20;
        if (r5 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6) == true) goto L24;
        String r0 = a(r5.m465a(), r7);
        if (TextUtils.isEmpty(r0) == false) goto L10;
        return;
    L10:
        if (bd.a.equals(r0) == false) goto L12;
    L15:
        r3.putExtra("messageId", r6);
        r3.putExtra("local_paid", r4.f419a);
        if (TextUtils.isEmpty(r4.f423b) == true) goto L18;
        r3.putExtra(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, r4.f423b);
    L18:
        r3.putExtra("job_key", a(r5.m465a(), "jobkey"));
        r3.putExtra(r7 + "_target_component", a(r2, r4.f423b, r5.m465a(), r7));
        return;
    L12:
        if (bd.b.equals(r0) == true) goto L15;
        if (bd.c.equals(r0) == true) goto L15;
        return;
    L24:
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m623a(Context r1, String r2) {
        a(r1, r2, -1);
    }

    public static void a(Context r1, String r2, int r3) {
        a(r1, r2, r3, -1);
    }

    public static void a(Context r5, String r6, int r7, int r8) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r6) == false) goto L6;
        return;
    L6:
        if (r7 < (-1)) goto L38;
        aq r1 = aq.a(r5, r6);
        List<StatusBarNotification> r2 = r1.m646b();
        if (com.xiaomi.channel.commonutils.android.k.a(r2) == false) goto L11;
        return;
    L11:
        LinkedList r3 = new LinkedList();
        boolean r4 = false;
        if (r7 != (-1)) goto L14;
        int r9 = 0;
        r4 = true;
    L15:
        Iterator<StatusBarNotification> r10 = r2.iterator();
    L17:
        if (r10.hasNext() == false) goto L25;
        StatusBarNotification r0 = r10.next();
        if (TextUtils.isEmpty(String.valueOf(r0.getId())) == true) goto L17;
        int r11 = r0.getId();
        if (r4 == true) goto L22;
        if (r9 != r11) goto L17;
        d.a(r5, r0, r8);
        r3.add(r0);
        r1.a(r11);
        goto L25
    L22:
        r3.add(r0);
        r1.a(r11);
    L25:
        a(r5, r3);
        return;
    L14:
        r9 = ((r6.hashCode() / 10) * 10) + r7;
        goto L15
    }

    private static void a(Context r3, String r4, com.xiaomi.push.ay r5, Map<String, String> r6) {
        int r0 = a(r3, r4, "mipush_small_notification");
        int r1 = a(r3, r4, "mipush_notification");
        if (com.xiaomi.channel.commonutils.android.f.m180a(r3) == false) goto L9;
        if (r0 <= 0) goto L8;
        if (r1 <= 0) goto L8;
        r5.setSmallIcon(r0);
    L7:
        r5.setLargeIcon(a(r3, r1));
        return;
    L8:
        b(r3, r4, r5, r6);
        return;
    L9:
        if (r0 <= 0) goto L11;
        r5.setSmallIcon(r0);
    L12:
        if (r1 > 0) goto L7;
        return;
    L11:
        b(r3, r4, r5, r6);
        goto L12
    }

    public static void a(Context r7, String r8, String r9, String r10) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r8) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r9) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r10) == true) goto L50;
        aq r11 = aq.a(r7, r8);
        List<StatusBarNotification> r0 = r11.m646b();
        if (com.xiaomi.channel.commonutils.android.k.a(r0) == false) goto L13;
        return;
    L13:
        LinkedList r1 = new LinkedList();
        Iterator<StatusBarNotification> r2 = r0.iterator();
    L15:
        if (r2.hasNext() == false) goto L30;
        StatusBarNotification r3 = r2.next();
        Notification r4 = r3.getNotification();
        if (r4 == null) goto L15;
        if (TextUtils.isEmpty(String.valueOf(r3.getId())) == true) goto L15;
        int r5 = r3.getId();
        String r6 = ar.a(r4);
        String r12 = ar.b(r4);
        if (TextUtils.isEmpty(r6) == true) goto L15;
        if (TextUtils.isEmpty(r12) == true) goto L15;
        if (a(r6, r9) == false) goto L15;
        if (a(r12, r10) == false) goto L15;
        r1.add(r3);
        r11.a(r5);
        goto L15
    L30:
        a(r7, r1);
        return;
    }

    public static void a(Context r0, LinkedList<? extends Object> r1) {
    }

    private static void a(Intent r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setFlags((((r1.getFlags() & (-2)) & (-3)) & (-65)) & (-129));
    }

    @TargetApi(16)
    private static void a(com.xiaomi.push.ay r12, Context r13, String r14, dq r15, byte[] r16, int r17) {
        Map<String, String> r1 = r15.m495a().m465a();
        if (TextUtils.equals("3", r1.get("notification_style_type")) == false) goto L5;
        return;
    L5:
        if (TextUtils.equals("4", r1.get("notification_style_type")) == false) goto L8;
        return;
    L8:
        if (m630b(r1) == false) goto L20;
        int r10 = 1;
    L11:
        if (r10 > 3) goto L18;
        String r11 = r1.get(String.format("cust_btn_%s_n", new Object[]{Integer.valueOf(r10)}));
        if (TextUtils.isEmpty(r11) == true) goto L17;
        PendingIntent r4 = a(r13, r14, r15, r16, r17, r10);
        if (r4 == null) goto L17;
        r12.addAction(0, r11, r4);
    L17:
        r10 = r10 + 1;
        goto L11
    L18:
        return;
    L20:
        if (TextUtils.isEmpty(r1.get("notification_style_button_left_name")) == true) goto L25;
        PendingIntent r5 = a(r13, r14, r15, r16, r17, 1);
        if (r5 == null) goto L25;
        r12.addAction(0, r1.get("notification_style_button_left_name"), r5);
    L25:
        if (TextUtils.isEmpty(r1.get("notification_style_button_mid_name")) == true) goto L30;
        PendingIntent r6 = a(r13, r14, r15, r16, r17, 2);
        if (r6 == null) goto L30;
        r12.addAction(0, r1.get("notification_style_button_mid_name"), r6);
    L30:
        if (TextUtils.isEmpty(r1.get("notification_style_button_right_name")) == true) goto L40;
        PendingIntent r7 = a(r13, r14, r15, r16, r17, 3);
        if (r7 == null) goto L41;
        r12.addAction(0, r1.get("notification_style_button_right_name"), r7);
        return;
    L41:
        return;
    }

    private static boolean a(Context r2, dq r3, String r4) {
        if (r3 != null) goto L5;
    L17:
        com.xiaomi.channel.commonutils.logger.b.m189a("should clicked activity params are null.");
        return false;
    L5:
        if (r3.m495a() == null) goto L17;
        if (r3.m495a().m465a() == null) goto L17;
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (Boolean.parseBoolean(r3.m495a().m465a().get("use_clicked_activity")) == true) goto L14;
        return false;
    L14:
        if (l.a(r2, a(r4)) == false) goto L20;
        return true;
    L20:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m624a(Context r0, String r1) {
        return com.xiaomi.channel.commonutils.android.a.m170b(r0, r1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m625a(Context r2, String r3, boolean r4) {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L5;
        return false;
    L5:
        if (r4 == false) goto L7;
        return false;
    L7:
        if (m624a(r2, r3) == false) goto L11;
        return true;
    L11:
        return false;
    }

    private static boolean a(di r3) {
        if (r3 == null) goto L12;
        String r4 = r3.m464a();
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return false;
    L7:
        if (r4.length() == 22) goto L9;
        return false;
    L9:
        if ("satuigmo".indexOf(r4.charAt(0)) < 0) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m626a(dq r1) {
        di r2 = r1.m495a();
        if (a(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (r2.l() == false) goto L7;
        return true;
    }

    private static boolean a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.contains(r1) == true) goto L8;
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m627a(Map<String, String> r2) {
        if (r2 != null) goto L4;
        return true;
    L4:
        if (r2.containsKey("notify_foreground") == true) goto L7;
        return true;
    L7:
        return "1".equals(r2.get("notify_foreground"));
    }

    private static String[] a(Context r3, di r4) {
        String r0 = r4.m472c();
        String r1 = r4.d();
        Map<String, String> r5 = r4.m465a();
        if (r5 == null) goto L21;
        int r6 = Float.valueOf((r3.getResources().getDisplayMetrics().widthPixels / r3.getResources().getDisplayMetrics().density) + 0.5f).intValue();
        if (r6 > 320) goto L13;
        String r7 = r5.get("title_short");
        if (TextUtils.isEmpty(r7) == true) goto L9;
        r0 = r7;
    L9:
        String r8 = r5.get("description_short");
        if (TextUtils.isEmpty(r8) == true) goto L21;
    L19:
        r1 = r8;
        goto L21
    L13:
        if (r6 <= 360) goto L21;
        String r9 = r5.get("title_long");
        if (TextUtils.isEmpty(r9) == true) goto L17;
        r0 = r9;
    L17:
        r8 = r5.get("description_long");
        if (TextUtils.isEmpty(r8) == false) goto L19;
    L21:
        return new String[]{r0, r1};
    }

    private static int b(Context r2, String r3) {
        int r0 = a(r2, r3, "mipush_notification");
        int r4 = a(r2, r3, "mipush_small_notification");
        if (r0 > 0) goto L8;
        if (r4 <= 0) goto L7;
        r0 = r4;
        goto L8
    L7:
        r0 = r2.getApplicationInfo().icon;
    L8:
        if (r0 == 0) goto L10;
        return r0;
    L10:
        return r2.getApplicationInfo().logo;
    }

    private static int b(Map<String, String> r3) {
        if (r3 == null) goto L13;
        String r4 = r3.get("channel_importance");
        if (TextUtils.isEmpty(r4) == true) goto L14;
        com.xiaomi.channel.commonutils.logger.b.c("importance=" + r4);     // Catch: Exception -> L8
        return Integer.parseInt(r4);
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: " + e);
        return 3;
    L14:
        return 3;
    L13:
        return 3;
    }

    public static Intent b(Context r5, String r6, Map<String, String> r7, int r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r8 == 0) goto L9;
        return m621a(r5, r6, r7, r8);
    L9:
        if (r7.containsKey("notify_effect") == true) goto L11;
        return null;
    L11:
        String r9 = r7.get("notify_effect");
        int r1 = -1;
        String r2 = r7.get("intent_flag");
    L16:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e.getMessage());
    L19:
        if (bd.a.equals(r9) == false) goto L25;
        Intent r10 = r5.getPackageManager().getLaunchIntentForPackage(r6);     // Catch: Exception -> L22
    L66:
        if (r10 == null) goto L84;
        if (r1 < 0) goto L69;
        r10.setFlags(r1);
    L69:
        a(r10);
        r10.addFlags(268435456);
    L82:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
        goto L84
    L71:
        if (r5.getPackageManager().resolveActivity(r10, 65536) == null) goto L74;
        return r10;
    L74:
        if (Build.VERSION.SDK_INT >= 30) goto L76;
    L80:
        com.xiaomi.channel.commonutils.logger.b.m189a("not resolve activity:" + r10);     // Catch: Exception -> L82
        goto L84
    L76:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r5) == true) goto L80;
        if (bd.c.equals(r9) == false) goto L80;
        return r10;
    L84:
        return null;
    L22:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
    L65:
        r10 = null;
        goto L66
    L25:
        if (bd.b.equals(r9) == false) goto L43;
        if (r7.containsKey("intent_uri") == false) goto L40;
        String r11 = r7.get("intent_uri");
        if (r11 == null) goto L65;
        Intent r12 = Intent.parseUri(r11, 1);     // Catch: URISyntaxException -> L36
        r12.setPackage(r6);     // Catch: URISyntaxException -> L34
    L64:
        r10 = r12;
    L34:
        e = e;
    L38:
        StringBuilder r3 = new StringBuilder();
        r3.append("Cause: ");
        String r13 = e.getMessage();
    L63:
        r3.append(r13);
        com.xiaomi.channel.commonutils.logger.b.d(r3.toString());
    L36:
        e = e;
        r12 = null;
        goto L38
    L40:
        if (r7.containsKey("class_name") == false) goto L65;
        String r14 = r7.get("class_name");
        Intent r4 = new Intent();
        r4.setComponent(new ComponentName(r6, r14));
        r10 = r4;
        goto L66
    L43:
        if (bd.c.equals(r9) == false) goto L65;
        String r15 = r7.get("web_uri");
        if (r15 == null) goto L65;
        String r16 = r15.trim();
        if (r16.startsWith("http://") == false) goto L49;
    L85:
        String r17 = new URL(r16).getProtocol();     // Catch: MalformedURLException -> L60
        if ("http".equals(r17) == false) goto L54;
    L55:
        r12 = new Intent("android.intent.action.VIEW");     // Catch: MalformedURLException -> L60
        r12.setData(Uri.parse(r16));     // Catch: MalformedURLException -> L58
        ar.a(r5, r12);     // Catch: MalformedURLException -> L58
    L58:
        e = e;
    L62:
        r3 = new StringBuilder();
        r3.append("Cause: ");
        r13 = e.getMessage();
        goto L63
    L54:
        if ("https".equals(r17) == false) goto L65;
    L60:
        e = e;
        r12 = null;
        goto L62
    L49:
        if (r16.startsWith("https://") == true) goto L85;
        r16 = "http://" + r16;
        goto L85
    L13:
        if (TextUtils.isEmpty(r2) == true) goto L19;
        r1 = Integer.parseInt(r2);     // Catch: NumberFormatException -> L16
        goto L19
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m628b(Context r2, String r3) {
        r2.getSharedPreferences("pref_notify_type", 0).edit().remove(r3).commit();
    }

    static void b(Context r2, String r3, int r4) {
        r2.getSharedPreferences("pref_notify_type", 0).edit().putInt(r3, r4).commit();
    }

    private static void b(Context r2, String r3, com.xiaomi.push.ay r4, Map<String, String> r5) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r2) == true) goto L11;
        String r0 = a(r5, "fcm_icon_uri");
        String r6 = a(r5, "fcm_icon_color");
        if (TextUtils.isEmpty(r0) == true) goto L11;
        if (TextUtils.isEmpty(r6) == true) goto L11;
        int r1 = a(r2, r3, r0);
        if (r1 <= 0) goto L11;
        boolean r7 = true;
        r4.setSmallIcon(r1);
        r4.mo347a(r6);
    L12:
        if (r7 == false) goto L14;
        return;
    L14:
        if (Build.VERSION.SDK_INT < 23) goto L16;
        r4.setSmallIcon(androidx.core.graphics.drawable.f.a(r3, ar.a(r2, r3)));
        return;
    L16:
        r4.setSmallIcon(b(r2, r3));
        return;
    L11:
        r7 = false;
        goto L12
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m629b(Context r2, String r3) {
        return r2.getSharedPreferences("pref_notify_type", 0).contains(r3);
    }

    public static boolean b(dq r3) {
        di r0 = r3.m495a();
        if (a(r0) == true) goto L5;
    L9:
        return false;
    L5:
        if (r0.f335b != 1) goto L9;
        if (m626a(r3) == true) goto L9;
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static boolean m630b(Map<String, String> r1) {
        if (r1 != null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("meta extra is null");
        return false;
    L6:
        return "6".equals(r1.get("notification_style_type"));
    }

    private static int c(Map<String, String> r3) {
        if (r3 == null) goto L13;
        String r4 = r3.get("notification_priority");
        if (TextUtils.isEmpty(r4) == true) goto L14;
        com.xiaomi.channel.commonutils.logger.b.c("priority=" + r4);     // Catch: Exception -> L8
        return Integer.parseInt(r4);
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: " + e);
        return 0;
    L14:
        return 0;
    L13:
        return 0;
    }

    public static boolean c(dq r2) {
        di r0 = r2.m495a();
        if (a(r0) == true) goto L5;
    L9:
        return false;
    L5:
        if (r0.f335b != 0) goto L9;
        if (m626a(r2) == true) goto L9;
        return true;
    }
}
