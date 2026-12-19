package com.duowan.hiyo.dress.innner.business.shopcart.data;

import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.innner.service.c;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final a a;

    @NotNull
    private final ShoppingCartData b;

    public b(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "interceptor");
        this.a = r2;
        this.b = new ShoppingCartData();
    }

    private final void b(List<c> r6, boolean r7) {
        m.l("ShoppingCartListData", "addToCart 原始数据, " + r6, new Object[0]);
        List<CartItem> r0 = this.a.a(r6);
        m.l("ShoppingCartListData", "addToCart 最终数据，replaceAll:" + r7 + ", commodities " + r6 + ", carts " + r0, new Object[0]);
        ShoppingCartData r8 = this.b;
        if (r7 == false) goto L5;
        r8.setCarts(r0);
        return;
    L5:
        r8.addToCart(r0);
    }

    public final void a(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        b(r.e(r2), false);
    }

    public final void c() {
        this.b.clear();
    }

    @NotNull
    public final ShoppingCartData d() {
        return this.b;
    }

    public final void e(@Nullable DressUpListInfo r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onWearDressChanged ");
        List<DressUpInfo> r1 = null;
        if (r8 == null) goto L5;
        List<DressUpInfo> r2 = r8.getDressList();
    L6:
        if (r2 != null) goto L8;
        r2 = r.m();
    L8:
        ArrayList r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        r3.add(Long.valueOf(((DressUpInfo) r4.next()).getDressItem().getId()));
        goto L10
    L12:
        r0.append(r3);
        m.l("ShoppingCartListData", r0.toString(), new Object[0]);
        if (r8 == null) goto L15;
        r1 = r8.getDressList();
    L15:
        if (r1 != null) goto L17;
        r1 = r.m();
    L17:
        ArrayList r9 = new ArrayList(r.w(r1, 10));
        Iterator<T> r5 = r1.iterator();
    L19:
        if (r5.hasNext() == false) goto L21;
        DressUpInfo r6 = (DressUpInfo) r5.next();
        r9.add(new c(r6.getDressItem().getId(), r6.getDressItem().getCategory()));
        goto L19
    L21:
        b(r9, true);
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void f(@NotNull c r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        m.l("ShoppingCartListData", "removeFromCart " + r4, new Object[0]);
        this.b.removeFromCart(r.e(r4));
    }

    public final void g(@NotNull List<c> r4) {
        Intrinsics.checkNotNullParameter(r4, "commodities");
        m.l("ShoppingCartListData", "removeFromCart " + r4, new Object[0]);
        this.b.removeFromCart(r4);
    }
}
