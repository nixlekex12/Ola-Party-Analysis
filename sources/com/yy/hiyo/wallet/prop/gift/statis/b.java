package com.yy.hiyo.wallet.prop.gift.statis;

import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private static final Map<String, a> a = null;

    private static class a {
        String a;
        int b;
        int c;
        long d;
        String e;
        long f;
        Runnable g;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.statis.b$a$a, reason: collision with other inner class name */
        class RunnableC2523a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2523a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.e = "timeout with 30s";
                b.a().remove(this.a.a);
                b.b(this.a);
            }
        }

        public a(String r2, int r3, int r4, long r5) {
            this.g = new RunnableC2523a(this);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = SystemClock.uptimeMillis();
            u.r(this.g, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }

        long a() {
            return SystemClock.uptimeMillis() - this.f;
        }

        String b() {
            return String.valueOf(SystemClock.uptimeMillis() - this.f);
        }

        void c() {
            u.Z(this.g);
        }
    }

    static {
        a = new ConcurrentHashMap();
    }

    static /* synthetic */ Map a() {
        return a;
    }

    static /* synthetic */ void b(a r0) {
        e(r0);
    }

    private static StatisContent c() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "gift");
        return r0;
    }

    public static void d(boolean r0, int r1, String r2, long r3) {
        if (r0 == false) goto L4;
        r1 = 0;
    L4:
        i.I("giftlist/sdk/", r3, r1 + "");
    }

    private static void e(a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.c();
        String r0 = r4.b();
        StatisContent r1 = c();
        r1.f("ifield", r4.b);
        r1.f("ifieldtwo", r4.c);
        r1.h("sfield", String.valueOf(r4.d));
        r1.h("sfieldtwo", r0);
        r1.h("sfieldthree", r4.e);
        i.M(r1);
    }

    public static void f(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        a r5 = a.get(r3);
        if (r5 == null) goto L16;
        StringBuilder r0 = new StringBuilder("revenue/cmd/");
        if (PayUtils.y() == false) goto L12;
        String r1 = "huawei/";
    L10:
        r0.append(r1);
    L14:
        r0.append(r5.b);
        i.I(r0.toString(), p1.P(r5.b()), r4);
        return;
    L12:
        if (PayUtils.z() == false) goto L14;
        r1 = "xiaomi/";
        goto L10
    }

    private static void g(int r2, long r3, int r5) {
        if (r5 != 1) goto L5;
        r5 = 0;
    L5:
        StringBuilder r0 = new StringBuilder("revenue/result/cmd/");
        if (PayUtils.y() == false) goto L10;
        String r1 = "huawei/";
    L8:
        r0.append(r1);
    L12:
        r0.append(r2);
        i.I(r0.toString(), r3, "" + r5);
        return;
    L10:
        if (PayUtils.z() == false) goto L12;
        r1 = "xiaomi/";
        goto L8
    }

    public static void h(String r7, int r8, int r9, long r10) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return;
    L5:
        a r0 = new a(r7, r8, r9, r10);
        a.put(r7, r0);
    }

    public static void i(String r2, int r3, String r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        a r5 = a.remove(r2);
        if (r5 == null) goto L9;
        r5.e = r4;
        g(r5.b, r5.a(), r3);
        e(r5);
        return;
    }
}
