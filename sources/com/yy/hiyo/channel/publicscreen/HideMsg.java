package com.yy.hiyo.channel.publicscreen;

import com.yy.hiyo.channel.base.ChannelDefine;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class HideMsg extends BaseImMsg {
    private final List<a> hideMsgConfigs;

    public HideMsg() {
        this.hideMsgConfigs = new ArrayList();
    }

    public HideMsg(BaseImMsg r1) {
        super(r1);
        this.hideMsgConfigs = new ArrayList();
        setValid(false);
    }

    public List<a> getHideMsgConfigs() {
        return this.hideMsgConfigs;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        if (("HideMsg{hideMsgConfigs='" + this.hideMsgConfigs) == null) goto L10;
        return this.hideMsgConfigs.toString();
    L10:
        return "'super='" + super.toString() + "'}";
    }
}
