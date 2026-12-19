package com.yy.hiyo.wallet.pay;

import com.hgrouter.HgRouter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.CurrencyInfo;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CurrencyChangedBro {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final b b;

    @NotNull
    private final c c;

    public static final class a {

        @NotNull
        private final List<CurrencyInfo> a;

        @NotNull
        private final String b;

        public a() {
            this.a = kotlin.collections.r.m();
            this.b = "";
        }

        @NotNull
        public final List<CurrencyInfo> a() {
            return this.a;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.proto.thirdnotify.b<byte[]> {
        final /* synthetic */ CurrencyChangedBro a;

        b(CurrencyChangedBro r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        @NotNull
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            com.yy.hiyo.proto.thirdnotify.c.a r0 = com.yy.hiyo.proto.thirdnotify.c.h;
            Intrinsics.checkNotNullExpressionValue(r0, "CURRENCY_CHANGED_NOTIFY");
            return r0;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NotNull byte[] r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            String r8 = p1.a(r7);
            boolean r1 = true;
            com.yy.base.logger.m.l("CurrencyChangedBro", "receive notify: %s", new Object[]{r8});
            if (r8 != null) goto L5;
        L8:
            if (r1 == false) goto L11;
            return;
        L11:
            if (ServiceManagerProxy.e() == true) goto L13;
        L15:
            com.hgrouter.service.b r0 = null;
        L16:
            com.yy.hiyo.wallet.base.m r2 = (com.yy.hiyo.wallet.base.m) r0;
            if (r2 == null) goto L21;
            BalanceKvoInfo r3 = r2.Sf();
            if (r3 == null) goto L21;
            r3.forceReq();
        L21:
            CurrencyChangedBro r4 = this.a;
            Intrinsics.checkNotNullExpressionValue(r8, RemoteMessageConst.DATA);
            CurrencyChangedBro.c(r4, r8);
            CurrencyChangedBro.a(this.a, r8);
            return;
        L13:
            if (ServiceManagerProxy.c().b(com.yy.hiyo.wallet.base.m.class) == false) goto L15;
            r0 = ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class);
            goto L16
        L5:
            if (r8.length() == 0) goto L8;
            r1 = false;
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public boolean g0() {
            return false;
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
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((byte[]) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class c implements com.yy.hiyo.proto.thirdnotify.b<byte[]> {
        c() {
        }

        @Override // com.yy.hiyo.proto.thirdnotify.b
        @NotNull
        public com.yy.hiyo.proto.thirdnotify.c.a BN() {
            com.yy.hiyo.proto.thirdnotify.c.a r0 = com.yy.hiyo.proto.thirdnotify.c.i;
            Intrinsics.checkNotNullExpressionValue(r0, "SERVICE_CURRENCY_CHANGED_NOTIFY");
            return r0;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.thirdnotify.a.c(this);
        }

        public void a(@NotNull byte[] r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            String r7 = p1.a(r6);
            boolean r0 = true;
            com.yy.base.logger.m.l("CurrencyChangedBro", "receive service notify: %s", new Object[]{r7});
            if (r7 != null) goto L5;
        L8:
            if (r0 == false) goto L10;
            return;
        L10:
            com.yy.hiyo.wallet.base.m r8 = (com.yy.hiyo.wallet.base.m) HgRouter.g(com.yy.hiyo.wallet.base.m.class);
            if (r8 == null) goto L16;
            BalanceKvoInfo r9 = r8.Sf();
            if (r9 == null) goto L17;
            r9.forceReq();
            return;
        L17:
            return;
        L16:
            return;
        L5:
            if (r7.length() == 0) goto L8;
            r0 = false;
            goto L8
        }

        @Override // com.yy.hiyo.proto.notify.b
        public boolean g0() {
            return false;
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
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((byte[]) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public CurrencyChangedBro() {
        this.a = kotlin.k.b(CurrencyChangedBro$changedListenerList$2.INSTANCE);
        b r1 = new b(this);
        this.b = r1;
        c r2 = new c();
        this.c = r2;
        com.yy.hiyo.proto.r.o().D(byte[].class, r2);
        com.yy.hiyo.proto.r.o().D(byte[].class, r1);
    }

    public static final /* synthetic */ void a(CurrencyChangedBro r0, String r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ void b(CurrencyChangedBro r0, String r1, a r2) {
        r0.f(r1, r2);
    }

    public static final /* synthetic */ void c(CurrencyChangedBro r0, String r1) {
        r0.g(r1);
    }

    private final CopyOnWriteArrayList<WeakReference<com.yy.hiyo.wallet.base.revenue.pay.a>> d() {
        return (CopyOnWriteArrayList) this.a.getValue();
    }

    private final void e(String r4) {
        if (ServiceManagerProxy.d() == null) goto L6;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((h0) r0.U(h0.class)).Ih("", com.yy.appbase.web.h.k, r4);
        return;
    }

    private final void f(String r4, a r5) {
        Iterator<T> r0 = d().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        com.yy.hiyo.wallet.base.revenue.pay.a r1 = (com.yy.hiyo.wallet.base.revenue.pay.a) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        if (r5 == null) goto L10;
        List<CurrencyInfo> r2 = r5.a();
        if (r2 == null) goto L10;
    L11:
        r1.b(r2, r4);
    L10:
        r2 = kotlin.collections.r.m();
        goto L11
    }

    private final void g(final String r3) {
        final a r0 = (a) com.yy.base.utils.json.a.j(r3, a.class);
        com.yy.weight.extensions.k.w(this, new CurrencyChangedBro$parseBean$1(this, r3, r0));
    }

    public final void h(@NotNull com.yy.hiyo.wallet.base.revenue.pay.a r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        Iterator<WeakReference<com.yy.hiyo.wallet.base.revenue.pay.a>> r0 = d().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        WeakReference<com.yy.hiyo.wallet.base.revenue.pay.a> r1 = r0.next();
        if (r1.get() == null) goto L7;
        if (Intrinsics.c(r1.get(), r4) == false) goto L4;
        return;
    L7:
        d().remove(r1);
        goto L4
    L11:
        d().add(new WeakReference(r4));
    }

    public final void i(@NotNull com.yy.hiyo.wallet.base.revenue.pay.a r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        Iterator<WeakReference<com.yy.hiyo.wallet.base.revenue.pay.a>> r0 = d().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        WeakReference<com.yy.hiyo.wallet.base.revenue.pay.a> r1 = r0.next();
        if (r1.get() == null) goto L9;
        if (Intrinsics.c(r1.get(), r4) == false) goto L4;
    L9:
        d().remove(r1);
        goto L4
    }
}
