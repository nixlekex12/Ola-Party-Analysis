package com.yy.hiyo.channel.component.topbar;

import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes7.dex */
public class VoiceRoomTopPresenter extends TopPresenter {
    public VoiceRoomTopPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    public void Jf() {
        if (d1.g("key_enter_upgraded_room_highlight_setting", true) == true) goto L5;
    L9:
        super.Jf();
        return;
    L5:
        if (Ze().baseInfo.version != 1) goto L9;
        g r0 = yf();
        if (r0 == null) goto L9;
        r0.setSettingHighlight(false);
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void initView() {
        super.initView();
        if (d1.g("key_enter_upgraded_room_highlight_setting", true) == false) goto L10;
        if (Ze().baseInfo.version != 1) goto L10;
        g r0 = yf();
        if (r0 == null) goto L10;
        r0.setSettingHighlight(true);
    L10:
        if (ChannelDefine.k(B()) == true) goto L12;
    L15:
        getPresenter(PotentialRedDotPresenter.class);
        return;
    L12:
        if (ChannelDefine.k(B()) == true) goto L14;
        return;
    L14:
        if (getChannel().t3().S1() == false) goto L15;
    }
}
