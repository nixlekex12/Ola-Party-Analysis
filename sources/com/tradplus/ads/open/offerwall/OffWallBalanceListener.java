package com.tradplus.ads.open.offerwall;

/* JADX INFO: loaded from: classes4.dex */
public interface OffWallBalanceListener {
    void awardCurrencyFailed(String r1);

    void awardCurrencySuccess(int r1, String r2);

    void currencyBalanceFailed(String r1);

    void currencyBalanceSuccess(int r1, String r2);

    void setUserIdFailed(String r1);

    void setUserIdSuccess();

    void spendCurrencyFailed(String r1);

    void spendCurrencySuccess(int r1, String r2);
}
