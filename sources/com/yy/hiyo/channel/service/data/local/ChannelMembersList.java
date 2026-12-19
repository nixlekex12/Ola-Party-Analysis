package com.yy.hiyo.channel.service.data.local;

import com.yy.base.utils.DontProguardClass;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelMembersList {
    public long index;
    public HashMap<String, ChannelMembersOld> membersList;

    public ChannelMembersList() {
        this.membersList = new HashMap();
    }
}
