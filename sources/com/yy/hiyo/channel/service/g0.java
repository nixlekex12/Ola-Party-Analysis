package com.yy.hiyo.channel.service;

import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.service.config.ChannelPermissionModel;

/* JADX INFO: loaded from: classes7.dex */
public interface g0 {
    void D0(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3, EnterParam r4);

    String GK();

    void KE(String r1, String r2);

    ChannelPermissionModel L6();

    com.yy.hiyo.channel.service.msg.a S();

    void Ts(com.yy.hiyo.channel.base.service.j r1);

    com.yy.hiyo.channel.service.config.g cr();

    com.yy.hiyo.channel.service.myjoin.g df();

    void w2(String r1);
}
