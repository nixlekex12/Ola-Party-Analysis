package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.j;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelRobotoIntroduceMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    public ChannelRobotoIntroduceMsg() {
        setTs(j.r0() / ((long) 1000));
    }

    public ChannelRobotoIntroduceMsg(@Nullable BaseImMsg r5) {
        super(r5);
        setTs(j.r0() / ((long) 1000));
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }
}
