package com.yy.hiyo.wallet.ad.config;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.money.api.appconfigcenter.AdvertiseRetCode;
import net.ihago.money.api.appconfigcenter.CommonAdvertiseInfo;
import net.ihago.money.api.appconfigcenter.GetAdvertiseConfigReq;
import net.ihago.money.api.appconfigcenter.GetAdvertiseConfigRsp;

/* JADX INFO: loaded from: classes9.dex */
public class a implements t {
    private final j a;
    private final Map<Integer, com.yy.hiyo.wallet.ad.config.e> b;
    private final List<com.yy.hiyo.wallet.ad.config.g> c;
    private int d;
    private int f;
    private com.yy.hiyo.wallet.ad.config.d g;
    private volatile boolean h;
    private volatile int i;
    private Runnable j;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.config.a$a, reason: collision with other inner class name */
    class RunnableC2444a implements Runnable {
        final /* synthetic */ a a;

        RunnableC2444a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.a(this.a) == false) goto L5;
            return;
        L5:
            if (a.c(this.a) >= 3) goto L9;
            a.d(this.a);
            this.a.z();
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetAdvertiseConfigRsp> {
        final /* synthetic */ a d;

        b(a r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public long b() {
            return 15000;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((GetAdvertiseConfigRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.featurelog.d.a("FTAdv", "AdConfigModel retryWhenError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
            a.f(this.d).a(a.e(this.d));
            a.f(this.d).execute(a.e(this.d), 5000);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.featurelog.d.a("FTAdv", "retryWhenTimeout canRetry: %s", new Object[]{Boolean.valueOf(r5)});
            a.f(this.d).a(a.e(this.d));
            a.f(this.d).execute(a.e(this.d), 5000);
            return false;
        }

        public void m(@Nullable GetAdvertiseConfigRsp r7) {
            if (r7 != null) goto L6;
            com.yy.base.featurelog.d.a("FTAdv", "AdConfigModel onResponse error while response is null", new Object[0]);
            return;
        L6:
            com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel onResponse result: %d, prompt: %s, version %s, condition_id: %s", new Object[]{Integer.valueOf(r7.getResultValue()), r7.prompt, r7.version, r7.condition_id});
            if (com.yy.base.g.f == false) goto L9;
            com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel onResponse response: %s", new Object[]{r7});
        L9:
            a.f(this.d).a(a.e(this.d));
            AdvertiseRetCode r0 = r7.result;
            AdvertiseRetCode r2 = AdvertiseRetCode.kRetCodeOK;
            if (r0 != r2) goto L12;
        L15:
            a.b(this.d, true);
        L17:
            if (r7.result != r2) goto L20;
            a.g(this.d, r7, false);
            return;
        L20:
            return;
        L12:
            if (r0 == AdvertiseRetCode.kRetCodeSameVersion) goto L15;
            a.f(this.d).execute(a.e(this.d), 5000);
            goto L17
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.h(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.config.a$d$a, reason: collision with other inner class name */
        class RunnableC2445a implements Runnable {
            final /* synthetic */ GetAdvertiseConfigRsp a;
            final /* synthetic */ d b;

            RunnableC2445a(d r1, GetAdvertiseConfigRsp r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.g(this.b.a, this.a, true);
            }
        }

        d(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = a.i(this.a);
            if (r0 != null) goto L12;
            com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel parseCacheConfig read file failed, maybe not exist", new Object[0]);
            this.a.z();
            return;
        L12:
            GetAdvertiseConfigRsp r1 = GetAdvertiseConfigRsp.ADAPTER.decode(r0);     // Catch: Exception -> L10
            if (r1 == null) goto L14;
            u.W(new RunnableC2445a(this, r1));     // Catch: Exception -> L10
            return;
        L14:
            return;
        L10:
            com.yy.base.featurelog.d.a("FTAdv", "AdConfigModel parse proto error", new Object[0]);
            this.a.z();
        }
    }

    class e implements Runnable {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.B(new File(a.j(this.a)));
        }
    }

    class f implements Runnable {
        final /* synthetic */ GetAdvertiseConfigRsp a;
        final /* synthetic */ a b;

        f(a r1, GetAdvertiseConfigRsp r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] r0 = this.a.encode();
            w1.O0(new File(a.j(this.b)), r0, 0, r0.length);
        }
    }

    private static class g {
        static a a;

        static {
            a = new a(null);
        }
    }

    private a() {
        this.c = new CopyOnWriteArrayList();
        this.d = 0;
        this.f = 0;
        this.j = new RunnableC2444a(this);
        z.i().p(com.yy.framework.core.e.j, this);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.r, this);
        this.a = u.k();
        this.b = new ConcurrentHashMap();
    }

    /* synthetic */ a(RunnableC2444a r1) {
        this();
    }

    private void A(GetAdvertiseConfigRsp r5) {
        boolean r0 = true;
        Object[] r1 = new Object[1];
        if (r5 == null) goto L6;
        r0 = false;
    L6:
        r1[0] = Boolean.valueOf(r0);
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel saveConfig response == null: %b", r1);
        if (r5 != null) goto L10;
        this.a.execute(new e(this), 0);
        return;
    L10:
        this.a.execute(new f(this, r5), 0);
    }

    static /* synthetic */ boolean a(a r0) {
        return r0.h;
    }

    static /* synthetic */ boolean b(a r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ int c(a r0) {
        return r0.i;
    }

    static /* synthetic */ int d(a r2) {
        int r0 = r2.i;
        r2.i = r0 + 1;
        return r0;
    }

    static /* synthetic */ Runnable e(a r0) {
        return r0.j;
    }

    static /* synthetic */ j f(a r0) {
        return r0.a;
    }

    static /* synthetic */ void g(a r0, GetAdvertiseConfigRsp r1, boolean r2) {
        r0.t(r1, r2);
    }

    static /* synthetic */ void h(a r0) {
        r0.w();
    }

    static /* synthetic */ byte[] i(a r0) {
        return r0.y();
    }

    static /* synthetic */ String j(a r0) {
        return r0.q();
    }

    private void m() {
        com.yy.base.featurelog.d.b("FTAdv", "clearConfig", new Object[0]);
        this.h = false;
        this.d = 0;
        this.i = 0;
        this.b.clear();
        A(null);
        v();
    }

    private String q() {
        if (com.yy.base.g.f == false) goto L5;
        String r0 = "ad_config.txt";
    L7:
        return com.yy.base.utils.filestorage.b.l().h() + File.separator + r0;
    L5:
        r0 = "ababbababbaamammama.ad";
        goto L7
    }

    public static a s() {
        return g.a;
    }

    @MainThread
    private void t(GetAdvertiseConfigRsp r9, boolean r10) {
        if (r9 != null) goto L6;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel handleResponse response == null", new Object[0]);
        return;
    L6:
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel handleResponse isCache: %b, version: %d, result: %d, size: %d", new Object[]{Boolean.valueOf(r10), r9.version, Integer.valueOf(r9.getResultValue()), Integer.valueOf(r.u(r9.ads))});
        HashMap r2 = new HashMap();
        this.d = r.p(r9.version);
        int r3 = r9.condition_id.intValue();
        this.f = r3;
        i.E("ad_realize_group", String.valueOf(r3));
        com.yy.hiyo.wallet.ad.config.d r4 = com.yy.hiyo.wallet.ad.config.d.a(r9.sdk_config);
        this.g = r4;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel handleResponse mAdSdkConfig: %s", new Object[]{r4});
        Map<Integer, CommonAdvertiseInfo> r5 = r9.ads;
        if (r.g(r5) == true) goto L19;
        Iterator<CommonAdvertiseInfo> r6 = r5.values().iterator();
    L10:
        if (r6.hasNext() == false) goto L18;
        CommonAdvertiseInfo r7 = r6.next();
        if (r7 == null) goto L10;
        com.yy.hiyo.wallet.ad.config.e r8 = com.yy.hiyo.wallet.ad.config.e.a(r7);
        if (com.yy.base.g.f == false) goto L17;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel handleResponse bc: %s", new Object[]{r8});
    L17:
        r2.put(Integer.valueOf(r8.j()), r8);
        goto L10
    L18:
        this.b.clear();
        this.b.putAll(r2);
    L19:
        v();
        if (r10 == true) goto L23;
        A(r9);
        return;
    L23:
        if (com.yy.base.g.o == true) goto L25;
        return;
    L25:
        if (this.h == true) goto L35;
        z();
        return;
    }

    @MainThread
    private void v() {
        if (r.f(this.c) == false) goto L6;
        return;
    L6:
        if (u.O() == false) goto L8;
        w();
        return;
    L8:
        u.W(new c(this));
    }

    private void w() {
        List<com.yy.hiyo.wallet.ad.config.g> r0 = this.c;
        monitor-enter(r0);
        m.l("AdConfigModel", "notifyChanged size: %d", new Object[]{Integer.valueOf(this.b.size())});     // Catch: Throwable -> L12
        Iterator<com.yy.hiyo.wallet.ad.config.g> r1 = this.c.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.ad.config.g r2 = r1.next();     // Catch: Throwable -> L12
        if (r2 == null) goto L6;
        r2.onAdConfigChanged(new HashMap(this.b));     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void x() {
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel parseCacheConfig mAdConfigs.size: %d, mConfigVersion: %d", new Object[]{Integer.valueOf(r.u(this.b)), Integer.valueOf(this.d)});
        this.a.execute(new d(this), 0);
    }

    @Nullable
    private byte[] y() {
        byte[] r0 = w1.p0(new File(q()));
        boolean r1 = true;
        Object[] r2 = new Object[1];
        if (r0 == null) goto L6;
        r1 = false;
    L6:
        r2[0] = Boolean.valueOf(r1);
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel readConfig bs == null: %b", r2);
        return r0;
    }

    public void k(com.yy.hiyo.wallet.ad.config.g r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        List<com.yy.hiyo.wallet.ad.config.g> r0 = this.c;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.c.contains(r3) == true) goto L9;
        this.c.add(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public void l(@NonNull Map<Integer, com.yy.hiyo.wallet.ad.config.e> r2) {
        this.b.putAll(r2);
    }

    @Nullable
    public com.yy.hiyo.wallet.ad.config.e n(int r2) {
        if (r2 != 0) goto L6;
        return null;
    L6:
        return this.b.get(Integer.valueOf(r2));
    }

    @Override // com.yy.framework.core.t
    public void notify(y r4) {
        int r5 = r4.a;
        if (r5 != com.yy.framework.core.e.j) goto L8;
        if (this.h == true) goto L16;
        z();
        return;
    L16:
        return;
    L8:
        if (r5 != com.yy.framework.core.e.q) goto L13;
        if (this.h == true) goto L18;
        this.a.execute(this.j, 1000);
        return;
    L18:
        return;
    L13:
        if (r5 != com.yy.framework.core.e.r) goto L20;
        m();
        return;
    }

    public Map<Integer, com.yy.hiyo.wallet.ad.config.e> o() {
        return this.b;
    }

    public com.yy.hiyo.wallet.ad.config.d p() {
        return this.g;
    }

    public int r() {
        return this.f;
    }

    public void u() {
        x();
    }

    public void z() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel requestConfig, but not login", new Object[0]);
        return;
    L6:
        this.a.a(this.j);
        this.a.execute(this.j, 5000);
        com.yy.base.featurelog.d.b("FTAdv", "AdConfigModel requestConfig version: %d, mAdConfigs.size: %d, hadRequestSuccess: %b， mRetryCount: %d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(r.u(this.b)), Boolean.valueOf(this.h), Integer.valueOf(this.i)});
        com.yy.hiyo.proto.r.o().M(new GetAdvertiseConfigReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).version(Long.valueOf(this.d)).build(), new b(this));
    }
}
