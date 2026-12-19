package com.yy.hiyo;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String a;
    private static String b;
    private static String c;
    private static boolean d;

    /* JADX INFO: renamed from: com.yy.hiyo.a$a, reason: collision with other inner class name */
    class RunnableC1029a implements Runnable {
        final /* synthetic */ boolean a;

        RunnableC1029a(boolean r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            th = move-exception;
            m.d("FireBaseDomain", "asyncInitFirebaseApp failed : " + th.toString(), new Object[0]);
            return;
        L3:
            if (FirebaseApp.initializeApp(g.b) == null) goto L11;
            a.a(this.a);     // Catch: Throwable -> L6
            return;
        }
    }

    class b implements OnCompleteListener<Boolean> {
        final /* synthetic */ long a;
        final /* synthetic */ boolean b;

        b(long r1, boolean r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<Boolean> r10) {
            if (r10 != null) goto L5;
        L25:
            m.l("FireBaseDomain", "request error!", new Object[0]);
            if (this.b == false) goto L29;
            long r0 = SystemClock.uptimeMillis() - this.a;
            String r11 = "2";
        L28:
            i.S("FireBaseDomain", r0, r11);
            return;
        L29:
            a.c(true);
            return;
        L5:
            if (r10.isSuccessful() == false) goto L25;
            String r12 = FirebaseRemoteConfig.getInstance().getString("bossdomain");
            String r3 = FirebaseRemoteConfig.getInstance().getString("logindomainip");
            String r4 = FirebaseRemoteConfig.getInstance().getString("logindomain");
            String r5 = FirebaseRemoteConfig.getInstance().getString("global_domain");
            String r6 = FirebaseRemoteConfig.getInstance().getString("global_domain_backup");
            String r7 = FirebaseRemoteConfig.getInstance().getString("enable_global_domain");
            if (p1.G(r3) == false) goto L10;
            d1.y("key_login_ip", r3);
        L10:
            if (p1.G(r12) == false) goto L13;
            d1.y("key_boss_domain", r12);
        L13:
            if (p1.G(r4) == false) goto L16;
            d1.y("key_login_domain", r4);
        L16:
            if (p1.G(r7) == true) goto L31;
        L21:
            a.b();
            m.l("FireBaseDomain", "login:%s, loginip:%s, boss:%s", new Object[]{r4, r3, r12});
            boolean r13 = p1.G(r4);
            r0 = SystemClock.uptimeMillis() - this.a;
            if (r13 == false) goto L24;
            r11 = "0";
            goto L28
        L24:
            r11 = "1";
            goto L28
        L31:
            UriProvider.X1(Boolean.parseBoolean(r7), r5, r6);     // Catch: Exception -> L19
        L19:
            e = move-exception;
            m.c("FireBaseDomain", "updateGlobalUrl error", e, new Object[0]);
            goto L21
        }
    }

    class c implements UriProvider.a {
        c() {
        }

        @Override // com.yy.appbase.envsetting.uriprovider.UriProvider.a
        public void a() {
            a.b();
        }
    }

    static {
    }

    static /* synthetic */ void a(boolean r0) {
        f(r0);
    }

    static /* synthetic */ void b() {
        h();
    }

    static /* synthetic */ void c(boolean r0) {
        e(r0);
    }

    private static void d(boolean r1) {
        u.q(new RunnableC1029a(r1));
    }

    private static void e(boolean r4) {
        long r0 = SystemClock.uptimeMillis();
        FirebaseRemoteConfig.getInstance().fetchAndActivate().addOnCompleteListener(new b(r0, r4));
        h();
        UriProvider.V1(new c());
    }

    private static void f(boolean r3) {
    L7:
        e = move-exception;
        m.d("FireBaseDomain", "firebase app not init: " + e.toString(), new Object[0]);
        d(r3);
        return;
    L3:
        if (FirebaseApp.getInstance() == null) goto L5;
        e(r3);     // Catch: Exception -> L7
    L10:
        return;
    L5:
        d(r3);     // Catch: Exception -> L7
        goto L10
    }

    public static void g() {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        f(false);
    }

    private static void h() {
        if (com.yy.appbase.envsetting.a.j().h() == EnvSettingType.Product) goto L5;
        return;
    L5:
        String r0 = d1.p("key_login_domain", "");
        String r2 = d1.p("key_login_ip", "");
        String r1 = d1.p("key_boss_domain", "");
        if (p1.G(r0) == false) goto L9;
        b = r0;
        UriProvider.Y1(r0);
    L9:
        if (p1.G(r2) == false) goto L12;
        c = r2;
        UriProvider.Z1(b, r2);
    L12:
        if (p1.G(r1) == false) goto L15;
        a = r1;
        UriProvider.W1(r1);
        return;
    }
}
