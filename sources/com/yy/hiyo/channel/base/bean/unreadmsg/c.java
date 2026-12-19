package com.yy.hiyo.channel.base.bean.unreadmsg;

import biz.IMMsgItem;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    BaseImMsg a(String r1, IMMsgItem r2, ChannelPushContent r3, boolean r4);

    void b(HashMap<String, s0> r1);

    void c(List r1);

    void onError(int r1, String r2);
}
