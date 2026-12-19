package com.yy.hiyo.channel.service.data;

import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.service.data.local.ChannelData;
import com.yy.hiyo.channel.service.data.local.ChannelMembers;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public interface l {
    void a(String r1, ChannelData r2);

    ChannelInfo b(String r1);

    ChannelMembers c(String r1);

    void d(String r1, long r2, ArrayList<ChannelUser> r4);

    void destroy();

    ChannelData e(String r1);

    void onTrimMemory();
}
