package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.bottom;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.a;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistGameBottomMorePresenter extends BottomMorePresenter {
    public AssistGameBottomMorePresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter
    protected void pf() {
        ToastUtils.q(((c) getMvpContext()).getContext(), x0.k(R.string.tips_click_calculator_when_in_bocai), 0);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.BottomMorePresenter
    protected void sf() {
        a r0 = nf();
        if (r0 == null) goto L6;
        r0.setCalculatorView(3);
        return;
    }
}
