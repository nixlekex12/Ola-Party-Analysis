package com.yy.hiyo.wallet.prop;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.da;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftChannelConfig;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.n;
import com.yy.hiyo.wallet.prop.sdk.o;
import com.yy.hiyo.wallet.prop.sdk.pack.PropsItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private final o a;
    private i b;
    private final SparseArray<Long> c;
    private final ArrayList<com.yy.hiyo.wallet.prop.data.bean.b> d;
    private final Map<String, com.yy.appbase.resource.file.e> e;
    private final Map<String, com.yy.appbase.resource.file.e> f;
    private final Map<String, com.yy.appbase.resource.file.e> g;
    private final Map<String, com.yy.appbase.resource.file.e> h;
    private final Map<String, com.yy.appbase.resource.file.e> i;
    private final Map<Long, List<GiftItemInfo>> j;
    private GiftExpandInfo k;
    private final com.yy.hiyo.wallet.base.util.a l;
    private com.yy.base.taskexecutor.g m;
    private List<Integer> n;
    private int o;

    class a implements com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ String b;
        final /* synthetic */ c c;

        a(c r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public void a(com.yy.mobile.framework.revenuesdk.gift.callbackresult.a r7) {
            if (r7 != null) goto L6;
            m.d("LoadPropListManager", "loadClientChannelMapping onSuccess result is null", new Object[0]);
            this.a.onFailed(-1, "result is empty");
            return;
        L6:
            int r2 = r7.c();
            m.l("LoadPropListManager", "loadClientChannelMapping onSuccess result code: " + r2 + ", message: " + r7.b(), new Object[0]);
            if (r2 != 1) goto L13;
            List<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a> r8 = r7.a();
            m.l("LoadPropListManager", "loadClientChannelMapping onSuccess configs size: " + r8.size(), new Object[0]);
            ArrayList r0 = new ArrayList();
            Iterator<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a> r9 = r8.iterator();
        L10:
            if (r9.hasNext() == false) goto L12;
            com.yy.mobile.framework.revenuesdk.gift.callbackresult.a.C2665a r1 = r9.next();
            r0.add(new GiftChannelConfig(r1.b(), r1.c(), this.b, r1.a()));
            goto L10
        L12:
            this.a.b(r0);
            return;
        L13:
            this.a.onFailed(r7.c(), r7.b());
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r3, String r4) {
            this.a.onFailed(r3, r4);
            m.d("LoadPropListManager", "loadClientChannelMapping onFailed code： %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.mobile.framework.revenuesdk.gift.callbackresult.a r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<PropsItem>> {
        final /* synthetic */ com.yy.hiyo.wallet.prop.data.param.c a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e b;
        final /* synthetic */ int c;
        final /* synthetic */ c d;

        class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
            final /* synthetic */ List a;
            final /* synthetic */ com.yy.hiyo.wallet.prop.data.param.c b;
            final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e c;
            final /* synthetic */ b d;

            a(b r1, List r2, com.yy.hiyo.wallet.prop.data.param.c r3, com.yy.hiyo.wallet.base.revenue.gift.event.e r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            public void a(List<GiftItemInfo> r7) {
                ArrayList r0 = new ArrayList(this.a.size());
                Iterator r1 = this.a.iterator();
            L4:
                if (r1.hasNext() == false) goto L8;
                PropsItem r2 = (PropsItem) r1.next();
                GiftItemInfo r3 = c.n(this.d.d, r7, r2.getPropsId());
                if (r3 == null) goto L4;
                r3.setCount(r2.getCount());
                r3.setExpireCount(r2.getExpireCount());
                r3.setExpireDate(r2.getExpireDate());
                r0.add(r3);
                goto L4
            L8:
                c.e(this.d.d).put(Long.valueOf(this.b.c), r0);
                com.yy.hiyo.wallet.base.revenue.gift.c.c(this.c, r0);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
                a(r1);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public void onFailed(int r2, String r3) {
                com.yy.hiyo.wallet.base.revenue.gift.c.b(this.c, r2, r3);
            }
        }

        b(c r1, com.yy.hiyo.wallet.prop.data.param.c r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void a(b r0, List r1, com.yy.hiyo.wallet.prop.data.param.c r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
            r0.e(r1, r2, r3);
        }

        public static /* synthetic */ void c(b r0, com.yy.hiyo.wallet.prop.data.param.c r1, int r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
            r0.d(r1, r2, r3);
        }

        private /* synthetic */ void d(com.yy.hiyo.wallet.prop.data.param.c r5, int r6, com.yy.hiyo.wallet.base.revenue.gift.event.e r7) {
            if (r.f(this.d.D(r5.c, r5.b)) == false) goto L6;
            c.m(this.d, r5, r6 + 1, r7);
            return;
        }

        private /* synthetic */ void e(List r6, com.yy.hiyo.wallet.prop.data.param.c r7, com.yy.hiyo.wallet.base.revenue.gift.event.e r8) {
            ArrayList r0 = new ArrayList(r6.size());
            Iterator r1 = r6.iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            r0.add(Integer.valueOf(((PropsItem) r1.next()).getPropsId()));
            goto L4
        L6:
            this.d.y(r0, r7.a, r7.b, new a(this, r6, r7, r8));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<PropsItem> r1) {
            f(r1);
        }

        public void f(final List<PropsItem> r4) {
            final com.yy.hiyo.wallet.prop.data.param.c r0 = this.a;
            final com.yy.hiyo.wallet.base.revenue.gift.event.e r1 = this.b;
            u.q(new d(this, r4, r0, r1));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r5, String r6) {
            m.d("LoadPropListManager", "requestPackageList onFailed code： %d, msg: %s", new Object[]{Integer.valueOf(r5), r6});
            if (this.c >= 3) goto L7;
            c r0 = this.d;
            com.yy.hiyo.wallet.prop.data.param.c r1 = this.a;
            if (r.f(r0.D(r1.c, r1.b)) == false) goto L7;
            final com.yy.hiyo.wallet.prop.data.param.c r7 = this.a;
            final int r8 = this.c;
            final com.yy.hiyo.wallet.base.revenue.gift.event.e r2 = this.b;
            u.r(new e(this, r7, r8, r2), c.k(this.d, this.c));
            return;
        L7:
            com.yy.hiyo.wallet.base.revenue.gift.c.b(this.b, r5, r6);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.c$c, reason: collision with other inner class name */
    private class C2504c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<k> {
        private final com.yy.hiyo.wallet.prop.data.param.a a;
        private final com.yy.hiyo.wallet.base.revenue.gift.event.e<k> b;
        private final int c;
        private final long d;
        final /* synthetic */ c e;

        C2504c(c r10, com.yy.hiyo.wallet.prop.data.param.a r11, com.yy.hiyo.wallet.base.revenue.gift.event.e<k> r12, int r13) {
            this.e = r10;
            this.a = r11;
            this.b = r12;
            this.c = r13;
            long r14 = System.currentTimeMillis();
            this.d = r14;
            if (g(r11) == false) goto L8;
            c.c(r10).add(new com.yy.hiyo.wallet.prop.data.bean.b(r11.a, r11.b, r11.g, r11.c, r14));
            if (com.yy.base.utils.g.e() == false) goto L9;
            m.l("LoadPropListManager", "mWaitingReqList add cid: %s, req: %d", new Object[]{r11.c, Long.valueOf(r14)});
            return;
        L9:
            return;
        }

        public static /* synthetic */ void a(C2504c r0) {
            r0.h();
        }

        private void c(k r5) {
            if (f() == false) goto L6;
            m.l("LoadPropListManager", "limit: callbackSucceed LoadGiftArgv equals %d skip!", new Object[]{Long.valueOf(this.d)});
            return;
        L6:
            c.j(this.e).put(this.a.a, Long.valueOf(System.currentTimeMillis()));
            com.yy.hiyo.wallet.base.revenue.gift.c.c(this.b, r5);
        }

        private void d(boolean r6) {
            if (g(this.a) == true) goto L5;
            return;
        L5:
            if (c.c(this.e).isEmpty() == true) goto L19;
            List<com.yy.hiyo.wallet.prop.data.bean.b> r7 = e(this.d, r6);
            m.l("LoadPropListManager", "limit: checkClearWaitingCache: %d, total:%d", new Object[]{Long.valueOf(this.d), Integer.valueOf(c.c(this.e).size())});
            if (r7 != null) goto L10;
            return;
        L10:
            if (r7.isEmpty() == true) goto L18;
            m.l("LoadPropListManager", "limit: checkClearWaitingCache size: %d", new Object[]{Integer.valueOf(r7.size())});
            Iterator<com.yy.hiyo.wallet.prop.data.bean.b> r8 = r7.iterator();
        L13:
            if (r8.hasNext() == false) goto L20;
            c.c(this.e).remove(r8.next());
            goto L13
        L20:
            return;
        L18:
            return;
        }

        private List<com.yy.hiyo.wallet.prop.data.bean.b> e(long r9, boolean r11) {
            if (c.c(this.e).isEmpty() == false) goto L6;
            return null;
        L6:
            ArrayList r0 = new ArrayList();
            Iterator r1 = c.c(this.e).iterator();
        L8:
            if (r1.hasNext() == false) goto L25;
            com.yy.hiyo.wallet.prop.data.bean.b r2 = (com.yy.hiyo.wallet.prop.data.bean.b) r1.next();
            if (p1.k(r2.d(), this.a.c) == false) goto L8;
            if (r2.a() != this.a.a) goto L8;
            if (r2.e() != this.a.b) goto L8;
            if (r2.b() != this.a.g) goto L8;
            if (r11 == false) goto L19;
        L21:
            if (r11 == false) goto L8;
            if (r2.c() != r9) goto L8;
        L20:
            r0.add(r2);
            goto L8
        L19:
            if (r2.c() > r9) goto L21;
        L25:
            return r0;
        }

        private boolean f() {
            if (g(this.a) == true) goto L6;
            return false;
        L6:
            if (c.c(this.e).isEmpty() == true) goto L13;
            List<com.yy.hiyo.wallet.prop.data.bean.b> r0 = e(this.d, false);
            if (r0 != null) goto L10;
        L11:
            return true;
        L10:
            if (r0.isEmpty() == true) goto L11;
            return false;
        L13:
            return false;
        }

        private boolean g(com.yy.hiyo.wallet.prop.data.param.a r1) {
            if (r1 != null) goto L4;
        L6:
            return false;
        L4:
            if (TextUtils.isEmpty(r1.c) == true) goto L6;
            return true;
        }

        private /* synthetic */ void h() {
            c r0 = this.e;
            com.yy.hiyo.wallet.prop.data.param.a r1 = this.a;
            if (r.f(r0.A(r1.a, r1.g)) == false) goto L6;
            c.l(this.e, this.a, this.c + 1, this.b);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            i(r1);
        }

        public void i(k r7) {
            m.l("LoadPropListManager", "requestGiftList onSucceed result：%s", new Object[]{r7});
            if (r7 != null) goto L7;
            onFailed(-1, "result is null");
            return;
        L7:
            if (r.f(r7.b()) == false) goto L12;
            c r1 = this.e;
            com.yy.hiyo.wallet.prop.data.param.a r3 = this.a;
            List<GiftItemInfo> r2 = r1.A(r3.a, r3.g);
            if (r.f(r2) == false) goto L11;
            onFailed(-2, "list  and cache is empty");
        L17:
            c.i(this.e, r7.b(), this.a.c);
            d(false);
            return;
        L11:
            c r4 = this.e;
            com.yy.hiyo.wallet.prop.data.param.a r5 = this.a;
            c(new k(r2, c.d(r4, r5.a, r5.g), true));
            goto L17
        L12:
            GiftExpandInfo r0 = r7.a();
            m.l("LoadPropListManager", "requestGiftList onSucceed expandInfo " + r0.a().toString(), new Object[0]);
            c.g(this.e, r7.a());
            r7.d(c.f(this.e));
            if (c.d0() == false) goto L15;
            i r6 = c.h(this.e);
            com.yy.hiyo.wallet.prop.data.param.a r8 = this.a;
            r6.e(r8.a, r8.g, r0);
        L16:
            c(r7);
            goto L17
        L15:
            i r9 = c.h(this.e);
            com.yy.hiyo.wallet.prop.data.param.a r10 = this.a;
            r9.f(r10.a, r10.g, r7.b(), r0);
            goto L16
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r5, String r6) {
            m.d("LoadPropListManager", "requestGiftList onFailed code： %d, msg: %s", new Object[]{Integer.valueOf(r5), r6});
            d(true);
            if (this.c >= 3) goto L7;
            c r0 = this.e;
            com.yy.hiyo.wallet.prop.data.param.a r1 = this.a;
            if (r.f(r0.A(r1.a, r1.g)) == false) goto L7;
            u.r(new f(this), c.k(this.e, this.c));
            return;
        L7:
            com.yy.hiyo.wallet.base.revenue.gift.c.b(this.b, r5, r6);
        }
    }

    public c(o r2) {
        this.c = new SparseArray();
        this.d = new ArrayList();
        this.e = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new HashMap();
        this.i = new HashMap();
        this.j = new ConcurrentHashMap();
        this.l = new com.yy.hiyo.wallet.base.util.a();
        this.n = null;
        this.o = 0;
        this.a = r2;
    }

    private i B() {
        if (this.b != null) goto L6;
        m.l("LoadPropListManager", "getGiftListCache", new Object[0]);
        this.b = new i();
    L6:
        return this.b;
    }

    private List<String> C(GiftItemInfo r5) {
        ArrayList r0 = new ArrayList();
        Iterator<String> r1 = r5.getAmbienceInfo().d().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r2) == true) goto L4;
        r0.add(r2);
        goto L4
    L8:
        List<n> r6 = r5.getAmbienceInfo().c();
        if (r6 == null) goto L16;
        Iterator<n> r7 = r6.iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        n r3 = r7.next();
        if (TextUtils.isEmpty(r3.getSvga()) == true) goto L12;
        r0.add(r3.getSvga());
    L16:
        return r0;
    }

    private boolean F() {
        return d1.g("gift_res_check_md5", true);
    }

    private boolean G(List<com.yy.hiyo.wallet.prop.data.bean.a> r2, String r3) {
        Iterator<com.yy.hiyo.wallet.prop.data.bean.a> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (p1.k(r4.next().b(), r3) == false) goto L4;
        return false;
    L9:
        return true;
    }

    private boolean H(int r3) {
        if (da.b.d() == true) goto L6;
        return false;
    L6:
        if (this.n != null) goto L12;
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r0 != null) goto L10;
        return false;
    L10:
        this.n = r0.i7().a();
    L12:
        return !this.n.contains(Integer.valueOf(r3));
    }

    private boolean I(ResPersistUtils.Dir r3) {
        if (da.b.d() == true) goto L5;
        return false;
    L5:
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r0 != null) goto L9;
        return false;
    L9:
        return !r0.i7().d(r3);
    }

    private boolean J(ResPersistUtils.Dir r5, int r6) {
        if (da.b.d() == true) goto L5;
    L21:
        return false;
    L5:
        if (l.G() == false) goto L21;
        if (com.yy.base.utils.network.g.G(com.yy.base.g.b) == 1) goto L21;
        com.yy.hiyo.wallet.base.k r0 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r0 != null) goto L13;
        return false;
    L13:
        if (r6 >= r0.i7().e(r5)) goto L16;
        this.o++;
        return false;
    L16:
        int r7 = r0.i7().h();
        int r8 = this.o;
        if (r8 >= r7) goto L20;
        this.o = r8 + 1;
        return false;
    L20:
        return true;
    }

    private /* synthetic */ void K(com.yy.hiyo.wallet.prop.data.param.a r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
        v(r1, r2);
    }

    private /* synthetic */ void L(List r2, String r3) {
        ArrayList r0 = new ArrayList();
        V(r2, r0, r3);
        T(r2, r0, r3);
        U(r2, r0, r3);
        S(r2, r0, r3);
        s(r0);
    }

    @NotNull
    private com.yy.appbase.resource.file.e P(String r9, boolean r10, boolean r11, String r12) {
        if (r10 == true) goto L5;
    L7:
        com.yy.hiyo.wallet.base.util.a r13 = null;
    L8:
        com.yy.appbase.resource.file.e r7 = new com.yy.appbase.resource.file.e(r9, "", r13, 0, Collections.singletonList(r12));
        r7.i(r11);
        return r7;
    L5:
        if (F() == false) goto L7;
        r13 = this.l;
        goto L8
    }

    private String Q(com.yy.hiyo.wallet.base.revenue.prop.bean.b r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return com.yy.base.utils.json.a.o(r1);
    }

    private void R(final List<GiftItemInfo> r4, final String r5) {
        if (r.f(r4) == false) goto L6;
        return;
    L6:
        if (this.m != null) goto L8;
        this.m = u.h(5000, false);
    L8:
        this.m.execute(new com.yy.hiyo.wallet.prop.b(this, r4, r5));
    }

    private void S(List<GiftItemInfo> r18, List<com.yy.hiyo.wallet.prop.data.bean.a> r19, String r20) {
        ArrayList r0 = new ArrayList(r18);
        int r7 = this.i.size();
        ResPersistUtils.Dir r8 = ResPersistUtils.Dir.PROPS_3D_Url;
        j r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        Iterator r10 = r0.iterator();
        int r12 = 0;
        int r13 = 0;
    L4:
        if (r10.hasNext() == false) goto L34;
        GiftItemInfo r1 = (GiftItemInfo) r10.next();
        if (r1 == null) goto L4;
        String r2 = r1.getUrl3d();
        if (r9 == null) goto L17;
        if (p1.k(r20, r9.e()) == false) goto L17;
        if (TextUtils.isEmpty(r9.R2().yf().getPluginId()) == true) goto L17;
        r2 = r1.getUrlUnity3d();
    L17:
        if (r1.isVisible() == true) goto L24;
        if (H(r1.getPropsId()) == false) goto L24;
        if (I(r8) == false) goto L24;
        r13 = r13 + p(r19, r8, new String[]{r2});
    L24:
        if (J(r8, r12) == true) goto L25;
        boolean r3 = r1.isCheckResMd5();
        Map<String, com.yy.appbase.resource.file.e> r4 = this.i;
        if (r2 != null) goto L29;
    L31:
        boolean r5 = false;
    L32:
        r12 = r12 + r(r3, r4, r20, r5, new String[]{r2});
        goto L4
    L29:
        if (r2.endsWith(".zip") == false) goto L31;
        r5 = true;
        goto L32
    L25:
        r13 = r13 + 1;
        goto L4
    L34:
        if (this.i.size() != r7) goto L36;
        return;
    L36:
        ResPersistUtils.p(r8, new HashSet(this.i.values()));
        m.l(ResPersistUtils.a, "preload3dUrl count:%d, skipCount:%d", new Object[]{Integer.valueOf(r12), Integer.valueOf(r13)});
    }

    private void T(List<GiftItemInfo> r16, List<com.yy.hiyo.wallet.prop.data.bean.a> r17, String r18) {
        ArrayList r0 = new ArrayList(r16);
        int r7 = this.f.size();
        ResPersistUtils.Dir r8 = ResPersistUtils.Dir.AR_GIFT;
        Iterator r9 = r0.iterator();
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r9.hasNext() == false) goto L20;
        GiftItemInfo r1 = (GiftItemInfo) r9.next();
        if (r1 == null) goto L4;
        String r2 = r1.getArOfRescource();
        boolean r3 = r1.isCheckResMd5();
        if (r1.isVisible() == true) goto L16;
        if (H(r1.getPropsId()) == false) goto L16;
        if (I(r8) == false) goto L16;
        r12 = r12 + p(r17, r8, new String[]{r2});
    L16:
        if (J(r8, r11) == true) goto L17;
        r11 = r11 + r(r3, this.f, r18, false, new String[]{r2});
        goto L4
    L17:
        r12 = r12 + 1;
        goto L4
    L20:
        if (this.f.size() != r7) goto L22;
        return;
    L22:
        ResPersistUtils.p(r8, new HashSet(this.f.values()));
        m.l(ResPersistUtils.a, "preloadArGift count:%d, skipCount:%d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12)});
    }

    private void U(List<GiftItemInfo> r15, List<com.yy.hiyo.wallet.prop.data.bean.a> r16, String r17) {
        ArrayList r0 = new ArrayList(r15);
        int r7 = this.g.size();
        ResPersistUtils.Dir r8 = ResPersistUtils.Dir.GIFT_VIDEO;
        Iterator r9 = r0.iterator();
        int r11 = 0;
        int r12 = 0;
    L4:
        if (r9.hasNext() == false) goto L27;
        GiftItemInfo r1 = (GiftItemInfo) r9.next();
        if (r1 == null) goto L4;
        String[] r5 = new String[4];
        r5[0] = r1.getVideo();
        r5[1] = r1.getAmbienceInfo().b();
        String r3 = "";
        if (r1.getGiftBoxInfo() == null) goto L11;
        String r2 = r1.getGiftBoxInfo().getSpecialMp4();
    L12:
        r5[2] = r2;
        if (r1.getGiftBoxInfo() == null) goto L15;
        r3 = r1.getGiftBoxInfo().getNormalMp4();
    L15:
        r5[3] = r3;
        boolean r4 = r1.isCheckResMd5();
        if (r1.isVisible() == true) goto L23;
        if (H(r1.getPropsId()) == false) goto L23;
        if (I(r8) == false) goto L23;
        r12 = r12 + p(r16, r8, r5);
    L23:
        if (J(r8, r11) == true) goto L24;
        r11 = r11 + r(r4, this.g, r17, false, r5);
        goto L4
    L24:
        r12 = r12 + 1;
        goto L4
    L11:
        r2 = "";
        goto L12
    L27:
        if (this.g.size() != r7) goto L29;
        return;
    L29:
        ResPersistUtils.p(r8, new HashSet(this.g.values()));
        m.l(ResPersistUtils.a, "preloadGiftVideo count:%d, skipCount:%d", new Object[]{Integer.valueOf(r11), Integer.valueOf(r12)});
    }

    private void V(List<GiftItemInfo> r17, List<com.yy.hiyo.wallet.prop.data.bean.a> r18, String r19) {
        ArrayList r0 = new ArrayList(r17);
        int r8 = this.e.size();
        ResPersistUtils.Dir r9 = ResPersistUtils.Dir.GIFT_SVGA;
        Iterator r10 = r0.iterator();
        int r12 = 0;
        int r13 = 0;
    L4:
        if (r10.hasNext() == false) goto L20;
        GiftItemInfo r1 = (GiftItemInfo) r10.next();
        if (r1 == null) goto L4;
        String[] r5 = {r1.getSvga(), r1.getFullScreenSvga(), r1.getKtvSvga(), r1.getReplaceSvga(), r1.getPreviewSvga(), r1.getVideoReplaceSvga(), r1.getBoxSvga(), r1.getMoodSvga(), r1.getTinySvga(), r1.getMoodBgSvga(), r1.getVoiceSvga(), r1.getFaceChangeSvga(), r1.getSvgaFlyConfig().getSplitSvga(), r1.getShootFly().getSvga(), r1.getShootEnd().getSvga()};
        List<String> r14 = w(r1);
        List<String> r2 = C(r1);
        boolean r15 = r1.isCheckResMd5();
        if (r1.isVisible() == true) goto L16;
        if (H(r1.getPropsId()) == false) goto L16;
        if (I(r9) == false) goto L16;
        r13 = ((r13 + p(r18, r9, r5)) + o(r18, r9, r14)) + o(r18, r9, r2);
    L16:
        if (J(r9, r12) == true) goto L17;
        r12 = (r12 + r(r15, this.e, r19, false, r5)) + q(r15, this.e, r19, r14);
        goto L4
    L17:
        r13 = r13 + 1;
        goto L4
    L20:
        if (this.e.size() != r8) goto L22;
        return;
    L22:
        ResPersistUtils.p(r9, new HashSet(this.e.values()));
        m.l(ResPersistUtils.a, "preloadSvga count:%d, skipCount:%d", new Object[]{Integer.valueOf(r12), Integer.valueOf(r13)});
    }

    private long W(int r3) {
        return r3 * 500;
    }

    private void X(com.yy.hiyo.wallet.prop.data.param.a r5, int r6, com.yy.hiyo.wallet.base.revenue.gift.event.e<k> r7) {
        boolean r0 = r.f(A(r5.a, r5.g));
        m.l("LoadPropListManager", "requestGiftList retryCount: %d, isCacheEmpty: %b, argv: %s", new Object[]{Integer.valueOf(r6), Boolean.valueOf(r0), r5});
        this.a.f(r5, r0, new C2504c(this, r5, r7, r6));
    }

    @NonNull
    private com.yy.hiyo.wallet.prop.data.param.a Y(String r4, long r5, int r7, int r8, String r9) {
        com.yy.hiyo.wallet.prop.data.param.a.b r0 = com.yy.hiyo.wallet.prop.data.param.a.a();
        r0.h(r7);
        r0.l(r4);
        r0.m(com.yy.appbase.account.b.n());
        r0.f(r5);
        r0.i(com.yy.appbase.account.b.v());
        r0.j(r8);
        r0.k(r9);
        return r0.g();
    }

    private static long Z() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return 300000;
    L5:
        if (d1.e("gift_list_request_frequency") == true) goto L7;
        return 300000;
    L7:
        return ((long) d1.k("gift_list_request_frequency")) * 1000;
    }

    public static /* synthetic */ void a(c r0, com.yy.hiyo.wallet.prop.data.param.a r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
        r0.K(r1, r2);
    }

    private void a0(com.yy.hiyo.wallet.prop.data.param.c r4, int r5, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r6) {
        m.l("LoadPropListManager", "requestPackageList retryCount: %d, argv: %s", new Object[]{Integer.valueOf(r5), r4});
        if (r4 != null) goto L5;
        return;
    L5:
        this.a.b(r4, new b(this, r4, r6, r5));
    }

    public static /* synthetic */ void b(c r0, List r1, String r2) {
        r0.L(r1, r2);
    }

    private com.yy.hiyo.wallet.prop.data.param.c b0(int r2, int r3, long r4) {
        com.yy.hiyo.wallet.prop.data.param.c.b r0 = com.yy.hiyo.wallet.prop.data.param.c.a();
        r0.e(r2);
        r0.g(r4);
        r0.f(r3);
        return r0.d();
    }

    static /* synthetic */ ArrayList c(c r0) {
        return r0.d;
    }

    static /* synthetic */ GiftExpandInfo d(c r0, int r1, int r2) {
        return r0.x(r1, r2);
    }

    public static boolean d0() {
        return d1.g("key_revenue_sdk_gift_cache", true);
    }

    static /* synthetic */ Map e(c r0) {
        return r0.j;
    }

    static /* synthetic */ GiftExpandInfo f(c r0) {
        return r0.k;
    }

    static /* synthetic */ GiftExpandInfo g(c r0, GiftExpandInfo r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ i h(c r0) {
        return r0.B();
    }

    static /* synthetic */ void i(c r0, List r1, String r2) {
        r0.R(r1, r2);
    }

    static /* synthetic */ SparseArray j(c r0) {
        return r0.c;
    }

    static /* synthetic */ long k(c r0, int r1) {
        return r0.W(r1);
    }

    static /* synthetic */ void l(c r0, com.yy.hiyo.wallet.prop.data.param.a r1, int r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        r0.X(r1, r2, r3);
    }

    static /* synthetic */ void m(c r0, com.yy.hiyo.wallet.prop.data.param.c r1, int r2, com.yy.hiyo.wallet.base.revenue.gift.event.e r3) {
        r0.a0(r1, r2, r3);
    }

    static /* synthetic */ GiftItemInfo n(c r0, List r1, int r2) {
        return r0.z(r1, r2);
    }

    private int o(List<com.yy.hiyo.wallet.prop.data.bean.a> r4, ResPersistUtils.Dir r5, List<String> r6) {
        int r0 = 0;
        if (r6 == null) goto L14;
        if (r4 == null) goto L14;
        Iterator<String> r7 = r6.iterator();
    L8:
        if (r7.hasNext() == false) goto L14;
        String r1 = r7.next();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        if (G(r4, r1) == false) goto L8;
        r4.add(new com.yy.hiyo.wallet.prop.data.bean.a(r1, r5));
        r0 = r0 + 1;
    L14:
        return r0;
    }

    private int p(List<com.yy.hiyo.wallet.prop.data.bean.a> r6, ResPersistUtils.Dir r7, String... r8) {
        int r0 = 0;
        if (r8 == null) goto L15;
        if (r6 == null) goto L15;
        int r1 = r8.length;
        int r2 = 0;
    L7:
        if (r0 >= r1) goto L14;
        String r3 = r8[r0];
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (G(r6, r3) == false) goto L13;
        r6.add(new com.yy.hiyo.wallet.prop.data.bean.a(r3, r7));
        r2 = r2 + 1;
    L13:
        r0 = r0 + 1;
        goto L7
    L14:
        return r2;
    L15:
        return 0;
    }

    private int q(boolean r5, Map<String, com.yy.appbase.resource.file.e> r6, String r7, List<String> r8) {
        if (r8 != null) goto L5;
        return 0;
    L5:
        Iterator<String> r9 = r8.iterator();
        int r1 = 0;
    L7:
        if (r9.hasNext() == false) goto L13;
        String r2 = r9.next();
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r6.containsKey(r2) == true) goto L7;
        r6.put(r2, P(r2, r5, false, r7));
        r1 = r1 + 1;
        goto L7
    L13:
        return r1;
    }

    private int r(boolean r6, Map<String, com.yy.appbase.resource.file.e> r7, String r8, boolean r9, String... r10) {
        int r0 = 0;
        if (r10 != null) goto L5;
        return 0;
    L5:
        int r1 = r10.length;
        int r2 = 0;
    L6:
        if (r0 >= r1) goto L13;
        String r3 = r10[r0];
        if (TextUtils.isEmpty(r3) == true) goto L12;
        if (r7.containsKey(r3) == true) goto L12;
        r7.put(r3, P(r3, r6, r9, r8));
        r2 = r2 + 1;
    L12:
        r0 = r0 + 1;
        goto L6
    L13:
        return r2;
    }

    private void s(List<com.yy.hiyo.wallet.prop.data.bean.a> r8) {
        String r0 = l.t();
        String r1 = VersionUtils.g();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.isEmpty() == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L9;
        return;
    L9:
        if (p1.k(r0, r1) == true) goto L41;
        com.yy.hiyo.wallet.base.k r2 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r2 != null) goto L15;
        return;
    L15:
        if (p1.N(CommonHttpHeader.getHagoAppVer()) > r2.i7().f()) goto L40;
        m.l(ResPersistUtils.a, "checkDeleteInvisibleRes count:%d", new Object[]{Integer.valueOf(r8.size())});
        Iterator<com.yy.hiyo.wallet.prop.data.bean.a> r3 = r8.iterator();
        int r4 = 0;
    L18:
        if (r3.hasNext() == false) goto L26;
        com.yy.hiyo.wallet.prop.data.bean.a r5 = r3.next();
        String r6 = this.l.a(r5.b());
        String r7 = ResPersistUtils.h(r5.a());
        if (TextUtils.isEmpty(r6) == true) goto L18;
        File r9 = new File(r7, r6);
        if (r9.exists() == false) goto L18;
        if (r9.isFile() == false) goto L18;
        r9.delete();
        r4 = r4 + 1;
        goto L18
    L26:
        m.l(ResPersistUtils.a, "checkDeleteInvisibleRes deleted count:%d", new Object[]{Integer.valueOf(r4)});
        r8.clear();
        return;
    L40:
        return;
    }

    private void t(final com.yy.hiyo.wallet.prop.data.param.a r7, boolean r8, final com.yy.hiyo.wallet.base.revenue.gift.event.e<k> r9) {
        long r0 = System.currentTimeMillis();
        if (r8 == true) goto L9;
        Long r3 = this.c.get(r7.a);
        if (r3 != null) goto L7;
    L8:
        r8 = true;
        goto L9
    L7:
        if (Math.abs(r0 - r3.longValue()) > Z()) goto L8;
    L9:
        m.l("LoadPropListManager", "requestGiftList, update: %s, argv: %s", new Object[]{Boolean.valueOf(r8), r7.toString()});
        if (r8 == false) goto L13;
        X(r7, 0, r9);
        return;
    L13:
        if (d0() == false) goto L15;
        u.q(new com.yy.hiyo.wallet.prop.a(this, r7, r9));
        return;
    L15:
        v(r7, r9);
    }

    private void v(com.yy.hiyo.wallet.prop.data.param.a r7, com.yy.hiyo.wallet.base.revenue.gift.event.e<k> r8) {
        List<GiftItemInfo> r0 = A(r7.a, r7.g);
        m.l("LoadPropListManager", "getFromCache argv: %s, list.size: %d", new Object[]{r7, Integer.valueOf(r.t(r0))});
        if (r.f(r0) == false) goto L6;
        X(r7, 0, r8);
        return;
    L6:
        if (com.yy.base.utils.g.e() == true) goto L8;
    L12:
        com.yy.hiyo.wallet.base.revenue.gift.c.c(r8, new k(r0, x(r7.a, r7.g), true));
        return;
    L8:
        if (d0() == false) goto L10;
        Context r1 = com.yy.base.g.b;
        String r2 = "SDK 礼物列表（优化）：内存";
    L11:
        ToastUtils.q(r1, r2, 1);
        goto L12
    L10:
        r1 = com.yy.base.g.b;
        r2 = "APP 礼物列表：内存";
        goto L11
    }

    private List<String> w(GiftItemInfo r7) {
        ArrayList r0 = new ArrayList();
        if (r7 != null) goto L29;
    L28:
        return r0;
    L29:
        HashMap<String, GiftItemInfo.LevelMultipleSvgas> r8 = r7.getLevelMultipleSvgas();     // Catch: Exception -> L26
        if (r8 == null) goto L28;
        Iterator<GiftItemInfo.LevelMultipleSvgas> r9 = r8.values().iterator();     // Catch: Exception -> L26
    L7:
        if (r9.hasNext() == false) goto L28;
        GiftItemInfo.LevelMultipleSvgas r1 = r9.next();     // Catch: Exception -> L26
        String r2 = r1.getSvga();     // Catch: Exception -> L26
        String r3 = r1.getFullScreenSvga();     // Catch: Exception -> L26
        String r4 = r1.getReplaceSvga();     // Catch: Exception -> L26
        if (TextUtils.isEmpty(r2) == true) goto L16;
        if (r2.endsWith(".svga") == false) goto L16;
        r0.add(r2);     // Catch: Exception -> L26
    L16:
        if (TextUtils.isEmpty(r3) == true) goto L21;
        if (r3.endsWith(".svga") == false) goto L21;
        r0.add(r3);     // Catch: Exception -> L26
    L21:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        if (r4.endsWith(".svga") == false) goto L7;
        r0.add(r4);     // Catch: Exception -> L26
    L26:
        e = move-exception;
        e.printStackTrace();
        goto L28
    }

    private GiftExpandInfo x(int r2, int r3) {
        return B().b(r2, r3);
    }

    private GiftItemInfo z(List<GiftItemInfo> r3, int r4) {
        Iterator<GiftItemInfo> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        GiftItemInfo r0 = r5.next();
        if (r0.getPropsId() != r4) goto L4;
        return r0;
    L8:
        return null;
    }

    public List<GiftItemInfo> A(int r3, int r4) {
        if (d0() == false) goto L7;
        return this.a.i(com.yy.hiyo.wallet.prop.data.param.a.a().h(r3).j(r4).g());
    L7:
        return B().d(r3, r4);
    }

    public List<GiftItemInfo> D(long r1, int r3) {
        return this.j.get(Long.valueOf(r1));
    }

    public void E(int r5, int r6, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r7) {
        this.a.getPropsDynamicResource(new com.yy.mobile.framework.revenuesdk.gift.requestparam.l(com.yy.appbase.account.b.n(), r5, r6), r7);
    }

    public void M(String r9, String r10, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftChannelConfig>> r11, @Nullable String r12) {
        com.yy.mobile.framework.revenuesdk.gift.requestparam.a r7 = new com.yy.mobile.framework.revenuesdk.gift.requestparam.a(com.yy.appbase.account.b.n(), r10, r9, 1802, "");
        if (TextUtils.isEmpty(r12) == true) goto L5;
        r7.h(r12);
    L5:
        m.l("LoadPropListManager", "loadClientChannelMapping sceneId: " + r9 + ", pluginId: " + r10 + ", gameId: " + r12, new Object[0]);
        this.a.d(r7, new a(this, r11, r12));
    }

    public void N(int r1, int r2, long r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r5) {
        a0(b0(r1, r2, r3), 0, r5);
    }

    public void O(String r8, long r9, int r11, int r12, com.yy.hiyo.wallet.base.revenue.prop.bean.b r13, boolean r14, com.yy.hiyo.wallet.base.revenue.gift.event.e<k> r15) {
        t(Y(r8, r9, r11, r12, Q(r13)), r14, r15);
    }

    public void c0(com.yy.hiyo.wallet.base.revenue.gift.bean.j r2) {
        o r0 = this.a;
        if (r0 == null) goto L6;
        r0.h(r2);
        return;
    }

    public void u() {
        this.c.clear();
    }

    public void y(List<Integer> r4, int r5, int r6, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r7) {
        if (d0() == false) goto L6;
        this.a.g(com.yy.hiyo.wallet.prop.data.param.b.a(r4).d(r5).e(r6).c(), r7);
        return;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<Integer> r8 = r4.iterator();
    L8:
        if (r8.hasNext() == false) goto L10;
        int r1 = r8.next().intValue();
        r0.add(B().c(r5, r1, r6));
        goto L8
    L10:
        r7.b(r0);
    }
}
