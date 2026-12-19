package com.duowan.hiyo.dress.innner.business.hiido;

import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final String c(List<? extends DressCouponItem> r7) {
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r8 = r7.iterator();
        int r1 = 0;
    L4:
        if (r8.hasNext() == false) goto L12;
        Object r2 = r8.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        r0.append(((DressCouponItem) r2).getKey().b());
        if (r1 <= 0) goto L11;
        r0.append("#");
    L11:
        r1 = r3;
        goto L4
    L12:
        String r9 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "ids.toString()");
        return r9;
    }

    private final void q(String r2, Map<String, String> r3) {
        e.a.k0(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void r(c r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.q(r1, r2);
    }

    public final void a(long r2, int r4) {
        q("balance_page_coupon_show", j0.k(new Pair[]{o.a("coupon_id", String.valueOf(r2)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void b() {
        r(this, "car_protector_click", null, 2, null);
    }

    public final void d(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "coupons");
        q("coupon_expired_page_show", j0.e(o.a("coupon_id", c(r2))));
    }

    public final void e(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "coupons");
        q("coupon_pop_get", j0.e(o.a("coupon_id", c(r2))));
    }

    public final void f(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "coupons");
        q("coupon_pop_show", j0.e(o.a("coupon_id", c(r2))));
    }

    public final void g() {
        r(this, "coupon_record_click", null, 2, null);
    }

    public final void h(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "coupons");
        q("coupon_used_page_show", j0.e(o.a("coupon_id", c(r2))));
    }

    public final void i(long r1) {
        q("expired_coupon_click", j0.e(o.a("coupon_id", String.valueOf(r1))));
    }

    public final void j(long r2, int r4) {
        q("more_coupon_click", j0.k(new Pair[]{o.a("coupon_id", String.valueOf(r2)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void k(long r2, int r4) {
        q("more_coupon_comfirm_click", j0.k(new Pair[]{o.a("coupon_id", String.valueOf(r2)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void l(@NotNull List<? extends DressCouponItem> r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "coupons");
        q("more_coupon_page_click", j0.k(new Pair[]{o.a("coupon_id", c(r3)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void m(@NotNull List<? extends DressCouponItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "coupons");
        q("my_coupon_page_show", j0.e(o.a("coupon_id", c(r2))));
    }

    public final void n(long r2, int r4) {
        q("no_use_coupon_click", j0.k(new Pair[]{o.a("coupon_id", String.valueOf(r2)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void o(long r1) {
        q("page_detail_click", j0.e(o.a("coupon_id", String.valueOf(r1))));
    }

    public final void p(long r1) {
        q("page_detail_pop_show", j0.e(o.a("coupon_id", String.valueOf(r1))));
    }

    public final void s(long r2, int r4) {
        q("use_coupon_click", j0.k(new Pair[]{o.a("coupon_id", String.valueOf(r2)), o.a("pg_source", String.valueOf(r4))}));
    }

    public final void t(long r1) {
        q("used_coupon_click", j0.e(o.a("coupon_id", String.valueOf(r1))));
    }
}
