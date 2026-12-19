package com.yy.hiyo.wallet.prop.handler;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftMulBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.prop.im.ImGiftHandler;
import com.yy.hiyo.wallet.prop.sdk.n;
import com.yy.hiyo.wallet.prop.sdk.o;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class j implements i, com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d>, n<GiftPushBroMessage> {
    private final o a;
    private final com.yy.hiyo.wallet.prop.c b;
    private PropHandlerStack c;
    private h d;
    private t e;

    class a implements t {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r2) {
            if (r2.a == a0.q0) goto L5;
            return;
        L5:
            if (j.m(this.a) == null) goto L9;
            j.n(this.a, null);
            return;
        }
    }

    public j(o r2, com.yy.hiyo.wallet.prop.c r3) {
        this.e = new a(this);
        this.a = r2;
        this.b = r3;
    }

    static /* synthetic */ h m(j r0) {
        return r0.d;
    }

    static /* synthetic */ h n(j r0, h r1) {
        r0.d = r1;
        return r1;
    }

    private PropHandlerStack t() {
        if (this.c != null) goto L15;
        monitor-enter(j.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.c != null) goto L9;
        this.c = new PropHandlerStack();     // Catch: Throwable -> L11
        this.a.c(this);     // Catch: Throwable -> L11
        this.a.e(this);     // Catch: Throwable -> L11
    L9:
        monitor-exit(j.class);     // Catch: Throwable -> L11
    L15:
        return this.c;
    }

    private void w(String r3) {
        String r4 = p1.p("the handler of roomId(%s) had exist, only one handler for one roomId", new Object[]{r3});
        if (com.yy.base.g.f == true) goto L7;
        m.d("FTGiftHandlerManager", r4, new Object[0]);
        return;
    L7:
        throw new IllegalArgumentException(r4);
    }

    private void x() {
        if (this.d == null) goto L5;
        z.i().t(a0.q0, this.e);
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.b
    public /* synthetic */ void a(GiftBroadcastMessage r1) {
        com.yy.hiyo.wallet.base.revenue.prop.a.a(this, r1);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public List<GiftItemInfo> b(int r2, int r3) {
        return this.b.A(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void c(com.yy.hiyo.wallet.base.revenue.prop.e r7, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r8) {
        m.l("FTGiftHandlerManager", "loadPackageList handler: %s", new Object[]{r7});
        GiftHandlerParam r9 = r7.e();
        this.b.N(r9.getChannelId(), r9.getCurrencyType(), com.yy.appbase.account.b.n(), r8);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.b
    public /* bridge */ /* synthetic */ void d(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        u(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void e(com.yy.hiyo.wallet.base.revenue.gift.bean.j r2) {
        this.b.c0(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void f(int r2, int r3, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r4) {
        this.b.E(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.n
    public /* bridge */ /* synthetic */ void g(@NonNull GiftPushBroMessage r1) {
        v(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public List<GiftItemInfo> h(long r2, int r4) {
        return this.b.D(r2, r4);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.b
    public /* synthetic */ void i(GiftMulBroadcastMessage r1) {
        com.yy.hiyo.wallet.base.revenue.prop.a.b(this, r1);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void j(com.yy.hiyo.wallet.base.revenue.prop.e r4) {
        if (r4.e().scene == GiftHandlerParam.SCENE_IM) goto L11;
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(r4.a());
        if (r1.v() == null) goto L11;
        if (r1.v().savingStatesForTeamUp == false) goto L11;
        this.d = new h(r1.e());
        z.i().p(a0.q0, this.e);
    L11:
        PropHandlerStack r2 = this.c;
        if (r2 == null) goto L15;
        r2.remove(r4.a());
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void k(com.yy.hiyo.wallet.prop.data.param.d r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r3) {
        this.a.a(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.i
    public void l(com.yy.hiyo.wallet.base.revenue.prop.e r12, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r13, boolean r14) {
        m.l("FTGiftHandlerManager", "loadGiftList handler: %s", new Object[]{r12});
        GiftHandlerParam r0 = r12.e();
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r1 = r0.getExpand();
        if (r1 != null) goto L5;
        r1 = new com.yy.hiyo.wallet.base.revenue.prop.bean.b();
        r0.setExpand(r1);
    L5:
        r1.a(r12.D());
        this.b.O(r0.getRoomId(), r0.getAnchorUid(), r0.getChannelId(), r0.getCurrencyType(), r0.getExpand(), r14, r13);
    }

    @NonNull
    public com.yy.hiyo.wallet.base.revenue.prop.c o(@NonNull GiftHandlerParam r4) {
        m.l("FTGiftHandlerManager", "createHandler param: %s", new Object[]{r4});
        String r0 = r4.getRoomId();
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = r(r0);
        x();
        if ((r1 instanceof com.yy.hiyo.wallet.base.revenue.gift.d) == false) goto L5;
        w(r0);
        s(r0);
        r1 = null;
    L5:
        if (r1 != null) goto L8;
        com.yy.hiyo.wallet.prop.crystal.b r2 = new com.yy.hiyo.wallet.prop.crystal.b(r4, this);
        t().push(r2);
        return r2;
    L8:
        w(r0);
        return (com.yy.hiyo.wallet.base.revenue.prop.c) r1;
    }

    @NonNull
    public com.yy.hiyo.wallet.base.revenue.gift.d p(@NonNull GiftHandlerParam r4) {
        m.l("FTGiftHandlerManager", "createHandler param: %s", new Object[]{r4});
        String r0 = r4.getRoomId();
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = r(r0);
        x();
        if ((r1 instanceof com.yy.hiyo.wallet.base.revenue.prop.c) == false) goto L5;
        w(r0);
        s(r0);
        r1 = null;
    L5:
        if (r1 != null) goto L8;
        com.yy.hiyo.wallet.prop.gift.b r2 = new com.yy.hiyo.wallet.prop.gift.b(r4, this);
        t().push(r2);
        return r2;
    L8:
        w(r0);
        return (com.yy.hiyo.wallet.base.revenue.gift.d) r1;
    }

    @NonNull
    public com.yy.hiyo.wallet.base.revenue.gift.im.a q(@NonNull GiftHandlerParam r4) {
        m.l("FTGiftHandlerManager", "createImGiftHandler param: %s", new Object[]{r4});
        String r0 = r4.getRoomId();
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = r(r0);
        x();
        if ((r1 instanceof com.yy.hiyo.wallet.base.revenue.gift.d) == false) goto L5;
        w(r0);
        s(r0);
        r1 = null;
    L5:
        if (r1 != null) goto L8;
        ImGiftHandler r2 = new ImGiftHandler(r4, this);
        t().push(r2);
        return r2;
    L8:
        w(r0);
        return (com.yy.hiyo.wallet.base.revenue.gift.im.a) r1;
    }

    @Nullable
    public com.yy.hiyo.wallet.base.revenue.prop.e r(String r2) {
        PropHandlerStack r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.search(r2);
    }

    public void s(String r2) {
        PropHandlerStack r0 = this.c;
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.revenue.prop.e r3 = r0.search(r2);
        if (r3 == null) goto L9;
        r3.t();
        return;
    L9:
        return;
    }

    public void u(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        m.l("FTGiftHandlerManager", "onBroadcast result: %s", new Object[]{r5});
        if (this.c != null) goto L6;
        m.l("FTGiftHandlerManager", "onBroadcast mHandlerStack is null ", new Object[0]);
        return;
    L6:
        h r0 = this.d;
        if (r0 == null) goto L9;
        r0.a(r5);
    L9:
        String r1 = r5.u();
        if (TextUtils.isEmpty(r1) == false) goto L13;
        m.d("FTGiftHandlerManager", "onBroadcast result roomId is empty", new Object[0]);
        return;
    L13:
        com.yy.hiyo.wallet.base.revenue.prop.e r3 = this.c.search(r1);
        if (r3 != null) goto L17;
        m.d("FTGiftHandlerManager", "onBroadcast handler is null " + r1, new Object[0]);
        return;
    L17:
        r3.m(r5);
    }

    public void v(@NonNull GiftPushBroMessage r5) {
        int r1 = 0;
        m.l("FTGiftHandlerManager", "onPush result: %s", new Object[]{r5});
        if (this.c != null) goto L7;
        m.l("FTGiftHandlerManager", "onBroadcast mHandlerStack is null ", new Object[0]);
        return;
    L7:
        if (r1 >= this.c.size()) goto L12;
        com.yy.hiyo.wallet.base.revenue.prop.e r0 = this.c.get(r1);
        if (r0 == null) goto L11;
        r0.r(r5);
    L11:
        r1 = r1 + 1;
        goto L7
    }
}
