package com.yy.hiyo.wallet.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftChannelConfig;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface k extends com.hgrouter.service.b {
    @NonNull
    com.yy.hiyo.wallet.base.service.a F6();

    void Hz(int r1, List<Integer> r2, int r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r4);

    void Jw(String r1, String r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftChannelConfig>> r3, @Nullable String r4);

    void K6(int r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> r2);

    void KH(String r1, long r2, int r4, com.yy.hiyo.wallet.base.revenue.prop.bean.b r5, boolean r6, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r7);

    void On(int r1, List<Integer> r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r3);

    <T> void P9(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.l r1, @NonNull com.yy.hiyo.wallet.base.revenue.gift.event.e<T> r2);

    void PF(List<Integer> r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r2);

    void Qr(boolean r1);

    com.yy.hiyo.wallet.base.revenue.gift.bean.d RD(String r1);

    @NonNull
    com.yy.hiyo.wallet.base.revenue.gift.d RK(@NonNull GiftHandlerParam r1);

    boolean SI();

    void Ug(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1);

    void Up(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1);

    void Yw(int r1, int r2, long r3, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r5);

    void Zb(String r1, @NonNull com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2);

    void aB(String r1, long r2, int r4, com.yy.hiyo.wallet.base.revenue.prop.bean.b r5, boolean r6, int r7, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r8);

    void cA(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1);

    void fG(GiftItemInfo r1, String r2);

    @NonNull
    com.yy.hiyo.wallet.base.service.b i7();

    com.yy.hiyo.wallet.base.revenue.prop.c lF(@NonNull GiftHandlerParam r1);

    void lj(String r1, @NonNull com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2);

    com.yy.hiyo.wallet.base.revenue.gift.im.a ph(@NonNull GiftHandlerParam r1);

    void qM(int r1, int r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> r3);

    @Nullable
    com.yy.hiyo.wallet.base.revenue.prop.e qm(String r1);
}
