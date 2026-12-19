package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class GroupGreetEmojiListMsg extends BaseImMsg {
    public List<String> mEmojiList;

    public GroupGreetEmojiListMsg() {
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public CharSequence getSessionTips() {
        return "";
    }
}
