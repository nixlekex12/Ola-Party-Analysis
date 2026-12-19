package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class JoinChannelGuideMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    private String cid;
    private JoinChannelState mJoinChannelState;

    public JoinChannelGuideMsg() {
        this.mJoinChannelState = new JoinChannelState();
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String getCid() {
        return this.cid;
    }

    public JoinChannelState getJoinChannelState() {
        return this.mJoinChannelState;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public void setCid(String r2) {
        this.cid = r2;
        this.mJoinChannelState.setCid(r2);
    }
}
