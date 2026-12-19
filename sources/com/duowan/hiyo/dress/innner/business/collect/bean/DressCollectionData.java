package com.duowan.hiyo.dress.innner.business.collect.bean;

import com.duowan.hiyo.dress.innner.business.shopcart.data.b;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.dress.innner.service.h;
import com.duowan.hiyo.dress.innner.service.o;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.WishItem;
import net.ihago.money.api.dressup.WishList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCollectionData extends e {

    @NotNull
    private final h mallUiData;

    @NotNull
    private final b shoppingCartListData;

    @NotNull
    private final List<a> wishList;

    public DressCollectionData(@NotNull com.duowan.hiyo.dress.innner.business.shopcart.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, "shoppingCartInterceptor");
        this.mallUiData = new h(com.yy.appbase.account.b.n());
        this.wishList = new ArrayList();
        this.shoppingCartListData = new b(r4);
    }

    @NotNull
    public final ItemUiState getItemUiState(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        return this.mallUiData.b(r2);
    }

    @NotNull
    public final List<a> getMallData() {
        return this.wishList;
    }

    @NotNull
    public final b getShoppingCartListData() {
        return this.shoppingCartListData;
    }

    public final void setWishList(@NotNull List<WishList> r9) {
        Intrinsics.checkNotNullParameter(r9, "list");
        this.wishList.clear();
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L13;
        WishList r0 = (WishList) r10.next();
        List<WishItem> r1 = r0.list;
        Intrinsics.checkNotNullExpressionValue(r1, "sourceWishList.list");
        if ((!r1.isEmpty()) == false) goto L4;
        ArrayList r2 = new ArrayList();
        List<WishItem> r3 = r0.list;
        Intrinsics.checkNotNullExpressionValue(r3, "sourceWishList.list");
        Iterator<T> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L11;
        WishItem r5 = (WishItem) r4.next();
        MallItem.a r6 = MallItem.Companion;
        net.ihago.money.api.dressup.MallItem r7 = r5.mall;
        Intrinsics.checkNotNullExpressionValue(r7, "it.mall");
        Integer r8 = r0.category;
        Intrinsics.checkNotNullExpressionValue(r8, "sourceWishList.category");
        MallItem r11 = r6.b(r7, null, r8.intValue());
        r11.setStock(CommonExtensionsKt.p(r0.stocks.get(Long.valueOf(r11.getKey().b()))));
        r2.add(r11);
        goto L9
    L11:
        List<a> r12 = this.wishList;
        Integer r13 = r0.category;
        Intrinsics.checkNotNullExpressionValue(r13, "sourceWishList.category");
        r12.add(new a(r13.intValue(), r2));
        goto L4
    L13:
        if ((!this.wishList.isEmpty()) == false) goto L27;
        List<a> r14 = this.wishList;
        ArrayList r15 = new ArrayList();
        Iterator<T> r16 = r14.iterator();
    L16:
        if (r16.hasNext() == false) goto L18;
        r.A(r15, ((a) r16.next()).b());
        goto L16
    L18:
        o.a.d((o) ServiceManagerProxy.getService(o.class), r15, false, null, 6, null);
        return;
    }
}
