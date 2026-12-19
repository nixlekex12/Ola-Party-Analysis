package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class ChannelExtInfo {
    public boolean assistGameStartMatch;
    public String giftTransToken;
    public boolean isShareRoomToGroup;
    public boolean isShowGamePanel;
    public Map<String, String> transEnterInfo;

    public ChannelExtInfo() {
        this.transEnterInfo = new HashMap();
    }
}
