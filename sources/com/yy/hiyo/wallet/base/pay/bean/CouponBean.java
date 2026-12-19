package com.yy.hiyo.wallet.base.pay.bean;

import android.content.Context;
import com.live.party.R;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class CouponBean {
    public long acquireTime;
    public int appid;
    public double couponAmount;
    public int couponId;
    public double couponLimitAmount;
    public String couponName;
    public String couponRangeTip;
    public int couponType;
    public int couponUseWay;
    public String couponUseWayInfo;
    public String humanId;
    public long id;
    public boolean isCheck;
    public long localCurrentTime;
    public String lockReleaseTime;
    public long serverCurrentTime;
    public int srcType;
    public int status;
    public long uid;
    public long validEndTime;
    public long validStartTime;

    public CouponBean() {
    }

    public boolean isCouponVaild(Context r7, boolean r8) {
        if (((this.validEndTime - this.serverCurrentTime) - (System.currentTimeMillis() - this.localCurrentTime)) >= 0) goto L8;
        if (r8 == false) goto L10;
        ToastUtils.l(r7, R.string.tips_coupon_overdue);
        return false;
    L10:
        return false;
    L8:
        return true;
    }
}
