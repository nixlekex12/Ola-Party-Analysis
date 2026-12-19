package com.yy.hiyo.channel.base.callback;

import biz.IMMsgItem;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface j {
    BaseImMsg b(String r1, IMMsgItem r2, ChannelPushContent r3);

    boolean c(IMMsgItem r1);

    void d(String r1, BaseImMsg r2);

    void e(String r1, List<BaseImMsg> r2);
}
