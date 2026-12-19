package com.yy.hiyo.wallet.prop.gift.ui.diy;

import android.view.ViewGroup;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.yy.appbase.basecontract.b<Object> {
    void Ea(boolean r1, int r2, int r3, @NotNull List<GetPropsPartsResult.PropsPart> r4);

    void Ob(@NotNull ViewGroup r1, @NotNull ViewGroup r2, @NotNull com.yy.hiyo.wallet.prop.common.pannel.ui.callback.b r3, int r4, boolean r5, @NotNull n<? super GetPropsPartsResult.PropsPart, ? super String, ? super e<com.yy.hiyo.wallet.base.revenue.prop.bean.d>, Unit> r6);

    void k4(@NotNull ViewGroup r1, @NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r8, @NotNull Function0<Unit> r9);
}
