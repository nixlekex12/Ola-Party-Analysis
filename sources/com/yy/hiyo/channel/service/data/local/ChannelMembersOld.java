package com.yy.hiyo.channel.service.data.local;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelMembersOld {
    public long index;
    public ArrayList<ChannelUserOld> users;
    public long ver;

    public ChannelMembersOld() {
    }

    private static ChannelUser obtain(ChannelUserOld r3) {
        ChannelUser r0 = new ChannelUser();
        r0.msgReceiveMode = r3.msgReceiveMode;
        r0.inviter = r3.inviter;
        r0.remark = r3.remark;
        r0.roleType = r3.roleType;
        r0.time = r3.time;
        r0.uid = r3.uid;
        r0.source = r3.source;
        return r0;
    }

    public static ChannelMembers obtain(ChannelMembersOld r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        ArrayList<ChannelUserOld> r0 = r7.users;
        int r1 = 0;
        if (r0 == null) goto L8;
        int r2 = r0.size();
    L9:
        ArrayList r4 = new ArrayList(r2);
        if (r0 == null) goto L17;
        if (r0.size() <= 0) goto L17;
    L14:
        if (r1 >= r0.size()) goto L17;
        r4.add(obtain(r0.get(r1)));
        r1 = r1 + 1;
    L17:
        return new ChannelMembers(r7.ver, r4, r7.index);
    L8:
        r2 = 0;
        goto L9
    }
}
