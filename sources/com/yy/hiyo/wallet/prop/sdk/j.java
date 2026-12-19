package com.yy.hiyo.wallet.prop.sdk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.prop.sdk.pack.PropsItem;
import com.yy.hiyo.wallet.revenuesdk.RevenueSdkProxy;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class j implements o {
    private p a;
    private final RevenueSdkProxy b;
    private m c;
    private com.yy.hiyo.wallet.base.revenue.gift.bean.j d;
    private final Map<String, List<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>>> e;
    private final Map<String, String> f;

    class a implements com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ j b;

        a(j r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(com.yy.mobile.framework.revenuesdk.gift.callbackresult.f r3) {
            com.yy.hiyo.wallet.base.revenue.gift.c.c(this.a, com.yy.hiyo.wallet.prop.gift.utils.a.a.c(r3).getPropsList());
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r2, String r3) {
            com.yy.hiyo.wallet.base.revenue.gift.c.b(this.a, r2, r3);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.mobile.framework.revenuesdk.gift.callbackresult.f r1) {
            a(r1);
        }
    }

    class b implements com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.gift.requestparam.g b;
        final /* synthetic */ long c;
        final /* synthetic */ j d;

        b(j r1, String r2, com.yy.mobile.framework.revenuesdk.gift.requestparam.g r3, long r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void a(b r0, String r1, com.yy.mobile.framework.revenuesdk.gift.requestparam.g r2, com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r3) {
            r0.b(r1, r2, r3);
        }

        private /* synthetic */ void b(String r4, com.yy.mobile.framework.revenuesdk.gift.requestparam.g r5, com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r6) {
            j.n(this.d, r4, "" + r5.b, com.yy.hiyo.wallet.prop.gift.utils.a.a.b(r6));
        }

        public void c(final com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r7) {
            if (com.yy.base.utils.g.e() == false) goto L5;
            ToastUtils.q(com.yy.base.g.b, "SDK 礼物列表（优化）：" + j.l(r7.f()), 1);
        L5:
            final String r0 = this.a;
            final com.yy.mobile.framework.revenuesdk.gift.requestparam.g r2 = this.b;
            u.q(new k(this, r0, r2, r7));
            com.yy.hiyo.wallet.prop.gift.statis.b.d(true, 0, "success", System.currentTimeMillis() - this.c);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r8, String r9) {
            j.m(this.d, null, this.a, this.c, r8, r9);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r1) {
            c(r1);
        }
    }

    class c implements com.yy.mobile.framework.revenuesdk.gift.o<String> {
        final /* synthetic */ GiftInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.gift.requestparam.f d;
        final /* synthetic */ j f;

        c(j r1, GiftInfo r2, String r3, long r4, com.yy.mobile.framework.revenuesdk.gift.requestparam.f r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        public static /* synthetic */ void a(c r0, String r1, String r2, long r3, com.yy.mobile.framework.revenuesdk.gift.requestparam.f r5, GiftInfo r6) {
            r0.b(r1, r2, r3, r5, r6);
        }

        private /* synthetic */ void b(String r9, String r10, long r11, com.yy.mobile.framework.revenuesdk.gift.requestparam.f r13, GiftInfo r14) {
            j.o(this.f, r9, r10, r11, "" + r13.b, r13.j, r14);
        }

        public void c(final String r10) {
            if (r10 != null) goto L4;
            j.m(this.f, this.a, this.b, this.c, -1, "result is null");
            return;
        L4:
            final String r3 = this.b;
            final long r4 = this.c;
            final com.yy.mobile.framework.revenuesdk.gift.requestparam.f r6 = this.d;
            final GiftInfo r7 = this.a;
            u.q(new l(this, r10, r3, r4, r6, r7));
            com.yy.hiyo.wallet.prop.gift.statis.b.d(true, 0, "success", System.currentTimeMillis() - this.c);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r8, String r9) {
            j.m(this.f, this.a, this.b, this.c, r8, r9);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(String r1) {
            c(r1);
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GiftListFrom.values().length];
            a = r0;
            r0[GiftListFrom.REMOTE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            a[GiftListFrom.FILE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            a[GiftListFrom.MEMORY.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public j() {
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.b = RevenueSdkProxy.h();
    }

    private void A(String r4, int r5, String r6) {
        monitor-enter(j.class);
        List<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>> r1 = this.e.get(r4);     // Catch: Throwable -> L12
        this.e.remove(r4);     // Catch: Throwable -> L12
        if (r1 == null) goto L10;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>> r7 = r1.iterator();     // Catch: Throwable -> L12
    L8:
        if (r7.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r7.next(), r5, r6);     // Catch: Throwable -> L12
    L10:
        monitor-exit(j.class);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void B(String r4, com.yy.hiyo.wallet.base.revenue.gift.bean.k r5) {
        monitor-enter(j.class);
        List<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>> r1 = this.e.get(r4);     // Catch: Throwable -> L12
        this.e.remove(r4);     // Catch: Throwable -> L12
        if (r1 == null) goto L10;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>> r6 = r1.iterator();     // Catch: Throwable -> L12
    L8:
        if (r6.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.base.revenue.gift.c.c(r6.next(), r5);     // Catch: Throwable -> L12
    L10:
        monitor-exit(j.class);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void C(String r9, String r10, long r11, String r13, int r14, GiftInfo r15) {
        GiftInfo r0 = (GiftInfo) com.yy.base.utils.json.a.j(r9, GiftInfo.class);
        if (r0 == null) goto L17;
        r0.parse(null);
        if (r0.getPropsList().size() != 0) goto L13;
        if (r15 != null) goto L10;
        r15 = r0;
    L10:
        if (com.yy.base.utils.g.e() == false) goto L12;
        ToastUtils.q(com.yy.base.g.b, "APP 礼物列表：文件", 1);
    L12:
        r0 = r15;
    L16:
        D(r10, r13, r0);
        return;
    L13:
        com.yy.hiyo.wallet.prop.sdk.cache.b.e(r13, r14, r9);
        if (com.yy.base.utils.g.e() == false) goto L16;
        ToastUtils.q(com.yy.base.g.b, "APP 礼物列表：网络", 1);
        goto L16
    L17:
        r(r15, r10, r11, -1, "parse giftInfo is null");
    }

    private void D(String r3, String r4, GiftInfo r5) {
        if (r5.getPropsList().size() <= 0) goto L5;
        this.f.remove(r4);
        this.f.put(r4, r5.getMd5Version());
    L5:
        com.yy.hiyo.wallet.base.revenue.gift.bean.j r6 = this.d;
        if (r6 == null) goto L8;
        r6.a(r5.getPropsList());
    L8:
        B(r3, new com.yy.hiyo.wallet.base.revenue.gift.bean.k(r5.getPropsList(), new GiftExpandInfo.a().b(r5.getExpendData().getTabInfo()).a(), false));
    }

    public static /* synthetic */ void k(j r0, com.yy.hiyo.wallet.prop.data.param.a r1, boolean r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        r0.y(r1, r2, r3);
    }

    static /* synthetic */ String l(GiftListFrom r0) {
        return x(r0);
    }

    static /* synthetic */ void m(j r0, GiftInfo r1, String r2, long r3, int r5, String r6) {
        r0.r(r1, r2, r3, r5, r6);
    }

    static /* synthetic */ void n(j r0, String r1, String r2, GiftInfo r3) {
        r0.D(r1, r2, r3);
    }

    static /* synthetic */ void o(j r0, String r1, String r2, long r3, String r5, int r6, GiftInfo r7) {
        r0.C(r1, r2, r3, r5, r6, r7);
    }

    private void p(com.yy.hiyo.wallet.prop.data.param.a r5, boolean r6, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r7) {
        String r0 = z(r5);
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "loadGiftList key " + r0, new Object[0]);
        if (t(r0, r7) == false) goto L5;
        return;
    L5:
        s(r0, r5, r6);
    }

    private com.yy.mobile.framework.revenuesdk.gift.requestparam.f q(com.yy.hiyo.wallet.prop.data.param.a r5, String r6, int r7) {
        com.yy.mobile.framework.revenuesdk.gift.requestparam.f r0 = new com.yy.mobile.framework.revenuesdk.gift.requestparam.f();
        r0.a = 1802;
        r0.d = r5.b;
        r0.g = r5.d;
        r0.b = r5.a;
        r0.i = r5.e;
        r0.h = "";
        r0.f = 0;
        r0.e = 0;
        r0.j = r7;
        r0.k = "";
        boolean r8 = true;
        r0.n = 1;
        r0.s = r6;
        int r9 = r5.g;
        r0.c = r9;
        r0.o = r5.f;
        if (r9 == 1805) goto L6;
        r8 = false;
    L6:
        r0.q = r8;
        return r0;
    }

    private void r(@Nullable GiftInfo r7, String r8, long r9, int r11, String r12) {
        if (r7 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "checkCacheWhenFail valid: %b, code: %d, failReason: %s", new Object[]{Boolean.valueOf(r2), Integer.valueOf(r11), r12});
        if (r2 == true) goto L11;
        A(r8, r11, r12);
        com.yy.hiyo.wallet.prop.gift.statis.b.d(false, -1, r12, System.currentTimeMillis() - r9);
        return;
    L11:
        if (com.yy.base.utils.g.e() == false) goto L13;
        ToastUtils.q(com.yy.base.g.b, "APP 礼物列表：文件", 1);
    L13:
        B(r8, new com.yy.hiyo.wallet.base.revenue.gift.bean.k(r7.getPropsList(), new GiftExpandInfo.a().b(r7.getExpendData().getTabInfo()).a(), true));
        return;
    L5:
        if (com.yy.base.utils.r.f(r7.getPropsList()) == true) goto L7;
        r2 = true;
        goto L8
    }

    private void s(String r10, com.yy.hiyo.wallet.prop.data.param.a r11, boolean r12) {
        long r4 = System.currentTimeMillis();
        if (com.yy.hiyo.wallet.prop.c.d0() == false) goto L5;
        com.yy.mobile.framework.revenuesdk.gift.requestparam.f r13 = q(r11, "", 0);
        this.b.n(r13, new b(this, r10, r13, r4), false);
        return;
    L5:
        String r0 = r11.a + "";
        GiftInfo r2 = u(r12, r0, 0);
        if (r2 == null) goto L8;
        String r1 = r2.getMd5Version();
    L9:
        com.yy.mobile.framework.revenuesdk.gift.requestparam.f r14 = q(r11, r1, 0);
        if (r2 != null) goto L13;
        if (r12 == false) goto L13;
        boolean r15 = true;
    L14:
        this.b.p(r14, new c(this, r2, r10, r4, r14), r15);
        return;
    L13:
        r15 = false;
        goto L14
    L8:
        r1 = this.f.get(r0) + "";
        goto L9
    }

    private boolean t(String r5, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r6) {
        if (this.e.containsKey(r5) == false) goto L15;
        List<com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k>> r1 = this.e.get(r5);
        monitor-enter(j.class);
        if (r1 == null) goto L10;
        r1.add(r6);     // Catch: Throwable -> L12
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "gift list request is duplicate key " + r5, new Object[0]);     // Catch: Throwable -> L12
        monitor-exit(j.class);     // Catch: Throwable -> L12
        return true;
    L10:
        monitor-exit(j.class);     // Catch: Throwable -> L12
    L18:
        return false;
    L12:
        th = move-exception;
        throw th;
    L15:
        monitor-enter(j.class);
        ArrayList r2 = new ArrayList(2);     // Catch: Throwable -> L19
        r2.add(r6);     // Catch: Throwable -> L19
        this.e.put(r5, r2);     // Catch: Throwable -> L19
        monitor-exit(j.class);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    private GiftInfo u(boolean r2, String r3, int r4) {
        if (r2 == false) goto L4;
        GiftInfo r5 = com.yy.hiyo.wallet.prop.sdk.cache.b.b(r3, r4);
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "cache is empty, disk cache is " + r5, new Object[0]);
        return r5;
    L4:
        return null;
    }

    private m v() {
        if (this.c != null) goto L6;
        this.c = new f();
    L6:
        return this.c;
    }

    private p w() {
        if (this.a != null) goto L6;
        this.a = new r();
    L6:
        return this.a;
    }

    private static String x(GiftListFrom r1) {
        int r2 = d.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        return "网络";
    L5:
        if (r2 != 2) goto L7;
        return "文件";
    L7:
        if (r2 == 3) goto L10;
        return "未知";
    L10:
        return "内存";
    }

    private /* synthetic */ void y(com.yy.hiyo.wallet.prop.data.param.a r1, boolean r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        p(r1, r2, r3);
    }

    private String z(com.yy.hiyo.wallet.prop.data.param.a r5) {
        if (r5 != null) goto L6;
        return "";
    L6:
        return r5.b + "_" + r5.d + "_" + r5.a + "_" + r5.e;
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void a(com.yy.hiyo.wallet.prop.data.param.d r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r3) {
        if (r2 != null) goto L5;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r3, 10001, "param is null");
        return;
    L5:
        w().a(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void b(com.yy.hiyo.wallet.prop.data.param.c r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<PropsItem>> r3) {
        if (r2 != null) goto L5;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r3, 10001, "param is null");
        return;
    L5:
        new q().a(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void c(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2) {
        v().a(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void d(com.yy.mobile.framework.revenuesdk.gift.requestparam.a r4, com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r5) {
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "loadClientChannelMapping param " + r4, new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        this.b.f(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void e(n<GiftPushBroMessage> r2) {
        v().b(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void f(final com.yy.hiyo.wallet.prop.data.param.a r2, final boolean r3, final com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r4) {
        if (r2 != null) goto L6;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r4, 10001, "param is null");
        return;
    L6:
        if (u.O() == false) goto L8;
        u.q(new i(this, r2, r3, r4));
        return;
    L8:
        p(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void g(com.yy.hiyo.wallet.prop.data.param.b r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r4) {
        if (r3 != null) goto L6;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r4, 10001, "param is null");
        return;
    L6:
        List<Integer> r1 = r3.a;
        if (r1 != null) goto L10;
        com.yy.hiyo.wallet.base.revenue.gift.c.b(r4, 10001, "prodIdList is null");
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.gift.requestparam.i r5 = new com.yy.mobile.framework.revenuesdk.gift.requestparam.i.a(r1).b(r3.b).c(r3.c).d(com.yy.appbase.account.b.n()).a();
        this.b.q(r5, new a(this, r4));
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void getPropsDynamicResource(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r4, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r5) {
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "getPropsDynamicResource param " + r4, new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        this.b.i(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void getPropsParts(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r4, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<GetPropsPartsResult> r5) {
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "getPropsParts param " + r4, new Object[0]);
        if (r4 != null) goto L5;
        return;
    L5:
        this.b.j(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void h(com.yy.hiyo.wallet.base.revenue.gift.bean.j r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public List<GiftItemInfo> i(com.yy.hiyo.wallet.prop.data.param.a r4) {
        com.yy.base.logger.m.l("FTGiftGiftSdkWrapper", "loadGiftListFromCache argv " + r4, new Object[0]);
        if (r4 != null) goto L7;
        return Collections.emptyList();
    L7:
        return com.yy.hiyo.wallet.prop.gift.utils.a.a.b(this.b.o(new com.yy.mobile.framework.revenuesdk.gift.requestparam.e.a().b(r4.a).c(r4.g).d(Collections.singletonList(GiftListFrom.MEMORY)).a())).getPropsList();
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.o
    public void j(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2) {
        m r0 = this.c;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }
}
