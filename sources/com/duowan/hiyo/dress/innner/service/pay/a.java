package com.duowan.hiyo.dress.innner.service.pay;

import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.c;
import com.hgrouter.service.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import net.ihago.money.api.dressup.DataReport;
import net.ihago.money.api.dressup.GiftDataReport;
import net.ihago.money.api.dressup.PurchaseResInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends b {
    void eu(long r1, @NotNull GiftDataReport r3, @NotNull DataReport r4, @NotNull ShoppingCartData r5, @NotNull Function1<? super List<PurchaseResInfo>, Unit> r6, @NotNull Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r7, @NotNull Function1<? super List<c>, Unit> r8);

    void r7(@NotNull ShoppingCartData r1, @NotNull DataReport r2, @NotNull Function1<? super List<PurchaseResInfo>, Unit> r3, @NotNull Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r4, @NotNull Function1<? super List<c>, Unit> r5);
}
