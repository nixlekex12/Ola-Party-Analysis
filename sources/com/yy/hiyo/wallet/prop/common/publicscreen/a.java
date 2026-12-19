package com.yy.hiyo.wallet.prop.common.publicscreen;

import androidx.annotation.NonNull;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.degrade.c;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.prop.e;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private e a;
    private com.yy.appbase.degrade.b<d> b;
    private c<d> c;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.publicscreen.a$a, reason: collision with other inner class name */
    class C2514a extends com.yy.appbase.degrade.d<d> {
        final /* synthetic */ a a;

        C2514a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @NotNull
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((d) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<d> d(@NotNull List<? extends d> r1, float r2, int r3, int r4) {
            return com.yy.hiyo.wallet.base.revenue.gift.c.f(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((d) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((d) r1);
        }

        public boolean h(d r1) {
            return r1.y();
        }

        public void i(d r2) {
            a.a(this.a, r2);
        }

        @NotNull
        public DiscardResult j(d r1, float r2, int r3, int r4) {
            return DiscardResult.NONE;
        }
    }

    class b implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ a b;

        b(a r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.b(this.b) == null) goto L17;
            a.b(this.b).e();
            if (this.a.e() != null) goto L7;
        L14:
            a.b(this.b).e().getBehavior().M(a.b(this.b), com.yy.hiyo.wallet.prop.gift.utils.a.a.a(this.a, null));
            return;
        L7:
            if (this.a.e().n == null) goto L14;
            if (this.a.e().n.size() <= 0) goto L14;
            Iterator<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r0 = this.a.e().n.iterator();
        L12:
            if (r0.hasNext() == false) goto L18;
            com.yy.hiyo.wallet.base.revenue.prop.bean.a r1 = r0.next();
            a.b(this.b).e().getBehavior().M(a.b(this.b), com.yy.hiyo.wallet.prop.gift.utils.a.a.a(this.a, r1));
            goto L12
        L18:
            return;
        }
    }

    public a(e r2) {
        this.c = new C2514a(this);
        this.a = r2;
    }

    static /* synthetic */ void a(a r0, d r1) {
        r0.d(r1);
    }

    static /* synthetic */ e b(a r0) {
        return r0.a;
    }

    private void d(@NonNull d r5) {
        if (r5.e() != null) goto L5;
    L9:
        int r0 = 0;
    L10:
        u.X(new b(this, r5), r0);
        return;
    L5:
        if (r5.e().n == null) goto L9;
        if (r5.e().n.size() <= 0) goto L9;
        r0 = 3000;
        goto L10
    }

    @NotNull
    private com.yy.appbase.degrade.b<d> f() {
        com.yy.appbase.degrade.b<d> r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.degrade.b<d> r1 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("gift_public_screen", this.c);
        this.b = r1;
        return r1;
    }

    public void c(@NonNull d r3) {
        m.o();
        if (this.a != null) goto L5;
        return;
    L5:
        if (r3.x() == true) goto L9;
        f().a(r3, 0);
        return;
    }

    public void e() {
        f().destroy();
        this.a = null;
    }
}
