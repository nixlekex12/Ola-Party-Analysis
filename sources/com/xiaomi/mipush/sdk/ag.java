package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.cz;
import com.xiaomi.push.da;
import com.xiaomi.push.db;
import com.xiaomi.push.df;
import com.xiaomi.push.di;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.ea;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ag {
    private static ag a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f45a = null;
    private static boolean b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f46a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f47a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Intent f48a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f49a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f50a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Integer f51a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f52a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f53a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f54a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f55b;
    private boolean c;

    static class a<T extends ef<T, ?>> {
        cz a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        T f56a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f57a;

        a() {
        }
    }

    static {
        f45a = new ArrayList();
    }

    private ag(Context r3) {
        this.f53a = new ArrayList();
        this.c = false;
        this.f55b = null;
        this.f48a = null;
        this.f51a = null;
        this.f47a = r3.getApplicationContext();
        this.f52a = null;
        this.f54a = m219c();
        b = m220d();
        this.f49a = new ah(this, Looper.getMainLooper());
        if (com.xiaomi.channel.commonutils.android.f.m180a(r3) == false) goto L5;
        com.xiaomi.push.service.i.a(new ai(this));
    L5:
        Intent r4 = b();
        if (r4 == null) goto L9;
        m218a(r4);
        return;
    }

    private synchronized int a() {
        monitor-enter(this);
        int r0 = this.f47a.getSharedPreferences("mipush_extra", 0).getInt("service_boot_mode", -1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ Context a(ag r0) {
        return r0.f47a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private Intent m213a() {
        if (m224a() == false) goto L9;
        if ("com.xiaomi.xmsf".equals(this.f47a.getPackageName()) == true) goto L9;
        return d();
    L9:
        return e();
    }

    private Message a(Intent r3) {
        Message r0 = Message.obtain();
        r0.what = 17;
        r0.obj = r3;
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ Messenger m214a(ag r0) {
        return r0.f50a;
    }

    static /* synthetic */ Messenger a(ag r0, Messenger r1) {
        r0.f50a = r1;
        return r1;
    }

    public static synchronized ag a(Context r2) {
        monitor-enter(ag.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new ag(r2);     // Catch: Throwable -> L10
    L7:
        ag r3 = a;     // Catch: Throwable -> L10
        monitor-exit(ag.class);
        return r3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ Integer m215a(ag r0) {
        return r0.f51a;
    }

    static /* synthetic */ Integer a(ag r0, Integer r1) {
        r0.f51a = r1;
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m216a() {
        String r0 = this.f55b;
        if (r0 == null) goto L12;
        return r0;
    L12:
        if (this.f47a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode < 106) goto L9;
        this.f55b = "com.xiaomi.push.service.XMPushService";     // Catch: Exception -> L11
        return "com.xiaomi.push.service.XMPushService";
    L9:
        this.f55b = "com.xiaomi.xmsf.push.service.XMPushService";
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ List m217a(ag r0) {
        return r0.f53a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m218a(Intent r3) {
    L12:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    L3:
        if (a("startServiceSafely") == false) goto L6;
        return;
    L6:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L8;
    L10:
        this.f47a.startService(r3);     // Catch: Exception -> L12
    L15:
        return;
    L8:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        c(r3);     // Catch: Exception -> L12
        goto L15
    }

    static /* synthetic */ void a(ag r0, String r1, am r2, boolean r3, HashMap r4) {
        r0.a(r1, r2, r3, r4);
    }

    private void a(String r12, am r13, boolean r14, HashMap<String, String> r15) {
        if (com.xiaomi.mipush.sdk.a.m195a(this.f47a).m202b() == true) goto L5;
        return;
    L5:
        if (com.xiaomi.push.y.m704a(this.f47a) == false) goto L51;
        dt r0 = new dt();
        r0.a(true);
        Intent r2 = m213a();
        if (TextUtils.isEmpty(r12) == false) goto L21;
        r12 = aw.a();
        r0.a(r12);
        if (r14 == false) goto L12;
        dt r3 = new dt(r12, true);
    L14:
        monitor-enter(x.class);
        x.a(this.f47a).m244a(r12);     // Catch: Throwable -> L18
        monitor-exit(x.class);     // Catch: Throwable -> L18
    L24:
        dt r6 = r3;
    L27:
        switch(al.a[r13.ordinal()]) {
            case 1: goto L36;
            case 2: goto L32;
            case 3: goto L29;
            case 4: goto L29;
            case 5: goto L29;
            case 6: goto L29;
            default: goto L41;
        };
    L29:
        r0.c(df.N.f298a);
        if (r15 == null) goto L41;
        r0.a(r15);
        goto L41
    L32:
        df r4 = df.F;
        r0.c(r4.f298a);
        r6.c(r4.f298a);
        if (r15 == null) goto L35;
        r0.a(r15);
        r6.a(r15);
    L35:
        String r16 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
    L40:
        r2.setAction(r16);
        goto L41
    L36:
        df r5 = df.E;
        r0.c(r5.f298a);
        r6.c(r5.f298a);
        if (r15 == null) goto L39;
        r0.a(r15);
        r6.a(r15);
    L39:
        r16 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
    L41:
        com.xiaomi.channel.commonutils.logger.b.e("type:" + r13 + ", " + r12);
        r0.b(com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r0.d(this.f47a.getPackageName());
        cz r7 = cz.i;
        a(r0, r7, false, null);
        if (r14 == false) goto L46;
        r6.b(com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r6.d(this.f47a.getPackageName());
        Context r8 = this.f47a;
        byte[] r17 = ee.a(aa.a(r8, r6, r7, false, r8.getPackageName(), com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a()));
        if (r17 == null) goto L46;
        r2.putExtra("mipush_payload", r17);
        r2.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        r2.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r2.putExtra("mipush_app_token", com.xiaomi.mipush.sdk.a.m195a(this.f47a).b());
        b(r2);
    L46:
        Message r18 = Message.obtain();
        r18.what = 19;
        int r19 = r13.ordinal();
        r18.obj = r12;
        r18.arg1 = r19;
        this.f49a.sendMessageDelayed(r18, 5000);
        return;
    L18:
        th = move-exception;
        throw th;
    L12:
        r3 = null;
        goto L14
    L21:
        r0.a(r12);
        if (r14 == false) goto L25;
        r3 = new dt(r12, true);
        goto L24
    L25:
        r6 = null;
        goto L27
    }

    static /* synthetic */ boolean a(ag r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    private Intent b() {
        if ("com.xiaomi.xmsf".equals(this.f47a.getPackageName()) == false) goto L5;
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    L5:
        return c();
    }

    private void b(Intent r6) {
        if (a("callService") == false) goto L5;
        return;
    L5:
        at r0 = at.a(this.f47a);
        int r1 = db.T.a();
        da r2 = da.a;
        int r3 = r0.a(r1, r2.a());
        int r4 = a();
        da r5 = da.b;
        if (r3 == r5.a()) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r7 == false) goto L13;
        int r8 = r5.a();
    L14:
        if (r8 == r4) goto L16;
        m225a(r8);
    L16:
        if (r7 == false) goto L18;
        c(r6);
        return;
    L18:
        m218a(r6);
        return;
    L13:
        r8 = r2.a();
        goto L14
    L8:
        if (b == false) goto L10;
        r7 = true;
        goto L11
    }

    private Intent c() {
        if (m224a() == false) goto L6;
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui channel");
        return d();
    L6:
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private synchronized void c(int r4) {
        monitor-enter(this);
        this.f47a.getSharedPreferences("mipush_extra", 0).edit().putInt("service_boot_mode", r4).commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized void c(Intent r4) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (a("bindServiceSafely") == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (this.c == false) goto L16;
        Message r5 = a(r4);     // Catch: Throwable -> L25
        if (this.f53a.size() < 50) goto L12;
        this.f53a.remove(0);     // Catch: Throwable -> L25
    L12:
        this.f53a.add(r5);     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L16:
        if (this.f50a != null) goto L18;
        this.f47a.bindService(r4, new ak(this), 1);     // Catch: Throwable -> L25
        this.c = true;     // Catch: Throwable -> L25
        this.f53a.clear();     // Catch: Throwable -> L25
        Message r6 = a(r4);     // Catch: Throwable -> L25
        this.f53a.add(r6);     // Catch: Throwable -> L25
    L23:
        monitor-exit(this);
        return;
    L18:
        Message r7 = a(r4);     // Catch: Throwable -> L25
        this.f50a.send(r7);     // Catch: RemoteException -> L21 Throwable -> L25
    L22:
        this.f50a = null;     // Catch: Throwable -> L25
        this.c = false;     // Catch: Throwable -> L25
        goto L23
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m219c() {
        PackageInfo r0 = this.f47a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);     // Catch: Throwable -> L12
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.versionCode >= 105) goto L10;
        return false;
    L10:
        return true;
    L12:
        return false;
    }

    private Intent d() {
        Intent r0 = new Intent();
        String r1 = this.f47a.getPackageName();
        r0.setPackage("com.xiaomi.xmsf");
        r0.setClassName("com.xiaomi.xmsf", m216a());
        r0.putExtra("mipush_app_package", r1);
        g();
        return r0;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m220d() {
        if (m224a() == true) goto L12;
    L10:
        return true;
    L12:
        if (this.f47a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode < 108) goto L8;
        return true;
    L8:
        return false;
    }

    private Intent e() {
        Intent r0 = new Intent();
        String r1 = this.f47a.getPackageName();
        h();
        r0.setComponent(new ComponentName(this.f47a, "com.xiaomi.push.service.XMPushService"));
        r0.putExtra("mipush_app_package", r1);
        return r0;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m221e() {
        String r0 = this.f47a.getPackageName();
        if (r0.contains("miui") == false) goto L5;
        return true;
    L5:
        if (r0.contains("xiaomi") == false) goto L8;
        return true;
    L8:
        if ((this.f47a.getApplicationInfo().flags & 1) != 0) goto L14;
        return false;
    L14:
        return true;
    }

    private void f() {
        this.f46a = SystemClock.elapsedRealtime();
    }

    private void g() {
        PackageManager r0 = this.f47a.getPackageManager();     // Catch: Throwable -> L7
        ComponentName r1 = new ComponentName(this.f47a, "com.xiaomi.push.service.XMPushService");     // Catch: Throwable -> L7
        if (r0.getComponentEnabledSetting(r1) != 2) goto L5;
        return;
    L5:
        r0.setComponentEnabledSetting(r1, 2, 1);     // Catch: Throwable -> L7
        return;
    }

    private void h() {
        PackageManager r0 = this.f47a.getPackageManager();     // Catch: Throwable -> L7
        ComponentName r1 = new ComponentName(this.f47a, "com.xiaomi.push.service.XMPushService");     // Catch: Throwable -> L7
        if (r0.getComponentEnabledSetting(r1) != 1) goto L5;
        return;
    L5:
        r0.setComponentEnabledSetting(r1, 1, 1);     // Catch: Throwable -> L7
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m222a() {
        return this.f46a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m223a() {
        m218a(m213a());
    }

    public void a(int r2) {
        a(r2, 0);
    }

    void a(int r4, int r5) {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        r0.putExtra(bd.C, this.f47a.getPackageName());
        r0.putExtra(bd.D, r4);
        r0.putExtra(bd.E, r5);
        b(r0);
    }

    void a(int r3, String r4) {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.thirdparty");
        r0.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", r3);
        r0.putExtra("com.xiaomi.mipush.thirdparty_DESC", r4);
        m218a(r0);
    }

    public final void a(du r4, boolean r5, boolean r6) {
        this.f48a = null;
        com.xiaomi.mipush.sdk.a r0 = com.xiaomi.mipush.sdk.a.m195a(this.f47a);
        r0.f35a = r4.a();
        Intent r1 = m213a();
        byte[] r7 = ee.a(aa.a(this.f47a, r4, cz.a));
        if (r7 != null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("register fail, because msgBytes is null.");
        return;
    L6:
        r1.setAction("com.xiaomi.mipush.REGISTER_APP");
        r1.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r1.putExtra("mipush_payload", r7);
        r1.putExtra("mipush_session", this.f52a);
        r1.putExtra("mipush_env_chanage", r5);
        r1.putExtra("mipush_env_type", com.xiaomi.mipush.sdk.a.m195a(this.f47a).a());
        r1.putExtra("mipush_region_change", r6);
        if (com.xiaomi.push.y.m704a(this.f47a) == true) goto L9;
    L11:
        this.f48a = r1;
        return;
    L9:
        if (m227b() == false) goto L11;
        f();
        b(r1);
    }

    public final void a(ea r4) {
        byte[] r5 = ee.a(aa.a(this.f47a, r4, cz.b));
        if (r5 != null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("unregister fail, because msgBytes is null.");
        return;
    L6:
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        r0.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r0.putExtra("mipush_payload", r5);
        b(r0);
    }

    public final <T extends ef<T, ?>> void a(T r2, cz r3, di r4) {
        a(r2, r3, !r3.equals(cz.a), r4);
    }

    public <T extends ef<T, ?>> void a(T r2, cz r3, boolean r4) {
        a r0 = new a();
        r0.f56a = r2;
        r0.a = r3;
        r0.f57a = r4;
        ArrayList<a> r5 = f45a;
        monitor-enter(r5);
        r5.add(r0);     // Catch: Throwable -> L9
        if (r5.size() <= 10) goto L7;
        r5.remove(0);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final <T extends ef<T, ?>> void a(T r8, cz r9, boolean r10, di r11) {
        a(r8, r9, r10, true, r11, true);
    }

    public final <T extends ef<T, ?>> void a(T r8, cz r9, boolean r10, di r11, boolean r12) {
        a(r8, r9, r10, true, r11, r12);
    }

    public final <T extends ef<T, ?>> void a(T r11, cz r12, boolean r13, boolean r14, di r15, boolean r16) {
        a(r11, r12, r13, r14, r15, r16, this.f47a.getPackageName(), com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
    }

    public final <T extends ef<T, ?>> void a(T r11, cz r12, boolean r13, boolean r14, di r15, boolean r16, String r17, String r18) {
        a(r11, r12, r13, r14, r15, r16, r17, r18, true);
    }

    public final <T extends ef<T, ?>> void a(T r12, cz r13, boolean r14, boolean r15, di r16, boolean r17, String r18, String r19, boolean r20) {
        a(r12, r13, r14, r15, r16, r17, r18, r19, r20, true);
    }

    public final <T extends ef<T, ?>> void a(T r10, cz r11, boolean r12, boolean r13, di r14, boolean r15, String r16, String r17, boolean r18, boolean r19) {
        if (r19 == true) goto L5;
    L9:
        if (r18 == false) goto L11;
        dq r2 = aa.a(this.f47a, r10, r11, r12, r16, r17);
    L12:
        if (r14 == null) goto L14;
        r2.a(r14);
    L14:
        byte[] r1 = ee.a(r2);
        if (r1 != null) goto L18;
        com.xiaomi.channel.commonutils.logger.b.m189a("send message fail, because msgBytes is null.");
        return;
    L18:
        Intent r3 = m213a();
        r3.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        r3.putExtra("mipush_payload", r1);
        r3.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", r15);
        b(r3);
        return;
    L11:
        r2 = aa.b(this.f47a, r10, r11, r12, r16, r17);
        goto L12
    L5:
        if (com.xiaomi.mipush.sdk.a.m195a(this.f47a).m204c() == true) goto L9;
        if (r13 == false) goto L8;
        a(r10, r11, r12);
        return;
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("drop the message before initialization.");
    }

    public final void a(String r3, am r4, c r5) {
        x.a(this.f47a).a(r4, "syncing");
        a(r3, r4, false, g.m234a(this.f47a, r5));
    }

    public void a(String r4, String r5) {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        r0.putExtra(bd.C, this.f47a.getPackageName());
        r0.putExtra(bd.I, r4);
        r0.putExtra(bd.f862J, r5);
        b(r0);
    }

    public final void a(boolean r2) {
        a(r2, null);
    }

    public final void a(boolean r6, String r7) {
        if (r6 == false) goto L5;
        x r8 = x.a(this.f47a);
        am r4 = am.a;
        r8.a(r4, "syncing");
        x r9 = x.a(this.f47a);
        am r3 = am.b;
    L6:
        r9.a(r3, "");
        a(r7, r4, true, null);
        return;
    L5:
        x r10 = x.a(this.f47a);
        r4 = am.b;
        r10.a(r4, "syncing");
        r9 = x.a(this.f47a);
        r3 = am.a;
        goto L6
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m224a() {
        if (this.f54a == true) goto L5;
    L7:
        return false;
    L5:
        if (1 != com.xiaomi.mipush.sdk.a.m195a(this.f47a).a()) goto L7;
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m225a(int r5) {
        if (com.xiaomi.mipush.sdk.a.m195a(this.f47a).m202b() == true) goto L5;
        return false;
    L5:
        c(r5);
        dt r0 = new dt();
        r0.a(aw.a());
        r0.b(com.xiaomi.mipush.sdk.a.m195a(this.f47a).m196a());
        r0.d(this.f47a.getPackageName());
        r0.c(df.G.f298a);
        HashMap r2 = new HashMap();
        r0.f435a = r2;
        r2.put("boot_mode", r5 + "");
        a(this.f47a).a(r0, cz.i, false, null);
        return true;
    }

    public boolean a(String r3) {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L5;
        return false;
    L5:
        if (this.f54a == true) goto L10;
        com.xiaomi.channel.commonutils.logger.b.d("Error,Missing XMSF application in MIUI system. The calling method [" + r3 + "] was rejected by mipush service.");
        return true;
    L10:
        return false;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m226b() {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        b(r0);
    }

    public void b(int r5) {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        r0.putExtra(bd.C, this.f47a.getPackageName());
        r0.putExtra(bd.F, r5);
        r0.putExtra(bd.H, com.xiaomi.push.ac.b(this.f47a.getPackageName() + r5));
        b(r0);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m227b() {
        if (m224a() == true) goto L5;
        return true;
    L5:
        if (m221e() == true) goto L7;
        return true;
    L7:
        if (this.f51a != null) goto L12;
        Integer r0 = Integer.valueOf(bf.a(this.f47a).a());
        this.f51a = r0;
        if (r0.intValue() != 0) goto L12;
        aj r1 = new aj(this, new Handler(Looper.getMainLooper()));
        this.f47a.getContentResolver().registerContentObserver(bf.a(this.f47a).m659a(), false, r1);
    L12:
        if (this.f51a.intValue() != 0) goto L18;
        return false;
    L18:
        return true;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m228c() {
        if (this.f48a == null) goto L6;
        f();
        b(this.f48a);
        this.f48a = null;
        return;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m229d() {
        ArrayList<a> r0 = f45a;
        monitor-enter(r0);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L7;
        boolean r1 = true;
    L8:
        Iterator<a> r2 = r0.iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L16;
        a r3 = r2.next();     // Catch: Throwable -> L19
        a(r3.f56a, r3.a, r3.f57a, false, null, true);     // Catch: Throwable -> L19
        if (r1 == true) goto L10;
        Thread.sleep(100);     // Catch: InterruptedException -> L22 Throwable -> L19
        goto L10
    L16:
        f45a.clear();     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L7:
        r1 = false;
        goto L8
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m230e() {
        Intent r0 = m213a();
        r0.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        r0.putExtra(bd.C, this.f47a.getPackageName());
        r0.putExtra(bd.H, com.xiaomi.push.ac.b(this.f47a.getPackageName()));
        b(r0);
    }
}
