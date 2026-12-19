package com.yy.hiyo.moduleloader.wrapper;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.facebook.w;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.threadpool.ExecutorTypeEnum;
import com.yy.base.taskexecutor.threadpool.ThreadPoolManager;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.socialplatformbase.callback.o;
import com.yy.socialplatformbase.callback.p;
import com.yy.socialplatformbase.callback.r;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public class g {
    public static o a;
    private static final Object b = null;
    private static WeakReference<Activity> c;

    class a implements p {

        /* JADX INFO: renamed from: com.yy.hiyo.moduleloader.wrapper.g$a$a, reason: collision with other inner class name */
        class C2175a extends u.i {
            final /* synthetic */ Throwable a;
            final /* synthetic */ a b;

            C2175a(a r1, Throwable r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Throwable r0 = this.a;
                if (r0 == null) goto L5;
                String r1 = r0.getMessage();
            L6:
                if (r1 != null) goto L8;
            L10:
                StatisContent r2 = new StatisContent();
                r2.h("act", "hagoperf");
                r2.g("sfield", com.yy.appbase.account.b.n());
                r2.h("sfieldtwo", r1);
                r2.h("perftype", "googlead");
                com.yy.yylite.commonbase.hiido.i.M(r2);
                return;
            L8:
                if (r1.length() <= 150) goto L10;
                r1 = r1.substring(0, 150);
                goto L10
            L5:
                r1 = "";
                goto L6
            }
        }

        a() {
        }

        @Override // com.yy.socialplatformbase.callback.p
        public void a(int r3, Throwable r4) {
            u.r(new C2175a(this, r4), 3000);
        }
    }

    static {
        b = new Object();
    }

    public static /* synthetic */ void a(Application r0, com.yy.appbase.appsflyer.a r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void b(Runnable r0) {
        j(r0);
    }

    private static boolean c() {
        if (d1.q() == true) goto L5;
        return false;
    L5:
        return d1.g("int_social_module_async", true);
    }

    public static void d(Application r1) {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.isInAdsProcess(r1);
        return;
    }

    public static void e(Application r3) {
    L11:
        e = move-exception;
        m.l("StartUpBridge", "Failed to auto initialize the Facebook SDK", new Object[]{e});
    L13:
        g();
        return;
    L4:
        if (w.H() == false) goto L7;
        return;
    L7:
        if (d1.g("key_set_fb_executor", true) == false) goto L9;
        w.Y(ThreadPoolManager.m().p(ExecutorTypeEnum.NORMAL_EXECUTOR.getType()));     // Catch: Exception -> L11
    L9:
        w.O(r3);     // Catch: Exception -> L11
        goto L13
    }

    public static void f() {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.initAudienceNetwork();
        return;
    }

    private static void g() {
        if (a != null) goto L14;
        Object r0 = b;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = com.yy.hiyo.moduleloader.p.b().e();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    }

    private static void h(final Runnable r3) {
        if (a == null) goto L5;
    L10:
        r3.run();
        return;
    L5:
        if (u.O() == true) goto L7;
    L9:
        m.l("SocialPlatformWrapper", "sync initSocialPlatformModule", new Object[0]);
        g();
        goto L10
    L7:
        if (c() == false) goto L9;
        m.l("SocialPlatformWrapper", "async initSocialPlatformModule", new Object[0]);
        u.q(new f(r3));
    }

    public static void i(final Application r1, final com.yy.appbase.appsflyer.a r2) {
        h(new e(r1, r2));
    }

    private static /* synthetic */ void j(Runnable r0) {
        g();
        u.W(r0);
    }

    private static /* synthetic */ void k(Application r2, com.yy.appbase.appsflyer.a r3) {
        if (a == null) goto L5;
        k r0 = k.a;
        r r1 = a.getThirdTrackHandler();
    L6:
        r0.m(r2, r3, r1);
        com.yy.appbase.thirdreport.h r4 = com.yy.appbase.thirdreport.h.a;
        r4.l(k.a);
        WeakReference<Activity> r5 = c;
        if (r5 == null) goto L14;
        Activity r6 = r5.get();
        if (r6 != null) goto L11;
        r6 = com.yy.base.startup.a.g().c();
    L11:
        if (r6 == null) goto L15;
        r4.m(r6);
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r0 = k.a;
        r1 = null;
        goto L6
    }

    public static void l(int r1, int r2, Intent r3) {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.onActivityResult(r1, r2, r3);
        return;
    }

    public static void m(FragmentActivity r2) {
        c = new WeakReference(r2);
        g();
        o r0 = a;
        if (r0 == null) goto L5;
        r0.init(r2, new a());
        return;
    L5:
        com.yy.hiyo.moduleloader.fakeModules.socialplatform.a.a(r2);
    }

    public static void n() {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.onActivityCreate();
        return;
    }

    public static void o() {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.onAppDestroy();
        return;
    }

    public static void p() {
        o r0 = a;
        if (r0 == null) goto L6;
        r0.preInitSdk();
        return;
    }
}
