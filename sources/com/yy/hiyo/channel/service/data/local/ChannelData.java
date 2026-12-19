package com.yy.hiyo.channel.service.data.local;

import com.google.gson.annotations.Expose;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
public class ChannelData {

    @Expose(deserialize = false, serialize = false)
    public HashMap<String, ChannelPluginData> curPluginInfos;

    @Expose(deserialize = false, serialize = false)
    public boolean hasLoaded;

    @Expose(deserialize = false, serialize = false)
    public long hasSyncTime;
    public long index;

    @Expose(deserialize = false, serialize = false)
    public List<Integer> limitNumList;
    public ArrayList<ChannelDetailInfo> subGroupDatas;

    @Expose(deserialize = false, serialize = false)
    public List<Integer> totalNumList;
    public long ver;

    public ChannelData() {
        this.subGroupDatas = new ArrayList();
        this.hasLoaded = false;
        this.hasSyncTime = -1;
        this.curPluginInfos = new HashMap();
        this.totalNumList = new ArrayList();
        this.limitNumList = new ArrayList();
    }

    public ChannelInfo getChannelInfo(String r5) {
        ArrayList<ChannelDetailInfo> r0 = this.subGroupDatas;
        if (r0 != null) goto L5;
    L18:
        return null;
    L5:
        if (r0.size() <= 0) goto L18;
        Iterator r1 = new ArrayList(this.subGroupDatas).iterator();
    L9:
        if (r1.hasNext() == false) goto L18;
        ChannelDetailInfo r2 = (ChannelDetailInfo) r1.next();
        if (r2 == null) goto L9;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L9;
        if (p1.k(r3.gid, r5) == false) goto L9;
        return r2.baseInfo;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return "";
    L7:
        if (("ChannelData{ver='" + this.ver + "'index='" + this.index + "', subGroupDatas='" + this.subGroupDatas) != null) goto L11;
        return "'}";
    L11:
        return this.subGroupDatas.toString();
    }
}
