package com.yy.hiyo.wallet.prop.buy.proto.res;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GiftBagAcquireBroInfo {
    public long acquireCount;
    private List<Object> acquires;
    public String expand;
    public long giftBagId;
    public String giftBagName;

    public GiftBagAcquireBroInfo() {
    }

    public String toString() {
        return "GiftBagAcquireBroInfo{giftBagId=" + this.giftBagId + ", giftBagName='" + this.giftBagName + "', acquireCount=" + this.acquireCount + ", acquires=" + this.acquires + ", expand='" + this.expand + "'}";
    }
}
