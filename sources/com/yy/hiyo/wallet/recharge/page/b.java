package com.yy.hiyo.wallet.recharge.page;

import android.view.View;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.List;
import javax.annotation.Nullable;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void B9(com.yy.hiyo.wallet.module.recharge.bean.a r1, int r2);

    void Fa(ActivityAction r1, int r2);

    void M7(String r1, int r2);

    void R5(String r1, Boolean r2, int r3);

    void R9(@Nullable com.yy.base.callback.a<ActivityAction> r1, int r2);

    void U2(int r1);

    void a2(int r1);

    boolean c9(int r1);

    View getPage();

    @Nullable
    View getTopBar();

    List<ProductItemInfo> j9(int r1);

    void oa(GetGuideInfoRsp r1, int r2);

    void onDestroy();

    void onShown();

    void v6(List<ProductItemInfo> r1, int r2);
}
