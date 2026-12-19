package com.yy.hiyo.wallet.base.pay.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class BalanceInfo extends CurrencyInfo {
    public int accountFrozen;
    public long expireAmount;
    public String expireDate;

    public BalanceInfo() {
    }
}
