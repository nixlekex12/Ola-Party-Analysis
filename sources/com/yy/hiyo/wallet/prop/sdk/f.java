package com.yy.hiyo.wallet.prop.sdk;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.config.ra;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftMulBroadcastMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.TestOnly;

/* JADX INFO: loaded from: classes9.dex */
class f implements m {
    private com.yy.hiyo.wallet.prop.sdk.h a;
    private List<com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d>> b;
    private List<n<GiftPushBroMessage>> c;
    private com.yy.base.taskexecutor.j d;
    private com.yy.hiyo.proto.thirdnotify.b<GiftBroadcastMessage> e;
    private com.yy.hiyo.proto.thirdnotify.b<GiftMulBroadcastMessage> f;
    private com.yy.hiyo.proto.thirdnotify.b<GiftPushBroMessage> g;
    private com.yy.hiyo.proto.thirdnotify.b<GiftBroadcastMessage> h;

    class a implements com.yy.hiyo.proto.thirdnotify.b<GiftBroadcastMessage> {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.a;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NonNull GiftBroadcastMessage r4) {
            com.yy.base.logger.m.l("FTGiftBroadcast", "mSendGiftBro notify: %d", new Object[]{Integer.valueOf(r4.getPropsId())});
            f.i(this.a, r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GiftBroadcastMessage) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b implements com.yy.hiyo.proto.thirdnotify.b<GiftMulBroadcastMessage> {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.c;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NonNull GiftMulBroadcastMessage r4) {
            com.yy.base.logger.m.l("FTGiftBroadcast", "mSendMulGiftBro notify: %d", new Object[]{Integer.valueOf(r4.getPropsId())});
            f.j(this.a, r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GiftMulBroadcastMessage) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c implements com.yy.hiyo.proto.thirdnotify.b<GiftPushBroMessage> {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(c r0, GiftPushBroMessage r1) {
            r0.b(r1);
        }

        private /* synthetic */ void b(GiftPushBroMessage r2) {
            f.l(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.b;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void c(@NonNull final GiftPushBroMessage r4) {
            com.yy.base.logger.m.l("FTGiftBroadcast", "mSendGiftPush notify: %d", new Object[]{Integer.valueOf(r4.getPropsId())});
            f.k(this.a, new com.yy.hiyo.wallet.prop.sdk.g(this, r4));
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            c((GiftPushBroMessage) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class d implements com.yy.hiyo.proto.thirdnotify.b<GiftBroadcastMessage> {
        final /* synthetic */ f a;

        d(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            return com.yy.hiyo.proto.thirdnotify.c.e;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NonNull GiftBroadcastMessage r4) {
            com.yy.base.logger.m.l("FTGiftBroadcast", "mComboGiftBro notify: %d", new Object[]{Integer.valueOf(r4.getPropsId())});
            f.i(this.a, r4);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.thirdnotify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ String h1() {
            return com.yy.hiyo.proto.thirdnotify.a.b(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((GiftBroadcastMessage) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class e implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ GiftBroadcastMessage a;
        final /* synthetic */ f b;

        e(f r1, GiftBroadcastMessage r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBroAsync result or giftInfo is null", new Object[0]);
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, Object... r5) {
            if (r4 != null) goto L4;
        L6:
            com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftBroAsync result or giftInfo is null", new Object[0]);
            return;
        L4:
            if (r4.p() == null) goto L6;
            f.m(this.b, this.a.getBusinessType(), r4, this.a, null);
            f.n(this.b, this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.sdk.f$f, reason: collision with other inner class name */
    class C2538f implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ int a;
        final /* synthetic */ GiftBroadcastMessage b;
        final /* synthetic */ f c;

        C2538f(f r1, int r2, GiftBroadcastMessage r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, Object... r5) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.p() == null) goto L8;
            r4.o().f(this.a);
            f.m(this.c, this.b.getBusinessType(), r4, this.b, null);
            return;
        }
    }

    class g implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ int a;
        final /* synthetic */ GiftMulBroadcastMessage b;
        final /* synthetic */ f c;

        g(f r1, int r2, GiftMulBroadcastMessage r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, Object... r5) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.p() == null) goto L8;
            r4.o().f(this.a);
            f.m(this.c, this.b.getBusinessType(), r4, null, this.b);
            return;
        }
    }

    class h implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ GiftMulBroadcastMessage a;
        final /* synthetic */ f b;

        h(f r1, GiftMulBroadcastMessage r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.d("FTGiftBroadcast", "onFail handleGiftMulBroAsync result or giftInfo is null", new Object[0]);
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, Object... r5) {
            if (r4 != null) goto L4;
        L6:
            com.yy.base.logger.m.d("FTGiftBroadcast", "handleGiftMulBroAsync result or giftInfo is null", new Object[0]);
            return;
        L4:
            if (r4.p() == null) goto L6;
            f.m(this.b, this.a.getBusinessType(), r4, null, this.a);
            f.o(this.b, this.a);
        }
    }

    class i implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ GiftPushBroMessage a;
        final /* synthetic */ f b;

        i(f r1, GiftPushBroMessage r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<GiftItemInfo> r3) {
            if (r3 != null) goto L4;
        L6:
            Iterator r4 = f.p(this.b).iterator();
        L8:
            if (r4.hasNext() == false) goto L12;
            n r0 = (n) r4.next();
            if (r0 == null) goto L8;
            r0.g(this.a);
            goto L8
        L12:
            return;
        L4:
            if (r3.size() <= 0) goto L6;
            this.a.setGiftItemInfo(r3.get(0));
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            Iterator r4 = f.p(this.b).iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            n r5 = (n) r4.next();
            if (r5 == null) goto L4;
            r5.g(this.a);
            goto L4
        }
    }

    public f() {
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
        this.d = u.k();
        this.e = new a(this);
        this.f = new b(this);
        this.g = new c(this);
        this.h = new d(this);
        this.a = new com.yy.hiyo.wallet.prop.sdk.h();
        com.yy.hiyo.proto.r.o().D(GiftBroadcastMessage.class, this.e);
        com.yy.hiyo.proto.r.o().D(GiftPushBroMessage.class, this.g);
        com.yy.hiyo.proto.r.o().D(GiftBroadcastMessage.class, this.h);
        com.yy.hiyo.proto.r.o().D(GiftMulBroadcastMessage.class, this.f);
    }

    private /* synthetic */ void A(GiftBroadcastMessage r3, int r4) {
        this.a.e(r3, new C2538f(this, r4, r3));
    }

    private /* synthetic */ void B(GiftMulBroadcastMessage r3, int r4) {
        this.a.f(r3, new g(this, r4, r3));
    }

    private void C(int r9, @NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r10, @Nullable GiftBroadcastMessage r11, @Nullable GiftMulBroadcastMessage r12) {
        if (com.yy.base.utils.r.f(this.b) == false) goto L6;
        com.yy.base.logger.m.l("FTGiftBroadcast", "notifyResult mBroadcastListeners.size = 0", new Object[0]);
        return;
    L6:
        Iterator<com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d>> r0 = this.b.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        q(r0.next(), r10, r9, r11, r12);
        goto L8
    }

    @TestOnly
    private void D(final GiftBroadcastMessage r5) {
        final int r1 = 1;
        if (ra.a("gift") == true) goto L9;
        if (com.yy.base.utils.g.e() == true) goto L7;
        return;
    L7:
        if (d1.l("env_svga_gift_ani_test", -1) == 1) goto L9;
        return;
    L9:
        if (r1 >= 100) goto L15;
        u.X(new com.yy.hiyo.wallet.prop.sdk.c(this, r5, r1), r1 * 1000);
        r1 = r1 + 1;
        goto L9
    }

    @TestOnly
    private void E(final GiftMulBroadcastMessage r5) {
        final int r1 = 1;
        if (ra.a("gift") == true) goto L9;
        if (com.yy.base.utils.g.e() == true) goto L7;
        return;
    L7:
        if (d1.l("env_svga_gift_ani_test", -1) == 1) goto L9;
        return;
    L9:
        if (r1 >= 100) goto L15;
        u.X(new com.yy.hiyo.wallet.prop.sdk.e(this, r5, r1), r1 * 1000);
        r1 = r1 + 1;
        goto L9
    }

    public static /* synthetic */ void d(f r0, GiftBroadcastMessage r1) {
        r0.y(r1);
    }

    public static /* synthetic */ void e(f r0, GiftMulBroadcastMessage r1) {
        r0.z(r1);
    }

    public static /* synthetic */ void f(com.yy.hiyo.wallet.base.revenue.prop.b r0, Object r1, GiftBroadcastMessage r2, GiftMulBroadcastMessage r3) {
        x(r0, r1, r2, r3);
    }

    public static /* synthetic */ void g(f r0, GiftMulBroadcastMessage r1, int r2) {
        r0.B(r1, r2);
    }

    public static /* synthetic */ void h(f r0, GiftBroadcastMessage r1, int r2) {
        r0.A(r1, r2);
    }

    static /* synthetic */ void i(f r0, GiftBroadcastMessage r1) {
        r0.s(r1);
    }

    static /* synthetic */ void j(f r0, GiftMulBroadcastMessage r1) {
        r0.u(r1);
    }

    static /* synthetic */ void k(f r0, Runnable r1) {
        r0.r(r1);
    }

    static /* synthetic */ void l(f r0, GiftPushBroMessage r1) {
        r0.w(r1);
    }

    static /* synthetic */ void m(f r0, int r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, GiftBroadcastMessage r3, GiftMulBroadcastMessage r4) {
        r0.C(r1, r2, r3, r4);
    }

    static /* synthetic */ void n(f r0, GiftBroadcastMessage r1) {
        r0.D(r1);
    }

    static /* synthetic */ void o(f r0, GiftMulBroadcastMessage r1) {
        r0.E(r1);
    }

    static /* synthetic */ List p(f r0) {
        return r0.c;
    }

    private <T> void q(final com.yy.hiyo.wallet.base.revenue.prop.b<T> r1, @NonNull final T r2, int r3, @Nullable final GiftBroadcastMessage r4, @Nullable final GiftMulBroadcastMessage r5) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L11;
        r1.d(r2);
        if (r4 == null) goto L9;
        r1.a(r4);
    L9:
        if (r5 == null) goto L13;
        r1.i(r5);
        return;
    L13:
        return;
    L11:
        u.W(new com.yy.hiyo.wallet.prop.sdk.d(r1, r2, r4, r5));
    }

    private void r(Runnable r4) {
        this.d.execute(r4, 0);
    }

    private void s(@NonNull final GiftBroadcastMessage r2) {
        r(new com.yy.hiyo.wallet.prop.sdk.b(this, r2));
    }

    private void t(GiftBroadcastMessage r3) {
        this.a.e(r3, new e(this, r3));
    }

    private void u(final GiftMulBroadcastMessage r2) {
        r(new com.yy.hiyo.wallet.prop.sdk.a(this, r2));
    }

    private void v(GiftMulBroadcastMessage r3) {
        this.a.f(r3, new h(this, r3));
    }

    private void w(GiftPushBroMessage r3) {
        if (com.yy.base.utils.r.f(this.c) == true) goto L8;
        if (r3 == null) goto L8;
        this.a.g(r3, new i(this, r3));
        return;
    L8:
        com.yy.base.logger.m.l("FTGiftBroadcast", "notifyResult mPushListeners.size = 0", new Object[0]);
    }

    private static /* synthetic */ void x(com.yy.hiyo.wallet.base.revenue.prop.b r0, Object r1, GiftBroadcastMessage r2, GiftMulBroadcastMessage r3) {
        r0.d(r1);
        if (r2 == null) goto L5;
        r0.a(r2);
    L5:
        if (r3 == null) goto L8;
        r0.i(r3);
        return;
    }

    private /* synthetic */ void y(GiftBroadcastMessage r1) {
        t(r1);
    }

    private /* synthetic */ void z(GiftMulBroadcastMessage r1) {
        v(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.m
    public void a(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.b.contains(r2) == true) goto L8;
        this.b.add(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.m
    public void b(n<GiftPushBroMessage> r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.c.contains(r2) == true) goto L8;
        this.c.add(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.sdk.m
    public void c(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.b.contains(r2) == false) goto L8;
        this.b.remove(r2);
        return;
    }
}
