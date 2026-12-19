package com.yy.hiyo.component.publicscreen.msg;

import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GroupGreetHelloMsg extends BaseImMsg {
    public String content;

    @KvoFieldAnnotation(name = "greet_labels")
    public List<ProfileLabel> labels;
    public long memberUid;
    public String nickName;
    public String title;

    public GroupGreetHelloMsg(BaseImMsg r1) {
        super(r1);
        this.title = "";
        this.content = "";
        this.nickName = "";
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return "";
    }
}
