package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2;

import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.util.v;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes7.dex */
public final class MicUpBottomPresenterV2 extends VoiceRoomBottomPresenterV2 {
    public MicUpBottomPresenterV2() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Qg() {
        if (g.N(getContext()) == true) goto L7;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L7:
        if (v.c("im_voice_room_invite_click", 700) == true) goto L10;
        return;
    L10:
        if (getChannel().T2().Fa(b.n()) == true) goto L14;
        Li();
        return;
    L14:
        if (getChannel().R2().yf().isStarted() == false) goto L17;
        ToastUtils.l(getContext(), R.string.tips_click_music_when_in_micup);
        return;
    L17:
        Sf();
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected boolean hh() {
        return false;
    }
}
