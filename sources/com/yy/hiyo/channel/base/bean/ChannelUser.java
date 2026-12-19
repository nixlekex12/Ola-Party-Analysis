package com.yy.hiyo.channel.base.bean;

import biz.ChannelMember;
import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelUser {
    public String channelTitleBg;
    public String channelTitleName;

    @SerializedName("i")
    public long inviter;
    public boolean isShowChannelNick;
    public boolean isShowChannelTitle;

    @SerializedName("mrm")
    public int msgReceiveMode;

    @SerializedName("rm")
    public String remark;

    @SerializedName("r")
    public int roleType;

    @SerializedName("s")
    public int source;
    public int status;

    @SerializedName("t")
    public long time;
    public int title;

    @SerializedName("n")
    public long uid;

    public ChannelUser() {
        this.msgReceiveMode = 1;
        this.remark = "";
        this.isShowChannelNick = true;
        this.isShowChannelTitle = true;
        this.channelTitleName = "";
        this.channelTitleBg = "";
    }

    public static ChannelUser obtain(long r1, int r3) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r1;
        r0.roleType = r3;
        return r0;
    }

    public static ChannelUser obtain(long r1, int r3, String r4) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r1;
        r0.roleType = r3;
        r0.remark = r4;
        return r0;
    }

    public static ChannelUser obtain(long r1, int r3, String r4, int r5, int r6) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r1;
        r0.roleType = r3;
        r0.remark = r4;
        r0.title = r5;
        r0.status = r6;
        return r0;
    }

    public static ChannelUser obtain(long r1, long r3, int r5) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r1;
        r0.time = r3;
        r0.roleType = r5;
        return r0;
    }

    public static ChannelUser obtain(ChannelMember r3) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r3.uid.longValue();
        r0.time = r3.time.longValue();
        r0.roleType = r3.role.intValue();
        if (r3.msg_receive_mode.intValue() <= 0) goto L5;
        r0.msgReceiveMode = r3.msg_receive_mode.intValue();
    L5:
        r0.remark = r3.remark;
        r0.inviter = r3.inviter.longValue();
        r0.source = r3.source.intValue();
        r0.title = r3.title.intValue();
        return r0;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("ChannelUser{roleType='");
        r0.append(this.roleType);
    L5:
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
        r0.append(this.source);
        r0.append('\'');
        r0.append(", title='");
        r0.append(this.title);
        r0.append('\'');
        r0.append(", isShowChannelNick='");
        r0.append(this.isShowChannelNick);
        r0.append('\'');
        r0.append(", isShowChannelTitle='");
        r0.append(this.isShowChannelTitle);
        goto L5
    }
}
