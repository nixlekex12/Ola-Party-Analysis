package com.yy.hiyo.teamup.newuserundertake.pickpanel;

import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class TeamUpListGameLevelPickPanel$mSelectBtn$2 extends Lambda implements Function0<YYTextView> {
    final /* synthetic */ TeamUpListGameLevelPickPanel this$0;

    TeamUpListGameLevelPickPanel$mSelectBtn$2(TeamUpListGameLevelPickPanel r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final YYTextView invoke() {
        return (YYTextView) this.this$0.findViewById(R.id.selectBtn);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ YYTextView invoke() {
        return invoke();
    }
}
