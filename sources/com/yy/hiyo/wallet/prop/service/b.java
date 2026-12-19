package com.yy.hiyo.wallet.prop.service;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftChannelConfig;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.bean.l;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.handler.j;
import com.yy.hiyo.wallet.prop.sdk.h;
import com.yy.hiyo.wallet.prop.sdk.o;
import com.yy.hiyo.wallet.prop.service.config.PropConfigService;
import com.yy.hiyo.wallet.prop.service.guide.CrystalPropGuideService;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b implements k, t {
    private final o a;
    private final com.yy.hiyo.wallet.prop.c b;
    private j c;
    private h d;
    private com.yy.hiyo.wallet.base.service.a f;
    private final com.yy.hiyo.wallet.base.service.b g;
    private boolean h;

    class a implements com.yy.mobile.framework.revenuesdk.gift.o<GetPropsPartsResult> {
        final /* synthetic */ e a;
        final /* synthetic */ b b;

        a(b r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GetPropsPartsResult r2) {
            this.a.b(r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r2, String r3) {
            this.a.onFailed(r2, r3);
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(GetPropsPartsResult r1) {
            a(r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.service.b$b, reason: collision with other inner class name */
    class RunnableC2541b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ b b;

        RunnableC2541b(b r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.b(this.b).u(this.a);
        }
    }

    class c implements e<List<GiftItemInfo>> {
        final /* synthetic */ e a;
        final /* synthetic */ b b;

        c(b r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<GiftItemInfo> r3) {
            if (r3 != null) goto L4;
        L6:
            this.a.onFailed(-1, "[local]: getGift is Empty");
            return;
        L4:
            if (r3.size() <= 0) goto L6;
            this.a.b(r3.get(0));
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            this.a.onFailed(r2, r3);
        }
    }

    public b() {
        this.h = true;
        com.yy.hiyo.wallet.prop.sdk.j r0 = new com.yy.hiyo.wallet.prop.sdk.j();
        this.a = r0;
        this.b = new com.yy.hiyo.wallet.prop.c(r0);
        this.g = new PropConfigService();
        z.i().p(com.yy.framework.core.e.q, this);
    }

    static /* synthetic */ j b(b r0) {
        return r0.d();
    }

    private h c() {
        if (this.d != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.d != null) goto L9;
        this.d = new h();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return this.d;
    }

    private j d() {
        if (this.c != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.c != null) goto L9;
        this.c = new j(this.a, this.b);     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return this.c;
    }

    @Override // com.yy.hiyo.wallet.base.k
    @NonNull
    public com.yy.hiyo.wallet.base.service.a F6() {
        if (this.f != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.f != null) goto L9;
        this.f = new CrystalPropGuideService();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return this.f;
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Hz(int r2, List<Integer> r3, int r4, e<List<GiftItemInfo>> r5) {
        this.b.y(r3, r2, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Jw(String r2, String r3, e<List<GiftChannelConfig>> r4, @Nullable String r5) {
        this.b.M(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void K6(int r2, e<GiftItemInfo> r3) {
        qM(GiftChannel.USER_ALL_CHANNEL.getChannel(), r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void KH(String r10, long r11, int r13, com.yy.hiyo.wallet.base.revenue.prop.bean.b r14, boolean r15, e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r16) {
        aB(r10, r11, r13, r14, r15, 1805, r16);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void On(int r2, List<Integer> r3, e<List<GiftItemInfo>> r4) {
        Hz(r2, r3, 1805, r4);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public <T> void P9(@NonNull l r5, @NonNull e<T> r6) {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(GetPropsPartsResult.PartType.NEW_BACKGROUND.getValue()));
        r0.add(Integer.valueOf(GetPropsPartsResult.PartType.BACKGROUND.getValue()));
        com.yy.mobile.framework.revenuesdk.gift.requestparam.c r7 = com.yy.mobile.framework.revenuesdk.gift.requestparam.c.e(r5.b(), r5.c(), r5.a()).b(r0).a();
        this.a.getPropsParts(r7, new a(this, r6));
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void PF(List<Integer> r2, e<List<GiftItemInfo>> r3) {
        On(GiftChannel.USER_ALL_CHANNEL.getChannel(), r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Qr(boolean r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.wallet.base.k
    public d RD(String r2) {
        return c().i(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    @NonNull
    public com.yy.hiyo.wallet.base.revenue.gift.d RK(@NonNull GiftHandlerParam r2) {
        r2.setCurrencyType(1805);
        return d().p(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public boolean SI() {
        if (((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.c().U(com.duowan.hiyo.dress.base.b.class)).Yc() == false) goto L7;
        return false;
    L7:
        return this.h;
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Ug(com.yy.hiyo.wallet.base.revenue.prop.b<d> r2) {
        this.a.c(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Up(d r2) {
        if (u.O() == false) goto L5;
        d().u(r2);
        return;
    L5:
        u.W(new RunnableC2541b(this, r2));
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Yw(int r7, int r8, long r9, e<List<GiftItemInfo>> r11) {
        this.b.N(r7, r8, r9, r11);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void Zb(String r2, @NonNull com.yy.appbase.callback.b<d> r3) {
        c().m(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void aB(String r11, long r12, int r14, com.yy.hiyo.wallet.base.revenue.prop.bean.b r15, boolean r16, int r17, e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r18) {
        this.b.O(r11, r12, r14, r17, r15, r16, r18);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void cA(com.yy.hiyo.wallet.base.revenue.prop.b<d> r2) {
        this.a.j(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void fG(GiftItemInfo r1, String r2) {
        com.yy.hiyo.wallet.prop.gift.statis.a.y0(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    @NonNull
    public com.yy.hiyo.wallet.base.service.b i7() {
        return this.g;
    }

    @Override // com.yy.hiyo.wallet.base.k
    public com.yy.hiyo.wallet.base.revenue.prop.c lF(@NonNull GiftHandlerParam r2) {
        r2.setCurrencyType(1826);
        return d().o(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void lj(String r2, @NonNull com.yy.appbase.callback.b<d> r3) {
        c().j(r2, r3);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2.a != com.yy.framework.core.e.q) goto L6;
        this.b.u();
        return;
    }

    @Override // com.yy.hiyo.wallet.base.k
    public com.yy.hiyo.wallet.base.revenue.gift.im.a ph(@NonNull GiftHandlerParam r2) {
        r2.setCurrencyType(1805);
        return d().q(r2);
    }

    @Override // com.yy.hiyo.wallet.base.k
    public void qM(int r2, int r3, e<GiftItemInfo> r4) {
        On(r2, Collections.singletonList(Integer.valueOf(r3)), new c(this, r4));
    }

    @Override // com.yy.hiyo.wallet.base.k
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.prop.e qm(String r2) {
        j r0 = this.c;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.r(r2);
    }
}
