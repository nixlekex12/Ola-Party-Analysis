package com.yy.hiyo.wallet.recharge.internal.sdk;

import android.annotation.SuppressLint;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class i implements com.yy.hiyo.wallet.base.revenue.internal.d {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private List<? extends ProductItemInfo> c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.a b;

        public a(i r1, com.yy.hiyo.wallet.base.revenue.internal.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = i.c(this.a);
            Unit r1 = null;
            if (r0 == null) goto L16;
            String r2 = w1.s0(r0 + File.separator + i.b(this.a));
            if (r2 == null) goto L13;
            List r3 = com.yy.base.utils.json.a.i(r2, ProductItemInfo.class);
            if (r3 != null) goto L9;
            r3 = r.m();
        L9:
            m.l("FTPay.SDK.SdkRechargeStorage", "read products: " + r3.size(), new Object[0]);
            if ((!r3.isEmpty()) == false) goto L12;
            i.d(this.a, r3);
        L12:
            u.X(new d(this.b), 0);
            r1 = Unit.a;
        L13:
            if (r1 != null) goto L15;
            u.X(new c(this.b), 0);
        L15:
            r1 = Unit.a;
        L16:
            if (r1 != null) goto L19;
            u.X(new b(this.b), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.a a;

        public b(com.yy.hiyo.wallet.base.revenue.internal.a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.wallet.base.revenue.internal.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(null, false);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.a a;

        public c(com.yy.hiyo.wallet.base.revenue.internal.a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.wallet.base.revenue.internal.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(null, false);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.internal.a a;

        public d(com.yy.hiyo.wallet.base.revenue.internal.a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.wallet.base.revenue.internal.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(null, false);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ i b;

        public e(List r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("FTPay.SDK.SdkRechargeStorage", "write products: " + this.a.size(), new Object[0]);     // Catch: Exception -> L9
            String r1 = i.c(this.b);     // Catch: Exception -> L9
            if (r1 == null) goto L14;
            String r2 = com.yy.base.utils.json.a.o(this.a);     // Catch: Exception -> L9
            if (r2 == null) goto L15;
            Intrinsics.checkNotNullExpressionValue(r2, "toJson(data)");     // Catch: Exception -> L9
            w1.G0(r2, r1 + File.separator + i.b(this.b));     // Catch: Exception -> L9
            return;
        L15:
            return;
        L14:
            return;
        L9:
            e = move-exception;
            m.e("FTPay.SDK.SdkRechargeStorage", e);
        }
    }

    public i(int r3) {
        this.a = r3;
        this.b = "sdk_recharge_list_" + com.yy.appbase.account.b.w() + '_' + r3 + ".txt";
        this.c = new ArrayList();
    }

    public static final /* synthetic */ String b(i r0) {
        return r0.b;
    }

    public static final /* synthetic */ String c(i r0) {
        return r0.e();
    }

    public static final /* synthetic */ void d(i r0, List r1) {
        r0.c = r1;
    }

    private final String e() {
        File r2 = com.yy.base.utils.filestorage.b.l().a("wallet");     // Catch: Exception -> L7
        if (r2 == null) goto L13;
        return r2.getAbsolutePath();
    L13:
        return null;
    L7:
        File r0 = com.yy.base.utils.filestorage.b.l().i("wallet");
        if (r0 != null) goto L10;
        return null;
    L10:
        return r0.getAbsolutePath();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.d
    public void a(@Nullable com.yy.hiyo.wallet.base.revenue.internal.a r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.d
    public void clear() {
        this.c = new ArrayList();
    }

    public final void f(@NotNull List<? extends ProductItemInfo> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (Intrinsics.c(r5, getResponse()) == true) goto L6;
        this.c = r5;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(r5, this), 0, r2.a());
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.d
    @NotNull
    public List<ProductItemInfo> getResponse() {
        return this.c;
    }
}
