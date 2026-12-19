package com.yy.hiyo.wallet.prop.common.flash;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.SceneOptConfigItem;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftFlashLocation;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.PriorityBlockingQueue;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class f implements h {
    private final int a;
    private int b;
    private int c;
    private final Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.d> d;
    private final Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.d> e;
    private GiftFlashLocation f;
    private d g;
    private d h;
    private d i;
    private Random j;
    private final int k;
    private final int l;
    private int m;

    @Nullable
    private p n;

    @NonNull
    private final GiftHandlerParam o;
    private com.yy.hiyo.wallet.prop.handler.i p;
    private e q;
    private boolean r;
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> s;

    class a implements com.yy.appbase.degrade.c<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            f.f(this.a, true);
            f.g(this.a);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            f.f(this.a, false);
        }

        @Override // com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, float r2, int r3, int r4) {
            return j(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.wallet.base.revenue.gift.bean.d> d(@NotNull List<? extends com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1, float r2, int r3, int r4) {
            return com.yy.hiyo.wallet.base.revenue.gift.c.f(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            return h(r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            i(r1);
        }

        public boolean h(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            return r1.y();
        }

        public void i(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            f.i(this.a, r2);
        }

        @NotNull
        public DiscardResult j(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, float r2, int r3, int r4) {
            List r5 = com.yy.hiyo.wallet.base.revenue.gift.c.f(f.h(this.a), r2, r3, r4);
            if (r5 == null) goto L5;
            f.h(this.a).removeAll(r5);
            return DiscardResult.DISCARD_ADD_NEW;
        L5:
            return DiscardResult.NONE;
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d a;
        final /* synthetic */ f b;

        b(f r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<GiftItemInfo> r6) {
            GiftItemInfo r0 = f.j(this.b, this.a.e().p, r6);
            Iterator<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r1 = this.a.e().n.iterator();
        L4:
            if (r1.hasNext() == false) goto L14;
            com.yy.hiyo.wallet.base.revenue.prop.bean.a r2 = r1.next();
            GiftItemInfo r3 = f.j(this.b, r2.a, r6);
            if (r3 == null) goto L4;
            if (r0 == null) goto L4;
            com.yy.hiyo.wallet.base.revenue.gift.bean.d r4 = com.yy.hiyo.wallet.base.revenue.gift.c.h(this.a, r2, r3);
            r2.d = r3;
            r2.e = r0;
            if (this.a.w() <= 0) goto L13;
            if (this.a.w() == r2.a) goto L4;
        L13:
            f.k(this.b).a(r4, f.h(this.b).size());
            goto L4
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, String r2) {
        }
    }

    public f(ViewGroup r12, GiftHandlerParam r13, p r14, com.yy.hiyo.wallet.prop.handler.i r15, boolean r16) {
        this.d = new PriorityBlockingQueue();
        this.e = new PriorityBlockingQueue();
        this.i = null;
        this.m = 0;
        this.r = true;
        this.o = r13;
        GiftFlashLocation r1 = r13.getFlashLocation();
        this.f = r1;
        this.m = r1.getEnterType();
        this.n = r14;
        this.p = r15;
        if (r16 == false) goto L5;
        float r2 = 34.0f;
    L6:
        this.b = w0.d(r2);
        int r3 = w0.g(r12.getContext());
        this.l = r3;
        int r4 = w0.d(140.0f);
        this.k = r4;
        int r5 = this.f.getMarginTop();
        this.a = (r3 - r4) - this.b;
        int r9 = x(r5);
        this.g = new d(r12, t(this.f), r(r9, true), this, true, r16);
        this.h = new d(r12, t(this.f), r(r9, false), this, false, r16);
        com.yy.base.event.kvo.a.c(this.f, this);
        return;
    L5:
        r2 = 60.0f;
        goto L6
    }

    static /* synthetic */ boolean f(f r0, boolean r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ void g(f r0) {
        r0.u();
    }

    static /* synthetic */ Queue h(f r0) {
        return r0.e;
    }

    static /* synthetic */ void i(f r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        r0.m(r1);
    }

    static /* synthetic */ GiftItemInfo j(f r0, int r1, List r2) {
        return r0.p(r1, r2);
    }

    static /* synthetic */ com.yy.appbase.degrade.b k(f r0) {
        return r0.q();
    }

    private void m(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r0 = r3.o();
        if (r3.z() == false) goto L7;
        Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1 = this.d;
    L5:
        r1.offer(r3);
    L14:
        u();
        return;
    L7:
        if (this.e.isEmpty() == false) goto L9;
    L8:
        r1 = this.e;
        goto L5
    L9:
        if (r0 != null) goto L11;
    L13:
        n(r3);
        goto L14
    L11:
        if (r0.b() != 1) goto L13;
        goto L13
    }

    private void n(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r15) {
        int r1 = 0;
        com.yy.base.logger.m.l("GiftFlashPresenter", "crossGift result: %s", new Object[]{r15});
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = this.e.peek();
        com.yy.base.logger.m.o();
        if (r0 != null) goto L5;
    L37:
        this.e.offer(r15);
        return;
    L5:
        if (r0.b() > r15.b()) goto L37;
        int r3 = r15.o().b();
        int r4 = r15.b();
        int r5 = Integer.MAX_VALUE;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r6 = this.e.iterator();
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r7 = null;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r8 = null;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r9 = null;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r10 = null;
        int r11 = 0;
    L9:
        if (r6.hasNext() == false) goto L35;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r12 = r6.next();
        if (r0.a(r12) >= 0) goto L14;
        r0 = r12;
    L14:
        if (r12.b() != r4) goto L26;
        if (r9 != null) goto L17;
        r9 = r12;
    L17:
        if (r10 != null) goto L20;
        r10 = r12;
    L20:
        if (r9.a(r12) <= 0) goto L23;
        r9 = r12;
        goto L26
    L23:
        if (r10.a(r12) > 0) goto L26;
        r10 = r12;
    L26:
        if (r15.equals(r12) == false) goto L9;
        int r13 = r12.o().b();
        if (r13 >= r3) goto L31;
        if (r13 <= r11) goto L31;
        r8 = r12;
        r11 = r13;
    L31:
        if (r13 <= r3) goto L9;
        if (r13 >= r5) goto L9;
        r7 = r12;
        r5 = r13;
        goto L9
    L35:
        if (r0.b() >= r15.b()) goto L39;
        com.yy.base.logger.m.l("GiftFlashPresenter", "crossGift no more lower level priority in queue", new Object[0]);
        goto L37
    L39:
        if (r7 == null) goto L45;
        r1 = r7.s() - ((r5 - r3) * 5);
        if (r11 > 0) goto L43;
    L55:
        r15.C(r1);
        goto L37
    L43:
        if (r1 >= r8.s()) goto L55;
        r1 = (r8.s() + r3) - r11;
        goto L55
    L45:
        if (r8 == null) goto L55;
        if (r10 == null) goto L54;
        int r2 = r10.s() - r8.s();
        if (r2 >= 20) goto L51;
        r1 = r10.s() + ((r3 - r11) * 5);
        goto L55
    L51:
        if (this.j != null) goto L53;
        this.j = new Random();
    L53:
        r1 = r8.s() + this.j.nextInt(r2);
        goto L55
    L54:
        r1 = r8.s() + ((r3 - r11) * 5);
        goto L55
    }

    private GiftItemInfo p(int r4, List<GiftItemInfo> r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Iterator<GiftItemInfo> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        GiftItemInfo r1 = r6.next();
        if (r1.getPropsId() != r4) goto L7;
        return r1;
    L11:
        return null;
    }

    @NotNull
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> q() {
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r0 = this.s;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("gift_flash", new a(this));
        this.s = r1;
        return r1;
    }

    private int r(int r3, boolean r4) {
        int r0 = this.m;
        if (r0 != 0) goto L9;
        if (r4 == false) goto L7;
        return r3;
    L7:
        return r3 - this.b;
    L9:
        if (r0 != 1) goto L14;
        if (r4 == false) goto L13;
        return r3;
    L13:
        return r3 + this.b;
    L14:
        return 0;
    }

    private boolean s() {
        com.yy.appbase.degrade.a r0 = (com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class);
        if (r0 == null) goto L12;
        SceneOptConfigItem r2 = r0.PA("gift_flash");
        if (r2 != null) goto L7;
        return false;
    L7:
        if (r0.j5() == true) goto L9;
        return false;
    L9:
        if (r2.isCloseFlyMic == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    private int t(GiftFlashLocation r1) {
        if (this.c != 0) goto L6;
        this.c = w0.d(10.0f);
    L6:
        return this.c;
    }

    private void u() {
        v(this.g);
        v(this.h);
    }

    private void v(d r5) {
        if (this.r == true) goto L6;
        com.yy.base.logger.m.l("GiftFlashPresenter", "nextAnimator canAnimate: false, size: %d", new Object[]{Integer.valueOf(this.e.size())});
        return;
    L6:
        if (r5 != null) goto L9;
        return;
    L9:
        if (this.d.isEmpty() == true) goto L26;
        if (this.i == null) goto L13;
    L16:
        d r0 = this.i;
        if (r0 == null) goto L26;
        if (r0 != r5) goto L26;
        if (r5.n() == false) goto L22;
    L23:
        w(this.d.poll(), r5);
        return;
    L22:
        if (r5.o() == false) goto L26;
    L13:
        if (r5.o() == false) goto L16;
        this.i = r5;
        w(this.d.poll(), r5);
        return;
    L26:
        if (this.e.isEmpty() == false) goto L28;
    L33:
        com.yy.base.logger.m.l("GiftFlashPresenter", "nextAnimator isIdle %s", new Object[]{Boolean.valueOf(r5.o())});
        return;
    L28:
        if (this.i == r5) goto L33;
        if (r5.o() == false) goto L33;
        w(this.e.poll(), r5);
    }

    private void w(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r6, d r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        boolean r0 = true;
        Object[] r1 = new Object[1];
        if (r6.o() == null) goto L7;
        Object r2 = Integer.valueOf(r6.o().b());
    L8:
        r1[0] = r2;
        com.yy.base.logger.m.b("GiftFlashPresenter", "realStartAnim %s", r1);
        if (r6.e() != null) goto L11;
    L13:
        r0 = false;
    L14:
        r7.i(r6);
        if (this.n == null) goto L20;
        if (s() == true) goto L20;
        this.n.b(r0, r6, r7.m());
    L20:
        if (this.o.getBehavior().l() != 19) goto L23;
        r7.r(((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).SI());
        return;
    L23:
        return;
    L11:
        if (r6.e().p <= 0) goto L13;
    L7:
        r2 = "";
        goto L8
    }

    private int x(int r2) {
        int r0 = this.a;
        if (r2 > r0) goto L5;
        return r2;
    L5:
        return r0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.h
    @NonNull
    public e a() {
        if (this.q != null) goto L6;
        this.q = new e();
    L6:
        return this.q;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.h
    public void b(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4) {
        p r0 = this.n;
        if (r0 == null) goto L6;
        r0.a(true, r4, 0);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.h
    public void c(d r2) {
        if (r2 != this.i) goto L5;
        this.i = null;
    L5:
        u();
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.h
    public void d(com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, int r4) {
        if (this.n != null) goto L5;
        return;
    L5:
        if (s() == true) goto L9;
        this.n.a(false, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.h
    public void e(d r1) {
        com.yy.base.logger.m.o();
        v(r1);
    }

    public synchronized void l(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r6) {
        monitor-enter(this);
        com.yy.base.logger.m.o();     // Catch: Throwable -> L27
        if (r6.o() != null) goto L9;
        com.yy.base.logger.m.d("GiftFlashPresenter", "addGiftEffect combo info is null: %s", new Object[]{r6});     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L9:
        if (r6.x() == false) goto L14;
        com.yy.base.logger.m.l("GiftFlashPresenter", "addGiftEffect is finish: %d", new Object[]{Integer.valueOf(r6.r())});     // Catch: Throwable -> L27
        monitor-exit(this);
        return;
    L14:
        if (r6.e() != null) goto L16;
    L24:
        q().a(r6, this.e.size());     // Catch: Throwable -> L27
    L25:
        monitor-exit(this);
        return;
    L16:
        if (r6.e().n == null) goto L24;
        if (r6.e().n.isEmpty() == true) goto L24;
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L27
        r0.add(Integer.valueOf(r6.e().p));     // Catch: Throwable -> L27
        Iterator<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r1 = r6.e().n.iterator();     // Catch: Throwable -> L27
    L21:
        if (r1.hasNext() == false) goto L23;
        r0.add(Integer.valueOf(r1.next().a));     // Catch: Throwable -> L27
        goto L21
    L23:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).Hz(this.o.getChannelId(), r0, this.o.getCurrencyType(), new b(this, r6));     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    public void o() {
        GiftFlashLocation r0 = this.f;
        if (r0 == null) goto L5;
        com.yy.base.event.kvo.a.e(r0, this);
    L5:
        d r1 = this.g;
        if (r1 == null) goto L8;
        r1.l();
    L8:
        d r2 = this.h;
        if (r2 == null) goto L11;
        r2.l();
    L11:
        com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r3 = this.s;
        if (r3 == null) goto L14;
        r3.destroy();
    L14:
        this.d.clear();
        this.e.clear();
        this.n = null;
    }

    @KvoMethodAnnotation(name = "updateFlag", sourceClass = GiftFlashLocation.class, thread = 1)
    public void onFlashLocationChanged(com.yy.base.event.kvo.b r5) {
        com.yy.base.logger.m.l("GiftFlashPresenter", "onFlashLocationChanged mFlashLocation: %s", new Object[]{this.f});
        int r0 = x(this.f.getMarginTop());
        this.m = this.f.getEnterType();
        d r1 = this.g;
        if (r1 == null) goto L5;
        r1.p(t(this.f), r(r0, true));
    L5:
        d r6 = this.h;
        if (r6 == null) goto L9;
        r6.p(t(this.f), r(r0, false));
        return;
    }
}
