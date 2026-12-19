package com.duowan.hiyo.dress.innner.business.page.service;

import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.duowan.hiyo.dress.base.bean.g;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.e;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends com.hgrouter.service.b, b, a {
    void Iv(@NotNull List<? extends MallBaseItem> r1);

    void S4(boolean r1);

    void Y4();

    void gn();

    void kG();

    void nc(@NotNull List<CommodityItem> r1);

    void oH(@NotNull DressUpListInfo r1);

    boolean s0(@NotNull g r1);

    void td(@NotNull List<e> r1);

    void wg(@Nullable com.yy.appbase.callback.b<UserInfoKS> r1);

    void yu();
}
