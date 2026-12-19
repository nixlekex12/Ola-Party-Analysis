package com.yy.appbase.abtest;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.abtest.StateCode;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.HiidoStatisInit;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements t {
    private static volatile boolean j;
    private static volatile boolean k;
    private int a;
    private boolean b;
    private HashMap<String, i> c;
    private CopyOnWriteArraySet<String> d;
    private long f;
    private com.yy.base.taskexecutor.j g;
    private final Runnable h;
    List<Runnable> i;

    class a implements Runnable {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.appbase.abtest.b$a$a, reason: collision with other inner class name */
        class C0727a implements Function0<Void> {
            final /* synthetic */ a a;

            /* JADX INFO: renamed from: com.yy.appbase.abtest.b$a$a$a, reason: collision with other inner class name */
            class RunnableC0728a implements Runnable {
                final /* synthetic */ C0727a a;

                /* JADX INFO: renamed from: com.yy.appbase.abtest.b$a$a$a$a, reason: collision with other inner class name */
                class C0729a implements com.yy.abtest.c {
                    final /* synthetic */ i a;
                    final /* synthetic */ RunnableC0728a b;

                    /* JADX INFO: renamed from: com.yy.appbase.abtest.b$a$a$a$a$a, reason: collision with other inner class name */
                    class RunnableC0730a implements Runnable {
                        final /* synthetic */ JSONObject a;
                        final /* synthetic */ int b;
                        final /* synthetic */ C0729a c;

                        RunnableC0730a(C0729a r1, JSONObject r2, int r3) {
                            this.c = r1;
                            this.a = r2;
                            this.b = r3;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            C0729a r0 = this.c;
                            b.c(r0.b.a.a.a, r0.a, this.a, this.b);
                        }
                    }

                    C0729a(RunnableC0728a r1, i r2) {
                        this.b = r1;
                        this.a = r2;
                    }

                    @Override // com.yy.abtest.c
                    public void a(JSONObject r3, int r4) {
                        b.e(this.b.a.a.a).execute(new RunnableC0730a(this, r3, r4), 0);
                    }
                }

                RunnableC0728a(C0727a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
                    return;
                L5:
                    if (b.n(this.a.a.a) != null) goto L7;
                    return;
                L7:
                    Iterator r0 = b.n(this.a.a.a).entrySet().iterator();
                L9:
                    if (r0.hasNext() == false) goto L19;
                    Map.Entry r1 = (Map.Entry) r0.next();
                    i r2 = (i) r1.getValue();
                    if (r2.b == true) goto L9;
                    String r3 = (String) r1.getKey();
                    com.yy.abtest.i.a().d(r3, new C0729a(this, r2), 5000);
                    goto L9
                }
            }

            C0727a(a r1) {
                this.a = r1;
            }

            public Void a() {
                b.m(this.a.a);
                b.e(this.a.a).execute(new RunnableC0728a(this), 5000);
                return null;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Void invoke() {
                return a();
            }
        }

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = SystemUtils.e();
            if (TextUtils.isEmpty(r0) == true) goto L5;
        L8:
            if (r0 != null) goto L10;
            r0 = "";
        L10:
            com.yy.abtest.g r1 = com.yy.abtest.i.a().config();
            r1.b(new AbTestHttpDelegate());
            r1.a(new h(null));
            r1.g(com.yy.appbase.envsetting.a.j().b());
            r1.c(true);
            r1.setAreaCode(r0);
            r1.e(VersionUtils.g());
            r1.f(2);
            if (b.h(this.a, d1.m("4c41dd1dcb783cde006fcb9744e11455")) <= 0) goto L13;
            r1.d(b.g(this.a));
        L13:
            EnvSettingType r2 = com.yy.appbase.envsetting.a.j().h();
            if (r2 != EnvSettingType.Test) goto L16;
        L19:
            String r3 = "https://test-iab.ihago.net/api/experiment";
        L20:
            r1.setUrl(d1.p("ab_test_host", r3));
            String r4 = BackupHostConfig.h("AbTest");
            if (p1.G(r4) == false) goto L23;
            r1.setUrl(r4);
        L23:
            com.yy.base.logger.m.l("ABTestManager", "mInitRunnable uid: %d", new Object[]{Long.valueOf(b.g(this.a))});
            b.i(false);
            com.yy.abtest.i.a().b(com.yy.base.g.b, HiidoStatisInit.INSTANCE.getHiidoAppkey(), "yym-hago-and");
            b.j(true);
            b.k(this.a);
            if (com.yy.hiyo.apm.b.a() == false) goto L26;
            b.l(this.a, null);
            return;
        L26:
            b.l(this.a, new C0727a(this));
            return;
        L16:
            if (r2 == EnvSettingType.Dev) goto L19;
            r3 = "https://iab.ihago.net/api/experiment";
            goto L20
        L5:
            if (b.b(this.a) >= 3) goto L8;
            b.d(this.a);
            u.Z(this);
            u.r(this, 1000);
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.abtest.b$b, reason: collision with other inner class name */
    class C0731b implements n {
        final /* synthetic */ b a;

        C0731b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.abtest.n
        public void a() {
            b.f(this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Set a;
        final /* synthetic */ Function0 b;
        final /* synthetic */ b c;

        class a implements com.yy.abtest.a {
            final /* synthetic */ i a;
            final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.yy.appbase.abtest.b$c$a$a, reason: collision with other inner class name */
            class RunnableC0732a implements Runnable {
                final /* synthetic */ JSONObject a;
                final /* synthetic */ int b;
                final /* synthetic */ a c;

                RunnableC0732a(a r1, JSONObject r2, int r3) {
                    this.c = r1;
                    this.a = r2;
                    this.b = r3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.c;
                    b.c(r0.b.c, r0.a, this.a, this.b);
                }
            }

            a(c r1, i r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.abtest.a
            public void a(JSONObject r3, int r4) {
                b.e(this.b.c).execute(new RunnableC0732a(this, r3, r4), 0);
            }
        }

        c(b r1, Set r2, Function0 r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.n(this.c) != null) goto L5;
            b.o(this.c, new HashMap(50));
        L5:
            Iterator r0 = this.a.iterator();
        L7:
            if (r0.hasNext() == false) goto L12;
            ABConfig<com.yy.appbase.abtest.i> r1 = (ABConfig) r0.next();
            String r2 = r1.getTestId();
            i r3 = (i) b.n(this.c).get(r2);
            if (r3 == null) goto L10;
            r3.b = false;
            goto L7
        L10:
            i r4 = new i(null);
            r4.a = r1;
            r4.b = false;
            a r5 = new a(this, r4);
            r4.d = r5;
            b.n(this.c).put(r2, r4);
            com.yy.abtest.i.a().e(r2, r5);
            goto L7
        L12:
            Function0 r6 = this.b;
            if (r6 == null) goto L22;
            r6.invoke();
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.m(this.a);
            if (b.n(this.a) == null) goto L10;
            Iterator r0 = b.n(this.a).entrySet().iterator();
        L6:
            if (r0.hasNext() == false) goto L10;
            if (((i) ((Map.Entry) r0.next()).getValue()).b == true) goto L6;
            boolean r1 = true;
        L11:
            if (r1 == false) goto L17;
            com.yy.abtest.i.a().config().apply();
            return;
        L17:
            return;
        L10:
            r1 = false;
            goto L11
        }
    }

    class e implements Function0<Void> {
        final /* synthetic */ long a;
        final /* synthetic */ b b;

        e(b r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        public Void a() {
            String r0 = SystemUtils.e();
            if (r0 != null) goto L5;
            r0 = "";
        L5:
            com.yy.abtest.i.a().config().setAreaCode(r0);
            com.yy.abtest.i.a().config().d(this.a);
            com.yy.abtest.i.a().config().apply();
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Void invoke() {
            return a();
        }
    }

    class f implements Runnable {
        String a;
        l b;
        final /* synthetic */ String c;
        final /* synthetic */ l d;
        final /* synthetic */ b f;

        f(b r1, String r2, l r3) {
            this.f = r1;
            this.c = r2;
            this.d = r3;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f.q(this.a, this.b);
        }
    }

    class g implements com.yy.abtest.c {
        final /* synthetic */ l a;
        final /* synthetic */ b b;

        g(b r1, l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.abtest.c
        public void a(JSONObject r2, int r3) {
            l r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }
    }

    private static class h implements com.yy.abtest.h {
        private h() {
        }

        /* synthetic */ h(a r1) {
            this();
        }

        @Override // com.yy.abtest.h
        public void debug(String r1, String r2) {
        }

        @Override // com.yy.abtest.h
        public void error(String r2, String r3) {
            com.yy.base.logger.m.d(r2, r3, new Object[0]);
        }

        @Override // com.yy.abtest.h
        public void info(String r2, String r3) {
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.l(r2, r3, new Object[0]);
            return;
        }

        @Override // com.yy.abtest.h
        public void warn(String r2, String r3) {
            com.yy.base.logger.m.w(r2, r3, new Object[0]);
        }
    }

    private static class i {
        public ABConfig<com.yy.appbase.abtest.i> a;
        public boolean b;
        public boolean c;
        public com.yy.abtest.a d;

        private i() {
            this.c = true;
        }

        /* synthetic */ i(a r1) {
            this();
        }
    }

    private static class j {
        static b a;

        static {
            a = new b(null);
        }
    }

    static {
    }

    private b() {
        this.g = u.m(false, false);
        this.h = new a(this);
        this.i = new CopyOnWriteArrayList();
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static /* synthetic */ void a(b r0) {
        r0.v();
    }

    static /* synthetic */ int b(b r0) {
        return r0.a;
    }

    static /* synthetic */ void c(b r0, i r1, JSONObject r2, int r3) {
        r0.r(r1, r2, r3);
    }

    static /* synthetic */ int d(b r2) {
        int r0 = r2.a;
        r2.a = r0 + 1;
        return r0;
    }

    static /* synthetic */ com.yy.base.taskexecutor.j e(b r0) {
        return r0.g;
    }

    static /* synthetic */ void f(b r0) {
        r0.u();
    }

    static /* synthetic */ long g(b r2) {
        return r2.f;
    }

    static /* synthetic */ long h(b r0, long r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ boolean i(boolean r0) {
        k = r0;
        return r0;
    }

    static /* synthetic */ boolean j(boolean r0) {
        j = r0;
        return r0;
    }

    static /* synthetic */ void k(b r0) {
        r0.w();
    }

    static /* synthetic */ void l(b r0, Function0 r1) {
        r0.z(r1);
    }

    static /* synthetic */ void m(b r0) {
        r0.p();
    }

    static /* synthetic */ HashMap n(b r0) {
        return r0.c;
    }

    static /* synthetic */ HashMap o(b r0, HashMap r1) {
        r0.c = r1;
        return r1;
    }

    private void p() {
        if (j == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.r.f(this.d) == true) goto L12;
        Iterator<String> r0 = this.d.iterator();
    L8:
        if (r0.hasNext() == false) goto L13;
        String r1 = r0.next();
        this.d = new CopyOnWriteArraySet();
        x(r1);
        goto L8
    L13:
        return;
    }

    private void r(@Nullable i r7, @Nullable JSONObject r8, int r9) {
        Object[] r0 = new Object[4];
        r0[0] = Boolean.valueOf(j);
        String r1 = "";
        if (r7 != null) goto L5;
        String r3 = "";
    L6:
        r0[1] = r3;
        if (r8 == null) goto L10;
        r1 = r8.toString();
    L10:
        r0[2] = r1;
        r0[3] = Integer.valueOf(r9);
        com.yy.base.logger.m.b("ABTestManager", "getAbConfigFromSDK hadInitSDK: %b, configs.id: %s, json: %s, error: %d", r0);
        if (j == false) goto L31;
        if (r7 != null) goto L14;
        return;
    L14:
        if (r7.c == false) goto L17;
        r7.c = false;
        return;
    L17:
        ABConfig<com.yy.appbase.abtest.i> r2 = r7.a;
        if (r9 != StateCode.NORMAL.ordinal()) goto L20;
    L21:
        r7.b = true;
        if (r2.getAbType() != ABType.NEW) goto L29;
        if (r8 != null) goto L25;
    L27:
        com.yy.appbase.abtest.newab.a r10 = null;
    L28:
        r2.setTest(r10);
        return;
    L25:
        if (r8.length() <= 0) goto L27;
        r10 = com.yy.appbase.abtest.newab.a.c(r8);
        goto L28
    L29:
        com.yy.base.logger.m.l("ABTestManager", "getAbConfigFromSDK unvalid abType: %s, testId: %s", new Object[]{r2.getAbType(), r2.getTestId()});
        return;
    L20:
        if (r9 == StateCode.STATE2_INIT.ordinal()) goto L21;
        return;
    L31:
        return;
    L5:
        r3 = r7.a.getTestId();
        goto L6
    }

    public static b s() {
        return j.a;
    }

    private void u() {
        com.yy.base.logger.m.l("ABTestManager", "initABTestSDK hadInitSDK: %b, isInitSDKing: %b", new Object[]{Boolean.valueOf(j), Boolean.valueOf(k)});
        if (j == false) goto L5;
        return;
    L5:
        if (k == true) goto L14;
        k = true;
        if (u.O() == false) goto L10;
        u.q(this.h);
        return;
    L10:
        this.h.run();
        return;
    }

    private /* synthetic */ void v() {
        z.i().p(com.yy.framework.core.e.p, this);
    }

    private void w() {
        int r0 = 0;
    L4:
        if (r0 >= this.i.size()) goto L6;
        this.i.get(r0).run();
        r0 = r0 + 1;
        goto L4
    }

    private void z(Function0<Void> r6) {
        Set<ABConfig<com.yy.appbase.abtest.i>> r0 = com.yy.appbase.abtest.newab.d.l.j();
        com.yy.base.logger.m.l("ABTestManager", "onGetAllConfig, config size: " + r0.size(), new Object[0]);
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        this.g.execute(new c(this, r0, r6), 0);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r5) {
        if (r5.a != com.yy.framework.core.e.p) goto L17;
        Object r6 = r5.b;
        if ((r6 instanceof Integer) == false) goto L18;
        int r7 = ((Integer) r6).intValue();
        boolean r1 = false;
        com.yy.base.logger.m.l("ABTestManager", "receive network type: " + r7, new Object[0]);
        if (r7 == 0) goto L12;
        if (r7 == 5) goto L12;
        r1 = true;
    L12:
        if (this.b == r1) goto L19;
        this.b = r1;
        if (r1 == false) goto L20;
        this.g.execute(new d(this), 500);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    }

    public void q(String r5, l r6) {
        if (j == true) goto L6;
        this.i.add(new f(this, r5, r6));
        return;
    L6:
        com.yy.abtest.i.b().d(r5, new g(this, r6), 5000);
    }

    public void t() {
        com.yy.base.logger.m.l("ABTestManager", "init", new Object[0]);
        com.yy.appbase.abtest.newab.d.l.p(new C0731b(this));
        this.b = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        if (u.O() == false) goto L5;
        z.i().p(com.yy.framework.core.e.p, this);
        return;
    L5:
        u.W(new com.yy.appbase.abtest.a(this));
    }

    public void x(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (j == true) goto L7;
        CopyOnWriteArraySet<String> r0 = new CopyOnWriteArraySet();
        this.d = r0;
        r0.add(r2);
        return;
    L7:
        com.yy.appbase.abtest.e.a.c(r2);
    }

    public void y(long r4) {
        com.yy.base.logger.m.l("ABTestManager", "setUid hadInitSDK: %s", new Object[]{Boolean.valueOf(j)});
        if (j == true) goto L5;
        return;
    L5:
        if (this.f != r4) goto L7;
        return;
    L7:
        if (r4 <= 0) goto L12;
        this.f = r4;
        z(new e(this, r4));
        return;
    }
}
