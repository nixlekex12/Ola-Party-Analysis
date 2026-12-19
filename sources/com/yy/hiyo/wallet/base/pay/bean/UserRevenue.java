package com.yy.hiyo.wallet.base.pay.bean;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class UserRevenue {
    public long amount;
    public int code;
    public long sequence;
    public long uid;

    public UserRevenue() {
    }

    public boolean isSuccess() {
        if (this.code != 0) goto L5;
        return true;
    L5:
        return false;
    }
}
