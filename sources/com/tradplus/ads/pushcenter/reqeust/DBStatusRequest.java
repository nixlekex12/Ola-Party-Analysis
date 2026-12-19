package com.tradplus.ads.pushcenter.reqeust;

import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.pushcenter.utils.PushMessageUtils;

/* JADX INFO: loaded from: classes4.dex */
public class DBStatusRequest extends BaseRequest {
    private String ec;

    public DBStatusRequest(String r3) {
        super(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_REQ_APP_DATA_ZERO.getValue());
        this.ec = r3;
    }

    public String getEc() {
        return this.ec;
    }

    public void setEc(String r1) {
        this.ec = r1;
    }
}
