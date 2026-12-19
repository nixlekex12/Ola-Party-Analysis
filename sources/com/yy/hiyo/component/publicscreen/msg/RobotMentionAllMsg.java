package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class RobotMentionAllMsg extends BaseRobotMsg {
    public String photoURL;
    public String topic;

    public RobotMentionAllMsg(BaseImMsg r1) {
        super(r1);
        this.photoURL = "";
        this.topic = "";
    }
}
