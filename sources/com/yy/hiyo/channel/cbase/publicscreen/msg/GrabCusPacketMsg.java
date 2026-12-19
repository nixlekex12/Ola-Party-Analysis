package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GrabCusPacketMsg extends BaseImMsg implements d {

    @Nullable
    private a commonBtnMsgItem;
    private boolean uiWrapContent;

    public GrabCusPacketMsg() {
    }

    @Nullable
    public final a getCommonBtnMsgItem() {
        return this.commonBtnMsgItem;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final boolean getUiWrapContent() {
        return this.uiWrapContent;
    }

    public final void setCommonBtnMsgItem(@Nullable a r1) {
        this.commonBtnMsgItem = r1;
    }

    public final void setUiWrapContent(boolean r1) {
        this.uiWrapContent = r1;
    }
}
