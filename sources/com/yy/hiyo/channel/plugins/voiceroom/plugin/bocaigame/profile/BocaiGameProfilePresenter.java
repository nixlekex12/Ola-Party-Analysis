package com.yy.hiyo.channel.plugins.voiceroom.plugin.bocaigame.profile;

import com.live.party.R;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.service.bocaigame.b;

/* JADX INFO: loaded from: classes7.dex */
public final class BocaiGameProfilePresenter extends VoiceRoomProfileCardPresenter {
    public BocaiGameProfilePresenter() {
    }

    private final boolean Uf(long r3) {
        b r0 = (b) getChannel().c3(b.class);
        if (r0 != null) goto L6;
        return true;
    L6:
        return !r0.Zh(r3);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter, com.yy.hiyo.channel.component.profile.profilecard.base.p
    public void F3(long r2) {
        if (Uf(r2) == false) goto L5;
        super.F3(r2);
        return;
    L5:
        ToastUtils.l(g.b, R.string.tips_assist_gameing);
    }
}
