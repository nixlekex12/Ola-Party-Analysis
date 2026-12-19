package com.yy.hiyo.channel.service.data.local;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
@Deprecated
public class ChannelUserOld {
    public long inviter;
    public int msgReceiveMode;
    public String remark;
    public int roleType;
    public int source;
    public long time;
    public long uid;

    public ChannelUserOld() {
        this.msgReceiveMode = 1;
        this.remark = "";
    }

    public static ChannelUserOld obtain(long r1, int r3) {
        ChannelUserOld r0 = new ChannelUserOld();
        r0.uid = r1;
        r0.roleType = r3;
        return r0;
    }

    public static ChannelUserOld obtain(long r1, long r3, int r5) {
        ChannelUserOld r0 = new ChannelUserOld();
        r0.uid = r1;
        r0.time = r3;
        r0.roleType = r5;
        return r0;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("ChannelUser{roleType='");
        int r3 = this.roleType;
    L5:
        r0.append(r3);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("ChannelUser{uid='");
        r0.append(this.uid);
        r0.append('\'');
        r0.append(", time='");
        r0.append(this.time);
        r0.append('\'');
        r0.append(", roleType='");
        r0.append(this.roleType);
        r0.append('\'');
        r0.append(", msgReceiveMode='");
        r0.append(this.msgReceiveMode);
        r0.append('\'');
        r0.append(", remark='");
        r0.append(this.remark);
        r0.append('\'');
        r0.append(", inviter='");
        r0.append(this.inviter);
        r0.append('\'');
        r0.append(", source='");
        r3 = this.source;
        goto L5
    }
}
