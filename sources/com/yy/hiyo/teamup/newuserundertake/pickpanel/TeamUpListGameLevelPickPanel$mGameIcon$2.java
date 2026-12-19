package com.yy.hiyo.teamup.newuserundertake.pickpanel;

import com.live.party.R;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class TeamUpListGameLevelPickPanel$mGameIcon$2 extends Lambda implements Function0<RoundImageView> {
    final /* synthetic */ TeamUpListGameLevelPickPanel this$0;

    TeamUpListGameLevelPickPanel$mGameIcon$2(TeamUpListGameLevelPickPanel r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final RoundImageView invoke() {
        return (RoundImageView) this.this$0.findViewById(R.id.gameIcon);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ RoundImageView invoke() {
        return invoke();
    }
}
