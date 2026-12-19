package com.yy.hiyo.channel.base.bean;

import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class p {
    public ArrayList<ChannelDetailInfo> a;
    public HashMap<String, ChannelPluginData> b;

    public p() {
    }

    public String toString() {
        if (("ChannelListData{channels='" + this.a) == null) goto L7;
        Object r0 = this.a;
    L11:
        return r0.toString();
    L7:
        if (("', curPluginInfos=" + this.b) == null) goto L9;
        r0 = this.b;
        goto L11
    L9:
        return "}";
    }
}
