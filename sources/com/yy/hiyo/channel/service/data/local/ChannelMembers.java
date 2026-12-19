package com.yy.hiyo.channel.service.data.local;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelMembers {
    public long index;
    public ArrayList<ChannelUser> users;
    public long ver;

    ChannelMembers(long r1, ArrayList<ChannelUser> r3, long r4) {
        this.ver = r1;
        this.users = r3;
        this.index = r4;
    }
}
