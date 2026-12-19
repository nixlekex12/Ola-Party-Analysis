package com.yy.hiyo.channel.service;

import android.content.Context;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.roomrecordpage.historyrecord.HistoryRoomRecordPage;

/* JADX INFO: loaded from: classes7.dex */
public class g implements com.yy.hiyo.channel.base.q {
    public g() {
    }

    @Override // com.yy.hiyo.channel.base.q
    public View EG(Context r2) {
        return new HistoryRoomRecordPage(r2);
    }

    @Override // com.yy.hiyo.channel.base.q
    public void Mf(com.yy.appbase.common.b<Long, String> r3) {
        ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.d().U(com.yy.hiyo.ktvtool.base.service.d.class)).ua(r3);
    }

    @Override // com.yy.hiyo.channel.base.q
    public View yL(Context r1, boolean r2, com.yy.hiyo.mvp.base.h r3) {
        return ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.d().U(com.yy.hiyo.ktvtool.base.service.d.class)).R4(r3);
    }
}
