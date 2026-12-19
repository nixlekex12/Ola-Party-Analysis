package com.yy.hiyo.wallet.prop.common.pannel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.List;
import net.ihago.active.api.activity.PropOneLimit;

/* JADX INFO: loaded from: classes9.dex */
public interface y {
    void C(boolean r1, boolean r2, String r3);

    void G();

    void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r1);

    @NonNull
    GiftHandlerParam e();

    void f(int r1, int r2, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r3);

    com.yy.hiyo.wallet.base.bean.b h();

    PropOneLimit l(int r1);

    void onPanelHidden();

    @Nullable
    List<GiftItemInfo> p();

    int s();

    @Nullable
    List<GiftItemInfo> w();
}
