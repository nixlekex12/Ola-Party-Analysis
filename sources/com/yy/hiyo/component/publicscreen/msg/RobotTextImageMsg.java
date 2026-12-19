package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class RobotTextImageMsg extends BaseRobotMsg {
    public boolean isShowAt;
    public String photoURL;
    public long uid;

    public RobotTextImageMsg(BaseImMsg r1) {
        super(r1);
        this.photoURL = "";
    }
}
