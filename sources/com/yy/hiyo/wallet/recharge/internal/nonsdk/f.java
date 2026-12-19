package com.yy.hiyo.wallet.recharge.internal.nonsdk;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.huawei.hms.actions.SearchIntents;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.base.revenue.proto.RevenueProtoRes;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.proto.bean.RechargeListResponse;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    private static final class a {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }

        @Nullable
        public final String a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "countryCode");
            Locale r0 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r0, "US");
            String r6 = r5.toLowerCase(r0);
            Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(locale)");
            StringBuilder r1 = new StringBuilder();
            r1.append("recharge");
            String r2 = File.separator;
            r1.append(r2);
            r1.append("recharge_list-");
            r1.append(r6);
            r1.append(".txt");
            byte[] r7 = w1.r0(r1.toString());
            if (r7 != null) goto L5;
        L6:
            r7 = w1.r0("recharge" + r2 + "recharge_list-us.txt");
        L7:
            if (r7 != null) goto L10;
            return null;
        L10:
            return p1.a(r7);
        L5:
            if (r7.length > 0) goto L7;
            goto L6
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.internal.d {
        private final int a;

        @Nullable
        private List<ProductItemInfo> b;
        private boolean c;

        public b(int r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(b r0, com.yy.hiyo.wallet.base.revenue.internal.a r1) {
            f(r0, r1);
        }

        public static /* synthetic */ void c(b r0, String r1) {
            j(r0, r1);
        }

        private final String d() {
            File r0 = com.yy.base.utils.filestorage.b.l().d(true, "wallet");
            if (r0 != null) goto L6;
            r0 = com.yy.base.g.b.getCacheDir();
        L6:
            if (com.yy.base.g.f == false) goto L8;
            String r1 = "recharge_list.txt";
        L9:
            StringBuilder r2 = new StringBuilder();
            Intrinsics.e(r0);
            r2.append(r0.getAbsolutePath());
            String r3 = File.separator;
            r2.append(r3);
            r2.append(com.yy.appbase.account.b.n());
            r2.append(this.a);
            r2.append(r3);
            r2.append(r1);
            return r2.toString();
        L8:
            r1 = "ascc545ccadsasdcsacz12dw";
            goto L9
        }

        private final String e() {
            if (com.yy.base.g.f == false) goto L5;
            String r0 = "recharge_list.txt";
        L7:
            return com.yy.base.utils.filestorage.b.l().h() + this.a + File.separator + r0;
        L5:
            r0 = "ascc545ccadsasdcsacz12dw";
            goto L7
        }

        private static final void f(b r1, com.yy.hiyo.wallet.base.revenue.internal.a r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.g(r2);
        }

        private final synchronized void g(com.yy.hiyo.wallet.base.revenue.internal.a r8) {
            monitor-enter(this);
            String r0 = d();     // Catch: Throwable -> L35
            Integer r3 = null;
            if (w1.j0(r0) == true) goto L8;
            r0 = e();     // Catch: Throwable -> L35
            if (w1.j0(r0) == true) goto L8;
            m.l("FTPay.Default.RemoteProductList", "readAsync file not exist path: %s", new Object[]{r0});     // Catch: Throwable -> L35
            a r1 = a.a;     // Catch: Throwable -> L35
            String r4 = com.yy.appbase.account.b.w();     // Catch: Throwable -> L35
            Intrinsics.checkNotNullExpressionValue(r4, "registerCountry()");     // Catch: Throwable -> L35
            String r2 = r1.a(r4);     // Catch: Throwable -> L35
            this.c = true;     // Catch: Throwable -> L35
        L10:
            if (this.c == true) goto L12;
            r2 = w1.s0(r0);     // Catch: Throwable -> L35
        L12:
            m.o();     // Catch: Throwable -> L35
            if (r.e(r2) == false) goto L18;
            if (r8 == null) goto L16;
            r8.a(null, false);     // Catch: Throwable -> L35
        L16:
            monitor-exit(this);
            return;
        L18:
            RechargeListResponse r5 = (RechargeListResponse) com.yy.hiyo.wallet.pay.request.b.b(r2, RechargeListResponse.class);     // Catch: Throwable -> L35
            if (r5 == null) goto L21;
            List<ProductItemInfo> r6 = r5.confList;     // Catch: Throwable -> L35
        L22:
            if (r6 == null) goto L24;
            j.a(r5.confList);     // Catch: Throwable -> L35
        L24:
            if (r5 == null) goto L26;
            List<ProductItemInfo> r7 = r5.confList;     // Catch: Throwable -> L35
        L27:
            h(r7);     // Catch: Throwable -> L35
            StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L35
            r9.append("readAsync response ");     // Catch: Throwable -> L35
            List<ProductItemInfo> r10 = getResponse();     // Catch: Throwable -> L35
            if (r10 == null) goto L30;
            r3 = Integer.valueOf(r10.size());     // Catch: Throwable -> L35
        L30:
            r9.append(r3);     // Catch: Throwable -> L35
            r9.append("  currencyType: ");     // Catch: Throwable -> L35
            r9.append(this.a);     // Catch: Throwable -> L35
            r9.append(' ');     // Catch: Throwable -> L35
            m.b("FTPay.Default.RemoteProductList", r9.toString(), new Object[0]);     // Catch: Throwable -> L35
            if (r8 == null) goto L33;
            r8.a(getResponse(), this.c);     // Catch: Throwable -> L35
        L33:
            monitor-exit(this);
            return;
        L26:
            r7 = null;
            goto L27
        L21:
            r6 = null;
        L8:
            r2 = null;
        L35:
            th = move-exception;
            throw th;
        }

        private static final void j(b r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$json");
            r1.k(r2);
        }

        private final synchronized void k(String r2) {
            monitor-enter(this);
            m.o();     // Catch: Throwable -> L6
            w1.D0(r2, d());     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.internal.d
        public synchronized void a(@Nullable final com.yy.hiyo.wallet.base.revenue.internal.a r3) {
            monitor-enter(this);
        L15:
            th = move-exception;
            throw th;
        L4:
            if (getResponse() == null) goto L10;
            if (r3 == null) goto L7;
            r3.a(getResponse(), this.c);     // Catch: Throwable -> L15
        L7:
            monitor-exit(this);
            return;
        L10:
            if (u.O() == false) goto L12;
            u.q(new g(this, r3));     // Catch: Throwable -> L15
        L13:
            monitor-exit(this);
            return;
        L12:
            g(r3);     // Catch: Throwable -> L15
            goto L13
        }

        @Override // com.yy.hiyo.wallet.base.revenue.internal.d
        public void clear() {
            h(null);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.internal.d
        @Nullable
        public List<ProductItemInfo> getResponse() {
            return this.b;
        }

        public void h(@Nullable List<ProductItemInfo> r1) {
            this.b = r1;
        }

        public final synchronized void i(@NotNull final String r2) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "json");     // Catch: Throwable -> L9
            if (u.O() == false) goto L6;
            u.q(new h(this, r2));     // Catch: Throwable -> L9
        L7:
            monitor-exit(this);
            return;
        L6:
            k(r2);     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            throw th;
        }
    }

    public static final class c extends com.yy.hiyo.wallet.base.revenue.proto.a.c {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> c;
        final /* synthetic */ String d;
        final /* synthetic */ f e;
        final /* synthetic */ b f;

        c(com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r1, String r2, f r3, b r4) {
            this.c = r1;
            this.d = r2;
            this.e = r3;
            this.f = r4;
        }

        public static /* synthetic */ void c(f r0, RevenueProtoRes r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3, b r4) {
            e(r0, r1, r2, r3, r4);
        }

        private static final void e(f r1, RevenueProtoRes r2, String r3, com.yy.hiyo.wallet.base.pay.callback.a r4, b r5) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$response");
            Intrinsics.checkNotNullParameter(r5, "$storage");
            Intrinsics.checkNotNullExpressionValue(r3, "seq");
            f.a(r1, r2, r3, r4, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public void a(@NotNull com.hiyo.grace.g<?> r2, @NotNull Exception r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            m.c("FTPay.Default.RemoteProductList", "requestRechargeListAsync", r3, new Object[0]);
            String r5 = r3.getMessage();
            PayUtils.i(this.c, 30002, r5);
            int r6 = com.yy.base.utils.network.g.s(r3);
            com.yy.hiyo.wallet.pay.monitor.b.n(this.d, String.valueOf(r6));
            com.yy.hiyo.wallet.pay.monitor.b.h(this.d, r6, r5);
        }

        @Override // com.yy.base.okhttp.callback.a
        public /* bridge */ /* synthetic */ void b(Object r1, int r2) {
            d((RevenueProtoRes) r1, r2);
        }

        public void d(@NotNull final RevenueProtoRes r7, int r8) {
            Intrinsics.checkNotNullParameter(r7, "response");
            m.l("FTPay.Default.RemoteProductList", "requestRechargeListAsync onResponse: %s", new Object[]{r7});
            com.yy.hiyo.wallet.pay.monitor.b.n(this.d, "0");
            if (u.O() == false) goto L5;
            final f r1 = this.e;
            final String r3 = this.d;
            final com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r4 = this.c;
            final b r5 = this.f;
            u.q(new i(r1, r7, r3, r4, r5));
            return;
        L5:
            f r9 = this.e;
            String r0 = this.d;
            Intrinsics.checkNotNullExpressionValue(r0, "seq");
            f.a(r9, r7, r0, this.c, this.f);
        }
    }

    public f() {
    }

    public static final /* synthetic */ void a(f r0, RevenueProtoRes r1, String r2, com.yy.hiyo.wallet.base.pay.callback.a r3, b r4) {
        r0.c(r1, r2, r3, r4);
    }

    private final void b(RechargeListResponse r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.confList == null) goto L22;
        String r0 = PayUtils.v().getChannel();
        Iterator<ProductItemInfo> r5 = r4.confList.iterator();
    L8:
        if (r5.hasNext() == false) goto L23;
        ProductItemInfo r1 = r5.next();
        if (TextUtils.isEmpty(r1.payChannel) == true) goto L8;
        if (p1.n(r0, r1.payChannel) == true) goto L8;
        r5.remove();
        goto L8
    L23:
        return;
    }

    @WorkerThread
    private final void c(RevenueProtoRes r2, String r3, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r4, b r5) {
        RechargeListResponse r0 = (RechargeListResponse) com.yy.hiyo.wallet.pay.request.b.c(r2, RechargeListResponse.class);
        d(r0);
        if (r0 != null) goto L6;
        PayUtils.i(r4, 30001, "maybe parse response json error");
        com.yy.hiyo.wallet.pay.monitor.b.h(r3, 30001, "maybe parse response json error");
        return;
    L6:
        b(r0);
        f(r2, r5);
        PayUtils.l(r4, r0.confList);
        com.yy.hiyo.wallet.pay.monitor.b.i(r0.seq, r2.result, r0.result, new String[0]);
    }

    private final void d(RechargeListResponse r2) {
        if (r2 == null) goto L9;
        List<ProductItemInfo> r3 = r2.confList;
        if (r3 == null) goto L11;
        Iterator<ProductItemInfo> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        r4.next().parseProductItemExpand();
        goto L7
    L12:
        return;
    L11:
        return;
    }

    private final void f(RevenueProtoRes r2, b r3) {
        String r4 = r2.jsonMsg;
        Intrinsics.checkNotNullExpressionValue(r4, "response.jsonMsg");
        r3.i(r4);
    }

    public final void e(int r9, int r10, @Nullable Map<String, ? extends Object> r11, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r12, @NotNull b r13) {
        Intrinsics.checkNotNullParameter(r13, "storage");
        com.yy.hiyo.wallet.base.revenue.proto.b.C2467b r0 = com.yy.hiyo.wallet.base.revenue.proto.b.g();
        r0.i(1802);
        r0.n(0);
        r0.k(1021);
        r0.l(com.yy.appbase.account.b.v());
        String r3 = com.yy.hiyo.wallet.base.revenue.proto.a.f();
        com.yy.appbase.data.f r4 = com.yy.hiyo.wallet.base.revenue.proto.a.c(r10);
        r4.f("seq", r3);
        r4.f("cmd", 1021);
        r4.f("usedChannel", Integer.valueOf(PayUtils.t(r10)));
        if (r11 != null) goto L5;
    L11:
        String r14 = "";
    L12:
        r4.f("expand", r14);
        r0.m(r4.b());
        com.yy.hiyo.wallet.base.revenue.proto.b r15 = r0.j();
        String r16 = com.yy.hiyo.wallet.base.revenue.proto.a.d(SearchIntents.EXTRA_QUERY, r15.d());
        m.l("FTPay.Default.RemoteProductList", "requestRechargeListAsync url: %s", new Object[]{r16});
        com.yy.hiyo.wallet.pay.monitor.b.g(r9, r3, 1021, new String[0]);
        com.yy.hiyo.wallet.base.revenue.proto.a.e(r16, r15, new c(r12, r3, this, r13));
        return;
    L5:
        if (r11.isEmpty() == true) goto L11;
        com.yy.appbase.data.f r5 = com.yy.appbase.data.f.e();
        Iterator<Map.Entry<String, ? extends Object>> r17 = r11.entrySet().iterator();
    L8:
        if (r17.hasNext() == false) goto L10;
        Map.Entry<String, ? extends Object> r6 = r17.next();
        r5.f(r6.getKey(), r6.getValue());
        goto L8
    L10:
        r14 = r5.a();
        goto L12
    }
}
