package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.Expose;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelDetailInfo {
    public ChannelInfo baseInfo;

    @Expose(deserialize = false, serialize = false)
    public ChannelDynamicInfo dynamicInfo;

    @Expose(deserialize = false, serialize = false)
    public ChannelExtInfo extInfo;

    @Nullable
    public List<String> userAvatorList;

    public ChannelDetailInfo() {
        this.baseInfo = new ChannelInfo();
        this.dynamicInfo = new ChannelDynamicInfo();
        this.extInfo = new ChannelExtInfo();
        this.userAvatorList = null;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("ChannelDetailInfo{baseInfo='");
        String r2 = this.baseInfo.toString();
    L5:
        r0.append(r2);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("ChannelDetailInfo{baseInfo='");
        r0.append(this.baseInfo.toString());
        r0.append('\'');
        r0.append(", dynamicInfo='");
        r2 = this.dynamicInfo.toString();
        goto L5
    }
}
