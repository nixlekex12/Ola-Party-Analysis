package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.db;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class aq {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f689a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static WeakHashMap<Integer, aq> f690a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f691a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f692a;
    private String b;

    static {
        f690a = new WeakHashMap();
    }

    private aq(String r1) {
        this.f692a = r1;
    }

    private static int a(String r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L9;
        return -1;
    L9:
        return com.heytap.mcssdk.i.a(a.getPackageManager(), r2, 0);
    L11:
        return -1;
    }

    private static NotificationManager a() {
        return (NotificationManager) a.getSystemService(RemoteMessageConst.NOTIFICATION);
    }

    public static aq a(Context r2, String r3) {
        a(r2);
        int r4 = r3.hashCode();
        aq r0 = f690a.get(Integer.valueOf(r4));
        if (r0 != null) goto L6;
        aq r1 = new aq(r3);
        f690a.put(Integer.valueOf(r4), r1);
        return r1;
    L6:
        return r0;
    }

    private static <T> T a(Object r4) {
        if (r4 != null) goto L8;
        return null;
    L8:
        return (T) r4.getClass().getMethod("getList", new Class[0]).invoke(r4, new Object[0]);
    L10:
        return null;
    }

    private static Object a(List r5) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(new Class[]{List.class}).newInstance(new Object[]{r5});
    }

    public static String a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L8;
        String r0 = a("mipush|%s|%s", r4, "");
        if (r3.startsWith(r0) == true) goto L7;
        return r3;
    L7:
        return a("mipush_%s_%s", r4, r3.replace(r0, ""));
    L8:
        return r3;
    }

    private static String a(String r2, String r3, String r4) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return "";
    L7:
        return String.format(r2, new Object[]{r3, r4});
    }

    private static void a(Context r4) {
        if (a != null) goto L12;
        a = r4.getApplicationContext();
        NotificationManager r5 = a();
        Boolean r0 = (Boolean) com.xiaomi.push.z.a(r5, "isSystemConditionProviderEnabled", new Object[]{"xmsf_fake_condition_provider_path"});
        m636a("fwk is support.init:" + r0);
        if (r0 == null) goto L7;
        boolean r1 = r0.booleanValue();
    L8:
        f691a = r1;
        if (r1 == false) goto L13;
        f689a = com.xiaomi.push.z.a(r5, "getService", new Object[0]);
        return;
    L13:
        return;
    L7:
        r1 = false;
        goto L8
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m636a(String r2) {
        com.xiaomi.channel.commonutils.logger.b.m189a("NMHelper:" + r2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m637a() {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L6;
        return false;
    L6:
        if (at.a(a).a(db.aZ.a(), true) == true) goto L9;
        return false;
    L9:
        return f691a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m638a(Context r0) {
        a(r0);
        return m637a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private StatusBarNotification[] m639a() {
        if (com.xiaomi.channel.commonutils.android.f.m180a(m641a()) == false) goto L13;
        Object r0 = com.xiaomi.push.z.a(f689a, "getActiveNotifications", new Object[]{m641a().getPackageName()});     // Catch: Throwable -> L8
        if ((r0 instanceof StatusBarNotification[]) == false) goto L14;
        return (StatusBarNotification[]) r0;
    L14:
        return null;
    L8:
        th = move-exception;
        m636a("getAllNotifications error " + th);
        return null;
    L13:
        return null;
    }

    private String b(String r3) {
        if (m637a() == false) goto L5;
        String r0 = "mipush|%s|%s";
    L7:
        return a(r0, this.f692a, r3);
    L5:
        r0 = "mipush_%s_%s";
        goto L7
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public NotificationChannel m640a(String r5) {
        NotificationChannel r0 = null;
    L15:
        e = move-exception;
        m636a("getNotificationChannel error" + e);
    L17:
        return r0;
    L4:
        if (m637a() == false) goto L14;
        List<NotificationChannel> r1 = m644a();     // Catch: Exception -> L15
        if (r1 == null) goto L18;
        Iterator<NotificationChannel> r2 = r1.iterator();     // Catch: Exception -> L15
    L9:
        if (r2.hasNext() == false) goto L18;
        NotificationChannel r3 = r2.next();     // Catch: Exception -> L15
        if (r5.equals(d0.a(r3)) == false) goto L9;
        r0 = r3;
    L18:
        goto L17
    L14:
        r0 = androidx.browser.trusted.d.a(a(), r5);     // Catch: Exception -> L15
        goto L18
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Context m641a() {
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m642a() {
        return this.f692a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m643a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return b();
    L6:
        if (com.xiaomi.channel.commonutils.android.f.m180a(m641a()) == true) goto L8;
        return r2;
    L8:
        return b(r2);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    List<NotificationChannel> m644a() {
        String r0 = this.f692a;
        List<NotificationChannel> r1 = null;
    L25:
        e = move-exception;
        m636a("getNotificationChannels error " + e);
        return r1;
    L4:
        if (m637a() == false) goto L13;
        int r2 = a(r0);     // Catch: Exception -> L25
        if (r2 == (-1)) goto L12;
        Object r3 = f689a;     // Catch: Exception -> L25
        Object[] r5 = {r0, Integer.valueOf(r2), Boolean.FALSE};     // Catch: Exception -> L25
        String r4 = "mipush|%s|%s";
        r1 = (List) a(com.xiaomi.push.z.a(r3, "getNotificationChannelsForPackage", r5));     // Catch: Exception -> L25
    L15:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L35;
        if (r1 == null) goto L36;
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L25
        String r7 = a(r4, r0, "");     // Catch: Exception -> L25
        Iterator<NotificationChannel> r8 = r1.iterator();     // Catch: Exception -> L25
    L18:
        if (r8.hasNext() == false) goto L37;
        NotificationChannel r9 = r8.next();     // Catch: Exception -> L25
        if (d0.a(r9).startsWith(r7) == false) goto L18;
        r6.add(r9);     // Catch: Exception -> L25
        goto L18
    L37:
        return r6;
    L36:
        return r1;
    L35:
        return r1;
    L12:
        r4 = null;
        goto L15
    L13:
        r1 = q0.a(a());     // Catch: Exception -> L25
        r4 = "mipush_%s_%s";
        goto L15
    }

    public void a(int r13) {
        String r0 = this.f692a;
    L13:
        e = move-exception;
        m636a("cancel error" + e);
        return;
    L4:
        if (m637a() == false) goto L11;
        int r1 = com.xiaomi.channel.commonutils.android.c.a();     // Catch: Exception -> L13
        String r2 = m641a().getPackageName();     // Catch: Exception -> L13
        if (Build.VERSION.SDK_INT < 30) goto L9;
        com.xiaomi.push.z.b(f689a, "cancelNotificationWithTag", new Object[]{r0, r2, null, Integer.valueOf(r13), Integer.valueOf(r1)});     // Catch: Exception -> L13
    L10:
        m636a("cancel succ:" + r13);     // Catch: Exception -> L13
        return;
    L9:
        com.xiaomi.push.z.b(f689a, "cancelNotificationWithTag", new Object[]{r0, null, Integer.valueOf(r13), Integer.valueOf(r1)});     // Catch: Exception -> L13
        goto L10
    L11:
        a().cancel(r13);     // Catch: Exception -> L13
    }

    public void a(int r6, Notification r7) {
        String r0 = this.f692a;
        NotificationManager r1 = a();
        int r2 = Build.VERSION.SDK_INT;     // Catch: Exception -> L10
        if (m637a() == false) goto L8;
        r7.extras.putString("xmsf_target_package", r0);     // Catch: Exception -> L10
        if (r2 < 29) goto L8;
        p0.a(r1, r0, null, r6, r7);     // Catch: Exception -> L10
    L11:
        return;
    L8:
        r1.notify(r6, r7);     // Catch: Exception -> L10
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    void a(NotificationChannel r8) {
        String r0 = this.f692a;
    L10:
        e = move-exception;
        m636a("createNotificationChannel error" + e);
        return;
    L4:
        if (m637a() == false) goto L8;
        int r1 = a(r0);     // Catch: Exception -> L10
        if (r1 == (-1)) goto L13;
        com.xiaomi.push.z.b(f689a, "createNotificationChannelsForPackage", new Object[]{r0, Integer.valueOf(r1), a(Arrays.asList(new NotificationChannel[]{r8}))});     // Catch: Exception -> L10
    L13:
        return;
    L8:
        androidx.browser.trusted.c.a(a(), r8);     // Catch: Exception -> L10
        goto L13
    }

    void a(NotificationChannel r6, boolean r7) {
        String r0 = this.f692a;
        if (r7 == false) goto L7;
        int r8 = a(r0);     // Catch: Exception -> L9
        if (r8 == (-1)) goto L12;
        com.xiaomi.push.z.b(f689a, "updateNotificationChannelForPackage", new Object[]{r0, Integer.valueOf(r8), r6});     // Catch: Exception -> L9
    L12:
        return;
    L7:
        a(r6);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        m636a("updateNotificationChannel error " + e);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m645a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return false;
    L5:
        return r2.startsWith(b(""));
    }

    String b() {
        if (TextUtils.isEmpty(this.b) == false) goto L6;
        this.b = b("default");
    L6:
        return this.b;
    }

    String b(String r2, String r3) {
        if (m637a() == false) goto L6;
        return r2;
    L6:
        return r3;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m646b() {
        String r0 = this.f692a;
        NotificationManager r1 = a();
        ArrayList r2 = null;
        int r4 = 0;
        if (m637a() == false) goto L9;
        int r3 = com.xiaomi.channel.commonutils.android.c.a();     // Catch: Throwable -> L25
        if (r3 != (-1)) goto L35;
        return null;
    L35:
        return (List) a(com.xiaomi.push.z.a(f689a, "getAppActiveNotifications", new Object[]{r0, Integer.valueOf(r3)}));
    L9:
        if (Build.VERSION.SDK_INT < 23) goto L11;
        StatusBarNotification[] r5 = androidx.browser.trusted.a.a(r1);     // Catch: Throwable -> L25
    L12:
        if (r5 != null) goto L14;
        return null;
    L14:
        if (r5.length <= 0) goto L37;
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L25
        int r7 = r5.length;     // Catch: Throwable -> L23
    L17:
        if (r4 >= r7) goto L38;
        StatusBarNotification r8 = r5[r4];     // Catch: Throwable -> L23
        if (r0.equals(ar.c(r8.getNotification())) == false) goto L21;
        r6.add(r8);     // Catch: Throwable -> L23
    L21:
        r4 = r4 + 1;
        goto L17
    L38:
        return r6;
    L23:
        th = th;
        r2 = r6;
    L26:
        m636a("getActiveNotifications error " + th);
        return r2;
    L37:
        return null;
    L11:
        r5 = m639a();     // Catch: Throwable -> L25
    L25:
        th = th;
        goto L26
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f692a + "}";
    }
}
