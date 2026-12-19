package com.yy.hiyo.channel.service.myjoin;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class MyJoinedChannelData {
    public ArrayList<MyJoinChannelItem> groups;

    public MyJoinedChannelData() {
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "";
    L7:
        if (("MyJoinedChannelData{groups='" + this.groups) != null) goto L11;
        return "'}";
    L11:
        return this.groups.toString();
    }
}
