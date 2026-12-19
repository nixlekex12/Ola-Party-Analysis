package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class BaseRobotMsg extends BaseImMsg {
    public String insId;
    public r mChannelRobotInfo;
    public String mentionNickName;
    public String text;

    public BaseRobotMsg(BaseImMsg r1) {
        super(r1);
        this.insId = "";
        this.text = "";
        this.mentionNickName = "";
        this.mChannelRobotInfo = new r();
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return this.text;
    }
}
