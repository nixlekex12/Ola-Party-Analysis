package com.yy.hiyo.channel.component.invite.voiceroom;

import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceRoomInvitePresenter extends InvitePresenter {
    public VoiceRoomInvitePresenter() {
    }

    private boolean dg() {
        if (getChannel() != null) goto L5;
    L20:
        return true;
    L5:
        if (getChannel().R2() == null) goto L20;
        if (getChannel().R2().yf() == null) goto L20;
        int r0 = getChannel().R2().yf().mode;
        boolean r2 = Boolean.TRUE.equals(((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).nf().f());
        if (r0 != 200) goto L13;
        return !r2;
    L13:
        if (r0 != 14) goto L17;
        return false;
    L17:
        if (r0 != 12) goto L20;
        return !r2;
    }

    @Override // com.yy.hiyo.channel.component.invite.InvitePresenter
    public void ag() {
        if (e0() == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L9:
        com.yy.hiyo.channel.component.invite.online.handler.d r0 = new com.yy.hiyo.channel.component.invite.online.handler.b();
    L10:
        bg(r0);
        return;
    L7:
        if (dg() == false) goto L9;
        r0 = new d(getChannel());
        goto L10
    }
}
