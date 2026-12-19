package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.common;

import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.VoiceRoomProfileCardPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.RoomGamePresenter;
import java.util.Map;
import kotlin.collections.j0;

/* JADX INFO: loaded from: classes7.dex */
public final class InteractiveGameProfilePresenter extends VoiceRoomProfileCardPresenter {
    public InteractiveGameProfilePresenter() {
    }

    private final boolean Uf(long r2) {
        Map<Long, FacePoint> r0 = ((RoomGamePresenter) getPresenter(RoomGamePresenter.class)).bg().f();
        if (r0 != null) goto L6;
        r0 = j0.h();
    L6:
        return !r0.containsKey(Long.valueOf(r2));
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
