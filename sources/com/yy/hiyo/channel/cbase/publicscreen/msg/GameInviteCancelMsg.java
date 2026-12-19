package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class GameInviteCancelMsg extends BaseImMsg {
    private int cancelType;
    private String pkId;

    public GameInviteCancelMsg() {
    }

    public GameInviteCancelMsg(BaseImMsg r1) {
        super(r1);
        setValid(false);
    }

    public int getCancelType() {
        return this.cancelType;
    }

    public String getPkId() {
        return this.pkId;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return null;
    }

    public void setCancelType(int r1) {
        this.cancelType = r1;
    }

    public void setPkId(String r1) {
        this.pkId = r1;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public String toString() {
        if (ChannelDefine.a == false) goto L7;
        return super.toString();
    L7:
        return "GameInviteCancelMsg{pkId='" + this.pkId + "', cancelType=" + this.cancelType + '}';
    }
}
