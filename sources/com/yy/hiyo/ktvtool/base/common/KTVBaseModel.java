package com.yy.hiyo.ktvtool.base.common;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVDef$KTV_NET_STATUS;
import com.yy.mediaservice.x;

/* JADX INFO: loaded from: classes8.dex */
public class KTVBaseModel extends com.yy.base.event.kvo.e implements e {
    private d iktvManager;
    protected f mContext;

    public KTVBaseModel(d r1) {
        this.iktvManager = r1;
    }

    protected boolean checkServiceAvailable() {
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        return false;
    L5:
        if (ServiceManagerProxy.d().U(x.class) == null) goto L7;
        return true;
    }

    public f getContext() {
        return this.mContext;
    }

    public d getKtvManager() {
        return this.iktvManager;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(f r1) {
        this.mContext = r1;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
    }

    public void onNetChanged(@KTVDef$KTV_NET_STATUS int r1) {
    }
}
