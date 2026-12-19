package com.yy.hiyo.wallet.base.revenue.gift;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface GiftType {
    public static final int c = 0;
    public static final int d = 0;

    static {
        c = net.ihago.active.api.activity.GiftType.Free.getValue();
        d = net.ihago.active.api.activity.GiftType.UnFree.getValue();
    }
}
