package com.yy.mobile.framework.revenuesdk.gift;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.p;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface IGiftService {
    public static final int DEFAULT_CURRENCY_TYPE = 0;
    public static final int DEFAULT_LIVE_CATEGORY_ID = 0;

    void addGiftEventCallback(@NonNull m r1);

    void getClientChannelMapping(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.a r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r2);

    void getGiftBagInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.b r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.b> r2);

    void getPropsDynamicResource(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r2);

    void getPropsParts(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r1, @NonNull o<GetPropsPartsResult> r2);

    void getRankEntranceInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.n r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.k> r2);

    void getToInfo(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.d r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.m> r2);

    void loadAllGift(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r2, boolean r3);

    @NonNull
    com.yy.mobile.framework.revenuesdk.gift.callbackresult.d loadAllGiftFromCache(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.e r1);

    @Deprecated
    void loadAllGiftJsonData(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.f r1, @NonNull o<String> r2, boolean r3);

    @Nullable
    com.yy.mobile.framework.revenuesdk.gift.callbackresult.e loadGiftFromCache(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.h r1);

    void loadGiftFromIdList(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.i r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r2);

    void loadPackageGift(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.j r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.g> r2);

    void loadReceiveGiftAmount(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.k r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.h> r2);

    void queryUserCouponStore(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.m r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.j> r2);

    void removeGiftEventCallback(@NonNull m r1);

    void sendGiftToMultiUser(@NonNull p r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r2);

    void sendGiftToUser(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.o r1, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r2);

    void setCountryCode(String r1);

    void setCurrentUsedChannel(int r1);
}
